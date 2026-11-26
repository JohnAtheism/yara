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
import net.minecraft.class_1799;
import net.minecraft.class_1935;

/*
 * Illegal identifiers - consider using --renameillegalidents true
 * Uses jvm11+ dynamic constants - pseudocode provided - see https://www.benf.org/other/cfr/dynamic-constants.html
 */
public class 57
extends Enum {
    public static final 57 4;
    public static final 57 8;
    public static final 57 9;
    final String 2;
    final String 3;
    final class_1799 7;
    private static final 57[] 6;
    private static final long a;
    private static final Object[] b;
    private static final String[] c;

    public static 57[] values() {
        long l = a ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 57.class, 22130));
        return (57[])((Enum)((Object)57.a("K", (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 57.class, 22131)), (long)l))).clone();
    }

    public static 57 valueOf(String string) {
        long l = a ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 57.class, 22132));
        return (57)((Object)57.a("\u00f4", 57.class, (Object)string, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 57.class, 22133)), (long)l));
    }

    /*
     * WARNING - Possible parameter corruption
     * WARNING - void declaration
     */
    private 57(class_1799 class_17992) {
        void var5_3;
        void var4_2;
        void var2_-1;
        void var1_-1;
        this.2 = class_17992;
        this.3 = var4_2;
        this.7 = var5_3;
    }

    private static 57[] 4() {
        long l = a ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 57.class, 22134));
        return new 57[]{57.a("K", (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 57.class, 22135)), (long)l), 57.a("K", (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 57.class, 22136)), (long)l), 57.a("K", (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 57.class, 22137)), (long)l)};
    }

    /*
     * Unable to fully structure code
     */
    static {
        block11: {
            block10: {
                a.b804821ee8d998c32.a.init(57.class, 176);
                57.a = d.a(-9114835156986266958L, 6609495761534490447L, MethodHandles.lookup().lookupClass()).a(96915547624239L);
                var9 = 57.a ^ 55704868047503L;
                57.b = new Object[18];
                57.c = new String[18];
                57.a();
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
                var0_3 = new String[9];
                var6_4 = 0;
                var5_5 = "\u00a0\u00d5\u001b\u00d2\u00a0*}S\u000f\u00b3\u001f\u0087\u0006}\u0097\u0081\u0010(\u00d7t\u00b8\u00f7\u00f3h\u00bdT\u0083\u00df\u0082\u00bb\u00f2[\f\u0010\u00a84A\u009d\u00e2\u0002\u00b4>\bS\u00a5Xr\u00b2\u00fc\u001a\b \u00990\u0088\u00e6`\u0085i\b\u00bf\u00a2\u0094\u00c9\u00a3\u00b2\u00f5M\u0010\u00f2?n\u0019\u00dd!\u0094\u00ba\u001d\u00f2\u0085\u00aeO\u009f\u00e1\u0002\b\u00c0A\u00e9\u0006V\u00fdW\u00af";
                var7_6 = "\u00a0\u00d5\u001b\u00d2\u00a0*}S\u000f\u00b3\u001f\u0087\u0006}\u0097\u0081\u0010(\u00d7t\u00b8\u00f7\u00f3h\u00bdT\u0083\u00df\u0082\u00bb\u00f2[\f\u0010\u00a84A\u009d\u00e2\u0002\u00b4>\bS\u00a5Xr\u00b2\u00fc\u001a\b \u00990\u0088\u00e6`\u0085i\b\u00bf\u00a2\u0094\u00c9\u00a3\u00b2\u00f5M\u0010\u00f2?n\u0019\u00dd!\u0094\u00ba\u001d\u00f2\u0085\u00aeO\u009f\u00e1\u0002\b\u00c0A\u00e9\u0006V\u00fdW\u00af".length();
                var4_7 = 16;
                var3_8 = -1;
lbl23:
                // 2 sources

                while (true) {
                    v3 = ++var3_8;
                    v4 = var5_5.substring(v3, v3 + var4_7);
                    v5 = -1;
                    break block10;
                    break;
                }
lbl28:
                // 1 sources

                while (true) {
                    var0_3[var6_4++] = 57.a(var8_9).intern();
                    if ((var3_8 += var4_7) < var7_6) {
                        var4_7 = var5_5.charAt(var3_8);
                        ** continue;
                    }
                    var5_5 = "y\u00ee\u00b4Kp\u001b\u008f\u009f\u0010\u0086>=\u00c6A\u00ed\u0018\u00e0,\u008e?_\u00de\u000e\b-";
                    var7_6 = "y\u00ee\u00b4Kp\u001b\u008f\u009f\u0010\u0086>=\u00c6A\u00ed\u0018\u00e0,\u008e?_\u00de\u000e\b-".length();
                    var4_7 = 8;
                    var3_8 = -1;
lbl37:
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
lbl42:
                // 1 sources

                while (true) {
                    var0_3[var6_4++] = 57.a(var8_9).intern();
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
lbl54:
                // 1 sources

                ** continue;
            }
        }
        57.4 = new 57(var0_3[4], 0, var0_3[8], var0_3[5], new class_1799((class_1935)57.a("K", (long)-7833065837676951964L, (long)var9)));
        57.8 = new 57(var0_3[7], 1, var0_3[6], var0_3[1], new class_1799((class_1935)57.a("K", (long)-7833244738235054373L, (long)var9)));
        57.9 = new 57(var0_3[3], 2, var0_3[2], var0_3[0], new class_1799((class_1935)57.a("K", (long)-7833184603302965024L, (long)var9)));
        57.6 = 57.a("\u00f4", (long)-7832960762311939760L, (long)var9);
    }

    private static String a(byte[] byArray) {
        int n = 0;
        int n2 = byArray.length;
        char[] cArray = new char[n2];
        for (int i = 0; i < n2; ++i) {
            char c;
            int n3 = ( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 57.class, 2455)) & byArray[i];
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
            case 1 -> 58;
            case 2 -> 33;
            case 3 -> 23;
            case 4 -> 49;
            case 5 -> 37;
            case 6 -> 57;
            case 7 -> 36;
            case 8 -> 32;
            case 9 -> 61;
            case 10 -> 56;
            case 11 -> 50;
            case 12 -> 29;
            case 13 -> 7;
            case 14 -> 39;
            case 15 -> 5;
            case 16 -> 45;
            case 17 -> 42;
            case 18 -> 22;
            case 19 -> 43;
            case 20 -> 28;
            case 21 -> 26;
            case 22 -> 9;
            case 23 -> 41;
            case 24 -> 13;
            case 25 -> 35;
            case 26 -> 47;
            case 27 -> 52;
            case 28 -> 8;
            case 29 -> 4;
            case 30 -> 48;
            case 31 -> 62;
            case 32 -> 53;
            case 33 -> 24;
            case 34 -> 1;
            case 35 -> 60;
            case 36 -> 63;
            case 37 -> 54;
            case 38 -> 21;
            case 39 -> 20;
            case 40 -> 6;
            case 41 -> 59;
            case 42 -> 19;
            case 43 -> 27;
            case 44 -> 30;
            case 45 -> 14;
            case 46 -> 31;
            case 47 -> 10;
            case 48 -> 17;
            case 49 -> 18;
            case 50 -> 3;
            case 51 -> 40;
            case 52 -> 46;
            case 53 -> 16;
            case 54 -> 0;
            case 55 -> 34;
            case 56 -> 12;
            case 57 -> 44;
            case 58 -> 11;
            case 59 -> 2;
            case 60 -> 15;
            case 61 -> 51;
            case 62 -> 55;
            default -> 38;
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
        57.c[n3] = new String(cArray);
        return n3;
    }

    private static void a() {
        Object[] objectArray = b;
        b[0] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 57.class, 12987);
        objectArray[1] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 57.class, 12988);
        objectArray[2] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 57.class, 12989);
        objectArray[3] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 57.class, 12990);
        objectArray[4] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 57.class, 12991);
        objectArray[5] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 57.class, 12992);
        objectArray[6] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 57.class, 12993);
        objectArray[7] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 57.class, 12994);
        objectArray[8] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 57.class, 12995);
        objectArray[9] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 57.class, 12996);
        objectArray[10] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 57.class, 12997);
        objectArray[11] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 57.class, 12998);
        objectArray[12] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 57.class, 12999);
        objectArray[13] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 57.class, 13000);
        objectArray[14] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 57.class, 13001);
        objectArray[15] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 57.class, 13002);
        objectArray[16] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 57.class, 13003);
        Object[] objectArray2 = objectArray;
        objectArray[17] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 57.class, 13004);
    }

    private static native Class b(long var0, long var2);

    private static native Field a(Class var0, String var1, Class var2);

    private static native Field b(Class var0, String var1, Class var2);

    private static Field c(long l, long l2) {
        int n = 57.a(l, l2);
        Object object = b[n];
        if (object instanceof String) {
            String string = c[n];
            int n2 = string.indexOf(8);
            Class clazz = 57.b(Long.parseLong(string.substring(0, n2), 36), 0L);
            int n3 = string.indexOf(8, ++n2);
            String string2 = string.substring(n2, n3);
            Class clazz2 = 57.b(Long.parseLong(string.substring(++n3), 36), 0L);
            Class clazz3 = clazz;
            while (true) {
                Field field;
                if ((field = 57.a(clazz3, string2, clazz2)) != null) {
                    57.b[n] = field;
                    return field;
                }
                Class<?>[] classArray = clazz3.getInterfaces();
                if (classArray != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        field = 57.b(classArray[i], string2, clazz2);
                        if (field == null) continue;
                        57.b[n] = field;
                        return field;
                    }
                }
                if (clazz3.getName().equals( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 57.class, 13005))) break;
                if ((clazz3 = clazz3.getSuperclass()) != null) continue;
                clazz3 = 57.b( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 57.class, 22138), 0L);
            }
            StringBuffer stringBuffer = new StringBuffer();
            stringBuffer.append( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 57.class, 13006)).append(clazz.getName()).append(' ').append(clazz2.getName()).append(' ').append(string2);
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
        Method method = 57.a(clazz, string, clazz2, n, classArray);
        if (method != null) {
            return method;
        }
        Class<?>[] classArray2 = clazz.getInterfaces();
        if (classArray2 != null) {
            for (int i = 0; i < classArray2.length; ++i) {
                method = 57.b(classArray2[i], string, clazz2, n, classArray);
                if (method == null) continue;
                return method;
            }
        }
        return null;
    }

    private static Method d(long l, long l2) {
        int n = 57.a(l, l2);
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
                clazz3 = 57.b(Long.parseLong(string2.substring(0, n3), 36), 0L);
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
                    clazz2 = 57.b(Long.parseLong(string2.substring(n6, n7), 36), 0L);
                    if (i < n2) {
                        classArray2[i] = clazz2;
                    }
                    n6 = n7 + 1;
                }
                clazz = clazz3;
                do {
                    if ((classArray = 57.a(clazz, string, clazz2, n2, classArray2)) != null) {
                        57.b[n] = classArray;
                        return classArray;
                    }
                    if (clazz.getName().equals( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 57.class, 13007))) break block10;
                } while ((clazz = clazz.getSuperclass()) != null);
                clazz = 57.b( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 57.class, 22139), 0L);
            }
            clazz = clazz3;
            while (true) {
                if ((classArray = clazz.getInterfaces()) != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        Method method = 57.b(classArray[i], string, clazz2, n2, classArray2);
                        if (method == null) continue;
                        57.b[n] = method;
                        return method;
                    }
                }
                if (clazz.getName().equals( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 57.class, 13008))) break;
                if ((clazz = clazz.getSuperclass()) != null) continue;
                clazz = 57.b( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 57.class, 22140), 0L);
            }
            StringBuffer stringBuffer = new StringBuffer();
            stringBuffer.append( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 57.class, 13009)).append(clazz3.getName()).append(' ').append(clazz2.getName()).append(' ').append(string).append('(');
            int n8 = 0;
            while (n8 < n2) {
                stringBuffer.append(classArray2[n8].getName());
                if (++n8 >= n2) continue;
                stringBuffer.append( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 57.class, 13010));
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
            if (c == '\u00dc' || c == '\u00a3' || c == 'K' || c == 'X') {
                field = 57.c(l, l2);
                Class<?> clazz = field.getDeclaringClass();
                String string2 = field.getName();
                Class<?> clazz2 = field.getType();
                methodHandle = c == '\u00dc' ? lookup.findGetter(clazz, string2, clazz2) : (c == '\u00a3' ? lookup.findSetter(clazz, string2, clazz2) : (c == 'K' ? lookup.findStaticGetter(clazz, string2, clazz2) : lookup.findStaticSetter(clazz, string2, clazz2)));
            } else {
                method = 57.d(l, l2);
                Class<?> clazz = method.getDeclaringClass();
                String string3 = method.getName();
                MethodType methodType2 = MethodType.methodType(method.getReturnType(), method.getParameterTypes());
                methodHandle = c == 'g' ? lookup.findVirtual(clazz, string3, methodType2) : (c == '\u00f4' ? lookup.findStatic(clazz, string3, methodType2) : lookup.findSpecial(clazz, string3, methodType2, clazz));
            }
            return MethodHandles.dropArguments(methodHandle, methodType.parameterCount() - 2, new Class[]{Long.TYPE, Long.TYPE});
        }
        catch (Exception exception) {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append(exception.getClass().getName()).append( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 57.class, 13011)).append(field != null ? field.toString() : (method != null ? method.toString() : ( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 57.class, 13012)))).append( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 57.class, 13013)).append(exception.toString());
            throw new RuntimeException(stringBuilder.toString());
        }
    }

    private static Object a(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, MethodType methodType, Object[] objectArray) {
        int n = objectArray.length - 2;
        long l = (Long)objectArray[n];
        long l2 = (Long)objectArray[++n];
        MethodHandle methodHandle = 57.a(lookup, mutableCallSite, string, methodType, l, l2);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(methodHandle, methodType));
        return methodHandle.asSpreader(Object[].class, objectArray.length).invoke(objectArray);
    }

    private static CallSite a(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        try {
            mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(cfr_ldc_0().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string, methodType), methodType));
        }
        catch (Exception exception) {
            throw new RuntimeException(( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 57.class, 13014)) + ( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 57.class, 13015)) + string + ( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 57.class, 13016)) + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle cfr_ldc_0() {
        try {
            return MethodHandles.lookup().findStatic(57.class, "a", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;[Ljava/lang/Object;)Ljava/lang/Object;", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }
}

