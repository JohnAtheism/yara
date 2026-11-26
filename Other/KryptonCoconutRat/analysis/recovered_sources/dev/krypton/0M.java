/*
 * Decompiled with CFR 0.152.
 */
package dev.krypton;

import dev.krypton.2l;
import dev.krypton.Constants;
import dev.krypton.d;
import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodHandles;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.lang.reflect.Field;
import java.lang.reflect.Method;

/*
 * Illegal identifiers - consider using --renameillegalidents true
 * Duplicate member names - consider using --renamedupmembers true
 * Uses jvm11+ dynamic constants - pseudocode provided - see https://www.benf.org/other/cfr/dynamic-constants.html
 */
public interface 0M {
    public static final long b = d.a(-3818843123447047641L, -4768355687758817020L, MethodHandles.lookup().lookupClass()).a(277541087485972L);
    public static final Object[] i = new Object[22];
    public static final String[] j = new String[22];

    public static 0M 1(Object[] objectArray) {
        long l = (Long)objectArray[0];
        long l2 = ((l = b ^ l) ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 0M.class, 954))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 0M.class, 955));
        Object[] objectArray2 = new Object[1];
        objectArray2[0] = l2;
        return 0M.c("\u00ef", (Object)objectArray2, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 0M.class, 956)), (long)l);
    }

    public void 6(Object[] var1);

    public void 0(Object[] var1);

    default public void 1(Object[] objectArray) {
        double d2 = (Double)objectArray[1];
        long l = (Long)objectArray[0];
        long l2 = ((l = b ^ l) ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 0M.class, 957))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 0M.class, 958));
        Object[] objectArray2 = new Object[4];
        objectArray2[3] = false;
        objectArray2[2] = false;
        objectArray2[1] = l2;
        objectArray2[0] = d2;
        0M.c("g", (Object)this, (Object)objectArray2, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 0M.class, 959)), (long)l);
    }

    default public void 7(Object[] objectArray) {
        long l = (Long)objectArray[0];
        long l2 = ((l = b ^ l) ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 0M.class, 960))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 0M.class, 961));
        Object[] objectArray2 = new Object[4];
        objectArray2[3] = false;
        objectArray2[2] = false;
        objectArray2[1] = l2;
        objectArray2[0] =  /* dynamic constant */ (double)Constants.cd("c", MethodHandles.lookup(), "cd", 0M.class, 34);
        0M.c("g", (Object)this, (Object)objectArray2, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 0M.class, 962)), (long)l);
    }

    default public void 2(Object[] objectArray) {
        long l = (Long)objectArray[0];
        long l2 = ((l = b ^ l) ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 0M.class, 963))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 0M.class, 964));
        Object[] objectArray2 = new Object[4];
        objectArray2[3] = true;
        objectArray2[2] = false;
        objectArray2[1] = l2;
        objectArray2[0] =  /* dynamic constant */ (double)Constants.cd("c", MethodHandles.lookup(), "cd", 0M.class, 35);
        0M.c("g", (Object)this, (Object)objectArray2, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 0M.class, 965)), (long)l);
    }

    public double 2(Object[] var1);

    default public double 3(Object[] objectArray) {
        boolean bl = (Boolean)objectArray[1];
        long l = (Long)objectArray[2];
        String string = (String)objectArray[0];
        long l2 = ((l = b ^ l) ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 0M.class, 966))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 0M.class, 967));
        Object[] objectArray2 = new Object[4];
        objectArray2[3] = l2;
        objectArray2[2] = bl;
        objectArray2[1] = (int)0M.c("g", string, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 0M.class, 968)), (long)l);
        objectArray2[0] = string;
        return (double)0M.c("g", (Object)this, (Object)objectArray2, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 0M.class, 969)), (long)l);
    }

    default public double 6(Object[] objectArray) {
        long l = (Long)objectArray[0];
        String string = (String)objectArray[1];
        long l2 = ((l = b ^ l) ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 0M.class, 970))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 0M.class, 971));
        Object[] objectArray2 = new Object[4];
        objectArray2[3] = l2;
        objectArray2[2] = false;
        objectArray2[1] = (int)0M.c("g", string, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 0M.class, 972)), (long)l);
        objectArray2[0] = string;
        return (double)0M.c("g", (Object)this, (Object)objectArray2, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 0M.class, 973)), (long)l);
    }

    public double 1(Object[] var1);

    default public double 5(Object[] objectArray) {
        long l = (Long)objectArray[0];
        long l2 = ((l = b ^ l) ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 0M.class, 974))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 0M.class, 975));
        int n = (int)(l2 >>> 48);
        int n2 = (int)(l2 << 16 >>> 32);
        int n3 = (int)(l2 << 48 >>> 48);
        Object[] objectArray2 = new Object[4];
        objectArray2[3] = (int)((char)n3);
        objectArray2[2] = false;
        objectArray2[1] = n2;
        objectArray2[0] = (int)((char)n);
        return (double)0M.c("g", (Object)this, (Object)objectArray2, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 0M.class, 976)), (long)l);
    }

    public double 4S(Object[] var1);

    default public double 0(Object[] objectArray) {
        2l l = (2l)objectArray[4];
        long l2 = (Long)objectArray[0];
        double d2 = (Double)objectArray[2];
        String string = (String)objectArray[1];
        double d3 = (Double)objectArray[3];
        long l3 = ((l2 = b ^ l2) ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 0M.class, 977))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 0M.class, 978));
        Object[] objectArray2 = new Object[6];
        objectArray2[5] = false;
        objectArray2[4] = l;
        objectArray2[3] = l3;
        objectArray2[2] = d3;
        objectArray2[1] = d2;
        objectArray2[0] = string;
        return (double)0M.c("g", (Object)this, (Object)objectArray2, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 0M.class, 979)), (long)l2);
    }

    public double 9Y(Object[] var1);

    public double 7(Object[] var1);

    public double 4(Object[] var1);

    default public double 8(Object[] objectArray) {
        double d2 = (Double)objectArray[0];
        long l = (Long)objectArray[1];
        long l2 = (l ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 0M.class, 980))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 0M.class, 981));
        Object[] objectArray2 = new Object[3];
        objectArray2[2] = l2;
        objectArray2[1] = d2;
        objectArray2[0] = false;
        return (double)(0M.c("g", (Object)this, (Object)objectArray2, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 0M.class, 982)), (long)l) / ( /* dynamic constant */ (double)Constants.cd("c", MethodHandles.lookup(), "cd", 0M.class, 36)));
    }

    default public double 9(Object[] objectArray) {
        double d2 = (Double)objectArray[2];
        long l = (Long)objectArray[0];
        long l2 = (l ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 0M.class, 983))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 0M.class, 984));
        Object[] objectArray2 = new Object[2];
        objectArray2[1] = l2;
        objectArray2[0] = d2;
        return (double)0M.c("g", (Object)this, (Object)objectArray2, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 0M.class, 985)), (long)l);
    }

    public boolean 1(Object[] var1);

    public void 5(Object[] var1);

    static {
        0M.a();
    }

    private static int a(long l, long l2) {
        int n;
        int n2;
        int n3 = (int)((l ^= l2 << 48 | l2) >>> 46);
        if (j[n3] != null) {
            return n3;
        }
        Object object = i[n3];
        if (!(object instanceof String)) {
            return n3;
        }
        int n4 = 0;
        n4 = switch ((int)(l >>> 42 & 0x3FL)) {
            case 0 -> 22;
            case 1 -> 7;
            case 2 -> 51;
            case 3 -> 39;
            case 4 -> 24;
            case 5 -> 47;
            case 6 -> 8;
            case 7 -> 56;
            case 8 -> 6;
            case 9 -> 1;
            case 10 -> 21;
            case 11 -> 54;
            case 12 -> 26;
            case 13 -> 50;
            case 14 -> 55;
            case 15 -> 53;
            case 16 -> 13;
            case 17 -> 49;
            case 18 -> 0;
            case 19 -> 48;
            case 20 -> 20;
            case 21 -> 42;
            case 22 -> 14;
            case 23 -> 12;
            case 24 -> 16;
            case 25 -> 57;
            case 26 -> 62;
            case 27 -> 40;
            case 28 -> 29;
            case 29 -> 18;
            case 30 -> 3;
            case 31 -> 2;
            case 32 -> 15;
            case 33 -> 34;
            case 34 -> 32;
            case 35 -> 9;
            case 36 -> 27;
            case 37 -> 33;
            case 38 -> 61;
            case 39 -> 46;
            case 40 -> 38;
            case 41 -> 17;
            case 42 -> 30;
            case 43 -> 28;
            case 44 -> 58;
            case 45 -> 36;
            case 46 -> 59;
            case 47 -> 37;
            case 48 -> 10;
            case 49 -> 41;
            case 50 -> 31;
            case 51 -> 19;
            case 52 -> 45;
            case 53 -> 43;
            case 54 -> 25;
            case 55 -> 60;
            case 56 -> 4;
            case 57 -> 52;
            case 58 -> 23;
            case 59 -> 63;
            case 60 -> 11;
            case 61 -> 44;
            case 62 -> 35;
            default -> 5;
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
        0M.j[n3] = new String(cArray);
        return n3;
    }

    private static void a() {
        Object[] objectArray = i;
        i[0] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 0M.class, 723);
        objectArray[1] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 0M.class, 724);
        objectArray[2] = Void.TYPE;
        0M.j[2] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 0M.class, 725);
        objectArray[3] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 0M.class, 726);
        objectArray[4] = Double.TYPE;
        0M.j[4] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 0M.class, 727);
        objectArray[5] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 0M.class, 728);
        objectArray[6] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 0M.class, 729);
        objectArray[7] = Integer.TYPE;
        0M.j[7] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 0M.class, 730);
        objectArray[8] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 0M.class, 731);
        objectArray[9] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 0M.class, 732);
        objectArray[10] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 0M.class, 733);
        objectArray[11] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 0M.class, 734);
        objectArray[12] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 0M.class, 735);
        objectArray[13] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 0M.class, 736);
        objectArray[14] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 0M.class, 737);
        objectArray[15] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 0M.class, 738);
        objectArray[16] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 0M.class, 739);
        objectArray[17] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 0M.class, 740);
        objectArray[18] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 0M.class, 741);
        objectArray[19] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 0M.class, 742);
        objectArray[20] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 0M.class, 743);
        Object[] objectArray2 = objectArray;
        objectArray[21] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 0M.class, 744);
    }

    private static Class b(long l, long l2) {
        Object object;
        Class<?> clazz;
        block2: {
            clazz = null;
            int n = 0M.a(l, l2);
            object = i[n];
            try {
                if (!(object instanceof String)) break block2;
                0M.i[n] = clazz = Class.forName(j[n]);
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
        Field field = 0M.a(clazz, string, clazz2);
        if (field != null) {
            return field;
        }
        Class<?>[] classArray = clazz.getInterfaces();
        if (classArray != null) {
            for (int i = 0; i < classArray.length; ++i) {
                field = 0M.b(classArray[i], string, clazz2);
                if (field == null) continue;
                return field;
            }
        }
        return null;
    }

    private static Field c(long l, long l2) {
        int n = 0M.a(l, l2);
        Object object = i[n];
        if (object instanceof String) {
            String string = j[n];
            int n2 = string.indexOf(8);
            Class clazz = 0M.b(Long.parseLong(string.substring(0, n2), 36), 0L);
            int n3 = string.indexOf(8, ++n2);
            String string2 = string.substring(n2, n3);
            Class clazz2 = 0M.b(Long.parseLong(string.substring(++n3), 36), 0L);
            Class clazz3 = clazz;
            while (true) {
                Field field;
                if ((field = 0M.a(clazz3, string2, clazz2)) != null) {
                    0M.i[n] = field;
                    return field;
                }
                Class<?>[] classArray = clazz3.getInterfaces();
                if (classArray != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        field = 0M.b(classArray[i], string2, clazz2);
                        if (field == null) continue;
                        0M.i[n] = field;
                        return field;
                    }
                }
                if (clazz3.getName().equals( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 0M.class, 745))) break;
                if ((clazz3 = clazz3.getSuperclass()) != null) continue;
                clazz3 = 0M.b( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 0M.class, 986), 0L);
            }
            StringBuffer stringBuffer = new StringBuffer();
            stringBuffer.append( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 0M.class, 746)).append(clazz.getName()).append(' ').append(clazz2.getName()).append(' ').append(string2);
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
        Method method = 0M.a(clazz, string, clazz2, n, classArray);
        if (method != null) {
            return method;
        }
        Class<?>[] classArray2 = clazz.getInterfaces();
        if (classArray2 != null) {
            for (int i = 0; i < classArray2.length; ++i) {
                method = 0M.b(classArray2[i], string, clazz2, n, classArray);
                if (method == null) continue;
                return method;
            }
        }
        return null;
    }

    private static Method d(long l, long l2) {
        int n = 0M.a(l, l2);
        Object object = i[n];
        if (object instanceof String) {
            Class<?>[] classArray;
            Class clazz;
            Class clazz2;
            Class[] classArray2;
            int n2;
            String string;
            Class clazz3;
            block10: {
                String string2 = j[n];
                int n3 = string2.indexOf(8);
                clazz3 = 0M.b(Long.parseLong(string2.substring(0, n3), 36), 0L);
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
                    clazz2 = 0M.b(Long.parseLong(string2.substring(n6, n7), 36), 0L);
                    if (i < n2) {
                        classArray2[i] = clazz2;
                    }
                    n6 = n7 + 1;
                }
                clazz = clazz3;
                do {
                    if ((classArray = 0M.a(clazz, string, clazz2, n2, classArray2)) != null) {
                        0M.i[n] = classArray;
                        return classArray;
                    }
                    if (clazz.getName().equals( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 0M.class, 747))) break block10;
                } while ((clazz = clazz.getSuperclass()) != null);
                clazz = 0M.b( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 0M.class, 987), 0L);
            }
            clazz = clazz3;
            while (true) {
                if ((classArray = clazz.getInterfaces()) != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        Method method = 0M.b(classArray[i], string, clazz2, n2, classArray2);
                        if (method == null) continue;
                        0M.i[n] = method;
                        return method;
                    }
                }
                if (clazz.getName().equals( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 0M.class, 748))) break;
                if ((clazz = clazz.getSuperclass()) != null) continue;
                clazz = 0M.b( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 0M.class, 988), 0L);
            }
            StringBuffer stringBuffer = new StringBuffer();
            stringBuffer.append( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 0M.class, 749)).append(clazz3.getName()).append(' ').append(clazz2.getName()).append(' ').append(string).append('(');
            int n8 = 0;
            while (n8 < n2) {
                stringBuffer.append(classArray2[n8].getName());
                if (++n8 >= n2) continue;
                stringBuffer.append( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 0M.class, 750));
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
            if (c == '\u00c5' || c == '\u00aa' || c == '\u00c4' || c == ( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 0M.class, 189))) {
                field = 0M.c(l, l2);
                Class<?> clazz = field.getDeclaringClass();
                String string2 = field.getName();
                Class<?> clazz2 = field.getType();
                methodHandle = c == '\u00c5' ? lookup.findGetter(clazz, string2, clazz2) : (c == '\u00aa' ? lookup.findSetter(clazz, string2, clazz2) : (c == '\u00c4' ? lookup.findStaticGetter(clazz, string2, clazz2) : lookup.findStaticSetter(clazz, string2, clazz2)));
            } else {
                method = 0M.d(l, l2);
                Class<?> clazz = method.getDeclaringClass();
                String string3 = method.getName();
                MethodType methodType2 = MethodType.methodType(method.getReturnType(), method.getParameterTypes());
                methodHandle = c == 'g' ? lookup.findVirtual(clazz, string3, methodType2) : (c == '\u00ef' ? lookup.findStatic(clazz, string3, methodType2) : lookup.findSpecial(clazz, string3, methodType2, clazz));
            }
            return MethodHandles.dropArguments(methodHandle, methodType.parameterCount() - 2, new Class[]{Long.TYPE, Long.TYPE});
        }
        catch (Exception exception) {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append(exception.getClass().getName()).append( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 0M.class, 751)).append(field != null ? field.toString() : (method != null ? method.toString() : ( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 0M.class, 752)))).append( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 0M.class, 753)).append(exception.toString());
            throw new RuntimeException(stringBuilder.toString());
        }
    }

    private static Object a(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, MethodType methodType, Object[] objectArray) {
        int n = objectArray.length - 2;
        long l = (Long)objectArray[n];
        long l2 = (Long)objectArray[++n];
        MethodHandle methodHandle = 0M.a(lookup, mutableCallSite, string, methodType, l, l2);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(methodHandle, methodType));
        return methodHandle.asSpreader(Object[].class, objectArray.length).invoke(objectArray);
    }

    private static CallSite c(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        try {
            mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(cfr_ldc_0().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string, methodType), methodType));
        }
        catch (Exception exception) {
            throw new RuntimeException(( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 0M.class, 754)) + ( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 0M.class, 755)) + string + ( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 0M.class, 756)) + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle cfr_ldc_0() {
        try {
            return MethodHandles.lookup().findStatic(0M.class, "a", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;[Ljava/lang/Object;)Ljava/lang/Object;", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }
}

