/*
 * Decompiled with CFR 0.152.
 */
package dev.krypton;

import dev.krypton.1Q;
import dev.krypton.2Q;
import dev.krypton.7J;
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
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import javax.crypto.Cipher;
import javax.crypto.SecretKey;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;
import net.minecraft.class_1299;
import net.minecraft.class_1799;
import net.minecraft.class_1935;
import net.minecraft.class_2248;

/*
 * Illegal identifiers - consider using --renameillegalidents true
 * Uses jvm11+ dynamic constants - pseudocode provided - see https://www.benf.org/other/cfr/dynamic-constants.html
 */
public class 98
implements 7J {
    private List 3;
    final List 4;
    private static final String[] a;
    private static final String[] b;
    private static final Map c;
    private static final Object[] d;
    private static final String[] e;
    private static transient /* synthetic */ String VtHaGXhUkV = "LW+1JyYu6mHVMTAY5UwneZMFiBc3gyeJo7/AqXBycJU=";

    98(List list) {
        this.4 = list;
    }

    @Override
    public List 6(Object[] objectArray) {
        98 v0;
        long l;
        block2: {
            block3: {
                l = (Long)objectArray[0];
                long l2 = (l ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 98.class, 47407))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 98.class, 47408));
                int n = 1Q.5();
                try {
                    v0 = this;
                    if (n == 0) break block2;
                    if (98.b("l", (Object)v0, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 98.class, 47409)), (long)l) != null) break block3;
                }
                catch (2Q q) {
                    throw 98.a(q);
                }
                ArrayList arrayList = new ArrayList(98.b("S", (long)l2, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 98.class, 47410)), (long)l));
                98.b("o", arrayList, (Object)98.b("l", (Object)this, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 98.class, 47411)), (long)l), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 98.class, 47412)), (long)l);
                98.b("P", (Object)this, arrayList, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 98.class, 47413)), (long)l);
            }
            v0 = this;
        }
        return 98.b("l", (Object)v0, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 98.class, 47414)), (long)l);
    }

    @Override
    public String 9(Object[] objectArray) {
        CallSite callSite;
        block4: {
            Object object;
            long l;
            block2: {
                Object object2;
                block3: {
                    l = (Long)objectArray[1];
                    object2 = objectArray[0];
                    int n = 1Q.3();
                    try {
                        object = object2;
                        if (n != 0) break block2;
                        if (!(object instanceof class_1299)) break block3;
                    }
                    catch (2Q q) {
                        throw 98.a(q);
                    }
                    class_1299 class_12992 = (class_1299)object2;
                    callSite = 98.b("o", (Object)98.b("o", (Object)class_12992, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 98.class, 47415)), (long)l), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 98.class, 47416)), (long)l);
                    break block4;
                }
                object = object2;
            }
            callSite = 98.b("o", (Object)98.b("o", (Object)((class_2248)object), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 98.class, 47417)), (long)l), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 98.class, 47418)), (long)l);
        }
        return callSite;
    }

    @Override
    public class_1799 8(Object[] objectArray) {
        long l;
        Object object;
        block7: {
            CallSite callSite;
            class_1799 class_17992;
            class_1799 class_17993;
            Object object2;
            block6: {
                object = objectArray[1];
                l = (Long)objectArray[0];
                int n = 1Q.3();
                try {
                    try {
                        object2 = object;
                        if (n != 0) break block6;
                        if (!(object2 instanceof class_1299)) break block7;
                    }
                    catch (2Q q) {
                        throw 98.a(q);
                    }
                    object2 = object;
                }
                catch (2Q q) {
                    throw 98.a(q);
                }
            }
            class_1299 class_12992 = (class_1299)object2;
            try {
                class_1799 class_17994;
                class_17993 = class_17994;
                class_17992 = class_17994;
                callSite = class_12992 == 98.b("\u00e0", (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 98.class, 47419)), (long)l) ? 98.b("\u00e0", (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 98.class, 47420)), (long)l) : 98.b("\u00e0", (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 98.class, 47421)), (long)l);
            }
            catch (2Q q) {
                throw 98.a(q);
            }
            class_17993((class_1935)callSite);
            return class_17992;
        }
        return new class_1799((class_1935)98.b("o", (Object)((class_2248)object), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 98.class, 47422)), (long)l));
    }

    @Override
    public String 0(long l, Object object) {
        CallSite callSite;
        block6: {
            block5: {
                Object object2;
                block4: {
                    int n = 1Q.3();
                    try {
                        try {
                            object2 = object;
                            if (n != 0) break block4;
                            if (!(object2 instanceof class_1299)) break block5;
                        }
                        catch (2Q q) {
                            throw 98.a(q);
                        }
                        object2 = object;
                    }
                    catch (2Q q) {
                        throw 98.a(q);
                    }
                }
                class_1299 class_12992 = (class_1299)object2;
                callSite = 98.b("o", (Object)98.b("o", (Object)98.b("o", (Object)new StringBuilder(), (Object)98.a("w", (int)( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 98.class, 5574)), (long)(( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 98.class, 47423)) ^ l)), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 98.class, 47424)), (long)l), (Object)98.b("o", (Object)98.b("\u00e0", (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 98.class, 47425)), (long)l), (Object)class_12992, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 98.class, 47426)), (long)l), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 98.class, 47427)), (long)l), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 98.class, 47428)), (long)l);
                break block6;
            }
            callSite = 98.b("o", (Object)98.b("o", (Object)98.b("\u00e0", (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 98.class, 47429)), (long)l), (Object)((class_2248)object), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 98.class, 47430)), (long)l), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 98.class, 47431)), (long)l);
        }
        return callSite;
    }

    @Override
    public Object 2(Object[] objectArray) {
        Object object;
        block5: {
            long l;
            String string;
            block6: {
                Object object2;
                string = (String)objectArray[1];
                l = (Long)objectArray[0];
                int n = 1Q.3();
                try {
                    object = string;
                    int n2 = n;
                    if (l <= ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 98.class, 47432))) {
                        if (n2 != 0) break block5;
                        n2 =  /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 98.class, 5575);
                    }
                    if (98.b("o", (Object)object, (Object)98.a("w", (int)n2, (long)(( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 98.class, 47433)) ^ l)), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 98.class, 47434)), (long)l) == false) break block6;
                }
                catch (2Q q) {
                    throw 98.a(q);
                }
                class_1299 class_12992 = (class_1299)98.b("o", (Object)98.b("\u00e0", (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 98.class, 47435)), (long)l), (Object)98.b("S", (Object)98.b("o", string, (int)98.b("o", (Object)98.a("w", (int)( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 98.class, 5576)), (long)(( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 98.class, 47436)) ^ l)), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 98.class, 47437)), (long)l), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 98.class, 47438)), (long)l), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 98.class, 47439)), (long)l), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 98.class, 47440)), (long)l);
                try {
                    object2 = 98.b("o", (Object)98.b("l", (Object)this, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 98.class, 47441)), (long)l), (Object)class_12992, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 98.class, 47442)), (long)l) != false ? class_12992 : null;
                }
                catch (2Q q) {
                    throw 98.a(q);
                }
                return object2;
            }
            object = 98.b("o", (Object)98.b("\u00e0", (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 98.class, 47443)), (long)l), (Object)98.b("S", string, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 98.class, 47444)), (long)l), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 98.class, 47445)), (long)l);
        }
        return object;
    }

    /*
     * Enabled aggressive block sorting
     */
    static {
        long l = dev.krypton.d.a(-6263522117761355429L, 595016980567246660L, MethodHandles.lookup().lookupClass()).a(185589743638845L);
        d = new Object[44];
        e = new String[44];
        98.a();
        c = new HashMap(13);
        long l2 = l ^ 0x600BA9EA2848L;
        Cipher cipher = Cipher.getInstance("DES/CBC/PKCS5Padding");
        SecretKeyFactory secretKeyFactory = SecretKeyFactory.getInstance("DES");
        byte[] byArray = new byte[8];
        byte[] byArray2 = byArray;
        byArray[0] = (byte)(l2 >>> 56);
        for (int i = 1; i < 8; ++i) {
            byArray2 = byArray2;
            byArray2[i] = (byte)(l2 << i * 8 >>> 56);
        }
        cipher.init(2, (Key)secretKeyFactory.generateSecret(new DESKeySpec(byArray2)), new IvParameterSpec(new byte[8]));
        String[] stringArray = new String[2];
        int n = 0;
        String string = "\u00db&\u00db\u00c1G\u0012H\u007f0\u0010\f\u00f0'5\u00ad\u0091\u0010\u008e\u00e7\u00fa\u001b\u00d9\u00c0\u00ech\u00ff\u00d1\u00a9FK\u009e\u0006\u00db";
        int n2 = "\u00db&\u00db\u00c1G\u0012H\u007f0\u0010\f\u00f0'5\u00ad\u0091\u0010\u008e\u00e7\u00fa\u001b\u00d9\u00c0\u00ech\u00ff\u00d1\u00a9FK\u009e\u0006\u00db".length();
        int n3 = 16;
        int n4 = -1;
        while (true) {
            int n5 = ++n4;
            byte[] byArray3 = cipher.doFinal(string.substring(n5, n5 + n3).getBytes("ISO-8859-1"));
            stringArray[n++] = 98.a(byArray3).intern();
            if ((n4 += n3) >= n2) {
                a = stringArray;
                b = new String[2];
                return;
            }
            n3 = string.charAt(n4);
        }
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
            int n3 = ( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 98.class, 5577)) & byArray[i];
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
        int n2 = n ^ (int)(l & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 98.class, 47446))) ^ ( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 98.class, 5578));
        if (b[n2] == null) {
            Object[] objectArray;
            try {
                Long l2 = Thread.currentThread().threadId();
                objectArray = (Object[])c.get(l2);
                if (objectArray == null) {
                    objectArray = new Object[]{Cipher.getInstance( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 98.class, 29155)), SecretKeyFactory.getInstance( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 98.class, 29156)), new IvParameterSpec(new byte[8])};
                    c.put(l2, objectArray);
                }
            }
            catch (Exception exception) {
                throw new RuntimeException( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 98.class, 29157), exception);
            }
            byte[] byArray = new byte[8];
            byArray[0] = (byte)(l >>> 56);
            for (int i = 1; i < 8; ++i) {
                byArray[i] = (byte)(l << i * 8 >>> 56);
            }
            DESKeySpec dESKeySpec = new DESKeySpec(byArray);
            SecretKey secretKey = ((SecretKeyFactory)objectArray[1]).generateSecret(dESKeySpec);
            ((Cipher)objectArray[0]).init(2, (Key)secretKey, (IvParameterSpec)objectArray[2]);
            byte[] byArray2 = a[n2].getBytes( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 98.class, 29158));
            98.b[n2] = 98.a(((Cipher)objectArray[0]).doFinal(byArray2));
        }
        return b[n2];
    }

    private static Object a(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, Object[] objectArray) {
        int n = (Integer)objectArray[0];
        long l = (Long)objectArray[1];
        String string2 = 98.a(n, l);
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
            throw new RuntimeException(( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 98.class, 29159)) + ( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 98.class, 29160)) + string + ( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 98.class, 29161)) + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    private static int a(long l, long l2) {
        int n;
        int n2;
        int n3 = (int)((l ^= l2 << 48 | l2) >>> 46);
        if (e[n3] != null) {
            return n3;
        }
        Object object = d[n3];
        if (!(object instanceof String)) {
            return n3;
        }
        int n4 = 0;
        n4 = switch ((int)(l >>> 42 & 0x3FL)) {
            case 0 -> 14;
            case 1 -> 23;
            case 2 -> 54;
            case 3 -> 63;
            case 4 -> 30;
            case 5 -> 6;
            case 6 -> 57;
            case 7 -> 18;
            case 8 -> 12;
            case 9 -> 62;
            case 10 -> 38;
            case 11 -> 0;
            case 12 -> 35;
            case 13 -> 55;
            case 14 -> 36;
            case 15 -> 58;
            case 16 -> 48;
            case 17 -> 39;
            case 18 -> 22;
            case 19 -> 37;
            case 20 -> 28;
            case 21 -> 45;
            case 22 -> 52;
            case 23 -> 2;
            case 24 -> 40;
            case 25 -> 24;
            case 26 -> 32;
            case 27 -> 3;
            case 28 -> 42;
            case 29 -> 16;
            case 30 -> 34;
            case 31 -> 61;
            case 32 -> 20;
            case 33 -> 56;
            case 34 -> 4;
            case 35 -> 59;
            case 36 -> 1;
            case 37 -> 17;
            case 38 -> 49;
            case 39 -> 19;
            case 40 -> 53;
            case 41 -> 15;
            case 42 -> 21;
            case 43 -> 7;
            case 44 -> 50;
            case 45 -> 26;
            case 46 -> 25;
            case 47 -> 8;
            case 48 -> 47;
            case 49 -> 51;
            case 50 -> 33;
            case 51 -> 43;
            case 52 -> 27;
            case 53 -> 5;
            case 54 -> 46;
            case 55 -> 44;
            case 56 -> 11;
            case 57 -> 31;
            case 58 -> 10;
            case 59 -> 9;
            case 60 -> 29;
            case 61 -> 60;
            case 62 -> 41;
            default -> 13;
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
        98.e[n3] = new String(cArray);
        return n3;
    }

    private static void a() {
        Object[] objectArray = d;
        d[0] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 98.class, 29162);
        objectArray[1] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 98.class, 29163);
        objectArray[2] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 98.class, 29164);
        objectArray[3] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 98.class, 29165);
        objectArray[4] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 98.class, 29166);
        objectArray[5] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 98.class, 29167);
        objectArray[6] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 98.class, 29168);
        objectArray[7] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 98.class, 29169);
        objectArray[8] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 98.class, 29170);
        objectArray[9] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 98.class, 29171);
        objectArray[10] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 98.class, 29172);
        objectArray[11] = Integer.TYPE;
        98.e[11] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 98.class, 29173);
        objectArray[12] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 98.class, 29174);
        objectArray[13] = Boolean.TYPE;
        98.e[13] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 98.class, 29175);
        objectArray[14] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 98.class, 29176);
        objectArray[15] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 98.class, 29177);
        objectArray[16] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 98.class, 29178);
        objectArray[17] = Long.TYPE;
        98.e[17] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 98.class, 29179);
        objectArray[18] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 98.class, 29180);
        objectArray[19] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 98.class, 29181);
        objectArray[20] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 98.class, 29182);
        objectArray[21] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 98.class, 29183);
        objectArray[22] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 98.class, 29184);
        objectArray[23] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 98.class, 29185);
        objectArray[24] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 98.class, 29186);
        objectArray[25] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 98.class, 29187);
        objectArray[26] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 98.class, 29188);
        objectArray[27] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 98.class, 29189);
        objectArray[28] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 98.class, 29190);
        objectArray[29] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 98.class, 29191);
        objectArray[30] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 98.class, 29192);
        objectArray[31] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 98.class, 29193);
        objectArray[32] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 98.class, 29194);
        objectArray[33] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 98.class, 29195);
        objectArray[34] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 98.class, 29196);
        objectArray[35] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 98.class, 29197);
        objectArray[36] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 98.class, 29198);
        objectArray[37] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 98.class, 29199);
        objectArray[38] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 98.class, 29200);
        objectArray[39] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 98.class, 29201);
        objectArray[40] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 98.class, 29202);
        objectArray[41] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 98.class, 29203);
        objectArray[42] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 98.class, 29204);
        Object[] objectArray2 = objectArray;
        objectArray[43] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 98.class, 29205);
    }

    private static Class b(long l, long l2) {
        Object object;
        Class<?> clazz;
        block2: {
            clazz = null;
            int n = 98.a(l, l2);
            object = d[n];
            try {
                if (!(object instanceof String)) break block2;
                98.d[n] = clazz = Class.forName(e[n]);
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
        Field field = 98.a(clazz, string, clazz2);
        if (field != null) {
            return field;
        }
        Class<?>[] classArray = clazz.getInterfaces();
        if (classArray != null) {
            for (int i = 0; i < classArray.length; ++i) {
                field = 98.b(classArray[i], string, clazz2);
                if (field == null) continue;
                return field;
            }
        }
        return null;
    }

    private static Field c(long l, long l2) {
        int n = 98.a(l, l2);
        Object object = d[n];
        if (object instanceof String) {
            String string = e[n];
            int n2 = string.indexOf(8);
            Class clazz = 98.b(Long.parseLong(string.substring(0, n2), 36), 0L);
            int n3 = string.indexOf(8, ++n2);
            String string2 = string.substring(n2, n3);
            Class clazz2 = 98.b(Long.parseLong(string.substring(++n3), 36), 0L);
            Class clazz3 = clazz;
            while (true) {
                Field field;
                if ((field = 98.a(clazz3, string2, clazz2)) != null) {
                    98.d[n] = field;
                    return field;
                }
                Class<?>[] classArray = clazz3.getInterfaces();
                if (classArray != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        field = 98.b(classArray[i], string2, clazz2);
                        if (field == null) continue;
                        98.d[n] = field;
                        return field;
                    }
                }
                if (clazz3.getName().equals( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 98.class, 29206))) break;
                if ((clazz3 = clazz3.getSuperclass()) != null) continue;
                clazz3 = 98.b( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 98.class, 47447), 0L);
            }
            StringBuffer stringBuffer = new StringBuffer();
            stringBuffer.append( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 98.class, 29207)).append(clazz.getName()).append(' ').append(clazz2.getName()).append(' ').append(string2);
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
        Method method = 98.a(clazz, string, clazz2, n, classArray);
        if (method != null) {
            return method;
        }
        Class<?>[] classArray2 = clazz.getInterfaces();
        if (classArray2 != null) {
            for (int i = 0; i < classArray2.length; ++i) {
                method = 98.b(classArray2[i], string, clazz2, n, classArray);
                if (method == null) continue;
                return method;
            }
        }
        return null;
    }

    private static Method d(long l, long l2) {
        int n = 98.a(l, l2);
        Object object = d[n];
        if (object instanceof String) {
            Class<?>[] classArray;
            Class clazz;
            Class clazz2;
            Class[] classArray2;
            int n2;
            String string;
            Class clazz3;
            block10: {
                String string2 = e[n];
                int n3 = string2.indexOf(8);
                clazz3 = 98.b(Long.parseLong(string2.substring(0, n3), 36), 0L);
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
                    clazz2 = 98.b(Long.parseLong(string2.substring(n6, n7), 36), 0L);
                    if (i < n2) {
                        classArray2[i] = clazz2;
                    }
                    n6 = n7 + 1;
                }
                clazz = clazz3;
                do {
                    if ((classArray = 98.a(clazz, string, clazz2, n2, classArray2)) != null) {
                        98.d[n] = classArray;
                        return classArray;
                    }
                    if (clazz.getName().equals( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 98.class, 29208))) break block10;
                } while ((clazz = clazz.getSuperclass()) != null);
                clazz = 98.b( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 98.class, 47448), 0L);
            }
            clazz = clazz3;
            while (true) {
                if ((classArray = clazz.getInterfaces()) != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        Method method = 98.b(classArray[i], string, clazz2, n2, classArray2);
                        if (method == null) continue;
                        98.d[n] = method;
                        return method;
                    }
                }
                if (clazz.getName().equals( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 98.class, 29209))) break;
                if ((clazz = clazz.getSuperclass()) != null) continue;
                clazz = 98.b( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 98.class, 47449), 0L);
            }
            StringBuffer stringBuffer = new StringBuffer();
            stringBuffer.append( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 98.class, 29210)).append(clazz3.getName()).append(' ').append(clazz2.getName()).append(' ').append(string).append('(');
            int n8 = 0;
            while (n8 < n2) {
                stringBuffer.append(classArray2[n8].getName());
                if (++n8 >= n2) continue;
                stringBuffer.append( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 98.class, 29211));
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
            if (c == 'l' || c == 'P' || c == '\u00e0' || c == '\u00b5') {
                field = 98.c(l, l2);
                Class<?> clazz = field.getDeclaringClass();
                String string2 = field.getName();
                Class<?> clazz2 = field.getType();
                methodHandle = c == 'l' ? lookup.findGetter(clazz, string2, clazz2) : (c == 'P' ? lookup.findSetter(clazz, string2, clazz2) : (c == '\u00e0' ? lookup.findStaticGetter(clazz, string2, clazz2) : lookup.findStaticSetter(clazz, string2, clazz2)));
            } else {
                method = 98.d(l, l2);
                Class<?> clazz = method.getDeclaringClass();
                String string3 = method.getName();
                MethodType methodType2 = MethodType.methodType(method.getReturnType(), method.getParameterTypes());
                methodHandle = c == 'o' ? lookup.findVirtual(clazz, string3, methodType2) : (c == 'S' ? lookup.findStatic(clazz, string3, methodType2) : lookup.findSpecial(clazz, string3, methodType2, clazz));
            }
            return MethodHandles.dropArguments(methodHandle, methodType.parameterCount() - 2, new Class[]{Long.TYPE, Long.TYPE});
        }
        catch (Exception exception) {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append(exception.getClass().getName()).append( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 98.class, 29212)).append(field != null ? field.toString() : (method != null ? method.toString() : ( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 98.class, 29213)))).append( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 98.class, 29214)).append(exception.toString());
            throw new RuntimeException(stringBuilder.toString());
        }
    }

    private static Object a(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, MethodType methodType, Object[] objectArray) {
        int n = objectArray.length - 2;
        long l = (Long)objectArray[n];
        long l2 = (Long)objectArray[++n];
        MethodHandle methodHandle = 98.a(lookup, mutableCallSite, string, methodType, l, l2);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(methodHandle, methodType));
        return methodHandle.asSpreader(Object[].class, objectArray.length).invoke(objectArray);
    }

    private static CallSite b(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        try {
            mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(cfr_ldc_1().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string, methodType), methodType));
        }
        catch (Exception exception) {
            throw new RuntimeException(( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 98.class, 29215)) + ( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 98.class, 29216)) + string + ( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 98.class, 29217)) + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle cfr_ldc_0() {
        try {
            return MethodHandles.lookup().findStatic(98.class, "a", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/Object;", null));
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
            return MethodHandles.lookup().findStatic(98.class, "a", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;[Ljava/lang/Object;)Ljava/lang/Object;", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }
}

