/*
 * Decompiled with CFR 0.152.
 */
package dev.krypton;

import a.b804821ee8d998c32.a;
import dev.krypton.2Q;
import dev.krypton.4q;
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
public class 49
extends 4q {
    private final String 5;
    public String 6;
    private static final long a;
    private static final Object[] b;
    private static final String[] g;
    private static transient /* synthetic */ String EsZhfofypo = "LW+1JyYu6mHVMTAY5UwneZMFiBc3gyeJo7/AqXBycJU=";

    public 49(int n, String string, long l, short s) {
        long l2 = (l << 16 | (long)s << 48 >>> 48) ^ a;
        long l3 = (l2 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 49.class, 19579))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 49.class, 19580));
        super(n, l3);
        this.5 = string;
        49.b("\u00dc", (Object)this, (String)string, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 49.class, 19581)), (long)l2);
    }

    public String 9(Object[] objectArray) {
        long l = (Long)objectArray[0];
        l = a ^ l;
        return 49.b("w", (Object)this, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 49.class, 19582)), (long)l);
    }

    public String 3(Object[] objectArray) {
        long l = (Long)objectArray[0];
        l = a ^ l;
        return 49.b("w", (Object)this, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 49.class, 19583)), (long)l);
    }

    public void 5(Object[] objectArray) {
        long l = (Long)objectArray[0];
        long l2 = ((l = a ^ l) ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 49.class, 19584))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 49.class, 19585));
        49.b("\u00dc", (Object)this, (String)((String)objectArray[1]), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 49.class, 19586)), (long)l);
        Object[] objectArray2 = new Object[1];
        objectArray2[0] = l2;
        49.b("\u00fc", (Object)this, (Object)objectArray2, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 49.class, 19587)), (long)l);
    }

    @Override
    public boolean 1(Object[] objectArray) {
        long l = (Long)objectArray[0];
        return (boolean)49.b("\u00d4", (Object)49.b("w", (Object)this, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 49.class, 19588)), (long)l), (Object)49.b("w", (Object)this, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 49.class, 19589)), (long)l), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 49.class, 19590)), (long)l);
    }

    @Override
    public native void 3(Object[] var1);

    @Override
    public native void 9(Object[] var1);

    @Override
    public void 0(Object[] objectArray) {
        long l = (Long)objectArray[0];
        int n = (Integer)objectArray[1];
        long l2 = l << 16 | (long)n << 48 >>> 48;
        long l3 = (l2 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 49.class, 19591))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 49.class, 19592));
        Object[] objectArray2 = new Object[2];
        objectArray2[1] = 49.b("w", (Object)this, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 49.class, 19593)), (long)l2);
        objectArray2[0] = l3;
        49.b("\u00fc", (Object)this, (Object)objectArray2, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 49.class, 19594)), (long)l2);
    }

    public 49 4(Object[] objectArray) {
        long l = (Long)objectArray[0];
        long l2 = ((l = a ^ l) ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 49.class, 19595))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 49.class, 19596));
        Object[] objectArray2 = new Object[1];
        objectArray2[0] = l2;
        super.3(objectArray2);
        return this;
    }

    @Override
    public 4q 3(Object[] objectArray) {
        long l = (Long)objectArray[0];
        long l2 = (l ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 49.class, 19597))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 49.class, 19598));
        Object[] objectArray2 = new Object[1];
        objectArray2[0] = l2;
        return 49.b("\u00fc", (Object)this, (Object)objectArray2, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 49.class, 19599)), (long)l);
    }

    static {
        a.b804821ee8d998c32.a.init(49.class, 94);
        a = d.a(-6166736153621994243L, -751897301912024391L, MethodHandles.lookup().lookupClass()).a(176395080067084L);
        b = new Object[25];
        g = new String[25];
        49.b();
    }

    private static 2Q a(2Q q) {
        return q;
    }

    private static int e(long l, long l2) {
        int n;
        int n2;
        int n3 = (int)((l ^= l2 << 48 | l2) >>> 46);
        if (g[n3] != null) {
            return n3;
        }
        Object object = b[n3];
        if (!(object instanceof String)) {
            return n3;
        }
        int n4 = 0;
        n4 = switch ((int)(l >>> 42 & 0x3FL)) {
            case 0 -> 5;
            case 1 -> 35;
            case 2 -> 29;
            case 3 -> 20;
            case 4 -> 8;
            case 5 -> 46;
            case 6 -> 18;
            case 7 -> 53;
            case 8 -> 38;
            case 9 -> 30;
            case 10 -> 22;
            case 11 -> 15;
            case 12 -> 45;
            case 13 -> 52;
            case 14 -> 24;
            case 15 -> 26;
            case 16 -> 9;
            case 17 -> 50;
            case 18 -> 28;
            case 19 -> 61;
            case 20 -> 43;
            case 21 -> 36;
            case 22 -> 49;
            case 23 -> 25;
            case 24 -> 57;
            case 25 -> 44;
            case 26 -> 48;
            case 27 -> 27;
            case 28 -> 54;
            case 29 -> 11;
            case 30 -> 41;
            case 31 -> 55;
            case 32 -> 23;
            case 33 -> 34;
            case 34 -> 60;
            case 35 -> 13;
            case 36 -> 12;
            case 37 -> 0;
            case 38 -> 59;
            case 39 -> 14;
            case 40 -> 3;
            case 41 -> 40;
            case 42 -> 2;
            case 43 -> 33;
            case 44 -> 56;
            case 45 -> 17;
            case 46 -> 10;
            case 47 -> 6;
            case 48 -> 4;
            case 49 -> 42;
            case 50 -> 62;
            case 51 -> 21;
            case 52 -> 7;
            case 53 -> 47;
            case 54 -> 16;
            case 55 -> 39;
            case 56 -> 1;
            case 57 -> 19;
            case 58 -> 37;
            case 59 -> 63;
            case 60 -> 51;
            case 61 -> 58;
            case 62 -> 31;
            default -> 32;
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
        49.g[n3] = new String(cArray);
        return n3;
    }

    private static void b() {
        Object[] objectArray = b;
        b[0] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 49.class, 10776);
        objectArray[1] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 49.class, 10777);
        objectArray[2] = Boolean.TYPE;
        49.g[2] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 49.class, 10778);
        objectArray[3] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 49.class, 10779);
        objectArray[4] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 49.class, 10780);
        objectArray[5] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 49.class, 10781);
        objectArray[6] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 49.class, 10782);
        objectArray[7] = Void.TYPE;
        49.g[7] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 49.class, 10783);
        objectArray[8] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 49.class, 10784);
        objectArray[9] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 49.class, 10785);
        objectArray[10] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 49.class, 10786);
        objectArray[11] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 49.class, 10787);
        objectArray[12] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 49.class, 10788);
        objectArray[13] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 49.class, 10789);
        objectArray[14] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 49.class, 10790);
        objectArray[15] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 49.class, 10791);
        objectArray[16] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 49.class, 10792);
        objectArray[17] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 49.class, 10793);
        objectArray[18] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 49.class, 10794);
        objectArray[19] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 49.class, 10795);
        objectArray[20] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 49.class, 10796);
        objectArray[21] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 49.class, 10797);
        objectArray[22] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 49.class, 10798);
        objectArray[23] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 49.class, 10799);
        Object[] objectArray2 = objectArray;
        objectArray[24] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 49.class, 10800);
    }

    private static Class f(long l, long l2) {
        Object object;
        Class<?> clazz;
        block2: {
            clazz = null;
            int n = 49.e(l, l2);
            object = b[n];
            try {
                if (!(object instanceof String)) break block2;
                49.b[n] = clazz = Class.forName(g[n]);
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
        Field field = 49.c(clazz, string, clazz2);
        if (field != null) {
            return field;
        }
        Class<?>[] classArray = clazz.getInterfaces();
        if (classArray != null) {
            for (int i = 0; i < classArray.length; ++i) {
                field = 49.d(classArray[i], string, clazz2);
                if (field == null) continue;
                return field;
            }
        }
        return null;
    }

    private static Field g(long l, long l2) {
        int n = 49.e(l, l2);
        Object object = b[n];
        if (object instanceof String) {
            String string = g[n];
            int n2 = string.indexOf(8);
            Class clazz = 49.f(Long.parseLong(string.substring(0, n2), 36), 0L);
            int n3 = string.indexOf(8, ++n2);
            String string2 = string.substring(n2, n3);
            Class clazz2 = 49.f(Long.parseLong(string.substring(++n3), 36), 0L);
            Class clazz3 = clazz;
            while (true) {
                Field field;
                if ((field = 49.c(clazz3, string2, clazz2)) != null) {
                    49.b[n] = field;
                    return field;
                }
                Class<?>[] classArray = clazz3.getInterfaces();
                if (classArray != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        field = 49.d(classArray[i], string2, clazz2);
                        if (field == null) continue;
                        49.b[n] = field;
                        return field;
                    }
                }
                if (clazz3.getName().equals( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 49.class, 10801))) break;
                if ((clazz3 = clazz3.getSuperclass()) != null) continue;
                clazz3 = 49.f( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 49.class, 19600), 0L);
            }
            StringBuffer stringBuffer = new StringBuffer();
            stringBuffer.append( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 49.class, 10802)).append(clazz.getName()).append(' ').append(clazz2.getName()).append(' ').append(string2);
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
        Method method = 49.c(clazz, string, clazz2, n, classArray);
        if (method != null) {
            return method;
        }
        Class<?>[] classArray2 = clazz.getInterfaces();
        if (classArray2 != null) {
            for (int i = 0; i < classArray2.length; ++i) {
                method = 49.d(classArray2[i], string, clazz2, n, classArray);
                if (method == null) continue;
                return method;
            }
        }
        return null;
    }

    private static Method h(long l, long l2) {
        int n = 49.e(l, l2);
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
                String string2 = g[n];
                int n3 = string2.indexOf(8);
                clazz3 = 49.f(Long.parseLong(string2.substring(0, n3), 36), 0L);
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
                    clazz2 = 49.f(Long.parseLong(string2.substring(n6, n7), 36), 0L);
                    if (i < n2) {
                        classArray2[i] = clazz2;
                    }
                    n6 = n7 + 1;
                }
                clazz = clazz3;
                do {
                    if ((classArray = 49.c(clazz, string, clazz2, n2, classArray2)) != null) {
                        49.b[n] = classArray;
                        return classArray;
                    }
                    if (clazz.getName().equals( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 49.class, 10803))) break block10;
                } while ((clazz = clazz.getSuperclass()) != null);
                clazz = 49.f( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 49.class, 19601), 0L);
            }
            clazz = clazz3;
            while (true) {
                if ((classArray = clazz.getInterfaces()) != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        Method method = 49.d(classArray[i], string, clazz2, n2, classArray2);
                        if (method == null) continue;
                        49.b[n] = method;
                        return method;
                    }
                }
                if (clazz.getName().equals( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 49.class, 10804))) break;
                if ((clazz = clazz.getSuperclass()) != null) continue;
                clazz = 49.f( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 49.class, 19602), 0L);
            }
            StringBuffer stringBuffer = new StringBuffer();
            stringBuffer.append( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 49.class, 10805)).append(clazz3.getName()).append(' ').append(clazz2.getName()).append(' ').append(string).append('(');
            int n8 = 0;
            while (n8 < n2) {
                stringBuffer.append(classArray2[n8].getName());
                if (++n8 >= n2) continue;
                stringBuffer.append( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 49.class, 10806));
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
            if (c == 'w' || c == '\u00dc' || c == '$' || c == 'b') {
                field = 49.g(l, l2);
                Class<?> clazz = field.getDeclaringClass();
                String string2 = field.getName();
                Class<?> clazz2 = field.getType();
                methodHandle = c == 'w' ? lookup.findGetter(clazz, string2, clazz2) : (c == '\u00dc' ? lookup.findSetter(clazz, string2, clazz2) : (c == '$' ? lookup.findStaticGetter(clazz, string2, clazz2) : lookup.findStaticSetter(clazz, string2, clazz2)));
            } else {
                method = 49.h(l, l2);
                Class<?> clazz = method.getDeclaringClass();
                String string3 = method.getName();
                MethodType methodType2 = MethodType.methodType(method.getReturnType(), method.getParameterTypes());
                methodHandle = c == '\u00fc' ? lookup.findVirtual(clazz, string3, methodType2) : (c == '\u00d4' ? lookup.findStatic(clazz, string3, methodType2) : lookup.findSpecial(clazz, string3, methodType2, clazz));
            }
            return MethodHandles.dropArguments(methodHandle, methodType.parameterCount() - 2, new Class[]{Long.TYPE, Long.TYPE});
        }
        catch (Exception exception) {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append(exception.getClass().getName()).append( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 49.class, 10807)).append(field != null ? field.toString() : (method != null ? method.toString() : ( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 49.class, 10808)))).append( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 49.class, 10809)).append(exception.toString());
            throw new RuntimeException(stringBuilder.toString());
        }
    }

    private static Object b(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, MethodType methodType, Object[] objectArray) {
        int n = objectArray.length - 2;
        long l = (Long)objectArray[n];
        long l2 = (Long)objectArray[++n];
        MethodHandle methodHandle = 49.b(lookup, mutableCallSite, string, methodType, l, l2);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(methodHandle, methodType));
        return methodHandle.asSpreader(Object[].class, objectArray.length).invoke(objectArray);
    }

    private static CallSite b(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        try {
            mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(cfr_ldc_0().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string, methodType), methodType));
        }
        catch (Exception exception) {
            throw new RuntimeException(( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 49.class, 10810)) + ( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 49.class, 10811)) + string + ( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 49.class, 10812)) + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle cfr_ldc_0() {
        try {
            return MethodHandles.lookup().findStatic(49.class, "b", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;[Ljava/lang/Object;)Ljava/lang/Object;", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }
}

