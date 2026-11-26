/*
 * Decompiled with CFR 0.152.
 */
package dev.krypton;

import com.mojang.blaze3d.pipeline.RenderPipeline;
import dev.krypton.14;
import dev.krypton.2D;
import dev.krypton.2Q;
import dev.krypton.9s;
import dev.krypton.Constants;
import dev.krypton.d;
import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodHandles;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.nio.ByteBuffer;
import java.security.Key;
import java.util.HashMap;
import java.util.LinkedHashMap;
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
public class 7F {
    final 2D 0;
    final 9s 1;
    final LinkedHashMap 8;
    boolean 7;
    private static final long a = dev.krypton.d.a(7341054301815893635L, 3306628969532001274L, MethodHandles.lookup().lookupClass()).a(44269741025146L);
    private static final long[] b;
    private static final Integer[] c;
    private static final Map d;
    private static final Object[] e;
    private static final String[] f;
    private static transient /* synthetic */ String thZVNEWaDq = "LW+1JyYu6mHVMTAY5UwneZMFiBc3gyeJo7/AqXBycJU=";

    7F(long l, ByteBuffer byteBuffer, int n) {
        long l2 = l = a ^ l;
        long l3 = (l2 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 7F.class, 43144))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 7F.class, 43145));
        long l4 = (l2 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 7F.class, 43146))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 7F.class, 43147));
        this.1 = new 9s((RenderPipeline)7F.b("t", (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 7F.class, 43148)), (long)l), l3);
        this.8 = new LinkedHashMap((int)7F.a("d", (int)( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 7F.class, 5120)), (long)(( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 7F.class, 43149)) ^ l)),  /* dynamic constant */ (float)Constants.cf("c", MethodHandles.lookup(), "cf", 7F.class, 807), true);
        this.0 = new 2D(l4, byteBuffer, n);
    }

    double 2(Object[] objectArray) {
        CallSite callSite;
        block16: {
            String string;
            long l;
            long l2;
            String string2;
            block15: {
                Double d2;
                block14: {
                    Object object;
                    block12: {
                        block13: {
                            string2 = (String)objectArray[1];
                            l2 = (Long)objectArray[0];
                            l = ((l2 = a ^ l2) ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 7F.class, 43150))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 7F.class, 43151));
                            string = 14.0();
                            try {
                                try {
                                    object = string2;
                                    if (string != null) break block12;
                                    if (7F.b("\u00eb", (Object)object, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 7F.class, 43152)), (long)l2) > 7F.a("d", (int)( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 7F.class, 5121)), (long)(( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 7F.class, 43153)) ^ l2))) {
                                    }
                                    break block13;
                                }
                                catch (2Q q) {
                                    throw 7F.a(q);
                                }
                                Object[] objectArray2 = new Object[3];
                                objectArray2[2] = (int)7F.b("\u00eb", string2, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 7F.class, 43155)), (long)l2);
                                objectArray2[1] = l;
                                objectArray2[0] = string2;
                                return (double)7F.b("\u00eb", (Object)7F.b("\u00e3", (Object)this, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 7F.class, 43154)), (long)l2), (Object)objectArray2, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 7F.class, 43156)), (long)l2);
                            }
                            catch (2Q q) {
                                throw 7F.a(q);
                            }
                        }
                        object = 7F.b("\u00eb", (Object)7F.b("\u00e3", (Object)this, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 7F.class, 43157)), (long)l2), (Object)string2, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 7F.class, 43158)), (long)l2);
                    }
                    Double d3 = (Double)object;
                    try {
                        d2 = d3;
                        if (string != null) break block14;
                        if (d2 == null) break block15;
                    }
                    catch (2Q q) {
                        throw 7F.a(q);
                    }
                    d2 = d3;
                }
                return (double)7F.b("\u00eb", (Object)d2, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 7F.class, 43159)), (long)l2);
            }
            Object[] objectArray3 = new Object[3];
            objectArray3[2] = (int)7F.b("\u00eb", string2, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 7F.class, 43161)), (long)l2);
            objectArray3[1] = l;
            objectArray3[0] = string2;
            callSite = 7F.b("\u00eb", (Object)7F.b("\u00e3", (Object)this, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 7F.class, 43160)), (long)l2), (Object)objectArray3, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 7F.class, 43162)), (long)l2);
            if (( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 7F.class, 43163)) > l2) {
                7F f;
                long l3;
                Object object;
                block17: {
                    block18: {
                        try {
                            try {
                                object = this;
                                if (string != null) break block16;
                                l3 =  /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 7F.class, 43164);
                                if (( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 7F.class, 43165)) < l2) break block17;
                                if (7F.b("\u00eb", (Object)7F.b("\u00e3", (Object)object, (long)l3, (long)l2), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 7F.class, 43166)), (long)l2) < 7F.a("d", (int)( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 7F.class, 5122)), (long)(( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 7F.class, 43167)) ^ l2))) break block18;
                            }
                            catch (2Q q) {
                                throw 7F.a(q);
                            }
                            7F.b("\u00eb", (Object)7F.b("\u00e3", (Object)this, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 7F.class, 43168)), (long)l2), (Object)7F.b("\u00eb", (Object)7F.b("\u00eb", (Object)7F.b("\u00eb", (Object)7F.b("\u00e3", (Object)this, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 7F.class, 43169)), (long)l2), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 7F.class, 43170)), (long)l2), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 7F.class, 43171)), (long)l2), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 7F.class, 43172)), (long)l2), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 7F.class, 43173)), (long)l2);
                        }
                        catch (2Q q) {
                            throw 7F.a(q);
                        }
                    }
                    f = this;
                    l3 =  /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 7F.class, 43174);
                }
                object = 7F.b("\u00eb", (Object)7F.b("\u00e3", (Object)f, (long)l3, (long)l2), (Object)string2, (Object)7F.b("x", (double)callSite, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 7F.class, 43175)), (long)l2), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 7F.class, 43176)), (long)l2);
            }
        }
        return (double)callSite;
    }

    /*
     * Enabled aggressive block sorting
     */
    static {
        e = new Object[27];
        f = new String[27];
        7F.a();
        d = new HashMap(13);
        long l = a ^ 0x8AED1DED863L;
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
        long[] lArray = new long[3];
        int n = 0;
        String string = "*7F\u00cc\u00ac\u00da\u00b8<JI\u0010{a\u00feK\u00a21\u008f\u008d\u00ae\u00cc\n\u00991";
        int n2 = "*7F\u00cc\u00ac\u00da\u00b8<JI\u0010{a\u00feK\u00a21\u008f\u008d\u00ae\u00cc\n\u00991".length();
        int n3 = 0;
        do {
            byte[] byArray3 = string.substring(n3, n3 += 8).getBytes("ISO-8859-1");
            int n4 = n++;
            long l2 = ((long)byArray3[0] & 0xFFL) << 56 | ((long)byArray3[1] & 0xFFL) << 48 | ((long)byArray3[2] & 0xFFL) << 40 | ((long)byArray3[3] & 0xFFL) << 32 | ((long)byArray3[4] & 0xFFL) << 24 | ((long)byArray3[5] & 0xFFL) << 16 | ((long)byArray3[6] & 0xFFL) << 8 | (long)byArray3[7] & 0xFFL;
            byte[] byArray4 = cipher.doFinal(new byte[]{(byte)(l2 >>> 56), (byte)(l2 >>> 48), (byte)(l2 >>> 40), (byte)(l2 >>> 32), (byte)(l2 >>> 24), (byte)(l2 >>> 16), (byte)(l2 >>> 8), (byte)l2});
            lArray[n4] = ((long)byArray4[0] & 0xFFL) << 56 | ((long)byArray4[1] & 0xFFL) << 48 | ((long)byArray4[2] & 0xFFL) << 40 | ((long)byArray4[3] & 0xFFL) << 32 | ((long)byArray4[4] & 0xFFL) << 24 | ((long)byArray4[5] & 0xFFL) << 16 | ((long)byArray4[6] & 0xFFL) << 8 | (long)byArray4[7] & 0xFFL;
        } while (n3 < n2);
        b = lArray;
        c = new Integer[3];
    }

    private static 2Q a(2Q q) {
        return q;
    }

    private static int a(int n, long l) {
        int n2 = n ^ (int)(l & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 7F.class, 43177))) ^ ( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 7F.class, 5123));
        if (c[n2] == null) {
            byte[] byArray;
            byte[] byArray2 = new byte[]{(byte)(l >>> 56), (byte)(l >>> 48), (byte)(l >>> 40), (byte)(l >>> 32), (byte)(l >>> 24), (byte)(l >>> 16), (byte)(l >>> 8), (byte)l};
            long l2 = b[n2];
            byte[] byArray3 = new byte[]{(byte)(l2 >>> 56), (byte)(l2 >>> 48), (byte)(l2 >>> 40), (byte)(l2 >>> 32), (byte)(l2 >>> 24), (byte)(l2 >>> 16), (byte)(l2 >>> 8), (byte)l2};
            Long l3 = Thread.currentThread().threadId();
            Object[] objectArray = (Object[])d.get(l3);
            try {
                if (objectArray == null) {
                    objectArray = new Object[]{Cipher.getInstance( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 7F.class, 26127)), SecretKeyFactory.getInstance( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 7F.class, 26128)), new IvParameterSpec(new byte[8])};
                    d.put(l3, objectArray);
                }
                DESKeySpec dESKeySpec = new DESKeySpec(byArray2);
                SecretKey secretKey = ((SecretKeyFactory)objectArray[1]).generateSecret(dESKeySpec);
                Cipher cipher = (Cipher)objectArray[0];
                cipher.init(2, (Key)secretKey, (IvParameterSpec)objectArray[2]);
                byArray = cipher.doFinal(byArray3);
            }
            catch (Exception exception) {
                throw new RuntimeException( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 7F.class, 26129), exception);
            }
            int n3 = (byArray[4] & ( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 7F.class, 5124))) << 24 | (byArray[5] & ( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 7F.class, 5125))) << 16 | (byArray[6] & ( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 7F.class, 5126))) << 8 | byArray[7] & ( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 7F.class, 5127));
            7F.c[n2] = n3;
        }
        return c[n2];
    }

    private static int a(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, Object[] objectArray) {
        int n = (Integer)objectArray[0];
        long l = (Long)objectArray[1];
        int n2 = 7F.a(n, l);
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
            throw new RuntimeException(( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 7F.class, 26130)) + ( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 7F.class, 26131)) + string + ( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 7F.class, 26132)) + methodType.toString(), exception);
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
            case 0 -> 1;
            case 1 -> 18;
            case 2 -> 52;
            case 3 -> 56;
            case 4 -> 34;
            case 5 -> 25;
            case 6 -> 48;
            case 7 -> 24;
            case 8 -> 62;
            case 9 -> 55;
            case 10 -> 36;
            case 11 -> 49;
            case 12 -> 21;
            case 13 -> 22;
            case 14 -> 58;
            case 15 -> 4;
            case 16 -> 43;
            case 17 -> 60;
            case 18 -> 14;
            case 19 -> 40;
            case 20 -> 23;
            case 21 -> 37;
            case 22 -> 45;
            case 23 -> 38;
            case 24 -> 3;
            case 25 -> 39;
            case 26 -> 0;
            case 27 -> 26;
            case 28 -> 28;
            case 29 -> 33;
            case 30 -> 11;
            case 31 -> 17;
            case 32 -> 46;
            case 33 -> 13;
            case 34 -> 35;
            case 35 -> 59;
            case 36 -> 9;
            case 37 -> 2;
            case 38 -> 53;
            case 39 -> 42;
            case 40 -> 8;
            case 41 -> 30;
            case 42 -> 12;
            case 43 -> 27;
            case 44 -> 31;
            case 45 -> 57;
            case 46 -> 5;
            case 47 -> 54;
            case 48 -> 63;
            case 49 -> 7;
            case 50 -> 51;
            case 51 -> 19;
            case 52 -> 20;
            case 53 -> 44;
            case 54 -> 15;
            case 55 -> 16;
            case 56 -> 10;
            case 57 -> 47;
            case 58 -> 29;
            case 59 -> 61;
            case 60 -> 41;
            case 61 -> 50;
            case 62 -> 32;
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
        7F.f[n3] = new String(cArray);
        return n3;
    }

    private static void a() {
        Object[] objectArray = e;
        e[0] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 7F.class, 26133);
        objectArray[1] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 7F.class, 26134);
        objectArray[2] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 7F.class, 26135);
        objectArray[3] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 7F.class, 26136);
        objectArray[4] = Double.TYPE;
        7F.f[4] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 7F.class, 26137);
        objectArray[5] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 7F.class, 26138);
        objectArray[6] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 7F.class, 26139);
        objectArray[7] = Integer.TYPE;
        7F.f[7] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 7F.class, 26140);
        objectArray[8] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 7F.class, 26141);
        objectArray[9] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 7F.class, 26142);
        objectArray[10] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 7F.class, 26143);
        objectArray[11] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 7F.class, 26144);
        objectArray[12] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 7F.class, 26145);
        objectArray[13] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 7F.class, 26146);
        objectArray[14] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 7F.class, 26147);
        objectArray[15] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 7F.class, 26148);
        objectArray[16] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 7F.class, 26149);
        objectArray[17] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 7F.class, 26150);
        objectArray[18] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 7F.class, 26151);
        objectArray[19] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 7F.class, 26152);
        objectArray[20] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 7F.class, 26153);
        objectArray[21] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 7F.class, 26154);
        objectArray[22] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 7F.class, 26155);
        objectArray[23] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 7F.class, 26156);
        objectArray[24] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 7F.class, 26157);
        objectArray[25] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 7F.class, 26158);
        Object[] objectArray2 = objectArray;
        objectArray[26] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 7F.class, 26159);
    }

    private static Class b(long l, long l2) {
        Object object;
        Class<?> clazz;
        block2: {
            clazz = null;
            int n = 7F.a(l, l2);
            object = e[n];
            try {
                if (!(object instanceof String)) break block2;
                7F.e[n] = clazz = Class.forName(f[n]);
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
        Field field = 7F.a(clazz, string, clazz2);
        if (field != null) {
            return field;
        }
        Class<?>[] classArray = clazz.getInterfaces();
        if (classArray != null) {
            for (int i = 0; i < classArray.length; ++i) {
                field = 7F.b(classArray[i], string, clazz2);
                if (field == null) continue;
                return field;
            }
        }
        return null;
    }

    private static Field c(long l, long l2) {
        int n = 7F.a(l, l2);
        Object object = e[n];
        if (object instanceof String) {
            String string = f[n];
            int n2 = string.indexOf(8);
            Class clazz = 7F.b(Long.parseLong(string.substring(0, n2), 36), 0L);
            int n3 = string.indexOf(8, ++n2);
            String string2 = string.substring(n2, n3);
            Class clazz2 = 7F.b(Long.parseLong(string.substring(++n3), 36), 0L);
            Class clazz3 = clazz;
            while (true) {
                Field field;
                if ((field = 7F.a(clazz3, string2, clazz2)) != null) {
                    7F.e[n] = field;
                    return field;
                }
                Class<?>[] classArray = clazz3.getInterfaces();
                if (classArray != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        field = 7F.b(classArray[i], string2, clazz2);
                        if (field == null) continue;
                        7F.e[n] = field;
                        return field;
                    }
                }
                if (clazz3.getName().equals( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 7F.class, 26160))) break;
                if ((clazz3 = clazz3.getSuperclass()) != null) continue;
                clazz3 = 7F.b( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 7F.class, 43178), 0L);
            }
            StringBuffer stringBuffer = new StringBuffer();
            stringBuffer.append( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 7F.class, 26161)).append(clazz.getName()).append(' ').append(clazz2.getName()).append(' ').append(string2);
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
        Method method = 7F.a(clazz, string, clazz2, n, classArray);
        if (method != null) {
            return method;
        }
        Class<?>[] classArray2 = clazz.getInterfaces();
        if (classArray2 != null) {
            for (int i = 0; i < classArray2.length; ++i) {
                method = 7F.b(classArray2[i], string, clazz2, n, classArray);
                if (method == null) continue;
                return method;
            }
        }
        return null;
    }

    private static Method d(long l, long l2) {
        int n = 7F.a(l, l2);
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
                clazz3 = 7F.b(Long.parseLong(string2.substring(0, n3), 36), 0L);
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
                    clazz2 = 7F.b(Long.parseLong(string2.substring(n6, n7), 36), 0L);
                    if (i < n2) {
                        classArray2[i] = clazz2;
                    }
                    n6 = n7 + 1;
                }
                clazz = clazz3;
                do {
                    if ((classArray = 7F.a(clazz, string, clazz2, n2, classArray2)) != null) {
                        7F.e[n] = classArray;
                        return classArray;
                    }
                    if (clazz.getName().equals( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 7F.class, 26162))) break block10;
                } while ((clazz = clazz.getSuperclass()) != null);
                clazz = 7F.b( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 7F.class, 43179), 0L);
            }
            clazz = clazz3;
            while (true) {
                if ((classArray = clazz.getInterfaces()) != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        Method method = 7F.b(classArray[i], string, clazz2, n2, classArray2);
                        if (method == null) continue;
                        7F.e[n] = method;
                        return method;
                    }
                }
                if (clazz.getName().equals( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 7F.class, 26163))) break;
                if ((clazz = clazz.getSuperclass()) != null) continue;
                clazz = 7F.b( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 7F.class, 43180), 0L);
            }
            StringBuffer stringBuffer = new StringBuffer();
            stringBuffer.append( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 7F.class, 26164)).append(clazz3.getName()).append(' ').append(clazz2.getName()).append(' ').append(string).append('(');
            int n8 = 0;
            while (n8 < n2) {
                stringBuffer.append(classArray2[n8].getName());
                if (++n8 >= n2) continue;
                stringBuffer.append( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 7F.class, 26165));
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
            if (c == '\u00e3' || c == '\u00cb' || c == 't' || c == 'V') {
                field = 7F.c(l, l2);
                Class<?> clazz = field.getDeclaringClass();
                String string2 = field.getName();
                Class<?> clazz2 = field.getType();
                methodHandle = c == '\u00e3' ? lookup.findGetter(clazz, string2, clazz2) : (c == '\u00cb' ? lookup.findSetter(clazz, string2, clazz2) : (c == 't' ? lookup.findStaticGetter(clazz, string2, clazz2) : lookup.findStaticSetter(clazz, string2, clazz2)));
            } else {
                method = 7F.d(l, l2);
                Class<?> clazz = method.getDeclaringClass();
                String string3 = method.getName();
                MethodType methodType2 = MethodType.methodType(method.getReturnType(), method.getParameterTypes());
                methodHandle = c == '\u00eb' ? lookup.findVirtual(clazz, string3, methodType2) : (c == 'x' ? lookup.findStatic(clazz, string3, methodType2) : lookup.findSpecial(clazz, string3, methodType2, clazz));
            }
            return MethodHandles.dropArguments(methodHandle, methodType.parameterCount() - 2, new Class[]{Long.TYPE, Long.TYPE});
        }
        catch (Exception exception) {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append(exception.getClass().getName()).append( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 7F.class, 26166)).append(field != null ? field.toString() : (method != null ? method.toString() : ( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 7F.class, 26167)))).append( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 7F.class, 26168)).append(exception.toString());
            throw new RuntimeException(stringBuilder.toString());
        }
    }

    private static Object a(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, MethodType methodType, Object[] objectArray) {
        int n = objectArray.length - 2;
        long l = (Long)objectArray[n];
        long l2 = (Long)objectArray[++n];
        MethodHandle methodHandle = 7F.a(lookup, mutableCallSite, string, methodType, l, l2);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(methodHandle, methodType));
        return methodHandle.asSpreader(Object[].class, objectArray.length).invoke(objectArray);
    }

    private static CallSite b(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        try {
            mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(cfr_ldc_1().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string, methodType), methodType));
        }
        catch (Exception exception) {
            throw new RuntimeException(( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 7F.class, 26169)) + ( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 7F.class, 26170)) + string + ( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 7F.class, 26171)) + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle cfr_ldc_0() {
        try {
            return MethodHandles.lookup().findStatic(7F.class, "a", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)I", null));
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
            return MethodHandles.lookup().findStatic(7F.class, "a", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;[Ljava/lang/Object;)Ljava/lang/Object;", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }
}

