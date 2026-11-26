/*
 * Decompiled with CFR 0.152.
 */
package dev.krypton;

import dev.krypton.2Q;
import dev.krypton.6h;
import dev.krypton.7G;
import dev.krypton.Constants;
import dev.krypton.d;
import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodHandles;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import net.minecraft.class_1268;
import net.minecraft.class_1657;
import net.minecraft.class_243;
import net.minecraft.class_2824;
import net.minecraft.class_3966;

/*
 * Uses jvm11+ dynamic constants - pseudocode provided - see https://www.benf.org/other/cfr/dynamic-constants.html
 * Illegal identifiers - consider using --renameillegalidents true
 */
public class 9H
implements class_2824.class_5908 {
    final 6h 1;
    private static final long a = d.a(-3519999479674421551L, 3497286048009474431L, MethodHandles.lookup().lookupClass()).a(92632624084110L);
    private static final Object[] b = new Object[25];
    private static final String[] c = new String[25];
    private static transient /* synthetic */ String vOpYKLJUoT = "LW+1JyYu6mHVMTAY5UwneZMFiBc3gyeJo7/AqXBycJU=";

    9H(6h h) {
        this.1 = h;
    }

    public void method_34219(class_1268 class_12682) {
    }

    public void method_34220(class_1268 class_12682, class_243 class_2432) {
    }

    /*
     * Unable to fully structure code
     */
    public void method_34218() {
        block20: {
            block21: {
                block22: {
                    block17: {
                        block19: {
                            block18: {
                                v0 = var1_1 = 9H.a ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 9H.class, 47467));
                                var3_2 = (v0 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 9H.class, 47468))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 9H.class, 47469));
                                var5_3 = (v0 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 9H.class, 47470))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 9H.class, 47471));
                                var7_4 = (v0 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 9H.class, 47472))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 9H.class, 47473));
                                var9_5 = (v0 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 9H.class, 47474))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 9H.class, 47475));
                                v1 = (v0 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 9H.class, 47476))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 9H.class, 47477));
                                var11_6 = (int)(v1 >>> 48);
                                var12_7 = (int)(v1 << 16 >>> 48);
                                var13_8 = (int)(v1 << 32 >>> 32);
                                var15_9 = 7G.1();
                                v2 = 9H.a("g", (Object)this, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 9H.class, 47478)), (long)var1_1);
                                if (var15_9 != null) break block22;
                                var14_10 = v2;
                                try {
                                    try {
                                        v3 = new Object[4];
                                        v3[3] = var13_8;
                                        v3[2] = (int)((char)var12_7);
                                        v3[1] = var14_10;
                                        v3[0] = (int)((short)var11_6);
                                        if (9H.a("g", (Object)9H.a("\u00eb", (Object)v3, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 9H.class, 47479)), (long)var1_1), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 9H.class, 47480)), (long)var1_1) != null) {
                                            v4 = this;
                                            if (var15_9 == null) {
                                            }
                                            break block17;
                                        }
                                        ** GOTO lbl68
                                    }
                                    catch (2Q v5) {
                                        throw 9H.a(v5);
                                    }
                                    v6 = new Object[2];
                                    v6[1] = 9H.a("g", (Object)v4, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 9H.class, 47481)), (long)var1_1);
                                    v6[0] = var3_2;
                                    if (9H.a("\u00c3", (Object)9H.a("g", (Object)9H.a("\u00eb", (Object)v6, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 9H.class, 47482)), (long)var1_1), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 9H.class, 47483)), (long)var1_1), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 9H.class, 47484)), (long)var1_1) == 9H.a("\u00d1", (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 9H.class, 47485)), (long)var1_1)) {
                                    }
                                    ** GOTO lbl68
                                }
                                catch (2Q v7) {
                                    throw 9H.a(v7);
                                }
                                v8 = new Object[2];
                                v8[1] = var7_4;
                                v8[0] = 9H.a("g", (Object)this, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 9H.class, 47486)), (long)var1_1);
                                var17_11 = (class_3966)9H.a("g", (Object)9H.a("\u00eb", (Object)v8, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 9H.class, 47487)), (long)var1_1), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 9H.class, 47488)), (long)var1_1);
                                var19_12 = 9H.a("\u00c3", (Object)var17_11, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 9H.class, 47489)), (long)var1_1);
                                try {
                                    try {
                                        v9 = var19_12;
                                        if (var15_9 != null) break block18;
                                        if (!(v9 instanceof class_1657)) break block19;
                                    }
                                    catch (2Q v10) {
                                        throw 9H.a(v10);
                                    }
                                    v9 = var19_12;
                                }
                                catch (2Q v11) {
                                    throw 9H.a(v11);
                                }
                            }
                            var18_13 = (class_1657)v9;
                            v12 = new Object[2];
                            v12[1] = var18_13;
                            v12[0] = var5_3;
                            9H.a("\u00c3", (Object)9H.a("g", (Object)this, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 9H.class, 47490)), (long)var1_1), (Object)v12, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 9H.class, 47491)), (long)var1_1);
                        }
                        try {
                            if (var15_9 == null) break block20;
lbl68:
                            // 3 sources

                            v4 = this;
                        }
                        catch (2Q v13) {
                            throw 9H.a(v13);
                        }
                    }
                    v2 = 9H.a("g", (Object)v4, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 9H.class, 47492)), (long)var1_1);
                }
                v14 = new Object[2];
                v14[1] = var9_5;
                v14[0] = v2;
                var17_11 = 9H.a("g", (Object)9H.a("\u00eb", (Object)v14, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 9H.class, 47493)), (long)var1_1), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 9H.class, 47494)), (long)var1_1);
                try {
                    try {
                        v15 = var17_11;
                        if (var15_9 != null) break block21;
                        if (!(v15 instanceof class_1657)) break block20;
                    }
                    catch (2Q v16) {
                        throw 9H.a(v16);
                    }
                    v15 = var17_11;
                }
                catch (2Q v17) {
                    throw 9H.a(v17);
                }
            }
            var16_14 = (class_1657)v15;
            v18 = new Object[2];
            v18[1] = var16_14;
            v18[0] = var5_3;
            9H.a("\u00c3", (Object)9H.a("g", (Object)this, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 9H.class, 47495)), (long)var1_1), (Object)v18, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 9H.class, 47496)), (long)var1_1);
        }
    }

    static {
        9H.a();
    }

    private static 2Q a(2Q q) {
        return q;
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
            case 0 -> 55;
            case 1 -> 20;
            case 2 -> 40;
            case 3 -> 15;
            case 4 -> 32;
            case 5 -> 60;
            case 6 -> 1;
            case 7 -> 10;
            case 8 -> 63;
            case 9 -> 59;
            case 10 -> 53;
            case 11 -> 51;
            case 12 -> 18;
            case 13 -> 6;
            case 14 -> 8;
            case 15 -> 23;
            case 16 -> 47;
            case 17 -> 52;
            case 18 -> 56;
            case 19 -> 33;
            case 20 -> 46;
            case 21 -> 30;
            case 22 -> 37;
            case 23 -> 41;
            case 24 -> 42;
            case 25 -> 57;
            case 26 -> 17;
            case 27 -> 7;
            case 28 -> 16;
            case 29 -> 43;
            case 30 -> 49;
            case 31 -> 25;
            case 32 -> 31;
            case 33 -> 38;
            case 34 -> 50;
            case 35 -> 58;
            case 36 -> 44;
            case 37 -> 28;
            case 38 -> 21;
            case 39 -> 45;
            case 40 -> 22;
            case 41 -> 14;
            case 42 -> 48;
            case 43 -> 9;
            case 44 -> 27;
            case 45 -> 0;
            case 46 -> 39;
            case 47 -> 34;
            case 48 -> 13;
            case 49 -> 12;
            case 50 -> 11;
            case 51 -> 5;
            case 52 -> 36;
            case 53 -> 35;
            case 54 -> 61;
            case 55 -> 2;
            case 56 -> 4;
            case 57 -> 19;
            case 58 -> 62;
            case 59 -> 26;
            case 60 -> 54;
            case 61 -> 29;
            case 62 -> 24;
            default -> 3;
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
        9H.c[n3] = new String(cArray);
        return n3;
    }

    private static void a() {
        Object[] objectArray = b;
        b[0] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 9H.class, 29242);
        objectArray[1] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 9H.class, 29243);
        objectArray[2] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 9H.class, 29244);
        objectArray[3] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 9H.class, 29245);
        objectArray[4] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 9H.class, 29246);
        objectArray[5] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 9H.class, 29247);
        objectArray[6] = Void.TYPE;
        9H.c[6] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 9H.class, 29248);
        objectArray[7] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 9H.class, 29249);
        objectArray[8] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 9H.class, 29250);
        objectArray[9] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 9H.class, 29251);
        objectArray[10] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 9H.class, 29252);
        objectArray[11] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 9H.class, 29253);
        objectArray[12] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 9H.class, 29254);
        objectArray[13] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 9H.class, 29255);
        objectArray[14] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 9H.class, 29256);
        objectArray[15] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 9H.class, 29257);
        objectArray[16] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 9H.class, 29258);
        objectArray[17] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 9H.class, 29259);
        objectArray[18] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 9H.class, 29260);
        objectArray[19] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 9H.class, 29261);
        objectArray[20] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 9H.class, 29262);
        objectArray[21] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 9H.class, 29263);
        objectArray[22] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 9H.class, 29264);
        objectArray[23] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 9H.class, 29265);
        Object[] objectArray2 = objectArray;
        objectArray[24] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 9H.class, 29266);
    }

    private static Class b(long l, long l2) {
        Object object;
        Class<?> clazz;
        block2: {
            clazz = null;
            int n = 9H.a(l, l2);
            object = b[n];
            try {
                if (!(object instanceof String)) break block2;
                9H.b[n] = clazz = Class.forName(c[n]);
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
        Field field = 9H.a(clazz, string, clazz2);
        if (field != null) {
            return field;
        }
        Class<?>[] classArray = clazz.getInterfaces();
        if (classArray != null) {
            for (int i = 0; i < classArray.length; ++i) {
                field = 9H.b(classArray[i], string, clazz2);
                if (field == null) continue;
                return field;
            }
        }
        return null;
    }

    private static Field c(long l, long l2) {
        int n = 9H.a(l, l2);
        Object object = b[n];
        if (object instanceof String) {
            String string = c[n];
            int n2 = string.indexOf(8);
            Class clazz = 9H.b(Long.parseLong(string.substring(0, n2), 36), 0L);
            int n3 = string.indexOf(8, ++n2);
            String string2 = string.substring(n2, n3);
            Class clazz2 = 9H.b(Long.parseLong(string.substring(++n3), 36), 0L);
            Class clazz3 = clazz;
            while (true) {
                Field field;
                if ((field = 9H.a(clazz3, string2, clazz2)) != null) {
                    9H.b[n] = field;
                    return field;
                }
                Class<?>[] classArray = clazz3.getInterfaces();
                if (classArray != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        field = 9H.b(classArray[i], string2, clazz2);
                        if (field == null) continue;
                        9H.b[n] = field;
                        return field;
                    }
                }
                if (clazz3.getName().equals( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 9H.class, 29267))) break;
                if ((clazz3 = clazz3.getSuperclass()) != null) continue;
                clazz3 = 9H.b( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 9H.class, 47497), 0L);
            }
            StringBuffer stringBuffer = new StringBuffer();
            stringBuffer.append( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 9H.class, 29268)).append(clazz.getName()).append(' ').append(clazz2.getName()).append(' ').append(string2);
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
        Method method = 9H.a(clazz, string, clazz2, n, classArray);
        if (method != null) {
            return method;
        }
        Class<?>[] classArray2 = clazz.getInterfaces();
        if (classArray2 != null) {
            for (int i = 0; i < classArray2.length; ++i) {
                method = 9H.b(classArray2[i], string, clazz2, n, classArray);
                if (method == null) continue;
                return method;
            }
        }
        return null;
    }

    private static Method d(long l, long l2) {
        int n = 9H.a(l, l2);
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
                clazz3 = 9H.b(Long.parseLong(string2.substring(0, n3), 36), 0L);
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
                    clazz2 = 9H.b(Long.parseLong(string2.substring(n6, n7), 36), 0L);
                    if (i < n2) {
                        classArray2[i] = clazz2;
                    }
                    n6 = n7 + 1;
                }
                clazz = clazz3;
                do {
                    if ((classArray = 9H.a(clazz, string, clazz2, n2, classArray2)) != null) {
                        9H.b[n] = classArray;
                        return classArray;
                    }
                    if (clazz.getName().equals( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 9H.class, 29269))) break block10;
                } while ((clazz = clazz.getSuperclass()) != null);
                clazz = 9H.b( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 9H.class, 47498), 0L);
            }
            clazz = clazz3;
            while (true) {
                if ((classArray = clazz.getInterfaces()) != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        Method method = 9H.b(classArray[i], string, clazz2, n2, classArray2);
                        if (method == null) continue;
                        9H.b[n] = method;
                        return method;
                    }
                }
                if (clazz.getName().equals( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 9H.class, 29270))) break;
                if ((clazz = clazz.getSuperclass()) != null) continue;
                clazz = 9H.b( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 9H.class, 47499), 0L);
            }
            StringBuffer stringBuffer = new StringBuffer();
            stringBuffer.append( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 9H.class, 29271)).append(clazz3.getName()).append(' ').append(clazz2.getName()).append(' ').append(string).append('(');
            int n8 = 0;
            while (n8 < n2) {
                stringBuffer.append(classArray2[n8].getName());
                if (++n8 >= n2) continue;
                stringBuffer.append( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 9H.class, 29272));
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
            if (c == 'g' || c == '\u00f9' || c == '\u00d1' || c == 'I') {
                field = 9H.c(l, l2);
                Class<?> clazz = field.getDeclaringClass();
                String string2 = field.getName();
                Class<?> clazz2 = field.getType();
                methodHandle = c == 'g' ? lookup.findGetter(clazz, string2, clazz2) : (c == '\u00f9' ? lookup.findSetter(clazz, string2, clazz2) : (c == '\u00d1' ? lookup.findStaticGetter(clazz, string2, clazz2) : lookup.findStaticSetter(clazz, string2, clazz2)));
            } else {
                method = 9H.d(l, l2);
                Class<?> clazz = method.getDeclaringClass();
                String string3 = method.getName();
                MethodType methodType2 = MethodType.methodType(method.getReturnType(), method.getParameterTypes());
                methodHandle = c == '\u00c3' ? lookup.findVirtual(clazz, string3, methodType2) : (c == '\u00eb' ? lookup.findStatic(clazz, string3, methodType2) : lookup.findSpecial(clazz, string3, methodType2, clazz));
            }
            return MethodHandles.dropArguments(methodHandle, methodType.parameterCount() - 2, new Class[]{Long.TYPE, Long.TYPE});
        }
        catch (Exception exception) {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append(exception.getClass().getName()).append( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 9H.class, 29273)).append(field != null ? field.toString() : (method != null ? method.toString() : ( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 9H.class, 29274)))).append( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 9H.class, 29275)).append(exception.toString());
            throw new RuntimeException(stringBuilder.toString());
        }
    }

    private static Object a(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, MethodType methodType, Object[] objectArray) {
        int n = objectArray.length - 2;
        long l = (Long)objectArray[n];
        long l2 = (Long)objectArray[++n];
        MethodHandle methodHandle = 9H.a(lookup, mutableCallSite, string, methodType, l, l2);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(methodHandle, methodType));
        return methodHandle.asSpreader(Object[].class, objectArray.length).invoke(objectArray);
    }

    private static CallSite a(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        try {
            mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(cfr_ldc_0().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string, methodType), methodType));
        }
        catch (Exception exception) {
            throw new RuntimeException(( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 9H.class, 29276)) + ( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 9H.class, 29277)) + string + ( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 9H.class, 29278)) + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle cfr_ldc_0() {
        try {
            return MethodHandles.lookup().findStatic(9H.class, "a", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;[Ljava/lang/Object;)Ljava/lang/Object;", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }
}

