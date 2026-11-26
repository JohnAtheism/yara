/*
 * Decompiled with CFR 0.152.
 */
package dev.krypton;

import dev.krypton.0L;
import dev.krypton.2Q;
import dev.krypton.38;
import dev.krypton.3h;
import dev.krypton.3s;
import dev.krypton.4A;
import dev.krypton.4q;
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
import javax.crypto.Cipher;
import javax.crypto.SecretKey;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;
import net.minecraft.class_11909;

/*
 * Illegal identifiers - consider using --renameillegalidents true
 * Uses jvm11+ dynamic constants - pseudocode provided - see https://www.benf.org/other/cfr/dynamic-constants.html
 */
public class 0r
extends 0L {
    private final 4A 8;
    private int 0;
    private String 0O;
    private static final long a = dev.krypton.d.a(-8972235458205331733L, 6760180708607593512L, MethodHandles.lookup().lookupClass()).a(216400086592836L);
    private static final String[] d;
    private static final String[] e;
    private static final Map f;
    private static final long j;
    private static final Object[] k;
    private static final String[] l;
    private static transient /* synthetic */ String IpROYcjWuz = "LW+1JyYu6mHVMTAY5UwneZMFiBc3gyeJo7/AqXBycJU=";

    public 0r(5M m, 4q q, long l, int n) {
        long l2 = ((l = a ^ l) ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 0r.class, 1282))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 0r.class, 1283));
        super(m, q, l2, n);
        0r.c("h", (Object)this, (int)((int)j), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 0r.class, 1284)), (long)l);
        0r.c("h", (Object)this, (String)( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 0r.class, 1216)), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 0r.class, 1285)), (long)l);
        this.8 = (4A)q;
    }

    @Override
    protected void 7(Object[] objectArray) {
        block6: {
            long l;
            int n;
            long l2;
            3h h;
            int n2;
            block7: {
                CallSite callSite;
                Object object;
                0r r2;
                block10: {
                    long l3;
                    Object object2;
                    block8: {
                        block9: {
                            n2 = (Integer)objectArray[2];
                            h = (3h)objectArray[0];
                            l2 = (Long)objectArray[3];
                            n = (Integer)objectArray[1];
                            long l4 = l2;
                            long l5 = (l4 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 0r.class, 1286))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 0r.class, 1287));
                            l = (l4 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 0r.class, 1288))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 0r.class, 1289));
                            String[] stringArray = 38.9();
                            Object[] objectArray2 = new Object[1];
                            objectArray2[0] = l5;
                            CallSite callSite2 = 0r.c("J", (Object)0r.c("j", (Object)this, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 0r.class, 1290)), (long)l2), (Object)objectArray2, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 0r.class, 1291)), (long)l2);
                            try {
                                try {
                                    try {
                                        if (stringArray == null) break block6;
                                        if (callSite2 == 0r.c("j", (Object)this, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 0r.class, 1292)), (long)l2)) break block7;
                                    }
                                    catch (2Q q) {
                                        throw 0r.a(q);
                                    }
                                    0r.c("h", (Object)this, (int)callSite2, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 0r.class, 1293)), (long)l2);
                                    r2 = this;
                                    object = new StringBuilder();
                                    object2 = callSite2;
                                    l3 =  /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 0r.class, 1294);
                                    if (( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 0r.class, 1295)) <= l2) break block8;
                                    object = 0r.c("J", (Object)object, (int)object2, (long)l3, (long)l2);
                                    if (callSite2 != true) break block9;
                                }
                                catch (2Q q) {
                                    throw 0r.a(q);
                                }
                                callSite = 0r.a("c", (int)( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 0r.class, 206)), (long)(( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 0r.class, 1296)) ^ l2));
                                break block10;
                            }
                            catch (2Q q) {
                                throw 0r.a(q);
                            }
                        }
                        object2 =  /* dynamic constant */ (Object)(Object)Constants.ci("c", MethodHandles.lookup(), "ci", 0r.class, 207);
                        l3 = ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 0r.class, 1297)) ^ l2;
                    }
                    callSite = 0r.a("c", (int)object2, (long)l3);
                }
                0r.c("h", (Object)r2, (String)((Object)0r.c("J", (Object)0r.c("J", (Object)object, (Object)callSite, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 0r.class, 1298)), (long)l2), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 0r.class, 1299)), (long)l2)), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 0r.class, 1300)), (long)l2);
            }
            Object[] objectArray3 = new Object[5];
            objectArray3[4] = l;
            objectArray3[3] = 0r.c("j", (Object)this, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 0r.class, 1301)), (long)l2);
            objectArray3[2] = n2;
            objectArray3[1] = n;
            objectArray3[0] = h;
            0r.c("J", (Object)this, (Object)objectArray3, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 0r.class, 1302)), (long)l2);
        }
    }

    @Override
    public void 2(Object[] objectArray) {
        0r r2;
        long l;
        boolean bl;
        class_11909 class_119092;
        block6: {
            block7: {
                class_119092 = (class_11909)objectArray[1];
                bl = (Boolean)objectArray[2];
                long l2 = (Long)objectArray[0];
                long l3 = l2;
                long l4 = (l3 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 0r.class, 1303))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 0r.class, 1304));
                int n = (int)(l4 >>> 48);
                int n2 = (int)(l4 << 16 >>> 48);
                int n3 = (int)(l4 << 32 >>> 32);
                long l5 = (l3 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 0r.class, 1305))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 0r.class, 1306));
                l = (l3 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 0r.class, 1307))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 0r.class, 1308));
                String[] stringArray = 38.9();
                try {
                    try {
                        try {
                            r2 = this;
                            if (stringArray == null) break block6;
                            Object[] objectArray2 = new Object[3];
                            objectArray2[2] = (double)0r.c("J", (Object)class_119092, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 0r.class, 1310)), (long)l2);
                            objectArray2[1] = (double)0r.c("J", (Object)class_119092, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 0r.class, 1309)), (long)l2);
                            objectArray2[0] = l5;
                            if (0r.c("J", (Object)r2, (Object)objectArray2, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 0r.class, 1311)), (long)l2) == false) break block7;
                        }
                        catch (2Q q) {
                            throw 0r.a(q);
                        }
                        if (0r.c("J", (Object)class_119092, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 0r.class, 1312)), (long)l2) != false) break block7;
                    }
                    catch (2Q q) {
                        throw 0r.a(q);
                    }
                    0r.c("J", (Object)0r.c("\u00f4", (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 0r.class, 1313)), (long)l2), (Object)new 3s((char)n, (short)n2, n3, (4A)((Object)0r.c("j", (Object)this, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 0r.class, 1314)), (long)l2))), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 0r.class, 1315)), (long)l2);
                }
                catch (2Q q) {
                    throw 0r.a(q);
                }
            }
            r2 = this;
        }
        Object[] objectArray3 = new Object[3];
        objectArray3[2] = bl;
        objectArray3[1] = class_119092;
        objectArray3[0] = l;
        super.2(objectArray3);
    }

    /*
     * Enabled aggressive block sorting
     */
    static {
        k = new Object[31];
        l = new String[31];
        0r.b();
        f = new HashMap(13);
        long l = a ^ 0x1EFBC2396A8CL;
        Cipher cipher = Cipher.getInstance("DES/CBC/PKCS5Padding");
        SecretKeyFactory secretKeyFactory = SecretKeyFactory.getInstance("DES");
        byte[] byArray = new byte[8];
        byte[] byArray2 = byArray;
        byArray[0] = (byte)(l >>> 56);
        for (int i = 1; i < 8; ++i) {
            byArray2 = byArray2;
            byArray2[i] = (byte)(l << i * 8 >>> 56);
        }
        cipher.init(2, (Key)secretKeyFactory.generateSecret(new DESKeySpec(byArray2)), new IvParameterSpec(new byte[8]));
        String[] stringArray = new String[2];
        int n = 0;
        String string = "\u00e6\u00b0#\t\u00a9b\u0087\u00fd\u008a\u00ed#\u00bcu\b\u00e9\u00d7\u0010\u00a8\u00d3\u00b6m\u00e5\u00d7\u00a4\u00e4\u00c6\u008d\u0012\u0098\u001c\u00e8\b\u00f1";
        int n2 = "\u00e6\u00b0#\t\u00a9b\u0087\u00fd\u008a\u00ed#\u00bcu\b\u00e9\u00d7\u0010\u00a8\u00d3\u00b6m\u00e5\u00d7\u00a4\u00e4\u00c6\u008d\u0012\u0098\u001c\u00e8\b\u00f1".length();
        int n3 = 16;
        int n4 = -1;
        while (true) {
            int n5 = ++n4;
            byte[] byArray3 = cipher.doFinal(string.substring(n5, n5 + n3).getBytes("ISO-8859-1"));
            stringArray[n++] = 0r.b(byArray3).intern();
            if ((n4 += n3) >= n2) break;
            n3 = string.charAt(n4);
        }
        d = stringArray;
        e = new String[2];
        Cipher cipher2 = Cipher.getInstance("DES/CBC/NoPadding");
        SecretKeyFactory secretKeyFactory2 = SecretKeyFactory.getInstance("DES");
        byte[] byArray4 = new byte[8];
        byte[] byArray5 = byArray4;
        byArray4[0] = (byte)(l >>> 56);
        int n6 = 1;
        while (true) {
            if (n6 >= 8) {
                cipher2.init(2, (Key)secretKeyFactory2.generateSecret(new DESKeySpec(byArray5)), new IvParameterSpec(new byte[8]));
                long l2 = -7478846311382955419L;
                byte[] byArray6 = cipher2.doFinal(new byte[]{(byte)(l2 >>> 56), (byte)(l2 >>> 48), (byte)(l2 >>> 40), (byte)(l2 >>> 32), (byte)(l2 >>> 24), (byte)(l2 >>> 16), (byte)(l2 >>> 8), (byte)l2});
                j = ((long)byArray6[0] & 0xFFL) << 56 | ((long)byArray6[1] & 0xFFL) << 48 | ((long)byArray6[2] & 0xFFL) << 40 | ((long)byArray6[3] & 0xFFL) << 32 | ((long)byArray6[4] & 0xFFL) << 24 | ((long)byArray6[5] & 0xFFL) << 16 | ((long)byArray6[6] & 0xFFL) << 8 | (long)byArray6[7] & 0xFFL;
                return;
            }
            byArray5 = byArray5;
            byArray5[n6] = (byte)(l << n6 * 8 >>> 56);
            ++n6;
        }
    }

    private static 2Q a(2Q q) {
        return q;
    }

    private static String b(byte[] byArray) {
        int n = 0;
        int n2 = byArray.length;
        char[] cArray = new char[n2];
        for (int i = 0; i < n2; ++i) {
            char c;
            int n3 = ( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 0r.class, 208)) & byArray[i];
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
        int n2 = n ^ (int)(l & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 0r.class, 1316))) ^ ( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 0r.class, 209));
        if (e[n2] == null) {
            Object[] objectArray;
            try {
                Long l2 = Thread.currentThread().threadId();
                objectArray = (Object[])f.get(l2);
                if (objectArray == null) {
                    objectArray = new Object[]{Cipher.getInstance( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 0r.class, 1217)), SecretKeyFactory.getInstance( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 0r.class, 1218)), new IvParameterSpec(new byte[8])};
                    f.put(l2, objectArray);
                }
            }
            catch (Exception exception) {
                throw new RuntimeException( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 0r.class, 1219), exception);
            }
            byte[] byArray = new byte[8];
            byArray[0] = (byte)(l >>> 56);
            for (int i = 1; i < 8; ++i) {
                byArray[i] = (byte)(l << i * 8 >>> 56);
            }
            DESKeySpec dESKeySpec = new DESKeySpec(byArray);
            SecretKey secretKey = ((SecretKeyFactory)objectArray[1]).generateSecret(dESKeySpec);
            ((Cipher)objectArray[0]).init(2, (Key)secretKey, (IvParameterSpec)objectArray[2]);
            byte[] byArray2 = d[n2].getBytes( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 0r.class, 1220));
            0r.e[n2] = 0r.b(((Cipher)objectArray[0]).doFinal(byArray2));
        }
        return e[n2];
    }

    private static Object a(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, Object[] objectArray) {
        int n = (Integer)objectArray[0];
        long l = (Long)objectArray[1];
        String string2 = 0r.a(n, l);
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
            throw new RuntimeException(( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 0r.class, 1221)) + ( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 0r.class, 1222)) + string + ( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 0r.class, 1223)) + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    private static int e(long l, long l2) {
        int n;
        int n2;
        int n3 = (int)((l ^= l2 << 48 | l2) >>> 46);
        if (0r.l[n3] != null) {
            return n3;
        }
        Object object = k[n3];
        if (!(object instanceof String)) {
            return n3;
        }
        int n4 = 0;
        n4 = switch ((int)(l >>> 42 & 0x3FL)) {
            case 0 -> 62;
            case 1 -> 5;
            case 2 -> 30;
            case 3 -> 31;
            case 4 -> 9;
            case 5 -> 51;
            case 6 -> 58;
            case 7 -> 20;
            case 8 -> 12;
            case 9 -> 26;
            case 10 -> 22;
            case 11 -> 42;
            case 12 -> 59;
            case 13 -> 52;
            case 14 -> 36;
            case 15 -> 54;
            case 16 -> 44;
            case 17 -> 8;
            case 18 -> 49;
            case 19 -> 29;
            case 20 -> 13;
            case 21 -> 43;
            case 22 -> 7;
            case 23 -> 41;
            case 24 -> 23;
            case 25 -> 63;
            case 26 -> 39;
            case 27 -> 28;
            case 28 -> 4;
            case 29 -> 25;
            case 30 -> 45;
            case 31 -> 47;
            case 32 -> 60;
            case 33 -> 48;
            case 34 -> 37;
            case 35 -> 50;
            case 36 -> 55;
            case 37 -> 0;
            case 38 -> 46;
            case 39 -> 57;
            case 40 -> 32;
            case 41 -> 19;
            case 42 -> 35;
            case 43 -> 38;
            case 44 -> 24;
            case 45 -> 14;
            case 46 -> 34;
            case 47 -> 1;
            case 48 -> 17;
            case 49 -> 10;
            case 50 -> 40;
            case 51 -> 33;
            case 52 -> 21;
            case 53 -> 56;
            case 54 -> 53;
            case 55 -> 3;
            case 56 -> 61;
            case 57 -> 11;
            case 58 -> 18;
            case 59 -> 6;
            case 60 -> 2;
            case 61 -> 27;
            case 62 -> 15;
            default -> 16;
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
        0r.l[n3] = new String(cArray);
        return n3;
    }

    private static void b() {
        Object[] objectArray = k;
        k[0] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 0r.class, 1224);
        objectArray[1] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 0r.class, 1225);
        objectArray[2] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 0r.class, 1226);
        objectArray[3] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 0r.class, 1227);
        objectArray[4] = Void.TYPE;
        0r.l[4] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 0r.class, 1228);
        objectArray[5] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 0r.class, 1229);
        objectArray[6] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 0r.class, 1230);
        objectArray[7] = Integer.TYPE;
        0r.l[7] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 0r.class, 1231);
        objectArray[8] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 0r.class, 1232);
        objectArray[9] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 0r.class, 1233);
        objectArray[10] = Double.TYPE;
        0r.l[10] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 0r.class, 1234);
        objectArray[11] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 0r.class, 1235);
        objectArray[12] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 0r.class, 1236);
        objectArray[13] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 0r.class, 1237);
        objectArray[14] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 0r.class, 1238);
        objectArray[15] = Boolean.TYPE;
        0r.l[15] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 0r.class, 1239);
        objectArray[16] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 0r.class, 1240);
        objectArray[17] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 0r.class, 1241);
        objectArray[18] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 0r.class, 1242);
        objectArray[19] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 0r.class, 1243);
        objectArray[20] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 0r.class, 1244);
        objectArray[21] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 0r.class, 1245);
        objectArray[22] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 0r.class, 1246);
        objectArray[23] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 0r.class, 1247);
        objectArray[24] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 0r.class, 1248);
        objectArray[25] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 0r.class, 1249);
        objectArray[26] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 0r.class, 1250);
        objectArray[27] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 0r.class, 1251);
        objectArray[28] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 0r.class, 1252);
        objectArray[29] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 0r.class, 1253);
        Object[] objectArray2 = objectArray;
        objectArray[30] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 0r.class, 1254);
    }

    private static Class f(long l, long l2) {
        Object object;
        Class<?> clazz;
        block2: {
            clazz = null;
            int n = 0r.e(l, l2);
            object = k[n];
            try {
                if (!(object instanceof String)) break block2;
                0r.k[n] = clazz = Class.forName(0r.l[n]);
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
        Field field = 0r.c(clazz, string, clazz2);
        if (field != null) {
            return field;
        }
        Class<?>[] classArray = clazz.getInterfaces();
        if (classArray != null) {
            for (int i = 0; i < classArray.length; ++i) {
                field = 0r.d(classArray[i], string, clazz2);
                if (field == null) continue;
                return field;
            }
        }
        return null;
    }

    private static Field g(long l, long l2) {
        int n = 0r.e(l, l2);
        Object object = k[n];
        if (object instanceof String) {
            String string = 0r.l[n];
            int n2 = string.indexOf(8);
            Class clazz = 0r.f(Long.parseLong(string.substring(0, n2), 36), 0L);
            int n3 = string.indexOf(8, ++n2);
            String string2 = string.substring(n2, n3);
            Class clazz2 = 0r.f(Long.parseLong(string.substring(++n3), 36), 0L);
            Class clazz3 = clazz;
            while (true) {
                Field field;
                if ((field = 0r.c(clazz3, string2, clazz2)) != null) {
                    0r.k[n] = field;
                    return field;
                }
                Class<?>[] classArray = clazz3.getInterfaces();
                if (classArray != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        field = 0r.d(classArray[i], string2, clazz2);
                        if (field == null) continue;
                        0r.k[n] = field;
                        return field;
                    }
                }
                if (clazz3.getName().equals( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 0r.class, 1255))) break;
                if ((clazz3 = clazz3.getSuperclass()) != null) continue;
                clazz3 = 0r.f( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 0r.class, 1317), 0L);
            }
            StringBuffer stringBuffer = new StringBuffer();
            stringBuffer.append( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 0r.class, 1256)).append(clazz.getName()).append(' ').append(clazz2.getName()).append(' ').append(string2);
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
        Method method = 0r.c(clazz, string, clazz2, n, classArray);
        if (method != null) {
            return method;
        }
        Class<?>[] classArray2 = clazz.getInterfaces();
        if (classArray2 != null) {
            for (int i = 0; i < classArray2.length; ++i) {
                method = 0r.d(classArray2[i], string, clazz2, n, classArray);
                if (method == null) continue;
                return method;
            }
        }
        return null;
    }

    private static Method h(long l, long l2) {
        int n = 0r.e(l, l2);
        Object object = k[n];
        if (object instanceof String) {
            Class<?>[] classArray;
            Class clazz;
            Class clazz2;
            Class[] classArray2;
            int n2;
            String string;
            Class clazz3;
            block10: {
                String string2 = 0r.l[n];
                int n3 = string2.indexOf(8);
                clazz3 = 0r.f(Long.parseLong(string2.substring(0, n3), 36), 0L);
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
                    clazz2 = 0r.f(Long.parseLong(string2.substring(n6, n7), 36), 0L);
                    if (i < n2) {
                        classArray2[i] = clazz2;
                    }
                    n6 = n7 + 1;
                }
                clazz = clazz3;
                do {
                    if ((classArray = 0r.c(clazz, string, clazz2, n2, classArray2)) != null) {
                        0r.k[n] = classArray;
                        return classArray;
                    }
                    if (clazz.getName().equals( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 0r.class, 1257))) break block10;
                } while ((clazz = clazz.getSuperclass()) != null);
                clazz = 0r.f( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 0r.class, 1318), 0L);
            }
            clazz = clazz3;
            while (true) {
                if ((classArray = clazz.getInterfaces()) != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        Method method = 0r.d(classArray[i], string, clazz2, n2, classArray2);
                        if (method == null) continue;
                        0r.k[n] = method;
                        return method;
                    }
                }
                if (clazz.getName().equals( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 0r.class, 1258))) break;
                if ((clazz = clazz.getSuperclass()) != null) continue;
                clazz = 0r.f( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 0r.class, 1319), 0L);
            }
            StringBuffer stringBuffer = new StringBuffer();
            stringBuffer.append( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 0r.class, 1259)).append(clazz3.getName()).append(' ').append(clazz2.getName()).append(' ').append(string).append('(');
            int n8 = 0;
            while (n8 < n2) {
                stringBuffer.append(classArray2[n8].getName());
                if (++n8 >= n2) continue;
                stringBuffer.append( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 0r.class, 1260));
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
            if (c == 'j' || c == 'h' || c == '\u00f4' || c == '\u00c0') {
                field = 0r.g(l, l2);
                Class<?> clazz = field.getDeclaringClass();
                String string2 = field.getName();
                Class<?> clazz2 = field.getType();
                methodHandle = c == 'j' ? lookup.findGetter(clazz, string2, clazz2) : (c == 'h' ? lookup.findSetter(clazz, string2, clazz2) : (c == '\u00f4' ? lookup.findStaticGetter(clazz, string2, clazz2) : lookup.findStaticSetter(clazz, string2, clazz2)));
            } else {
                method = 0r.h(l, l2);
                Class<?> clazz = method.getDeclaringClass();
                String string3 = method.getName();
                MethodType methodType2 = MethodType.methodType(method.getReturnType(), method.getParameterTypes());
                methodHandle = c == 'J' ? lookup.findVirtual(clazz, string3, methodType2) : (c == '\u00c2' ? lookup.findStatic(clazz, string3, methodType2) : lookup.findSpecial(clazz, string3, methodType2, clazz));
            }
            return MethodHandles.dropArguments(methodHandle, methodType.parameterCount() - 2, new Class[]{Long.TYPE, Long.TYPE});
        }
        catch (Exception exception) {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append(exception.getClass().getName()).append( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 0r.class, 1261)).append(field != null ? field.toString() : (method != null ? method.toString() : ( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 0r.class, 1262)))).append( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 0r.class, 1263)).append(exception.toString());
            throw new RuntimeException(stringBuilder.toString());
        }
    }

    private static Object b(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, MethodType methodType, Object[] objectArray) {
        int n = objectArray.length - 2;
        long l = (Long)objectArray[n];
        long l2 = (Long)objectArray[++n];
        MethodHandle methodHandle = 0r.b(lookup, mutableCallSite, string, methodType, l, l2);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(methodHandle, methodType));
        return methodHandle.asSpreader(Object[].class, objectArray.length).invoke(objectArray);
    }

    private static CallSite c(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        try {
            mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(cfr_ldc_1().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string, methodType), methodType));
        }
        catch (Exception exception) {
            throw new RuntimeException(( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 0r.class, 1264)) + ( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 0r.class, 1265)) + string + ( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 0r.class, 1266)) + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle cfr_ldc_0() {
        try {
            return MethodHandles.lookup().findStatic(0r.class, "a", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/Object;", null));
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
            return MethodHandles.lookup().findStatic(0r.class, "b", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;[Ljava/lang/Object;)Ljava/lang/Object;", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }
}

