/*
 * Decompiled with CFR 0.152.
 */
package dev.krypton;

import dev.krypton.1Q;
import dev.krypton.2Q;
import dev.krypton.2w;
import dev.krypton.4u;
import dev.krypton.7J;
import dev.krypton.98;
import dev.krypton.9Q;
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
import java.util.function.Supplier;
import javax.crypto.Cipher;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;
import net.minecraft.class_1792;
import net.minecraft.class_1799;
import net.minecraft.class_1935;
import net.minecraft.class_2248;
import net.minecraft.class_2378;

/*
 * Illegal identifiers - consider using --renameillegalidents true
 * Uses jvm11+ dynamic constants - pseudocode provided - see https://www.benf.org/other/cfr/dynamic-constants.html
 */
public class 0B {
    private static final String 9;
    private static String[] 1;
    private static final long a;
    private static final Object[] b;
    private static final String[] c;
    private static transient /* synthetic */ String GaUljsDAcr = "LW+1JyYu6mHVMTAY5UwneZMFiBc3gyeJo7/AqXBycJU=";

    private 0B() {
    }

    public static 7J 1(Object[] objectArray) {
        long l = (Long)objectArray[0];
        long l2 = ((l = a ^ l) ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 0B.class, 135))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 0B.class, 136));
        Object[] objectArray2 = new Object[2];
        objectArray2[1] = l2;
        objectArray2[0] = null;
        return 0B.a("M", (Object)objectArray2, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 0B.class, 137)), (long)l);
    }

    public static 7J 8(Object[] objectArray) {
        Supplier<List> supplier;
        CallSite callSite;
        9Q q;
        9Q q2;
        long l = (Long)objectArray[1];
        List list = (List)objectArray[0];
        long l2 = l = a ^ l;
        long l3 = (l2 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 0B.class, 138))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 0B.class, 139));
        long l4 = (l2 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 0B.class, 140))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 0B.class, 141));
        int n = (int)(l4 >>> 32);
        int n2 = (int)(l4 << 32 >>> 48);
        int n3 = (int)(l4 << 48 >>> 48);
        long l5 = (l2 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 0B.class, 142))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 0B.class, 143));
        try {
            9Q q3;
            q2 = q3;
            q = q3;
            callSite = 0B.a("\u00a3", (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 0B.class, 144)), (long)l);
            supplier = list != null ? () -> 0B.0(list) : () -> 0B.5(l3);
        }
        catch (2Q q4) {
            throw 0B.a(q4);
        }
        q2((class_2378)callSite, supplier, arg_0 -> 0B.6(n, (char)n2, (short)n3, arg_0), arg_0 -> 0B.5(l5, arg_0));
        return q;
    }

    public static 7J 2(Object[] objectArray) {
        long l = (Long)objectArray[0];
        l = a ^ l;
        CallSite callSite = 0B.a("M", (Object)0B.a("\u00a3", (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 0B.class, 145)), (long)l), (Object)0B.a("\u00a3", (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 0B.class, 146)), (long)l), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 0B.class, 147)), (long)l);
        return new 98((List)((Object)callSite));
    }

    public static 7J 5(Object[] objectArray) {
        long l = (Long)objectArray[0];
        long l2 = ((l = a ^ l) ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 0B.class, 148))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 0B.class, 149));
        Object[] objectArray2 = new Object[2];
        objectArray2[1] = null;
        objectArray2[0] = l2;
        return 0B.a("M", (Object)objectArray2, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 0B.class, 150)), (long)l);
    }

    public static 7J 4(Object[] objectArray) {
        Supplier<List> supplier;
        CallSite callSite;
        9Q q;
        9Q q2;
        List list = (List)objectArray[1];
        long l = (Long)objectArray[0];
        long l2 = l = a ^ l;
        long l3 = (l2 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 0B.class, 151))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 0B.class, 152));
        long l4 = (l2 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 0B.class, 153))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 0B.class, 154));
        try {
            9Q q3;
            q2 = q3;
            q = q3;
            callSite = 0B.a("\u00a3", (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 0B.class, 155)), (long)l);
            supplier = list != null ? () -> 0B.0(list) : () -> 0B.9(l4);
        }
        catch (2Q q4) {
            throw 0B.a(q4);
        }
        q2((class_2378)callSite, supplier, arg_0 -> 0B.9(l3, arg_0), class_1799::new);
        return q;
    }

    public static 7J 7(Object[] objectArray) {
        return new 2w();
    }

    public static 7J 9(Object[] objectArray) {
        return new 4u();
    }

    private static List 5(long l) {
        long l2 = ((l = a ^ l) ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 0B.class, 156))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 0B.class, 157));
        ArrayList arrayList = new ArrayList();
        0B.a("\u00db", (Object)0B.a("\u00a3", (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 0B.class, 158)), (long)l), arg_0 -> 0B.5(l2, arrayList, arg_0), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 0B.class, 159)), (long)l);
        return arrayList;
    }

    /*
     * Unable to fully structure code
     */
    private static void 5(long var0, List var2_1, class_2248 var3_2) {
        block45: {
            block43: {
                block42: {
                    block41: {
                        block40: {
                            block39: {
                                block38: {
                                    block37: {
                                        var0 = 0B.a ^ var0;
                                        var4_3 = 1Q.3();
                                        v0 = var3_2;
                                        if (var4_3 != 0) break block37;
                                        try {
                                            block46: {
                                                if (v0 == 0B.a("\u00a3", (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 0B.class, 160)), (long)var0)) ** GOTO lbl101
                                                break block46;
                                                catch (Exception v1) {
                                                    throw 0B.a(v1);
                                                }
                                            }
                                            v0 = var3_2;
                                        }
                                        catch (Exception v2) {
                                            throw 0B.a(v2);
                                        }
                                    }
                                    v3 = var4_3;
                                    if (( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 0B.class, 161)) < var0) ** GOTO lbl34
                                    if (v3 != 0) break block38;
                                    try {
                                        block47: {
                                            if (v0 == 0B.a("\u00a3", (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 0B.class, 162)), (long)var0)) ** GOTO lbl101
                                            break block47;
                                            catch (Exception v4) {
                                                throw 0B.a(v4);
                                            }
                                        }
                                        v0 = var3_2;
                                    }
                                    catch (Exception v5) {
                                        throw 0B.a(v5);
                                    }
                                }
                                v3 = var4_3;
lbl34:
                                // 2 sources

                                if (var0 > ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 0B.class, 163))) ** GOTO lbl49
                                if (v3 != 0) break block39;
                                try {
                                    block48: {
                                        if (v0 == 0B.a("\u00a3", (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 0B.class, 164)), (long)var0)) ** GOTO lbl101
                                        break block48;
                                        catch (Exception v6) {
                                            throw 0B.a(v6);
                                        }
                                    }
                                    v0 = var3_2;
                                }
                                catch (Exception v7) {
                                    throw 0B.a(v7);
                                }
                            }
                            v3 = var4_3;
