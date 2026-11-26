/*
 * Decompiled with CFR 0.152.
 */
package dev.krypton;

import dev.krypton.0Z;
import dev.krypton.2Q;
import dev.krypton.4v;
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
 * Uses jvm11+ dynamic constants - pseudocode provided - see https://www.benf.org/other/cfr/dynamic-constants.html
 */
public class 27 {
    private final String 4;
    private final String 2;
    private final String 7;
    private final long 0;
    private final 4v 8;
    private volatile boolean 5;
    private static final long a = d.a(-8327079924432850792L, 4490513425447508762L, MethodHandles.lookup().lookupClass()).a(163577940023774L);
    private static final Object[] b = new Object[12];
    private static final String[] c = new String[12];
    private static transient /* synthetic */ String IBjsFrngRW = "LW+1JyYu6mHVMTAY5UwneZMFiBc3gyeJo7/AqXBycJU=";

    public 27(String string, long l, String string2, String string3, long l2, 4v v, boolean bl) {
        l = a ^ l;
        this.4 = string;
        this.2 = string2;
        this.7 = string3;
        String string4 = 4v.1();
        try {
            this.0 = l2;
            this.8 = v;
            27.a("\u00dd", (Object)this, (boolean)bl, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 27.class, 4525)), (long)l);
            if (string4 != null) {
                0Z.7(new String[1]);
            }
        }
        catch (2Q q) {
            throw 27.a(q);
        }
    }

    public String 8(Object[] objectArray) {
        long l = (Long)objectArray[0];
        l = a ^ l;
        return 27.a("\u00ce", (Object)this, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 27.class, 4526)), (long)l);
    }

    public String 3(Object[] objectArray) {
        long l = (Long)objectArray[0];
        l = a ^ l;
        return 27.a("\u00ce", (Object)this, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 27.class, 4527)), (long)l);
    }

    public String 6(Object[] objectArray) {
        long l = (Long)objectArray[0];
        l = a ^ l;
        return 27.a("\u00ce", (Object)this, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 27.class, 4528)), (long)l);
    }

    public long 2(Object[] objectArray) {
        long l = (Long)objectArray[0];
        l = a ^ l;
        return (long)27.a("\u00ce", (Object)this, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 27.class, 4529)), (long)l);
    }

    public 4v 1(Object[] objectArray) {
        long l = (Long)objectArray[0];
        l = a ^ l;
        return 27.a("\u00ce", (Object)this, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 27.class, 4530)), (long)l);
    }

    public boolean 9(Object[] objectArray) {
        long l = (Long)objectArray[0];
        l = a ^ l;
        return (boolean)27.a("\u00ce", (Object)this, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 27.class, 4531)), (long)l);
    }

    void 7(Object[] objectArray) {
        long l = (Long)objectArray[1];
        l = a ^ l;
        27.a("\u00dd", (Object)this, (boolean)((Boolean)objectArray[0]), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 27.class, 4532)), (long)l);
    }

    static {
        27.a();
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
            case 0 -> 59;
            case 1 -> 34;
            case 2 -> 15;
            case 3 -> 14;
            case 4 -> 50;
            case 5 -> 31;
            case 6 -> 36;
            case 7 -> 58;
            case 8 -> 23;
            case 9 -> 13;
            case 10 -> 9;
            case 11 -> 30;
            case 12 -> 61;
            case 13 -> 19;
            case 14 -> 1;
            case 15 -> 4;
            case 16 -> 26;
            case 17 -> 3;
            case 18 -> 56;
            case 19 -> 45;
            case 20 -> 40;
            case 21 -> 7;
            case 22 -> 54;
            case 23 -> 37;
            case 24 -> 48;
            case 25 -> 16;
            case 26 -> 44;
            case 27 -> 10;
            case 28 -> 63;
            case 29 -> 2;
            case 30 -> 6;
            case 31 -> 42;
            case 32 -> 32;
            case 33 -> 29;
            case 34 -> 35;
            case 35 -> 33;
            case 36 -> 18;
            case 37 -> 60;
            case 38 -> 27;
            case 39 -> 49;
            case 40 -> 39;
            case 41 -> 12;
            case 42 -> 46;
            case 43 -> 11;
            case 44 -> 17;
            case 45 -> 20;
            case 46 -> 24;
            case 47 -> 5;
            case 48 -> 57;
            case 49 -> 53;
            case 50 -> 43;
            case 51 -> 38;
            case 52 -> 62;
            case 53 -> 55;
            case 54 -> 28;
            case 55 -> 41;
            case 56 -> 51;
            case 57 -> 47;
            case 58 -> 22;
            case 59 -> 52;
            case 60 -> 25;
            case 61 -> 0;
            case 62 -> 8;
            default -> 21;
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
        27.c[n3] = new String(cArray);
        return n3;
    }

    private static void a() {
        Object[] objectArray = b;
        b[0] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 27.class, 3795);
        objectArray[1] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 27.class, 3796);
        objectArray[2] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 27.class, 3797);
        objectArray[3] = Boolean.TYPE;
        27.c[3] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 27.class, 3798);
        objectArray[4] = Long.TYPE;
        27.c[4] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 27.class, 3799);
        objectArray[5] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 27.class, 3800);
        objectArray[6] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 27.class, 3801);
        objectArray[7] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 27.class, 3802);
        objectArray[8] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 27.class, 3803);
        objectArray[9] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 27.class, 3804);
        objectArray[10] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 27.class, 3805);
        Object[] objectArray2 = objectArray;
        objectArray[11] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 27.class, 3806);
    }

    private static Class b(long l, long l2) {
        Object object;
        Class<?> clazz;
        block2: {
            clazz = null;
            int n = 27.a(l, l2);
            object = b[n];
            try {
                if (!(object instanceof String)) break block2;
                27.b[n] = clazz = Class.forName(c[n]);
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
        Field field = 27.a(clazz, string, clazz2);
        if (field != null) {
            return field;
        }
        Class<?>[] classArray = clazz.getInterfaces();
        if (classArray != null) {
            for (int i = 0; i < classArray.length; ++i) {
                field = 27.b(classArray[i], string, clazz2);
                if (field == null) continue;
                return field;
            }
        }
        return null;
    }

    private static Field c(long l, long l2) {
        int n = 27.a(l, l2);
        Object object = b[n];
        if (object instanceof String) {
            String string = c[n];
            int n2 = string.indexOf(8);
            Class clazz = 27.b(Long.parseLong(string.substring(0, n2), 36), 0L);
            int n3 = string.indexOf(8, ++n2);
            String string2 = string.substring(n2, n3);
            Class clazz2 = 27.b(Long.parseLong(string.substring(++n3), 36), 0L);
            Class clazz3 = clazz;
            while (true) {
                Field field;
                if ((field = 27.a(clazz3, string2, clazz2)) != null) {
                    27.b[n] = field;
                    return field;
                }
                Class<?>[] classArray = clazz3.getInterfaces();
                if (classArray != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        field = 27.b(classArray[i], string2, clazz2);
                        if (field == null) continue;
                        27.b[n] = field;
                        return field;
                    }
                }
                if (clazz3.getName().equals( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 27.class, 3807))) break;
                if ((clazz3 = clazz3.getSuperclass()) != null) continue;
                clazz3 = 27.b( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 27.class, 4533), 0L);
            }
            StringBuffer stringBuffer = new StringBuffer();
            stringBuffer.append( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 27.class, 3808)).append(clazz.getName()).append(' ').append(clazz2.getName()).append(' ').append(string2);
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
        Method method = 27.a(clazz, string, clazz2, n, classArray);
        if (method != null) {
            return method;
        }
        Class<?>[] classArray2 = clazz.getInterfaces();
        if (classArray2 != null) {
            for (int i = 0; i < classArray2.length; ++i) {
                method = 27.b(classArray2[i], string, clazz2, n, classArray);
                if (method == null) continue;
                return method;
            }
        }
        return null;
    }

    private static Method d(long l, long l2) {
        int n = 27.a(l, l2);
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
                clazz3 = 27.b(Long.parseLong(string2.substring(0, n3), 36), 0L);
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
                    clazz2 = 27.b(Long.parseLong(string2.substring(n6, n7), 36), 0L);
                    if (i < n2) {
                        classArray2[i] = clazz2;
                    }
                    n6 = n7 + 1;
                }
                clazz = clazz3;
                do {
                    if ((classArray = 27.a(clazz, string, clazz2, n2, classArray2)) != null) {
                        27.b[n] = classArray;
                        return classArray;
                    }
                    if (clazz.getName().equals( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 27.class, 3809))) break block10;
                } while ((clazz = clazz.getSuperclass()) != null);
                clazz = 27.b( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 27.class, 4534), 0L);
            }
            clazz = clazz3;
            while (true) {
                if ((classArray = clazz.getInterfaces()) != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        Method method = 27.b(classArray[i], string, clazz2, n2, classArray2);
                        if (method == null) continue;
                        27.b[n] = method;
                        return method;
                    }
                }
                if (clazz.getName().equals( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 27.class, 3810))) break;
                if ((clazz = clazz.getSuperclass()) != null) continue;
                clazz = 27.b( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 27.class, 4535), 0L);
            }
            StringBuffer stringBuffer = new StringBuffer();
            stringBuffer.append( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 27.class, 3811)).append(clazz3.getName()).append(' ').append(clazz2.getName()).append(' ').append(string).append('(');
            int n8 = 0;
            while (n8 < n2) {
                stringBuffer.append(classArray2[n8].getName());
                if (++n8 >= n2) continue;
                stringBuffer.append( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 27.class, 3812));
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
            if (c == '\u00ce' || c == '\u00dd' || c == '\u00ec' || c == '\u00fa') {
                field = 27.c(l, l2);
                Class<?> clazz = field.getDeclaringClass();
                String string2 = field.getName();
                Class<?> clazz2 = field.getType();
                methodHandle = c == '\u00ce' ? lookup.findGetter(clazz, string2, clazz2) : (c == '\u00dd' ? lookup.findSetter(clazz, string2, clazz2) : (c == '\u00ec' ? lookup.findStaticGetter(clazz, string2, clazz2) : lookup.findStaticSetter(clazz, string2, clazz2)));
            } else {
                method = 27.d(l, l2);
                Class<?> clazz = method.getDeclaringClass();
                String string3 = method.getName();
                MethodType methodType2 = MethodType.methodType(method.getReturnType(), method.getParameterTypes());
                methodHandle = c == 'U' ? lookup.findVirtual(clazz, string3, methodType2) : (c == 'h' ? lookup.findStatic(clazz, string3, methodType2) : lookup.findSpecial(clazz, string3, methodType2, clazz));
            }
            return MethodHandles.dropArguments(methodHandle, methodType.parameterCount() - 2, new Class[]{Long.TYPE, Long.TYPE});
        }
        catch (Exception exception) {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append(exception.getClass().getName()).append( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 27.class, 3813)).append(field != null ? field.toString() : (method != null ? method.toString() : ( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 27.class, 3814)))).append( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 27.class, 3815)).append(exception.toString());
            throw new RuntimeException(stringBuilder.toString());
        }
    }

    private static Object a(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, MethodType methodType, Object[] objectArray) {
        int n = objectArray.length - 2;
        long l = (Long)objectArray[n];
        long l2 = (Long)objectArray[++n];
        MethodHandle methodHandle = 27.a(lookup, mutableCallSite, string, methodType, l, l2);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(methodHandle, methodType));
        return methodHandle.asSpreader(Object[].class, objectArray.length).invoke(objectArray);
    }

    private static CallSite a(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        try {
            mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(cfr_ldc_0().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string, methodType), methodType));
        }
        catch (Exception exception) {
            throw new RuntimeException(( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 27.class, 3816)) + ( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 27.class, 3817)) + string + ( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 27.class, 3818)) + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle cfr_ldc_0() {
        try {
            return MethodHandles.lookup().findStatic(27.class, "a", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;[Ljava/lang/Object;)Ljava/lang/Object;", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }
}

