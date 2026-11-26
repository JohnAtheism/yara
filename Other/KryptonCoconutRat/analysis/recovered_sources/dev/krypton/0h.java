/*
 * Decompiled with CFR 0.152.
 */
package dev.krypton;

import com.mojang.blaze3d.vertex.VertexFormat;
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
 * Uses jvm11+ dynamic constants - pseudocode provided - see https://www.benf.org/other/cfr/dynamic-constants.html
 * Illegal identifiers - consider using --renameillegalidents true
 */
public abstract class 0h {
    public static final VertexFormat 5;
    public static final VertexFormat 0;
    public static final VertexFormat 4;
    public static final VertexFormat 8;
    public static final VertexFormat 2;
    private static final Object[] a;
    private static final String[] b;

    private 0h() {
    }

    /*
     * Unable to fully structure code
     */
    static {
        block11: {
            block10: {
                var9 = d.a(5105646686654403260L, -6581073128305951014L, MethodHandles.lookup().lookupClass()).a(120026236960193L) ^ 84957880184966L;
                0h.a = new Object[17];
                0h.b = new String[17];
                0h.a();
                var1_1 = Cipher.getInstance("DES/CBC/PKCS5Padding");
                v0 = SecretKeyFactory.getInstance("DES");
                v1 = new byte[8];
                v2 = v1;
                v1[0] = (byte)(var9 >>> 56);
                for (var2_2 = 1; var2_2 < 8; ++var2_2) {
                    v2 = v2;
                    v2[var2_2] = (byte)(var9 << var2_2 * 8 >>> 56);
                }
                var1_1.init(2, (Key)v0.generateSecret(new DESKeySpec(v2)), new IvParameterSpec(new byte[8]));
                var0_3 = new String[10];
                var6_4 = 0;
                var5_5 = "vp\u0096v\u00c2Z\u0001\u008c\b\t\u00c9\u00ba?\n{\u00d5\u00ef\b\t\u00c9\u00ba?\n{\u00d5\u00ef\u0010\u00ab\u00fe\u009e\u0096>F\u00e5\u00a80\u00ce \nG\u00fb-\u00fc\b\u00bd`\u0083\u0081\u0010`#j\b}b\u0002\u0000\u00ebAy\u008b\b,\u0093\u0012\u0090\u00a5Q\u0091\u00bb\bvp\u0096v\u00c2Z\u0001\u008c";
                var7_6 = "vp\u0096v\u00c2Z\u0001\u008c\b\t\u00c9\u00ba?\n{\u00d5\u00ef\b\t\u00c9\u00ba?\n{\u00d5\u00ef\u0010\u00ab\u00fe\u009e\u0096>F\u00e5\u00a80\u00ce \nG\u00fb-\u00fc\b\u00bd`\u0083\u0081\u0010`#j\b}b\u0002\u0000\u00ebAy\u008b\b,\u0093\u0012\u0090\u00a5Q\u0091\u00bb\bvp\u0096v\u00c2Z\u0001\u008c".length();
                var4_7 = 8;
                var3_8 = -1;
lbl21:
                // 2 sources

                while (true) {
                    v3 = ++var3_8;
                    v4 = var5_5.substring(v3, v3 + var4_7);
                    v5 = -1;
                    break block10;
                    break;
                }
lbl26:
                // 1 sources

                while (true) {
                    var0_3[var6_4++] = 0h.a(var8_9).intern();
                    if ((var3_8 += var4_7) < var7_6) {
                        var4_7 = var5_5.charAt(var3_8);
                        ** continue;
                    }
                    var5_5 = "\u00ab\u00fe\u009e\u0096>F\u00e5\u00a80\u00ce \nG\u00fb-\u00fc\b\u0096\u009c\u00a9\u00e2\u00b2\u00d4\u00c8o";
                    var7_6 = "\u00ab\u00fe\u009e\u0096>F\u00e5\u00a80\u00ce \nG\u00fb-\u00fc\b\u0096\u009c\u00a9\u00e2\u00b2\u00d4\u00c8o".length();
                    var4_7 = 16;
                    var3_8 = -1;
lbl35:
                    // 2 sources

                    while (true) {
                        v6 = ++var3_8;
                        v4 = var5_5.substring(v6, v6 + var4_7);
                        v5 = 0;
                        break block10;
                        break;
                    }
                    break;
                }
lbl40:
                // 1 sources

                while (true) {
                    var0_3[var6_4++] = 0h.a(var8_9).intern();
                    if ((var3_8 += var4_7) < var7_6) {
                        var4_7 = var5_5.charAt(var3_8);
                        ** continue;
                    }
                    break block11;
                    break;
                }
            }
            var8_9 = var1_1.doFinal(v4.getBytes("ISO-8859-1"));
            switch (v5) {
                default: {
                    ** continue;
                }
                ** case 0:
lbl52:
                // 1 sources

                ** continue;
            }
        }
        0h.5 = 0h.a("\u00fc", (Object)0h.a("\u00fc", (Object)0h.a("\u00aa", (long)4384370176722959256L, (long)var9), (Object)var0_3[3], (Object)0h.a("k", (long)4385082744860303568L, (long)var9), (long)4384312439588046561L, (long)var9), (long)4384580038733332854L, (long)var9);
        0h.0 = 0h.a("\u00fc", (Object)0h.a("\u00fc", (Object)0h.a("\u00fc", (Object)0h.a("\u00aa", (long)4384370176722959256L, (long)var9), (Object)var0_3[8], (Object)0h.a("k", (long)4385082744860303568L, (long)var9), (long)4384312439588046561L, (long)var9), (Object)var0_3[7], (Object)0h.a("k", (long)4384741173606823684L, (long)var9), (long)4384312439588046561L, (long)var9), (long)4384580038733332854L, (long)var9);
        0h.4 = 0h.a("\u00fc", (Object)0h.a("\u00fc", (Object)0h.a("\u00fc", (Object)0h.a("\u00fc", (Object)0h.a("\u00aa", (long)4384370176722959256L, (long)var9), (Object)var0_3[8], (Object)0h.a("k", (long)4385082744860303568L, (long)var9), (long)4384312439588046561L, (long)var9), (Object)var0_3[2], (Object)0h.a("k", (long)4384502668884986930L, (long)var9), (long)4384312439588046561L, (long)var9), (Object)var0_3[0], (Object)0h.a("k", (long)4384741173606823684L, (long)var9), (long)4384312439588046561L, (long)var9), (long)4384580038733332854L, (long)var9);
        0h.8 = 0h.a("\u00fc", (Object)0h.a("\u00fc", (Object)0h.a("\u00fc", (Object)0h.a("\u00fc", (Object)0h.a("\u00fc", (Object)0h.a("\u00fc", (Object)0h.a("\u00aa", (long)4384370176722959256L, (long)var9), (Object)var0_3[8], (Object)0h.a("k", (long)4385082744860303568L, (long)var9), (long)4384312439588046561L, (long)var9), (Object)var0_3[4], (Object)0h.a("k", (long)4384413414639771954L, (long)var9), (long)4384312439588046561L, (long)var9), (Object)var0_3[6], (Object)0h.a("k", (long)4386236047168846088L, (long)var9), (long)4384312439588046561L, (long)var9), (Object)var0_3[5], (Object)0h.a("k", (long)4384760399266447284L, (long)var9), (long)4384312439588046561L, (long)var9), (Object)var0_3[9], (Object)0h.a("k", (long)4384648468754488508L, (long)var9), (long)4384312439588046561L, (long)var9), (long)4384580038733332854L, (long)var9);
        0h.2 = 0h.a("\u00fc", (Object)0h.a("\u00fc", (Object)0h.a("\u00fc", (Object)0h.a("\u00fc", (Object)0h.a("\u00aa", (long)4384370176722959256L, (long)var9), (Object)var0_3[8], (Object)0h.a("k", (long)4385012052215227598L, (long)var9), (long)4384312439588046561L, (long)var9), (Object)var0_3[1], (Object)0h.a("k", (long)4384502668884986930L, (long)var9), (long)4384312439588046561L, (long)var9), (Object)var0_3[0], (Object)0h.a("k", (long)4384741173606823684L, (long)var9), (long)4384312439588046561L, (long)var9), (long)4384580038733332854L, (long)var9);
    }