lbl49:
                            // 2 sources

                            if (var0 >= ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 0B.class, 165))) ** GOTO lbl64
                            if (v3 != 0) break block40;
                            try {
                                block49: {
                                    if (v0 == 0B.a("\u00a3", (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 0B.class, 166)), (long)var0)) ** GOTO lbl101
                                    break block49;
                                    catch (Exception v8) {
                                        throw 0B.a(v8);
                                    }
                                }
                                v0 = var3_2;
                            }
                            catch (Exception v9) {
                                throw 0B.a(v9);
                            }
                        }
                        v3 = var4_3;
lbl64:
                        // 2 sources

                        if (( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 0B.class, 167)) < var0) ** GOTO lbl79
                        if (v3 != 0) break block41;
                        try {
                            block50: {
                                if (v0 == 0B.a("\u00a3", (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 0B.class, 168)), (long)var0)) ** GOTO lbl101
                                break block50;
                                catch (Exception v10) {
                                    throw 0B.a(v10);
                                }
                            }
                            v0 = var3_2;
                        }
                        catch (Exception v11) {
                            throw 0B.a(v11);
                        }
                    }
                    v3 = var4_3;
lbl79:
                    // 2 sources

                    if (var0 > ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 0B.class, 169))) ** GOTO lbl94
                    if (v3 != 0) break block42;
                    try {
                        block51: {
                            if (v0 == 0B.a("\u00a3", (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 0B.class, 170)), (long)var0)) ** GOTO lbl101
                            break block51;
                            catch (Exception v12) {
                                throw 0B.a(v12);
                            }
                        }
                        v0 = var3_2;
                    }
                    catch (Exception v13) {
                        throw 0B.a(v13);
                    }
                }
                v3 = var4_3;
