/*
 * Decompiled with CFR 0.152.
 */
package dev.krypton;

import a.b804821ee8d998c32.a;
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

/*
 * Illegal identifiers - consider using --renameillegalidents true
 * Uses jvm11+ dynamic constants - pseudocode provided - see https://www.benf.org/other/cfr/dynamic-constants.html
 */
public class 2P
extends Enum {
    public static final 2P 7;
    public static final 2P 5;
    private static final 2P[] 6;
    private static final long a;
    private static final Object[] b;
    private static final String[] c;

    public static 2P[] values() {
        long l = a ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 2P.class, 5714));
        return (2P[])((Enum)((Object)2P.a("y", (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 2P.class, 5715)), (long)l))).clone();
    }

    public static 2P valueOf(String string) {
        long l = a ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 2P.class, 5716));
        return (2P)((Object)2P.a("c", 2P.class, (Object)string, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 2P.class, 5717)), (long)l));
    }

    /*
     * WARNING - Possible parameter corruption
     * WARNING - void declaration
     */
    private 2P() {
        void var2_-1;
        void var1_-1;
    }

    private static 2P[] 6() {
        long l = a ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 2P.class, 5718));
        return new 2P[]{2P.a("y", (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 2P.class, 5719)), (long)l), 2P.a("y", (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 2P.class, 5720)), (long)l)};
    }

    /*
     * Enabled aggressive block sorting
     */
    static {
        a.b804821ee8d998c32.a.init(2P.class, 60);
        a = d.a(-6883012993604880154L, 2207759807864214521L, MethodHandles.lookup().lookupClass()).a(191934223041132L);
        long l = a ^ 0x186D235103C9L;
        b = new Object[12];
        c = new String[12];
        2P.a();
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
        String string = "\u00ab\u00e6\u0012\u00a7S\u0096\u0010\u00e9\b\u0094|\"\u00a5\u008ffr5";
        int n2 = "\u00ab\u00e6\u0012\u00a7S\u0096\u0010\u00e9\b\u0094|\"\u00a5\u008ffr5".length();
        int n3 = 8;
        int n4 = -1;
        while (true) {
            int n5 = ++n4;
            byte[] byArray3 = cipher.doFinal(string.substring(n5, n5 + n3).getBytes("ISO-8859-1"));
            stringArray[n++] = 2P.a(byArray3).intern();
            if ((n4 += n3) >= n2) {
                7 = new 2P(stringArray[0], 0);
                5 = new 2P(stringArray[1], 1);
                6 = 2P.a("c", (long)5637736000031765565L, (long)l);
                return;
            }
            n3 = string.charAt(n4);
        }
    }

    private static native String a(byte[] var0);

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
            case 0 -> 11;
            case 1 -> 9;
            case 2 -> 42;
            case 3 -> 29;
            case 4 -> 2;
            case 5 -> 59;
            case 6 -> 62;
            case 7 -> 54;
            case 8 -> 19;
            case 9 -> 41;
            case 10 -> 18;
            case 11 -> 56;
            case 12 -> 51;
            case 13 -> 50;
            case 14 -> 17;
            case 15 -> 23;
            case 16 -> 20;
            case 17 -> 49;
            case 18 -> 55;
            case 19 -> 7;
            case 20 -> 37;
            case 21 -> 43;
            case 22 -> 47;
            case 23 -> 5;
            case 24 -> 57;
            case 25 -> 45;
            case 26 -> 52;
            case 27 -> 24;
            case 28 -> 12;
            case 29 -> 3;
            case 30 -> 63;
            case 31 -> 44;
            case 32 -> 10;
            case 33 -> 35;
            case 34 -> 60;
            case 35 -> 8;
            case 36 -> 39;
            case 37 -> 46;
            case 38 -> 25;
            case 39 -> 1;
            case 40 -> 27;
            case 41 -> 40;
            case 42 -> 15;
            case 43 -> 26;
            case 44 -> 38;
            case 45 -> 16;
            case 46 -> 14;
            case 47 -> 53;
            case 48 -> 0;
            case 49 -> 13;
            case 50 -> 48;
            case 51 -> 21;
            case 52 -> 33;
            case 53 -> 31;
            case 54 -> 32;
            case 55 -> 22;
            case 56 -> 61;
            case 57 -> 6;
            case 58 -> 28;
            case 59 -> 4;
            case 60 -> 58;
            case 61 -> 30;
            case 62 -> 34;
            default -> 36;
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
        2P.c[n3] = new String(cArray);
        return n3;
    }

    private static void a() {
        Object[] objectArray = b;
        b[0] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 2P.class, 4602);
        objectArray[1] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 2P.class, 4603);
        objectArray[2] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 2P.class, 4604);
        objectArray[3] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 2P.class, 4605);
        objectArray[4] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 2P.class, 4606);
        objectArray[5] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 2P.class, 4607);
        objectArray[6] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 2P.class, 4608);
        objectArray[7] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 2P.class, 4609);
        objectArray[8] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 2P.class, 4610);
        objectArray[9] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 2P.class, 4611);
        objectArray[10] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 2P.class, 4612);
        Object[] objectArray2 = objectArray;
        objectArray[11] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 2P.class, 4613);
    }

    private static native Class b(long var0, long var2);

    private static Field a(Class clazz, String string, Class clazz2) {
        for (Field field : clazz.getDeclaredFields()) {
            if (!field.getName().equals(string) || field.getType() != clazz2) continue;
            return field;
        }
        return null;
    }

    private static Field b(Class clazz, String string, Class clazz2) {
        Field field = 2P.a(clazz, string, clazz2);
        if (field != null) {
            return field;
        }
        Class<?>[] classArray = clazz.getInterfaces();
        if (classArray != null) {
            for (int i = 0; i < classArray.length; ++i) {
                field = 2P.b(classArray[i], string, clazz2);
                if (field == null) continue;
                return field;
            }
        }
        return null;
    }

    private static Field c(long l, long l2) {
        int n = 2P.a(l, l2);
        Object object = b[n];
        if (object instanceof String) {
            String string = c[n];
            int n2 = string.indexOf(8);
            Class clazz = 2P.b(Long.parseLong(string.substring(0, n2), 36), 0L);
            int n3 = string.indexOf(8, ++n2);
            String string2 = string.substring(n2, n3);
            Class clazz2 = 2P.b(Long.parseLong(string.substring(++n3), 36), 0L);
            Class clazz3 = clazz;
            while (true) {
                Field field;
                if ((field = 2P.a(clazz3, string2, clazz2)) != null) {
                    2P.b[n] = field;
                    return field;
                }
                Class<?>[] classArray = clazz3.getInterfaces();
                if (classArray != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        field = 2P.b(classArray[i], string2, clazz2);
                        if (field == null) continue;
                        2P.b[n] = field;
                        return field;
                    }
                }
                if (clazz3.getName().equals( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 2P.class, 4614))) break;
                if ((clazz3 = clazz3.getSuperclass()) != null) continue;
                clazz3 = 2P.b( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 2P.class, 5721), 0L);
            }
            StringBuffer stringBuffer = new StringBuffer();
            stringBuffer.append( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 2P.class, 4615)).append(clazz.getName()).append(' ').append(clazz2.getName()).append(' ').append(string2);
            throw new RuntimeException(stringBuffer.toString());
        }
        return (Field)object;
    }

    private static native Method a(Class var0, String var1, Class var2, int var3, Class[] var4);

    private static Method b(Class clazz, String string, Class clazz2, int n, Class[] classArray) {
        Method method = 2P.a(clazz, string, clazz2, n, classArray);
        if (method != null) {
            return method;
        }
        Class<?>[] classArray2 = clazz.getInterfaces();
        if (classArray2 != null) {
            for (int i = 0; i < classArray2.length; ++i) {
                method = 2P.b(classArray2[i], string, clazz2, n, classArray);
                if (method == null) continue;
                return method;
            }
        }
        return null;
    }

    private static Method d(long l, long l2) {
        int n = 2P.a(l, l2);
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
                clazz3 = 2P.b(Long.parseLong(string2.substring(0, n3), 36), 0L);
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
                    clazz2 = 2P.b(Long.parseLong(string2.substring(n6, n7), 36), 0L);
                    if (i < n2) {
                        classArray2[i] = clazz2;
                    }
                    n6 = n7 + 1;
                }
                clazz = clazz3;
                do {
                    if ((classArray = 2P.a(clazz, string, clazz2, n2, classArray2)) != null) {
                        2P.b[n] = classArray;
                        return classArray;
                    }
                    if (clazz.getName().equals( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 2P.class, 4616))) break block10;
                } while ((clazz = clazz.getSuperclass()) != null);
                clazz = 2P.b( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 2P.class, 5722), 0L);
            }
            clazz = clazz3;
            while (true) {
                if ((classArray = clazz.getInterfaces()) != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        Method method = 2P.b(classArray[i], string, clazz2, n2, classArray2);
                        if (method == null) continue;
                        2P.b[n] = method;
                        return method;
                    }
                }
                if (clazz.getName().equals( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 2P.class, 4617))) break;
                if ((clazz = clazz.getSuperclass()) != null) continue;
                clazz = 2P.b( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 2P.class, 5723), 0L);
            }
            StringBuffer stringBuffer = new StringBuffer();
            stringBuffer.append( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 2P.class, 4618)).append(clazz3.getName()).append(' ').append(clazz2.getName()).append(' ').append(string).append('(');
            int n8 = 0;
            while (n8 < n2) {
                stringBuffer.append(classArray2[n8].getName());
                if (++n8 >= n2) continue;
                stringBuffer.append( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 2P.class, 4619));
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
            if (c == '\u00fe' || c == 'a' || c == 'y' || c == '\u00c7') {
                field = 2P.c(l, l2);
                Class<?> clazz = field.getDeclaringClass();
                String string2 = field.getName();
                Class<?> clazz2 = field.getType();
                methodHandle = c == '\u00fe' ? lookup.findGetter(clazz, string2, clazz2) : (c == 'a' ? lookup.findSetter(clazz, string2, clazz2) : (c == 'y' ? lookup.findStaticGetter(clazz, string2, clazz2) : lookup.findStaticSetter(clazz, string2, clazz2)));
            } else {
                method = 2P.d(l, l2);
                Class<?> clazz = method.getDeclaringClass();
                String string3 = method.getName();
                MethodType methodType2 = MethodType.methodType(method.getReturnType(), method.getParameterTypes());
                methodHandle = c == 'm' ? lookup.findVirtual(clazz, string3, methodType2) : (c == 'c' ? lookup.findStatic(clazz, string3, methodType2) : lookup.findSpecial(clazz, string3, methodType2, clazz));
            }
            return MethodHandles.dropArguments(methodHandle, methodType.parameterCount() - 2, new Class[]{Long.TYPE, Long.TYPE});
        }
        catch (Exception exception) {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append(exception.getClass().getName()).append( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 2P.class, 4620)).append(field != null ? field.toString() : (method != null ? method.toString() : ( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 2P.class, 4621)))).append( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 2P.class, 4622)).append(exception.toString());
            throw new RuntimeException(stringBuilder.toString());
        }
    }

    private static native Object a(MethodHandles.Lookup var0, MutableCallSite var1, String var2, MethodType var3, Object[] var4);

    private static CallSite a(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        try {
            mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(cfr_ldc_0().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string, methodType), methodType));
        }
        catch (Exception exception) {
            throw new RuntimeException(( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 2P.class, 4623)) + ( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 2P.class, 4624)) + string + ( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 2P.class, 4625)) + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle cfr_ldc_0() {
        try {
            return MethodHandles.lookup().findStatic(2P.class, "a", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;[Ljava/lang/Object;)Ljava/lang/Object;", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }
}

