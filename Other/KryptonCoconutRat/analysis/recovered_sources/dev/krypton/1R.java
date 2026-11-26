/*
 * Decompiled with CFR 0.152.
 */
package dev.krypton;

import com.mojang.blaze3d.vertex.VertexFormatElement;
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
public abstract class 1R {
    public static final VertexFormatElement 5;
    public static final VertexFormatElement 0;
    public static final VertexFormatElement 9;
    public static final VertexFormatElement 7;
    public static final VertexFormatElement 6;
    private static final long a;
    private static final String b;
    private static final long c;
    private static final Object[] d;
    private static final String[] e;

    private 1R() {
    }

    private static int 7(Object[] objectArray) {
        long l = (Long)objectArray[0];
        l = a ^ l;
        int n = 0;
        while (1R.a("\u00e3", (int)n, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 1R.class, 2904)), (long)l) != null) {
            if (++n < (int)c) continue;
            throw new RuntimeException(b);
        }
        return n;
    }

    /*
     * Enabled aggressive block sorting
     */
    static {
        a = dev.krypton.d.a(-3852197770735089359L, 5945080999881745578L, MethodHandles.lookup().lookupClass()).a(239532604050113L);
        long l = a ^ 0x65F475DC6892L;
        long l2 = (l ^ 0x3001684B0FB91BBL) & 0xFCDCF7B9FFA997DFL;
        d = new Object[13];
        e = new String[13];
        1R.a();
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
        byte[] byArray3 = cipher.doFinal("3\u00d5\u00de\u00f1ok\n|<\u0082\u001f\u00bad\u00b8\u00a5Tu\u00f0\u00f5g\u0010\u00b4\u009f\u009d|r\u00d6NZ\u0006~$\u00ab\u00d9\u0088\u0015s\u00dc\u008a\u0003\u00d1\u0086\u001aJ\u0003V\u0096\u00f5".getBytes("ISO-8859-1"));
        b = 1R.a(byArray3).intern();
        Cipher cipher2 = Cipher.getInstance("DES/CBC/NoPadding");
        SecretKeyFactory secretKeyFactory2 = SecretKeyFactory.getInstance("DES");
        byte[] byArray4 = new byte[8];
        byte[] byArray5 = byArray4;
        byArray4[0] = (byte)(l >>> 56);
        int n = 1;
        while (true) {
            if (n >= 8) {
                cipher2.init(2, (Key)secretKeyFactory2.generateSecret(new DESKeySpec(byArray5)), new IvParameterSpec(new byte[8]));
                long l3 = 4152931931965899909L;
                byte[] byArray6 = cipher2.doFinal(new byte[]{(byte)(l3 >>> 56), (byte)(l3 >>> 48), (byte)(l3 >>> 40), (byte)(l3 >>> 32), (byte)(l3 >>> 24), (byte)(l3 >>> 16), (byte)(l3 >>> 8), (byte)l3});
                c = ((long)byArray6[0] & 0xFFL) << 56 | ((long)byArray6[1] & 0xFFL) << 48 | ((long)byArray6[2] & 0xFFL) << 40 | ((long)byArray6[3] & 0xFFL) << 32 | ((long)byArray6[4] & 0xFFL) << 24 | ((long)byArray6[5] & 0xFFL) << 16 | ((long)byArray6[6] & 0xFFL) << 8 | (long)byArray6[7] & 0xFFL;
                Object[] objectArray = new Object[1];
                objectArray[0] = l2;
                5 = 1R.a("\u00e3", (int)1R.a("\u00e3", (Object)objectArray, (long)-655584426652847271L, (long)l), (int)0, (Object)1R.a("D", (long)-655925540685717830L, (long)l), (Object)1R.a("D", (long)-655782824357227947L, (long)l), (int)2, (long)-655761763174017735L, (long)l);
                Object[] objectArray2 = new Object[1];
                objectArray2[0] = l2;
                0 = 1R.a("\u00e3", (int)1R.a("\u00e3", (Object)objectArray2, (long)-655584426652847271L, (long)l), (int)1, (Object)1R.a("D", (long)-655925540685717830L, (long)l), (Object)1R.a("D", (long)-655445772260664996L, (long)l), (int)4, (long)-655761763174017735L, (long)l);
                Object[] objectArray3 = new Object[1];
                objectArray3[0] = l2;
                9 = 1R.a("\u00e3", (int)1R.a("\u00e3", (Object)objectArray3, (long)-655584426652847271L, (long)l), (int)2, (Object)1R.a("D", (long)-655925540685717830L, (long)l), (Object)1R.a("D", (long)-655445772260664996L, (long)l), (int)4, (long)-655761763174017735L, (long)l);
                Object[] objectArray4 = new Object[1];
                objectArray4[0] = l2;
                7 = 1R.a("\u00e3", (int)1R.a("\u00e3", (Object)objectArray4, (long)-655584426652847271L, (long)l), (int)3, (Object)1R.a("D", (long)-655925540685717830L, (long)l), (Object)1R.a("D", (long)-655445772260664996L, (long)l), (int)4, (long)-655761763174017735L, (long)l);
                Object[] objectArray5 = new Object[1];
                objectArray5[0] = l2;
                6 = 1R.a("\u00e3", (int)1R.a("\u00e3", (Object)objectArray5, (long)-655584426652847271L, (long)l), (int)4, (Object)1R.a("D", (long)-655925540685717830L, (long)l), (Object)1R.a("D", (long)-655445772260664996L, (long)l), (int)1, (long)-655761763174017735L, (long)l);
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
            int n3 = ( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 1R.class, 365)) & byArray[i];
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
        if (e[n3] != null) {
            return n3;
        }
        Object object = d[n3];
        if (!(object instanceof String)) {
            return n3;
        }
        int n4 = 0;
        n4 = switch ((int)(l >>> 42 & 0x3FL)) {
            case 0 -> 29;
            case 1 -> 13;
            case 2 -> 55;
            case 3 -> 58;
            case 4 -> 48;
            case 5 -> 26;
            case 6 -> 18;
            case 7 -> 22;
            case 8 -> 17;
            case 9 -> 61;
            case 10 -> 8;
            case 11 -> 56;
            case 12 -> 59;
            case 13 -> 4;
            case 14 -> 51;
            case 15 -> 62;
            case 16 -> 2;
            case 17 -> 38;
            case 18 -> 1;
            case 19 -> 27;
            case 20 -> 36;
            case 21 -> 15;
            case 22 -> 46;
            case 23 -> 3;
            case 24 -> 43;
            case 25 -> 28;
            case 26 -> 5;
            case 27 -> 0;
            case 28 -> 19;
            case 29 -> 60;
            case 30 -> 24;
            case 31 -> 9;
            case 32 -> 10;
            case 33 -> 33;
            case 34 -> 47;
            case 35 -> 40;
            case 36 -> 39;
            case 37 -> 12;
            case 38 -> 30;
            case 39 -> 49;
            case 40 -> 45;
            case 41 -> 41;
            case 42 -> 25;
            case 43 -> 42;
            case 44 -> 23;
            case 45 -> 35;
            case 46 -> 53;
            case 47 -> 34;
            case 48 -> 21;
            case 49 -> 54;
            case 50 -> 52;
            case 51 -> 63;
            case 52 -> 20;
            case 53 -> 37;
            case 54 -> 14;
            case 55 -> 32;
            case 56 -> 16;
            case 57 -> 11;
            case 58 -> 44;
            case 59 -> 57;
            case 60 -> 6;
            case 61 -> 50;
            case 62 -> 31;
            default -> 7;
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
        1R.e[n3] = new String(cArray);
        return n3;
    }

    private static void a() {
        Object[] objectArray = d;
        d[0] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 1R.class, 2334);
        objectArray[1] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 1R.class, 2335);
        objectArray[2] = Integer.TYPE;
        1R.e[2] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 1R.class, 2336);
        objectArray[3] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 1R.class, 2337);
        objectArray[4] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 1R.class, 2338);
        objectArray[5] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 1R.class, 2339);
        objectArray[6] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 1R.class, 2340);
        objectArray[7] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 1R.class, 2341);
        objectArray[8] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 1R.class, 2342);
        objectArray[9] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 1R.class, 2343);
        objectArray[10] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 1R.class, 2344);
        objectArray[11] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 1R.class, 2345);
        Object[] objectArray2 = objectArray;
        objectArray[12] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 1R.class, 2346);
    }

    private static Class b(long l, long l2) {
        Object object;
        Class<?> clazz;
        block2: {
            clazz = null;
            int n = 1R.a(l, l2);
            object = d[n];
            try {
                if (!(object instanceof String)) break block2;
                1R.d[n] = clazz = Class.forName(e[n]);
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
        Field field = 1R.a(clazz, string, clazz2);
        if (field != null) {
            return field;
        }
        Class<?>[] classArray = clazz.getInterfaces();
        if (classArray != null) {
            for (int i = 0; i < classArray.length; ++i) {
                field = 1R.b(classArray[i], string, clazz2);
                if (field == null) continue;
                return field;
            }
        }
        return null;
    }

    private static Field c(long l, long l2) {
        int n = 1R.a(l, l2);
        Object object = d[n];
        if (object instanceof String) {
            String string = e[n];
            int n2 = string.indexOf(8);
            Class clazz = 1R.b(Long.parseLong(string.substring(0, n2), 36), 0L);
            int n3 = string.indexOf(8, ++n2);
            String string2 = string.substring(n2, n3);
            Class clazz2 = 1R.b(Long.parseLong(string.substring(++n3), 36), 0L);
            Class clazz3 = clazz;
            while (true) {
                Field field;
                if ((field = 1R.a(clazz3, string2, clazz2)) != null) {
                    1R.d[n] = field;
                    return field;
                }
                Class<?>[] classArray = clazz3.getInterfaces();
                if (classArray != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        field = 1R.b(classArray[i], string2, clazz2);
                        if (field == null) continue;
                        1R.d[n] = field;
                        return field;
                    }
                }
                if (clazz3.getName().equals( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 1R.class, 2347))) break;
                if ((clazz3 = clazz3.getSuperclass()) != null) continue;
                clazz3 = 1R.b( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 1R.class, 2905), 0L);
            }
            StringBuffer stringBuffer = new StringBuffer();
            stringBuffer.append( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 1R.class, 2348)).append(clazz.getName()).append(' ').append(clazz2.getName()).append(' ').append(string2);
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
        Method method = 1R.a(clazz, string, clazz2, n, classArray);
        if (method != null) {
            return method;
        }
        Class<?>[] classArray2 = clazz.getInterfaces();
        if (classArray2 != null) {
            for (int i = 0; i < classArray2.length; ++i) {
                method = 1R.b(classArray2[i], string, clazz2, n, classArray);
                if (method == null) continue;
                return method;
            }
        }
        return null;
    }

    private static Method d(long l, long l2) {
        int n = 1R.a(l, l2);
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
                clazz3 = 1R.b(Long.parseLong(string2.substring(0, n3), 36), 0L);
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
                    clazz2 = 1R.b(Long.parseLong(string2.substring(n6, n7), 36), 0L);
                    if (i < n2) {
                        classArray2[i] = clazz2;
                    }
                    n6 = n7 + 1;
                }
                clazz = clazz3;
                do {
                    if ((classArray = 1R.a(clazz, string, clazz2, n2, classArray2)) != null) {
                        1R.d[n] = classArray;
                        return classArray;
                    }
                    if (clazz.getName().equals( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 1R.class, 2349))) break block10;
                } while ((clazz = clazz.getSuperclass()) != null);
                clazz = 1R.b( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 1R.class, 2906), 0L);
            }
            clazz = clazz3;
            while (true) {
                if ((classArray = clazz.getInterfaces()) != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        Method method = 1R.b(classArray[i], string, clazz2, n2, classArray2);
                        if (method == null) continue;
                        1R.d[n] = method;
                        return method;
                    }
                }
                if (clazz.getName().equals( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 1R.class, 2350))) break;
                if ((clazz = clazz.getSuperclass()) != null) continue;
                clazz = 1R.b( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 1R.class, 2907), 0L);
            }
            StringBuffer stringBuffer = new StringBuffer();
            stringBuffer.append( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 1R.class, 2351)).append(clazz3.getName()).append(' ').append(clazz2.getName()).append(' ').append(string).append('(');
            int n8 = 0;
            while (n8 < n2) {
                stringBuffer.append(classArray2[n8].getName());
                if (++n8 >= n2) continue;
                stringBuffer.append( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 1R.class, 2352));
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
            if (c == 'm' || c == 'o' || c == 'D' || c == 'u') {
                field = 1R.c(l, l2);
                Class<?> clazz = field.getDeclaringClass();
                String string2 = field.getName();
                Class<?> clazz2 = field.getType();
                methodHandle = c == 'm' ? lookup.findGetter(clazz, string2, clazz2) : (c == 'o' ? lookup.findSetter(clazz, string2, clazz2) : (c == 'D' ? lookup.findStaticGetter(clazz, string2, clazz2) : lookup.findStaticSetter(clazz, string2, clazz2)));
            } else {
                method = 1R.d(l, l2);
                Class<?> clazz = method.getDeclaringClass();
                String string3 = method.getName();
                MethodType methodType2 = MethodType.methodType(method.getReturnType(), method.getParameterTypes());
                methodHandle = c == '\u00e2' ? lookup.findVirtual(clazz, string3, methodType2) : (c == '\u00e3' ? lookup.findStatic(clazz, string3, methodType2) : lookup.findSpecial(clazz, string3, methodType2, clazz));
            }
            return MethodHandles.dropArguments(methodHandle, methodType.parameterCount() - 2, new Class[]{Long.TYPE, Long.TYPE});
        }
        catch (Exception exception) {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append(exception.getClass().getName()).append( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 1R.class, 2353)).append(field != null ? field.toString() : (method != null ? method.toString() : ( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 1R.class, 2354)))).append( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 1R.class, 2355)).append(exception.toString());
            throw new RuntimeException(stringBuilder.toString());
        }
    }

    private static Object a(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, MethodType methodType, Object[] objectArray) {
        int n = objectArray.length - 2;
        long l = (Long)objectArray[n];
        long l2 = (Long)objectArray[++n];
        MethodHandle methodHandle = 1R.a(lookup, mutableCallSite, string, methodType, l, l2);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(methodHandle, methodType));
        return methodHandle.asSpreader(Object[].class, objectArray.length).invoke(objectArray);
    }

    private static CallSite a(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        try {
            mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(cfr_ldc_0().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string, methodType), methodType));
        }
        catch (Exception exception) {
            throw new RuntimeException(( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 1R.class, 2356)) + ( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 1R.class, 2357)) + string + ( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 1R.class, 2358)) + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle cfr_ldc_0() {
        try {
            return MethodHandles.lookup().findStatic(1R.class, "a", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;[Ljava/lang/Object;)Ljava/lang/Object;", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }
}

