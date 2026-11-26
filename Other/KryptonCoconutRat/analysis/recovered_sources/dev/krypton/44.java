/*
 * Decompiled with CFR 0.152.
 */
package dev.krypton;

import a.b804821ee8d998c32.a;
import com.mojang.blaze3d.buffers.GpuBufferSlice;
import com.mojang.blaze3d.buffers.Std140SizeCalculator;
import dev.krypton.0p;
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
import javax.crypto.Cipher;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;
import net.minecraft.class_11280;

/*
 * Illegal identifiers - consider using --renameillegalidents true
 * Uses jvm11+ dynamic constants - pseudocode provided - see https://www.benf.org/other/cfr/dynamic-constants.html
 */
public class 44 {
    public static final int 6;
    private static final 0p 2;
    private static final class_11280 4;
    private static final long a;
    private static final Object[] b;
    private static final String[] c;
    private static transient /* synthetic */ String TgubZsaxOF = "LW+1JyYu6mHVMTAY5UwneZMFiBc3gyeJo7/AqXBycJU=";

    public static void 8(Object[] objectArray) {
        long l = (Long)objectArray[0];
        l = a ^ l;
        44.a("i", (Object)44.a("\u00a5", (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 44.class, 19399)), (long)l), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 44.class, 19400)), (long)l);
    }

    public static GpuBufferSlice 6(Object[] objectArray) {
        long l = (Long)objectArray[7];
        l = a ^ l;
        44.a("e", (Object)44.a("\u00a5", (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 44.class, 19401)), (long)l), (float)((Float)objectArray[0]).floatValue(), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 44.class, 19402)), (long)l);
        44.a("e", (Object)44.a("\u00a5", (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 44.class, 19403)), (long)l), (float)((Float)objectArray[1]).floatValue(), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 44.class, 19404)), (long)l);
        44.a("e", (Object)44.a("\u00a5", (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 44.class, 19405)), (long)l), (float)((Float)objectArray[2]).floatValue(), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 44.class, 19406)), (long)l);
        44.a("e", (Object)44.a("\u00a5", (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 44.class, 19407)), (long)l), (float)((Float)objectArray[3]).floatValue(), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 44.class, 19408)), (long)l);
        44.a("e", (Object)44.a("\u00a5", (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 44.class, 19409)), (long)l), (float)((Float)objectArray[4]).floatValue(), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 44.class, 19410)), (long)l);
        44.a("e", (Object)44.a("\u00a5", (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 44.class, 19411)), (long)l), (float)((Float)objectArray[5]).floatValue(), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 44.class, 19412)), (long)l);
        44.a("e", (Object)44.a("\u00a5", (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 44.class, 19413)), (long)l), (float)((Float)objectArray[6]).floatValue(), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 44.class, 19414)), (long)l);
        44.a("e", (Object)44.a("\u00a5", (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 44.class, 19415)), (long)l), (float)((Float)objectArray[8]).floatValue(), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 44.class, 19416)), (long)l);
        44.a("e", (Object)44.a("\u00a5", (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 44.class, 19417)), (long)l), (float)((Float)objectArray[9]).floatValue(), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 44.class, 19418)), (long)l);
        44.a("e", (Object)44.a("\u00a5", (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 44.class, 19419)), (long)l), (float)((Float)objectArray[10]).floatValue(), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 44.class, 19420)), (long)l);
        44.a("e", (Object)44.a("\u00a5", (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 44.class, 19421)), (long)l), (float)((Float)objectArray[11]).floatValue(), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 44.class, 19422)), (long)l);
        return 44.a("i", (Object)44.a("\u00a5", (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 44.class, 19423)), (long)l), (Object)44.a("\u00a5", (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 44.class, 19424)), (long)l), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 44.class, 19425)), (long)l);
    }

    /*
     * Enabled aggressive block sorting
     */
    static {
        a.b804821ee8d998c32.a.init(44.class, 119);
        a = d.a(-1554909392379081364L, -3767129152028076739L, MethodHandles.lookup().lookupClass()).a(54488477788790L);
        long l = a ^ 0x212957153B4L;
        b = new Object[28];
        c = new String[28];
        44.a();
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
        byte[] byArray3 = cipher.doFinal("\u009f\u009c\u00c3\u00a2\u0097\u0098\u001d\"\u00a6\u00dfz\u00a9\f$i\u00c5\u00ad\u00d9%\u00bf\u00aa\u00b5\u00d0n\u00ec\u00df\u0016p\u00d0%\u00cc\u00f8".getBytes("ISO-8859-1"));
        String string = 44.a(byArray3).intern();
        Cipher cipher2 = Cipher.getInstance("DES/CBC/NoPadding");
        SecretKeyFactory secretKeyFactory2 = SecretKeyFactory.getInstance("DES");
        byte[] byArray4 = new byte[8];
        byte[] byArray5 = byArray4;
        byArray4[0] = (byte)(l >>> 56);
        int n = 1;
        while (true) {
            if (n >= 8) {
                cipher2.init(2, (Key)secretKeyFactory2.generateSecret(new DESKeySpec(byArray5)), new IvParameterSpec(new byte[8]));
                long l2 = 8737292268610353611L;
                byte[] byArray6 = cipher2.doFinal(new byte[]{(byte)(l2 >>> 56), (byte)(l2 >>> 48), (byte)(l2 >>> 40), (byte)(l2 >>> 32), (byte)(l2 >>> 24), (byte)(l2 >>> 16), (byte)(l2 >>> 8), (byte)l2});
                long l3 = ((long)byArray6[0] & 0xFFL) << 56 | ((long)byArray6[1] & 0xFFL) << 48 | ((long)byArray6[2] & 0xFFL) << 40 | ((long)byArray6[3] & 0xFFL) << 32 | ((long)byArray6[4] & 0xFFL) << 24 | ((long)byArray6[5] & 0xFFL) << 16 | ((long)byArray6[6] & 0xFFL) << 8 | (long)byArray6[7] & 0xFFL;
                6 = (int)44.a("i", (Object)44.a("i", (Object)44.a("i", (Object)44.a("i", (Object)new Std140SizeCalculator(), (long)8777904992012012563L, (long)l), (long)8777904992012012563L, (long)l), (long)8777904992012012563L, (long)l), (long)8777562598898886571L, (long)l);
                2 = new 0p();
                4 = new class_11280(string, (int)44.a("\u00a5", (long)8777746016295711104L, (long)l), (int)l3);
                return;
            }
            byArray5 = byArray5;
            byArray5[n] = (byte)(l << n * 8 >>> 56);
            ++n;
        }
    }

    private static String a(byte[] byArray) {
        int n = 0;
        int n2 = byArray.length;
        char[] cArray = new char[n2];
        for (int i = 0; i < n2; ++i) {
            char c;
            int n3 = ( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 44.class, 2164)) & byArray[i];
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
            case 0 -> 63;
            case 1 -> 52;
            case 2 -> 11;
            case 3 -> 5;
            case 4 -> 6;
            case 5 -> 25;
            case 6 -> 8;
            case 7 -> 36;
            case 8 -> 43;
            case 9 -> 16;
            case 10 -> 60;
            case 11 -> 47;
            case 12 -> 58;
            case 13 -> 45;
            case 14 -> 53;
            case 15 -> 34;
            case 16 -> 18;
            case 17 -> 54;
            case 18 -> 26;
            case 19 -> 12;
            case 20 -> 10;
            case 21 -> 2;
            case 22 -> 35;
            case 23 -> 29;
            case 24 -> 21;
            case 25 -> 22;
            case 26 -> 24;
            case 27 -> 32;
            case 28 -> 62;
            case 29 -> 46;
            case 30 -> 37;
            case 31 -> 19;
            case 32 -> 7;
            case 33 -> 13;
            case 34 -> 4;
            case 35 -> 33;
            case 36 -> 41;
            case 37 -> 40;
            case 38 -> 48;
            case 39 -> 3;
            case 40 -> 0;
            case 41 -> 27;
            case 42 -> 1;
            case 43 -> 59;
            case 44 -> 57;
            case 45 -> 51;
            case 46 -> 31;
            case 47 -> 30;
            case 48 -> 55;
            case 49 -> 44;
            case 50 -> 23;
            case 51 -> 15;
            case 52 -> 50;
            case 53 -> 56;
            case 54 -> 9;
            case 55 -> 42;
            case 56 -> 14;
            case 57 -> 39;
            case 58 -> 20;
            case 59 -> 38;
            case 60 -> 61;
            case 61 -> 28;
            case 62 -> 17;
            default -> 49;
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
        44.c[n3] = new String(cArray);
        return n3;
    }

    private static void a() {
        Object[] objectArray = b;
        b[0] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 44.class, 10518);
        objectArray[1] = Float.TYPE;
        44.c[1] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 44.class, 10519);
        objectArray[2] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 44.class, 10520);
        objectArray[3] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 44.class, 10521);
        objectArray[4] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 44.class, 10522);
        objectArray[5] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 44.class, 10523);
        objectArray[6] = Void.TYPE;
        44.c[6] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 44.class, 10524);
        objectArray[7] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 44.class, 10525);
        objectArray[8] = Integer.TYPE;
        44.c[8] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 44.class, 10526);
        objectArray[9] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 44.class, 10527);
        objectArray[10] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 44.class, 10528);
        objectArray[11] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 44.class, 10529);
        objectArray[12] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 44.class, 10530);
        objectArray[13] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 44.class, 10531);
        objectArray[14] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 44.class, 10532);
        objectArray[15] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 44.class, 10533);
        objectArray[16] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 44.class, 10534);
        objectArray[17] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 44.class, 10535);
        objectArray[18] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 44.class, 10536);
        objectArray[19] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 44.class, 10537);
        objectArray[20] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 44.class, 10538);
        objectArray[21] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 44.class, 10539);
        objectArray[22] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 44.class, 10540);
        objectArray[23] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 44.class, 10541);
        objectArray[24] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 44.class, 10542);
        objectArray[25] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 44.class, 10543);
        objectArray[26] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 44.class, 10544);
        Object[] objectArray2 = objectArray;
        objectArray[27] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 44.class, 10545);
    }

    private static Class b(long l, long l2) {
        Object object;
        Class<?> clazz;
        block2: {
            clazz = null;
            int n = 44.a(l, l2);
            object = b[n];
            try {
                if (!(object instanceof String)) break block2;
                44.b[n] = clazz = Class.forName(c[n]);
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
        Field field = 44.a(clazz, string, clazz2);
        if (field != null) {
            return field;
        }
        Class<?>[] classArray = clazz.getInterfaces();
        if (classArray != null) {
            for (int i = 0; i < classArray.length; ++i) {
                field = 44.b(classArray[i], string, clazz2);
                if (field == null) continue;
                return field;
            }
        }
        return null;
    }

    private static Field c(long l, long l2) {
        int n = 44.a(l, l2);
        Object object = b[n];
        if (object instanceof String) {
            String string = c[n];
            int n2 = string.indexOf(8);
            Class clazz = 44.b(Long.parseLong(string.substring(0, n2), 36), 0L);
            int n3 = string.indexOf(8, ++n2);
            String string2 = string.substring(n2, n3);
            Class clazz2 = 44.b(Long.parseLong(string.substring(++n3), 36), 0L);
            Class clazz3 = clazz;
            while (true) {
                Field field;
                if ((field = 44.a(clazz3, string2, clazz2)) != null) {
                    44.b[n] = field;
                    return field;
                }
                Class<?>[] classArray = clazz3.getInterfaces();
                if (classArray != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        field = 44.b(classArray[i], string2, clazz2);
                        if (field == null) continue;
                        44.b[n] = field;
                        return field;
                    }
                }
                if (clazz3.getName().equals( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 44.class, 10546))) break;
                if ((clazz3 = clazz3.getSuperclass()) != null) continue;
                clazz3 = 44.b( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 44.class, 19426), 0L);
            }
            StringBuffer stringBuffer = new StringBuffer();
            stringBuffer.append( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 44.class, 10547)).append(clazz.getName()).append(' ').append(clazz2.getName()).append(' ').append(string2);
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

    private static native Method b(Class var0, String var1, Class var2, int var3, Class[] var4);

    private static Method d(long l, long l2) {
        int n = 44.a(l, l2);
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
                clazz3 = 44.b(Long.parseLong(string2.substring(0, n3), 36), 0L);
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
                    clazz2 = 44.b(Long.parseLong(string2.substring(n6, n7), 36), 0L);
                    if (i < n2) {
                        classArray2[i] = clazz2;
                    }
                    n6 = n7 + 1;
                }
                clazz = clazz3;
                do {
                    if ((classArray = 44.a(clazz, string, clazz2, n2, classArray2)) != null) {
                        44.b[n] = classArray;
                        return classArray;
                    }
                    if (clazz.getName().equals( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 44.class, 10548))) break block10;
                } while ((clazz = clazz.getSuperclass()) != null);
                clazz = 44.b( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 44.class, 19427), 0L);
            }
            clazz = clazz3;
            while (true) {
                if ((classArray = clazz.getInterfaces()) != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        Method method = 44.b(classArray[i], string, clazz2, n2, classArray2);
                        if (method == null) continue;
                        44.b[n] = method;
                        return method;
                    }
                }
                if (clazz.getName().equals( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 44.class, 10549))) break;
                if ((clazz = clazz.getSuperclass()) != null) continue;
                clazz = 44.b( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 44.class, 19428), 0L);
            }
            StringBuffer stringBuffer = new StringBuffer();
            stringBuffer.append( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 44.class, 10550)).append(clazz3.getName()).append(' ').append(clazz2.getName()).append(' ').append(string).append('(');
            int n8 = 0;
            while (n8 < n2) {
                stringBuffer.append(classArray2[n8].getName());
                if (++n8 >= n2) continue;
                stringBuffer.append( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 44.class, 10551));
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
            if (c == '\u00e3' || c == 'e' || c == '\u00a5' || c == 'g') {
                field = 44.c(l, l2);
                Class<?> clazz = field.getDeclaringClass();
                String string2 = field.getName();
                Class<?> clazz2 = field.getType();
                methodHandle = c == '\u00e3' ? lookup.findGetter(clazz, string2, clazz2) : (c == 'e' ? lookup.findSetter(clazz, string2, clazz2) : (c == '\u00a5' ? lookup.findStaticGetter(clazz, string2, clazz2) : lookup.findStaticSetter(clazz, string2, clazz2)));
            } else {
                method = 44.d(l, l2);
                Class<?> clazz = method.getDeclaringClass();
                String string3 = method.getName();
                MethodType methodType2 = MethodType.methodType(method.getReturnType(), method.getParameterTypes());
                methodHandle = c == 'i' ? lookup.findVirtual(clazz, string3, methodType2) : (c == '\u00d0' ? lookup.findStatic(clazz, string3, methodType2) : lookup.findSpecial(clazz, string3, methodType2, clazz));
            }
            return MethodHandles.dropArguments(methodHandle, methodType.parameterCount() - 2, new Class[]{Long.TYPE, Long.TYPE});
        }
        catch (Exception exception) {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append(exception.getClass().getName()).append( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 44.class, 10552)).append(field != null ? field.toString() : (method != null ? method.toString() : ( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 44.class, 10553)))).append( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 44.class, 10554)).append(exception.toString());
            throw new RuntimeException(stringBuilder.toString());
        }
    }

    private static Object a(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, MethodType methodType, Object[] objectArray) {
        int n = objectArray.length - 2;
        long l = (Long)objectArray[n];
        long l2 = (Long)objectArray[++n];
        MethodHandle methodHandle = 44.a(lookup, mutableCallSite, string, methodType, l, l2);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(methodHandle, methodType));
        return methodHandle.asSpreader(Object[].class, objectArray.length).invoke(objectArray);
    }

    private static CallSite a(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        try {
            mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(cfr_ldc_0().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string, methodType), methodType));
        }
        catch (Exception exception) {
            throw new RuntimeException(( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 44.class, 10555)) + ( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 44.class, 10556)) + string + ( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 44.class, 10557)) + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle cfr_ldc_0() {
        try {
            return MethodHandles.lookup().findStatic(44.class, "a", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;[Ljava/lang/Object;)Ljava/lang/Object;", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }
}