    private static String a(byte[] byArray) {
        int n = 0;
        int n2 = byArray.length;
        char[] cArray = new char[n2];
        for (int i = 0; i < n2; ++i) {
            char c;
            int n3 = ( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 0h.class, 202)) & byArray[i];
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
        if (b[n3] != null) {
            return n3;
        }
        Object object = a[n3];
        if (!(object instanceof String)) {
            return n3;
        }
        int n4 = 0;
        n4 = switch ((int)(l >>> 42 & 0x3FL)) {
            case 0 -> 44;
            case 1 -> 12;
            case 2 -> 61;
            case 3 -> 46;
            case 4 -> 35;
            case 5 -> 0;
            case 6 -> 32;
            case 7 -> 53;
            case 8 -> 42;
            case 9 -> 21;
            case 10 -> 31;
            case 11 -> 17;
            case 12 -> 23;
            case 13 -> 6;
            case 14 -> 34;
            case 15 -> 19;
            case 16 -> 18;
            case 17 -> 36;
            case 18 -> 26;
            case 19 -> 58;
            case 20 -> 41;
            case 21 -> 59;
            case 22 -> 5;
            case 23 -> 13;
            case 24 -> 63;
            case 25 -> 37;
            case 26 -> 49;
            case 27 -> 38;
            case 28 -> 62;
            case 29 -> 16;
            case 30 -> 14;
            case 31 -> 43;
            case 32 -> 20;
            case 33 -> 7;
            case 34 -> 33;
            case 35 -> 22;
            case 36 -> 52;
            case 37 -> 11;
            case 38 -> 47;
            case 39 -> 8;
            case 40 -> 10;
            case 41 -> 40;
            case 42 -> 2;
            case 43 -> 54;
            case 44 -> 28;
            case 45 -> 25;
            case 46 -> 39;
            case 47 -> 3;
            case 48 -> 55;
            case 49 -> 51;
            case 50 -> 4;
            case 51 -> 60;
            case 52 -> 30;
            case 53 -> 56;
            case 54 -> 45;
            case 55 -> 15;
            case 56 -> 24;
            case 57 -> 48;
            case 58 -> 27;
            case 59 -> 1;
            case 60 -> 29;
            case 61 -> 57;
            case 62 -> 9;
            default -> 50;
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
        0h.b[n3] = new String(cArray);
        return n3;
    }

    private static void a() {
        Object[] objectArray = a;
        a[0] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 0h.class, 1062);
        objectArray[1] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 0h.class, 1063);
        objectArray[2] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 0h.class, 1064);
        objectArray[3] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 0h.class, 1065);
        objectArray[4] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 0h.class, 1066);
        objectArray[5] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 0h.class, 1067);
        objectArray[6] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 0h.class, 1068);
        objectArray[7] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 0h.class, 1069);
        objectArray[8] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 0h.class, 1070);
        objectArray[9] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 0h.class, 1071);
        objectArray[10] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 0h.class, 1072);
        objectArray[11] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 0h.class, 1073);
        objectArray[12] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 0h.class, 1074);
        objectArray[13] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 0h.class, 1075);
        objectArray[14] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 0h.class, 1076);
        objectArray[15] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 0h.class, 1077);
        Object[] objectArray2 = objectArray;
        objectArray[16] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 0h.class, 1078);
    }

    private static Class b(long l, long l2) {
        Object object;
        Class<?> clazz;
        block2: {
            clazz = null;
            int n = 0h.a(l, l2);
            object = a[n];
            try {
                if (!(object instanceof String)) break block2;
                0h.a[n] = clazz = Class.forName(b[n]);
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
        Field field = 0h.a(clazz, string, clazz2);
        if (field != null) {
            return field;
        }
        Class<?>[] classArray = clazz.getInterfaces();
        if (classArray != null) {
            for (int i = 0; i < classArray.length; ++i) {
                field = 0h.b(classArray[i], string, clazz2);
                if (field == null) continue;
                return field;
            }
        }
        return null;
    }

    private static Field c(long l, long l2) {
        int n = 0h.a(l, l2);
        Object object = a[n];
        if (object instanceof String) {
            String string = b[n];
            int n2 = string.indexOf(8);
            Class clazz = 0h.b(Long.parseLong(string.substring(0, n2), 36), 0L);
            int n3 = string.indexOf(8, ++n2);
            String string2 = string.substring(n2, n3);
            Class clazz2 = 0h.b(Long.parseLong(string.substring(++n3), 36), 0L);
            Class clazz3 = clazz;
            while (true) {
                Field field;
                if ((field = 0h.a(clazz3, string2, clazz2)) != null) {
                    0h.a[n] = field;
                    return field;
                }
                Class<?>[] classArray = clazz3.getInterfaces();
                if (classArray != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        field = 0h.b(classArray[i], string2, clazz2);
                        if (field == null) continue;
                        0h.a[n] = field;
                        return field;
                    }
                }
                if (clazz3.getName().equals( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 0h.class, 1079))) break;
                if ((clazz3 = clazz3.getSuperclass()) != null) continue;
                clazz3 = 0h.b( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 0h.class, 1217), 0L);
            }
            StringBuffer stringBuffer = new StringBuffer();
            stringBuffer.append( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 0h.class, 1080)).append(clazz.getName()).append(' ').append(clazz2.getName()).append(' ').append(string2);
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
        Method method = 0h.a(clazz, string, clazz2, n, classArray);
        if (method != null) {
            return method;
        }
        Class<?>[] classArray2 = clazz.getInterfaces();
        if (classArray2 != null) {
            for (int i = 0; i < classArray2.length; ++i) {
                method = 0h.b(classArray2[i], string, clazz2, n, classArray);
                if (method == null) continue;
                return method;
            }
        }
        return null;
    }

    private static Method d(long l, long l2) {
        int n = 0h.a(l, l2);
        Object object = a[n];
        if (object instanceof String) {
            Class<?>[] classArray;
            Class clazz;
            Class clazz2;
            Class[] classArray2;
            int n2;
            String string;
            Class clazz3;
            block10: {
                String string2 = b[n];
                int n3 = string2.indexOf(8);
                clazz3 = 0h.b(Long.parseLong(string2.substring(0, n3), 36), 0L);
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
                    clazz2 = 0h.b(Long.parseLong(string2.substring(n6, n7), 36), 0L);
                    if (i < n2) {
                        classArray2[i] = clazz2;
                    }
                    n6 = n7 + 1;
                }
                clazz = clazz3;
                do {
                    if ((classArray = 0h.a(clazz, string, clazz2, n2, classArray2)) != null) {
                        0h.a[n] = classArray;
                        return classArray;
                    }
                    if (clazz.getName().equals( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 0h.class, 1081))) break block10;
                } while ((clazz = clazz.getSuperclass()) != null);
                clazz = 0h.b( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 0h.class, 1218), 0L);
            }
            clazz = clazz3;
            while (true) {
                if ((classArray = clazz.getInterfaces()) != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        Method method = 0h.b(classArray[i], string, clazz2, n2, classArray2);
                        if (method == null) continue;
                        0h.a[n] = method;
                        return method;
                    }
                }
                if (clazz.getName().equals( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 0h.class, 1082))) break;
                if ((clazz = clazz.getSuperclass()) != null) continue;
                clazz = 0h.b( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 0h.class, 1219), 0L);
            }
            StringBuffer stringBuffer = new StringBuffer();
            stringBuffer.append( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 0h.class, 1083)).append(clazz3.getName()).append(' ').append(clazz2.getName()).append(' ').append(string).append('(');
            int n8 = 0;
            while (n8 < n2) {
                stringBuffer.append(classArray2[n8].getName());
                if (++n8 >= n2) continue;
                stringBuffer.append( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 0h.class, 1084));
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
            if (c == 'R' || c == '\u00a5' || c == 'k' || c == '\u00b5') {
                field = 0h.c(l, l2);
                Class<?> clazz = field.getDeclaringClass();
                String string2 = field.getName();
                Class<?> clazz2 = field.getType();
                methodHandle = c == 'R' ? lookup.findGetter(clazz, string2, clazz2) : (c == '\u00a5' ? lookup.findSetter(clazz, string2, clazz2) : (c == 'k' ? lookup.findStaticGetter(clazz, string2, clazz2) : lookup.findStaticSetter(clazz, string2, clazz2)));
            } else {
                method = 0h.d(l, l2);
                Class<?> clazz = method.getDeclaringClass();
                String string3 = method.getName();
                MethodType methodType2 = MethodType.methodType(method.getReturnType(), method.getParameterTypes());
                methodHandle = c == '\u00fc' ? lookup.findVirtual(clazz, string3, methodType2) : (c == '\u00aa' ? lookup.findStatic(clazz, string3, methodType2) : lookup.findSpecial(clazz, string3, methodType2, clazz));
            }
            return MethodHandles.dropArguments(methodHandle, methodType.parameterCount() - 2, new Class[]{Long.TYPE, Long.TYPE});
        }
        catch (Exception exception) {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append(exception.getClass().getName()).append( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 0h.class, 1085)).append(field != null ? field.toString() : (method != null ? method.toString() : ( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 0h.class, 1086)))).append( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 0h.class, 1087)).append(exception.toString());
            throw new RuntimeException(stringBuilder.toString());
        }
    }

    private static Object a(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, MethodType methodType, Object[] objectArray) {
        int n = objectArray.length - 2;
        long l = (Long)objectArray[n];
        long l2 = (Long)objectArray[++n];
        MethodHandle methodHandle = 0h.a(lookup, mutableCallSite, string, methodType, l, l2);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(methodHandle, methodType));
        return methodHandle.asSpreader(Object[].class, objectArray.length).invoke(objectArray);
    }

    private static CallSite a(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        try {
            mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(cfr_ldc_0().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string, methodType), methodType));
        }
        catch (Exception exception) {
            throw new RuntimeException(( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 0h.class, 1088)) + ( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 0h.class, 1089)) + string + ( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 0h.class, 1090)) + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle cfr_ldc_0() {
        try {
            return MethodHandles.lookup().findStatic(0h.class, "a", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;[Ljava/lang/Object;)Ljava/lang/Object;", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }
}

