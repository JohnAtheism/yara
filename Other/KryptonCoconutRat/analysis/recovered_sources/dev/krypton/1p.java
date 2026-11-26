/*
 * Decompiled with CFR 0.152.
 */
package dev.krypton;

import a.b804821ee8d998c32.a;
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
 */
public class 1p
extends Enum {
    public static final 1p 9;
    public static final 1p 1;
    public static final 1p 5;
    public final int 8;
    private static final 1p[] 6;
    private static final long a;
    private static final Object[] b;
    private static final String[] c;

    public static 1p[] values() {
        long l = a ^ 0x334226F2EE30L;
        return (1p[])((Enum)((Object)1p.a("t", (long)-5585240845587098622L, (long)l))).clone();
    }

    public static 1p valueOf(String string) {
        long l = a ^ 0x4C6D6CC96B66L;
        return (1p)((Object)1p.a("\u00aa", 1p.class, (Object)string, (long)3974612563037161534L, (long)l));
    }

    /*
     * WARNING - Possible parameter corruption
     * WARNING - void declaration
     */
    private 1p() {
        void var3_2;
        void var2_-1;
        void var1_-1;
        this.8 = var3_2;
    }

    private static 1p[] 5() {
        long l = a ^ 0x61E0CF833E4FL;
        return new 1p[]{1p.a("t", (long)7062238290130319887L, (long)l), 1p.a("t", (long)7062438359093928385L, (long)l), 1p.a("t", (long)7062351880824393498L, (long)l)};
    }

    /*
     * Enabled aggressive block sorting
     */
    static {
        a.b804821ee8d998c32.a.init(1p.class, 205);
        a = d.a(8174698887167696570L, -8141410586242318374L, MethodHandles.lookup().lookupClass()).a(145546037753835L);
        long l = a ^ 0x45B01AB7A7D2L;
        b = new Object[13];
        c = new String[13];
        1p.a();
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
        String[] stringArray = new String[3];
        int n = 0;
        String string = "\u00fe2\u00b9qWOW\u00be\u00a7b\u00e7\u0085\u009c\u0003\"M\b\u001b3a6\u00e61B\u00c3\bF\u00a4\u0000<L\u00da\u00be\u00c7";
        int n2 = "\u00fe2\u00b9qWOW\u00be\u00a7b\u00e7\u0085\u009c\u0003\"M\b\u001b3a6\u00e61B\u00c3\bF\u00a4\u0000<L\u00da\u00be\u00c7".length();
        int n3 = 16;
        int n4 = -1;
        while (true) {
            int n5 = ++n4;
            byte[] byArray3 = cipher.doFinal(string.substring(n5, n5 + n3).getBytes("ISO-8859-1"));
            stringArray[n++] = 1p.a(byArray3).intern();
            if ((n4 += n3) >= n2) {
                9 = new 1p(stringArray[2], 0, 1);
                1 = new 1p(stringArray[0], 1, 2);
                5 = new 1p(stringArray[1], 2, 3);
                6 = 1p.a("\u00aa", (long)-315711017505043369L, (long)l);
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
            case 0 -> 4;
            case 1 -> 58;
            case 2 -> 14;
            case 3 -> 53;
            case 4 -> 3;
            case 5 -> 0;
            case 6 -> 12;
            case 7 -> 22;
            case 8 -> 39;
            case 9 -> 25;
            case 10 -> 7;
            case 11 -> 10;
            case 12 -> 19;
            case 13 -> 27;
            case 14 -> 52;
            case 15 -> 21;
            case 16 -> 33;
            case 17 -> 23;
            case 18 -> 26;
            case 19 -> 29;
            case 20 -> 5;
            case 21 -> 38;
            case 22 -> 11;
            case 23 -> 35;
            case 24 -> 42;
            case 25 -> 15;
            case 26 -> 24;
            case 27 -> 60;
            case 28 -> 62;
            case 29 -> 48;
            case 30 -> 47;
            case 31 -> 59;
            case 32 -> 40;
            case 33 -> 50;
            case 34 -> 54;
            case 35 -> 45;
            case 36 -> 51;
            case 37 -> 37;
            case 38 -> 36;
            case 39 -> 63;
            case 40 -> 9;
            case 41 -> 28;
            case 42 -> 46;
            case 43 -> 13;
            case 44 -> 56;
            case 45 -> 43;
            case 46 -> 18;
            case 47 -> 20;
            case 48 -> 44;
            case 49 -> 61;
            case 50 -> 17;
            case 51 -> 34;
            case 52 -> 49;
            case 53 -> 31;
            case 54 -> 55;
            case 55 -> 1;
            case 56 -> 32;
            case 57 -> 30;
            case 58 -> 2;
            case 59 -> 57;
            case 60 -> 41;
            case 61 -> 6;
            case 62 -> 8;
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
        1p.c[n3] = new String(cArray);
        return n3;
    }

    private static void a() {
        Object[] objectArray = b;
        b[0] = "]\u001b>,3N@\u000e<m6\u0012\b\u000e";
        objectArray[1] = "+=\bB2D\u001b\u0003\u0015W0\u0005\u001e_]W\u007f";
        objectArray[2] = "NlQMbk~RLX`*{\u000e\u0004X/";
        objectArray[3] = "3@J\u000f\u001e 8O[@u\",L";
        objectArray[4] = "9`qV9r2o`\u0019Tr2rt";
        objectArray[5] = "\u001cwTZSE\u0017xE\u0015.]\u0004\u007fL\\";
        objectArray[6] = "\u001eR\u001aW/W\u0015]\u000b\u0018NY\u001eV\u000fB";
        objectArray[7] = "hI3g.jm\nw!I,;\u001cq0\u000e<RCegp#hBa;\"Ri\u001fc1$i*\u0002< IhcG6:qm \u0003p]";
        objectArray[8] = "\u0006n(S{\u0015\u0003:!it{V)m\u0018-\u0006\u000b1\u007f\u000e";
        objectArray[9] = "\u000bQC 4\n\u000e\u0005J\u001a4d\u000bQC 4\n\u000e\u0005J";
        objectArray[10] = "xNg5mh}\u001an\u000fe\u0006xNg5mh}\u001an";
        objectArray[11] = "*`!\u0019\u0017\b/4(#\u001bf*`!\u0019\u0017\b/4(";
        Object[] objectArray2 = objectArray;
        objectArray[12] = "K\u0005=\u0018\u0002pNQ4\"\u000e\u001e\u001bBxSTcFZjE3";
    }

    private static Class b(long l, long l2) {
        Object object;
        Class<?> clazz;
        block2: {
            clazz = null;
            int n = 1p.a(l, l2);
            object = b[n];
            try {
                if (!(object instanceof String)) break block2;
                1p.b[n] = clazz = Class.forName(c[n]);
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
        Field field = 1p.a(clazz, string, clazz2);
        if (field != null) {
            return field;
        }
        Class<?>[] classArray = clazz.getInterfaces();
        if (classArray != null) {
            for (int i = 0; i < classArray.length; ++i) {
                field = 1p.b(classArray[i], string, clazz2);
                if (field == null) continue;
                return field;
            }
        }
        return null;
    }

    private static Field c(long l, long l2) {
        int n = 1p.a(l, l2);
        Object object = b[n];
        if (object instanceof String) {
            String string = c[n];
            int n2 = string.indexOf(8);
            Class clazz = 1p.b(Long.parseLong(string.substring(0, n2), 36), 0L);
            int n3 = string.indexOf(8, ++n2);
            String string2 = string.substring(n2, n3);
            Class clazz2 = 1p.b(Long.parseLong(string.substring(++n3), 36), 0L);
            Class clazz3 = clazz;
            while (true) {
                Field field;
                if ((field = 1p.a(clazz3, string2, clazz2)) != null) {
                    1p.b[n] = field;
                    return field;
                }
                Class<?>[] classArray = clazz3.getInterfaces();
                if (classArray != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        field = 1p.b(classArray[i], string2, clazz2);
                        if (field == null) continue;
                        1p.b[n] = field;
                        return field;
                    }
                }
                if (clazz3.getName().equals("java.lang.Object")) break;
                if ((clazz3 = clazz3.getSuperclass()) != null) continue;
                clazz3 = 1p.b(423199008855267L, 0L);
            }
            StringBuffer stringBuffer = new StringBuffer();
            stringBuffer.append("NoSuchFieldException in ").append(clazz.getName()).append(' ').append(clazz2.getName()).append(' ').append(string2);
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
        int n = 1p.a(l, l2);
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
                clazz3 = 1p.b(Long.parseLong(string2.substring(0, n3), 36), 0L);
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
                    clazz2 = 1p.b(Long.parseLong(string2.substring(n6, n7), 36), 0L);
                    if (i < n2) {
                        classArray2[i] = clazz2;
                    }
                    n6 = n7 + 1;
                }
                clazz = clazz3;
                do {
                    if ((classArray = 1p.a(clazz, string, clazz2, n2, classArray2)) != null) {
                        1p.b[n] = classArray;
                        return classArray;
                    }
                    if (clazz.getName().equals("java.lang.Object")) break block10;
                } while ((clazz = clazz.getSuperclass()) != null);
                clazz = 1p.b(423199008855267L, 0L);
            }
            clazz = clazz3;
            while (true) {
                if ((classArray = clazz.getInterfaces()) != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        Method method = 1p.b(classArray[i], string, clazz2, n2, classArray2);
                        if (method == null) continue;
                        1p.b[n] = method;
                        return method;
                    }
                }
                if (clazz.getName().equals("java.lang.Object")) break;
                if ((clazz = clazz.getSuperclass()) != null) continue;
                clazz = 1p.b(423199008855267L, 0L);
            }
            StringBuffer stringBuffer = new StringBuffer();
            stringBuffer.append("NoSuchMethodException in ").append(clazz3.getName()).append(' ').append(clazz2.getName()).append(' ').append(string).append('(');
            int n8 = 0;
            while (n8 < n2) {
                stringBuffer.append(classArray2[n8].getName());
                if (++n8 >= n2) continue;
                stringBuffer.append(", ");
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
            if (c == '\u00a2' || c == '\u00d0' || c == 't' || c == 'n') {
                field = 1p.c(l, l2);
                Class<?> clazz = field.getDeclaringClass();
                String string2 = field.getName();
                Class<?> clazz2 = field.getType();
                methodHandle = c == '\u00a2' ? lookup.findGetter(clazz, string2, clazz2) : (c == '\u00d0' ? lookup.findSetter(clazz, string2, clazz2) : (c == 't' ? lookup.findStaticGetter(clazz, string2, clazz2) : lookup.findStaticSetter(clazz, string2, clazz2)));
            } else {
                method = 1p.d(l, l2);
                Class<?> clazz = method.getDeclaringClass();
                String string3 = method.getName();
                MethodType methodType2 = MethodType.methodType(method.getReturnType(), method.getParameterTypes());
                methodHandle = c == '\u00e2' ? lookup.findVirtual(clazz, string3, methodType2) : (c == '\u00aa' ? lookup.findStatic(clazz, string3, methodType2) : lookup.findSpecial(clazz, string3, methodType2, clazz));
            }
            return MethodHandles.dropArguments(methodHandle, methodType.parameterCount() - 2, new Class[]{Long.TYPE, Long.TYPE});
        }
        catch (Exception exception) {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append(exception.getClass().getName()).append(" : ").append(field != null ? field.toString() : (method != null ? method.toString() : " null ")).append(" : ").append(exception.toString());
            throw new RuntimeException(stringBuilder.toString());
        }
    }

    private static Object a(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, MethodType methodType, Object[] objectArray) {
        int n = objectArray.length - 2;
        long l = (Long)objectArray[n];
        long l2 = (Long)objectArray[++n];
        MethodHandle methodHandle = 1p.a(lookup, mutableCallSite, string, methodType, l, l2);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(methodHandle, methodType));
        return methodHandle.asSpreader(Object[].class, objectArray.length).invoke(objectArray);
    }

    private static CallSite a(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        try {
            mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(cfr_ldc_0().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string, methodType), methodType));
        }
        catch (Exception exception) {
            throw new RuntimeException("dev/krypton/1p" + " : " + string + " : " + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle cfr_ldc_0() {
        try {
            return MethodHandles.lookup().findStatic(1p.class, "a", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;[Ljava/lang/Object;)Ljava/lang/Object;", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }
}

