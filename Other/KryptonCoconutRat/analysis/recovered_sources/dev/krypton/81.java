/*
 * Decompiled with CFR 0.152.
 */
package dev.krypton;

import dev.krypton.0L;
import dev.krypton.2Q;
import dev.krypton.38;
import dev.krypton.3h;
import dev.krypton.4P;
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
import javax.crypto.Cipher;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;
import net.minecraft.class_11909;

/*
 * Illegal identifiers - consider using --renameillegalidents true
 * Uses jvm11+ dynamic constants - pseudocode provided - see https://www.benf.org/other/cfr/dynamic-constants.html
 */
public class 81
extends 0L {
    private final 4P 6;
    private static final long a = dev.krypton.d.a(-3214876045639458252L, -2210536400337884178L, MethodHandles.lookup().lookupClass()).a(177505148458105L);
    private static final String d;
    private static final Object[] e;
    private static final String[] f;
    private static transient /* synthetic */ String LuAVAUcqpn = "LW+1JyYu6mHVMTAY5UwneZMFiBc3gyeJo7/AqXBycJU=";

    public 81(5M m, int n, 4q q, int n2, short s, char c) {
        long l = ((long)n << 32 | (long)s << 48 >>> 32 | (long)c << 48 >>> 48) ^ a;
        long l2 = (l ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 81.class, 45397))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 81.class, 45398));
        super(m, q, l2, n2);
        this.6 = (4P)q;
    }

    @Override
    protected void 7(Object[] objectArray) {
        int n = (Integer)objectArray[2];
        3h h = (3h)objectArray[0];
        int n2 = (Integer)objectArray[1];
        long l = (Long)objectArray[3];
        long l2 = l;
        long l3 = (l2 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 81.class, 45399))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 81.class, 45400));
        long l4 = (l2 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 81.class, 45401))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 81.class, 45402));
        Object[] objectArray2 = new Object[1];
        objectArray2[0] = l3;
        Object[] objectArray3 = new Object[5];
        objectArray3[4] = l4;
        objectArray3[3] = 81.a("\u00c4", (Object)81.a("\u00c4", (Object)81.a("\u00c4", (Object)new StringBuilder(), (int)81.a("\u00c4", (Object)81.a("\u00c4", (Object)81.a("\u00d4", (Object)this, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 81.class, 45403)), (long)l), (Object)objectArray2, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 81.class, 45404)), (long)l), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 81.class, 45405)), (long)l), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 81.class, 45406)), (long)l), (Object)d, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 81.class, 45407)), (long)l), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 81.class, 45408)), (long)l);
        objectArray3[2] = n;
        objectArray3[1] = n2;
        objectArray3[0] = h;
        81.a("\u00c4", (Object)this, (Object)objectArray3, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 81.class, 45409)), (long)l);
    }

    @Override
    public void 2(Object[] objectArray) {
        81 v1;
        long l;
        class_11909 class_119092;
        boolean bl;
        block7: {
            block8: {
                bl = (Boolean)objectArray[2];
                long l2 = (Long)objectArray[0];
                class_119092 = (class_11909)objectArray[1];
                long l3 = l2;
                long l4 = (l3 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 81.class, 45410))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 81.class, 45411));
                long l5 = (l3 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 81.class, 45412))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 81.class, 45413));
                l = (l3 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 81.class, 45414))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 81.class, 45415));
                String[] stringArray = 38.9();
                try {
                    try {
                        try {
                            v1 = this;
                            if (stringArray == null) break block7;
                            Object[] objectArray2 = new Object[3];
                            objectArray2[2] = (double)81.a("\u00c4", (Object)class_119092, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 81.class, 45417)), (long)l2);
                            objectArray2[1] = (double)81.a("\u00c4", (Object)class_119092, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 81.class, 45416)), (long)l2);
                            objectArray2[0] = l5;
                            if (81.a("\u00c4", (Object)v1, (Object)objectArray2, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 81.class, 45418)), (long)l2) == false) break block8;
                        }
                        catch (2Q q) {
                            throw 81.a(q);
                        }
                        if (81.a("\u00c4", (Object)class_119092, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 81.class, 45419)), (long)l2) == false) {
                        }
                        break block8;
                    }
                    catch (2Q q) {
                        throw 81.a(q);
                    }
                    Object[] objectArray3 = new Object[2];
                    objectArray3[1] = 81.a("\u00d4", (Object)this, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 81.class, 45421)), (long)l2);
                    objectArray3[0] = l4;
                    81.a("\u00c4", (Object)81.a("\u00e8", (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 81.class, 45420)), (long)l2), (Object)81.a("C", (Object)objectArray3, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 81.class, 45422)), (long)l2), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 81.class, 45423)), (long)l2);
                }
                catch (2Q q) {
                    throw 81.a(q);
                }
            }
            v1 = this;
        }
        Object[] objectArray4 = new Object[3];
        objectArray4[2] = bl;
        objectArray4[1] = class_119092;
        objectArray4[0] = l;
        super.2(objectArray4);
    }

    /*
     * Enabled aggressive block sorting
     */
    static {
        e = new Object[34];
        f = new String[34];
        81.b();
        long l = a ^ 0x242D51A4FAF3L;
        Cipher cipher = Cipher.getInstance("DES/CBC/PKCS5Padding");
        SecretKeyFactory secretKeyFactory = SecretKeyFactory.getInstance("DES");
        byte[] byArray = new byte[8];
        byte[] byArray2 = byArray;
        byArray[0] = (byte)(l >>> 56);
        int n = 1;
        while (true) {
            if (n >= 8) {
                cipher.init(2, (Key)secretKeyFactory.generateSecret(new DESKeySpec(byArray2)), new IvParameterSpec(new byte[8]));
                byte[] byArray3 = cipher.doFinal("\u001e?Y^\u00a4\u00e7\u001a\u00dd".getBytes("ISO-8859-1"));
                d = 81.b(byArray3).intern();
                return;
            }
            byArray2 = byArray2;
            byArray2[n] = (byte)(l << n * 8 >>> 56);
            ++n;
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
            int n3 = ( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 81.class, 5366)) & byArray[i];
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

    private static int e(long l, long l2) {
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
            case 0 -> 47;
            case 1 -> 52;
            case 2 -> 20;
            case 3 -> 24;
            case 4 -> 16;
            case 5 -> 53;
            case 6 -> 1;
            case 7 -> 46;
            case 8 -> 2;
            case 9 -> 36;
            case 10 -> 60;
            case 11 -> 18;
            case 12 -> 61;
            case 13 -> 10;
            case 14 -> 57;
            case 15 -> 63;
            case 16 -> 58;
            case 17 -> 21;
            case 18 -> 45;
            case 19 -> 43;
            case 20 -> 3;
            case 21 -> 48;
            case 22 -> 14;
            case 23 -> 31;
            case 24 -> 13;
            case 25 -> 55;
            case 26 -> 59;
            case 27 -> 6;
            case 28 -> 5;
            case 29 -> 17;
            case 30 -> 50;
            case 31 -> 56;
            case 32 -> 26;
            case 33 -> 32;
            case 34 -> 44;
            case 35 -> 49;
            case 36 -> 0;
            case 37 -> 9;
            case 38 -> 54;
            case 39 -> 40;
            case 40 -> 15;
            case 41 -> 23;
            case 42 -> 8;
            case 43 -> 51;
            case 44 -> 33;
            case 45 -> 35;
            case 46 -> 22;
            case 47 -> 29;
            case 48 -> 37;
            case 49 -> 19;
            case 50 -> 4;
            case 51 -> 41;
            case 52 -> 25;
            case 53 -> 62;
            case 54 -> 30;
            case 55 -> 11;
            case 56 -> 28;
            case 57 -> 38;
            case 58 -> 34;
            case 59 -> 42;
            case 60 -> 27;
            case 61 -> 12;
            case 62 -> 7;
            default -> 39;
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
        81.f[n3] = new String(cArray);
        return n3;
    }

    private static void b() {
        Object[] objectArray = e;
        e[0] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 81.class, 27728);
        objectArray[1] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 81.class, 27729);
        objectArray[2] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 81.class, 27730);
        objectArray[3] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 81.class, 27731);
        objectArray[4] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 81.class, 27732);
        objectArray[5] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 81.class, 27733);
        objectArray[6] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 81.class, 27734);
        objectArray[7] = Void.TYPE;
        81.f[7] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 81.class, 27735);
        objectArray[8] = Integer.TYPE;
        81.f[8] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 81.class, 27736);
        objectArray[9] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 81.class, 27737);
        objectArray[10] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 81.class, 27738);
        objectArray[11] = Double.TYPE;
        81.f[11] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 81.class, 27739);
        objectArray[12] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 81.class, 27740);
        objectArray[13] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 81.class, 27741);
        objectArray[14] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 81.class, 27742);
        objectArray[15] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 81.class, 27743);
        objectArray[16] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 81.class, 27744);
        objectArray[17] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 81.class, 27745);
        objectArray[18] = Boolean.TYPE;
        81.f[18] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 81.class, 27746);
        objectArray[19] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 81.class, 27747);
        objectArray[20] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 81.class, 27748);
        objectArray[21] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 81.class, 27749);
        objectArray[22] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 81.class, 27750);
        objectArray[23] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 81.class, 27751);
        objectArray[24] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 81.class, 27752);
        objectArray[25] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 81.class, 27753);
        objectArray[26] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 81.class, 27754);
        objectArray[27] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 81.class, 27755);
        objectArray[28] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 81.class, 27756);
        objectArray[29] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 81.class, 27757);
        objectArray[30] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 81.class, 27758);
        objectArray[31] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 81.class, 27759);
        objectArray[32] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 81.class, 27760);
        Object[] objectArray2 = objectArray;
        objectArray[33] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 81.class, 27761);
    }

    private static Class f(long l, long l2) {
        Object object;
        Class<?> clazz;
        block2: {
            clazz = null;
            int n = 81.e(l, l2);
            object = e[n];
            try {
                if (!(object instanceof String)) break block2;
                81.e[n] = clazz = Class.forName(f[n]);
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
        Field field = 81.c(clazz, string, clazz2);
        if (field != null) {
            return field;
        }
        Class<?>[] classArray = clazz.getInterfaces();
        if (classArray != null) {
            for (int i = 0; i < classArray.length; ++i) {
                field = 81.d(classArray[i], string, clazz2);
                if (field == null) continue;
                return field;
            }
        }
        return null;
    }

    private static Field g(long l, long l2) {
        int n = 81.e(l, l2);
        Object object = e[n];
        if (object instanceof String) {
            String string = f[n];
            int n2 = string.indexOf(8);
            Class clazz = 81.f(Long.parseLong(string.substring(0, n2), 36), 0L);
            int n3 = string.indexOf(8, ++n2);
            String string2 = string.substring(n2, n3);
            Class clazz2 = 81.f(Long.parseLong(string.substring(++n3), 36), 0L);
            Class clazz3 = clazz;
            while (true) {
                Field field;
                if ((field = 81.c(clazz3, string2, clazz2)) != null) {
                    81.e[n] = field;
                    return field;
                }
                Class<?>[] classArray = clazz3.getInterfaces();
                if (classArray != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        field = 81.d(classArray[i], string2, clazz2);
                        if (field == null) continue;
                        81.e[n] = field;
                        return field;
                    }
                }
                if (clazz3.getName().equals( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 81.class, 27762))) break;
                if ((clazz3 = clazz3.getSuperclass()) != null) continue;
                clazz3 = 81.f( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 81.class, 45424), 0L);
            }
            StringBuffer stringBuffer = new StringBuffer();
            stringBuffer.append( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 81.class, 27763)).append(clazz.getName()).append(' ').append(clazz2.getName()).append(' ').append(string2);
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
        Method method = 81.c(clazz, string, clazz2, n, classArray);
        if (method != null) {
            return method;
        }
        Class<?>[] classArray2 = clazz.getInterfaces();
        if (classArray2 != null) {
            for (int i = 0; i < classArray2.length; ++i) {
                method = 81.d(classArray2[i], string, clazz2, n, classArray);
                if (method == null) continue;
                return method;
            }
        }
        return null;
    }

    private static Method h(long l, long l2) {
        int n = 81.e(l, l2);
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
                clazz3 = 81.f(Long.parseLong(string2.substring(0, n3), 36), 0L);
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
                    clazz2 = 81.f(Long.parseLong(string2.substring(n6, n7), 36), 0L);
                    if (i < n2) {
                        classArray2[i] = clazz2;
                    }
                    n6 = n7 + 1;
                }
                clazz = clazz3;
                do {
                    if ((classArray = 81.c(clazz, string, clazz2, n2, classArray2)) != null) {
                        81.e[n] = classArray;
                        return classArray;
                    }
                    if (clazz.getName().equals( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 81.class, 27764))) break block10;
                } while ((clazz = clazz.getSuperclass()) != null);
                clazz = 81.f( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 81.class, 45425), 0L);
            }
            clazz = clazz3;
            while (true) {
                if ((classArray = clazz.getInterfaces()) != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        Method method = 81.d(classArray[i], string, clazz2, n2, classArray2);
                        if (method == null) continue;
                        81.e[n] = method;
                        return method;
                    }
                }
                if (clazz.getName().equals( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 81.class, 27765))) break;
                if ((clazz = clazz.getSuperclass()) != null) continue;
                clazz = 81.f( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 81.class, 45426), 0L);
            }
            StringBuffer stringBuffer = new StringBuffer();
            stringBuffer.append( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 81.class, 27766)).append(clazz3.getName()).append(' ').append(clazz2.getName()).append(' ').append(string).append('(');
            int n8 = 0;
            while (n8 < n2) {
                stringBuffer.append(classArray2[n8].getName());
                if (++n8 >= n2) continue;
                stringBuffer.append( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 81.class, 27767));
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
            if (c == '\u00d4' || c == 'l' || c == '\u00e8' || c == '\u00d8') {
                field = 81.g(l, l2);
                Class<?> clazz = field.getDeclaringClass();
                String string2 = field.getName();
                Class<?> clazz2 = field.getType();
                methodHandle = c == '\u00d4' ? lookup.findGetter(clazz, string2, clazz2) : (c == 'l' ? lookup.findSetter(clazz, string2, clazz2) : (c == '\u00e8' ? lookup.findStaticGetter(clazz, string2, clazz2) : lookup.findStaticSetter(clazz, string2, clazz2)));
            } else {
                method = 81.h(l, l2);
                Class<?> clazz = method.getDeclaringClass();
                String string3 = method.getName();
                MethodType methodType2 = MethodType.methodType(method.getReturnType(), method.getParameterTypes());
                methodHandle = c == '\u00c4' ? lookup.findVirtual(clazz, string3, methodType2) : (c == 'C' ? lookup.findStatic(clazz, string3, methodType2) : lookup.findSpecial(clazz, string3, methodType2, clazz));
            }
            return MethodHandles.dropArguments(methodHandle, methodType.parameterCount() - 2, new Class[]{Long.TYPE, Long.TYPE});
        }
        catch (Exception exception) {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append(exception.getClass().getName()).append( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 81.class, 27768)).append(field != null ? field.toString() : (method != null ? method.toString() : ( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 81.class, 27769)))).append( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 81.class, 27770)).append(exception.toString());
            throw new RuntimeException(stringBuilder.toString());
        }
    }

    private static Object b(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, MethodType methodType, Object[] objectArray) {
        int n = objectArray.length - 2;
        long l = (Long)objectArray[n];
        long l2 = (Long)objectArray[++n];
        MethodHandle methodHandle = 81.b(lookup, mutableCallSite, string, methodType, l, l2);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(methodHandle, methodType));
        return methodHandle.asSpreader(Object[].class, objectArray.length).invoke(objectArray);
    }

    private static CallSite a(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        try {
            mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(cfr_ldc_0().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string, methodType), methodType));
        }
        catch (Exception exception) {
            throw new RuntimeException(( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 81.class, 27771)) + ( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 81.class, 27772)) + string + ( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 81.class, 27773)) + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle cfr_ldc_0() {
        try {
            return MethodHandles.lookup().findStatic(81.class, "b", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;[Ljava/lang/Object;)Ljava/lang/Object;", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }
}