lbl94:
                // 2 sources

                if (( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 0B.class, 171)) <= var0) ** GOTO lbl110
                if (v3 != 0) ** GOTO lbl109
                try {
                    block52: {
                        if (0B.a("\u00db", (Object)0B.a("\u00db", (Object)v0, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 0B.class, 172)), (long)var0), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 0B.class, 173)), (long)var0) == false) break block43;
                        break block52;
                        catch (Exception v14) {
                            throw 0B.a(v14);
                        }
                    }
                    return;
                }
                catch (Exception v15) {
                    throw 0B.a(v15);
                }
            }
            try {
                block44: {
                    v0 = var3_2;
lbl109:
                    // 3 sources

                    v3 = var4_3;
lbl110:
                    // 2 sources

                    if (v3 != 0) break block44;
                    try {
                        block53: {
                            if (0B.a("\u00db", (Object)v0, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 0B.class, 174)), (long)var0) == null) break block45;
                            break block53;
                            catch (Exception v16) {
                                throw 0B.a(v16);
                            }
                        }
                        v0 = var3_2;
                    }
                    catch (Exception v17) {
                        throw 0B.a(v17);
                    }
                }
                try {
                    if (0B.a("\u00db", (Object)0B.a("\u00db", (Object)0B.a("\u00db", (Object)v0, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 0B.class, 175)), (long)var0), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 0B.class, 176)), (long)var0), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 0B.class, 177)), (long)var0) != 0B.a("\u00a3", (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 0B.class, 178)), (long)var0)) {
                        0B.a("\u00db", (Object)var2_1, (Object)var3_2, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 0B.class, 179)), (long)var0);
                    }
                }
                catch (Exception v18) {
                    throw 0B.a(v18);
                }
            }
            catch (Exception var5_4) {
                // empty catch block
            }
        }
    }

    private static String 9(long l, class_1792 class_17922) {
        l = a ^ l;
        return 0B.a("\u00db", (Object)0B.a("\u00db", (Object)class_17922, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 0B.class, 180)), (long)l), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 0B.class, 181)), (long)l);
    }

    private static List 9(long l) {
        long l2 = ((l = a ^ l) ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 0B.class, 182))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 0B.class, 183));
        ArrayList arrayList = new ArrayList();
        0B.a("\u00db", (Object)0B.a("\u00a3", (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 0B.class, 184)), (long)l), arg_0 -> 0B.4(l2, arrayList, arg_0), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 0B.class, 185)), (long)l);
        return arrayList;
    }

    private static void 4(long l, List list, class_1792 class_17922) {
        l = a ^ l;
        try {
            if (class_17922 != 0B.a("\u00a3", (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 0B.class, 186)), (long)l)) {
                0B.a("\u00db", (Object)list, (Object)class_17922, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 0B.class, 187)), (long)l);
            }
        }
        catch (2Q q) {
            throw 0B.a(q);
        }
    }

    private static class_1799 5(long l, class_2248 class_22482) {
        l = a ^ l;
        return new class_1799((class_1935)0B.a("\u00db", (Object)class_22482, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 0B.class, 188)), (long)l));
    }

    private static String 6(int n, char c, short s, class_2248 class_22482) {
        long l = ((long)n << 32 | (long)c << 48 >>> 32 | (long)s << 48 >>> 48) ^ a;
        return 0B.a("\u00db", (Object)0B.a("\u00db", (Object)class_22482, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 0B.class, 189)), (long)l), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 0B.class, 190)), (long)l);
    }

    private static List 0(List list) {
        return list;
    }

    public static void 6(String[] stringArray) {
        1 = stringArray;
    }

    public static String[] 0() {
        return 1;
    }

    /*
     * Enabled aggressive block sorting
     */
    static {
        a = d.a(2941069462591644823L, 4663629409974906719L, MethodHandles.lookup().lookupClass()).a(131509391144277L);
        b = new Object[46];
        c = new String[46];
        0B.a();
        long l = a ^ 0x181A7544BCA1L;
        0B.6(new String[2]);
        Cipher cipher = Cipher.getInstance("DES/CBC/PKCS5Padding");
        SecretKeyFactory secretKeyFactory = SecretKeyFactory.getInstance("DES");
        byte[] byArray = new byte[8];
        byte[] byArray2 = byArray;
        byArray[0] = (byte)(l >>> 56);
        int n = 1;
        while (true) {
            if (n >= 8) {
                cipher.init(2, (Key)secretKeyFactory.generateSecret(new DESKeySpec(byArray2)), new IvParameterSpec(new byte[8]));
                byte[] byArray3 = cipher.doFinal("\u00d2\u00cd\u0000o|\u0096\u001b\u000b".getBytes("ISO-8859-1"));
                9 = 0B.a(byArray3).intern();
                return;
            }
            byArray2 = byArray2;
            byArray2[n] = (byte)(l << n * 8 >>> 56);
            ++n;
        }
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
            int n3 = ( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 0B.class, 12)) & byArray[i];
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

    private static int a(long l, long l2) {
        int n;
        int n2;
        int n3 = (int)((l ^= l2 << 48 | l2) >>> 46);
        if (c[n3] != null) {
            return n3;
        }
        Object object = b[n3];
        if (!(object instanceof String)) {
            return n3;
        }
        int n4 = 0;
        n4 = switch ((int)(l >>> 42 & 0x3FL)) {
            case 0 -> 25;
            case 1 -> 44;
            case 2 -> 11;
            case 3 -> 2;
            case 4 -> 30;
            case 5 -> 40;
            case 6 -> 12;
            case 7 -> 39;
            case 8 -> 46;
            case 9 -> 4;
            case 10 -> 52;
            case 11 -> 61;
            case 12 -> 35;
            case 13 -> 57;
            case 14 -> 26;
            case 15 -> 49;
            case 16 -> 20;
            case 17 -> 16;
            case 18 -> 45;
            case 19 -> 34;
            case 20 -> 60;
            case 21 -> 17;
            case 22 -> 0;
            case 23 -> 59;
            case 24 -> 43;
            case 25 -> 14;
            case 26 -> 38;
            case 27 -> 7;
            case 28 -> 32;
            case 29 -> 62;
            case 30 -> 31;
            case 31 -> 21;
            case 32 -> 23;
            case 33 -> 36;
            case 34 -> 3;
            case 35 -> 29;
            case 36 -> 53;
            case 37 -> 1;
            case 38 -> 47;
            case 39 -> 41;
            case 40 -> 28;
            case 41 -> 5;
            case 42 -> 37;
            case 43 -> 27;
            case 44 -> 15;
            case 45 -> 55;
            case 46 -> 56;
            case 47 -> 48;
            case 48 -> 9;
            case 49 -> 18;
            case 50 -> 51;
            case 51 -> 33;
            case 52 -> 54;
            case 53 -> 13;
            case 54 -> 63;
            case 55 -> 19;
            case 56 -> 6;
            case 57 -> 42;
            case 58 -> 50;
            case 59 -> 8;
            case 60 -> 58;
            case 61 -> 22;
            case 62 -> 10;
            default -> 24;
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
        0B.c[n3] = new String(cArray);
        return n3;
    }

    private static void a() {
        Object[] objectArray = b;
        b[0] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 0B.class, 173);
        objectArray[1] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 0B.class, 174);
        objectArray[2] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 0B.class, 175);
        objectArray[3] = Void.TYPE;
        0B.c[3] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 0B.class, 176);
        objectArray[4] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 0B.class, 177);
        objectArray[5] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 0B.class, 178);
        objectArray[6] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 0B.class, 179);
        objectArray[7] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 0B.class, 180);
        objectArray[8] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 0B.class, 181);
        objectArray[9] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 0B.class, 182);
        objectArray[10] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 0B.class, 183);
        objectArray[11] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 0B.class, 184);
        objectArray[12] = Boolean.TYPE;
        0B.c[12] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 0B.class, 185);
        objectArray[13] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 0B.class, 186);
        objectArray[14] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 0B.class, 187);
        objectArray[15] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 0B.class, 188);
        objectArray[16] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 0B.class, 189);
        objectArray[17] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 0B.class, 190);
        objectArray[18] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 0B.class, 191);
        objectArray[19] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 0B.class, 192);
        objectArray[20] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 0B.class, 193);
        objectArray[21] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 0B.class, 194);
        objectArray[22] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 0B.class, 195);
        objectArray[23] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 0B.class, 196);
        objectArray[24] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 0B.class, 197);
        objectArray[25] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 0B.class, 198);
        objectArray[26] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 0B.class, 199);
        objectArray[27] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 0B.class, 200);
        objectArray[28] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 0B.class, 201);
        objectArray[29] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 0B.class, 202);
        objectArray[30] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 0B.class, 203);
        objectArray[31] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 0B.class, 204);
        objectArray[32] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 0B.class, 205);
        objectArray[33] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 0B.class, 206);
        objectArray[34] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 0B.class, 207);
        objectArray[35] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 0B.class, 208);
        objectArray[36] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 0B.class, 209);
        objectArray[37] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 0B.class, 210);
        objectArray[38] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 0B.class, 211);
        objectArray[39] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 0B.class, 212);
        objectArray[40] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 0B.class, 213);
        objectArray[41] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 0B.class, 214);
        objectArray[42] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 0B.class, 215);
        objectArray[43] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 0B.class, 216);
        objectArray[44] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 0B.class, 217);
        Object[] objectArray2 = objectArray;
        objectArray[45] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 0B.class, 218);
    }

    private static Class b(long l, long l2) {
        Object object;
        Class<?> clazz;
        block2: {
            clazz = null;
            int n = 0B.a(l, l2);
            object = b[n];
            try {
                if (!(object instanceof String)) break block2;
                0B.b[n] = clazz = Class.forName(c[n]);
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
        Field field = 0B.a(clazz, string, clazz2);
        if (field != null) {
            return field;
        }
        Class<?>[] classArray = clazz.getInterfaces();
        if (classArray != null) {
            for (int i = 0; i < classArray.length; ++i) {
                field = 0B.b(classArray[i], string, clazz2);
                if (field == null) continue;
                return field;
            }
        }
        return null;
    }

    private static Field c(long l, long l2) {
        int n = 0B.a(l, l2);
        Object object = b[n];
        if (object instanceof String) {
            String string = c[n];
            int n2 = string.indexOf(8);
            Class clazz = 0B.b(Long.parseLong(string.substring(0, n2), 36), 0L);
            int n3 = string.indexOf(8, ++n2);
            String string2 = string.substring(n2, n3);
            Class clazz2 = 0B.b(Long.parseLong(string.substring(++n3), 36), 0L);
            Class clazz3 = clazz;
            while (true) {
                Field field;
                if ((field = 0B.a(clazz3, string2, clazz2)) != null) {
                    0B.b[n] = field;
                    return field;
                }
                Class<?>[] classArray = clazz3.getInterfaces();
                if (classArray != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        field = 0B.b(classArray[i], string2, clazz2);
                        if (field == null) continue;
                        0B.b[n] = field;
                        return field;
                    }
                }
                if (clazz3.getName().equals( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 0B.class, 219))) break;
                if ((clazz3 = clazz3.getSuperclass()) != null) continue;
                clazz3 = 0B.b( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 0B.class, 191), 0L);
            }
            StringBuffer stringBuffer = new StringBuffer();
            stringBuffer.append( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 0B.class, 220)).append(clazz.getName()).append(' ').append(clazz2.getName()).append(' ').append(string2);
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
        Method method = 0B.a(clazz, string, clazz2, n, classArray);
        if (method != null) {
            return method;
        }
        Class<?>[] classArray2 = clazz.getInterfaces();
        if (classArray2 != null) {
            for (int i = 0; i < classArray2.length; ++i) {
                method = 0B.b(classArray2[i], string, clazz2, n, classArray);
                if (method == null) continue;
                return method;
            }
        }
        return null;
    }

    private static Method d(long l, long l2) {
        int n = 0B.a(l, l2);
        Object object = b[n];
        if (object instanceof String) {
            Class<?>[] classArray;
            Class clazz;
            Class clazz2;
            Class[] classArray2;
            int n2;
            String string;
            Class clazz3;
            block10: {
                String string2 = c[n];
                int n3 = string2.indexOf(8);
                clazz3 = 0B.b(Long.parseLong(string2.substring(0, n3), 36), 0L);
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
                    clazz2 = 0B.b(Long.parseLong(string2.substring(n6, n7), 36), 0L);
                    if (i < n2) {
                        classArray2[i] = clazz2;
                    }
                    n6 = n7 + 1;
                }
                clazz = clazz3;
                do {
                    if ((classArray = 0B.a(clazz, string, clazz2, n2, classArray2)) != null) {
                        0B.b[n] = classArray;
                        return classArray;
                    }
                    if (clazz.getName().equals( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 0B.class, 221))) break block10;
                } while ((clazz = clazz.getSuperclass()) != null);
                clazz = 0B.b( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 0B.class, 192), 0L);
            }
            clazz = clazz3;
            while (true) {
                if ((classArray = clazz.getInterfaces()) != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        Method method = 0B.b(classArray[i], string, clazz2, n2, classArray2);
                        if (method == null) continue;
                        0B.b[n] = method;
                        return method;
                    }
                }
                if (clazz.getName().equals( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 0B.class, 222))) break;
                if ((clazz = clazz.getSuperclass()) != null) continue;
                clazz = 0B.b( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 0B.class, 193), 0L);
            }
            StringBuffer stringBuffer = new StringBuffer();
            stringBuffer.append( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 0B.class, 223)).append(clazz3.getName()).append(' ').append(clazz2.getName()).append(' ').append(string).append('(');
            int n8 = 0;
            while (n8 < n2) {
                stringBuffer.append(classArray2[n8].getName());
                if (++n8 >= n2) continue;
                stringBuffer.append( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 0B.class, 224));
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
            if (c == 'd' || c == 'X' || c == '\u00a3' || c == '\u00c3') {
                field = 0B.c(l, l2);
                Class<?> clazz = field.getDeclaringClass();
                String string2 = field.getName();
                Class<?> clazz2 = field.getType();
                methodHandle = c == 'd' ? lookup.findGetter(clazz, string2, clazz2) : (c == 'X' ? lookup.findSetter(clazz, string2, clazz2) : (c == '\u00a3' ? lookup.findStaticGetter(clazz, string2, clazz2) : lookup.findStaticSetter(clazz, string2, clazz2)));
            } else {
                method = 0B.d(l, l2);
                Class<?> clazz = method.getDeclaringClass();
                String string3 = method.getName();
                MethodType methodType2 = MethodType.methodType(method.getReturnType(), method.getParameterTypes());
                methodHandle = c == '\u00db' ? lookup.findVirtual(clazz, string3, methodType2) : (c == 'M' ? lookup.findStatic(clazz, string3, methodType2) : lookup.findSpecial(clazz, string3, methodType2, clazz));
            }
            return MethodHandles.dropArguments(methodHandle, methodType.parameterCount() - 2, new Class[]{Long.TYPE, Long.TYPE});
        }
        catch (Exception exception) {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append(exception.getClass().getName()).append( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 0B.class, 225)).append(field != null ? field.toString() : (method != null ? method.toString() : ( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 0B.class, 226)))).append( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 0B.class, 227)).append(exception.toString());
            throw new RuntimeException(stringBuilder.toString());
        }
    }

    private static Object a(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, MethodType methodType, Object[] objectArray) {
        int n = objectArray.length - 2;
        long l = (Long)objectArray[n];
        long l2 = (Long)objectArray[++n];
        MethodHandle methodHandle = 0B.a(lookup, mutableCallSite, string, methodType, l, l2);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(methodHandle, methodType));
        return methodHandle.asSpreader(Object[].class, objectArray.length).invoke(objectArray);
    }

    private static CallSite a(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        try {
            mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(cfr_ldc_0().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string, methodType), methodType));
        }
        catch (Exception exception) {
            throw new RuntimeException(( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 0B.class, 228)) + ( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 0B.class, 229)) + string + ( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 0B.class, 230)) + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle cfr_ldc_0() {
        try {
            return MethodHandles.lookup().findStatic(0B.class, "a", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;[Ljava/lang/Object;)Ljava/lang/Object;", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }
}

