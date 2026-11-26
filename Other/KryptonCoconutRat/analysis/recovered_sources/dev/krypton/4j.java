/*
 * Decompiled with CFR 0.152.
 */
package dev.krypton;

import a.b804821ee8d998c32.a;
import dev.krypton.1Q;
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
public class 4j
extends 4q {
    private final boolean 1;
    private boolean 7;
    private static final long a;
    private static final Object[] b;
    private static final String[] g;
    private static transient /* synthetic */ String sBUaYyAVdA = "LW+1JyYu6mHVMTAY5UwneZMFiBc3gyeJo7/AqXBycJU=";

    public 4j(int n, long l, boolean bl) {
        long l2 = ((l = a ^ l) ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 4j.class, 20576))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 4j.class, 20577));
        super(n, l2);
        4j.b("C", (Object)this, (boolean)bl, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 4j.class, 20578)), (long)l);
        this.1 = bl;
    }

    public void 5(Object[] objectArray) {
        Object object;
        4j j;
        long l;
        long l2;
        block2: {
            block3: {
                l2 = (Long)objectArray[0];
                l = ((l2 = a ^ l2) ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 4j.class, 20579))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 4j.class, 20580));
                int n = 1Q.3();
                try {
                    j = this;
                    object = 4j.b("V", (Object)this, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 4j.class, 20581)), (long)l2);
                    if (n != 0) break block2;
                    if (object != false) break block3;
                }
                catch (2Q q) {
                    throw 4j.a(q);
                }
                object = true;
                break block2;
            }
            object = false;
        }
        Object[] objectArray2 = new Object[2];
        objectArray2[1] = (boolean)object;
        objectArray2[0] = l;
        4j.b("z", (Object)j, (Object)objectArray2, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 4j.class, 20582)), (long)l2);
    }

    public boolean 3(Object[] objectArray) {
        long l = (Long)objectArray[0];
        l = a ^ l;
        return (boolean)4j.b("V", (Object)this, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 4j.class, 20583)), (long)l);
    }

    public boolean 7(long l) {
        l = a ^ l;
        return (boolean)4j.b("V", (Object)this, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 4j.class, 20584)), (long)l);
    }

    public void 7(Object[] objectArray) {
        long l = (Long)objectArray[0];
        long l2 = ((l = a ^ l) ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 4j.class, 20585))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 4j.class, 20586));
        4j.b("C", (Object)this, (boolean)((Boolean)objectArray[1]), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 4j.class, 20587)), (long)l);
        Object[] objectArray2 = new Object[1];
        objectArray2[0] = l2;
        4j.b("z", (Object)this, (Object)objectArray2, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 4j.class, 20588)), (long)l);
    }

    @Override
    public boolean 1(Object[] objectArray) {
        Object object;
        block5: {
            block6: {
                long l = (Long)objectArray[0];
                int n = 1Q.5();
                try {
                    try {
                        object = 4j.b("V", (Object)this, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 4j.class, 20589)), (long)l);
                        Object object2 = n;
                        if (( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 4j.class, 20590)) >= l) {
                            if (object2 == 0) break block5;
                            object2 = 4j.b("V", (Object)this, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 4j.class, 20591)), (long)l);
                        }
                        if (object != object2) break block6;
                    }
                    catch (2Q q) {
                        throw 4j.a(q);
                    }
                    object = true;
                    break block5;
                }
                catch (2Q q) {
                    throw 4j.a(q);
                }
            }
            object = false;
        }
        return (boolean)object;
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
        long l3 = (l2 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 4j.class, 20592))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 4j.class, 20593));
        Object[] objectArray2 = new Object[2];
        objectArray2[1] = (boolean)4j.b("V", (Object)this, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 4j.class, 20594)), (long)l2);
        objectArray2[0] = l3;
        4j.b("z", (Object)this, (Object)objectArray2, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 4j.class, 20595)), (long)l2);
    }

    static {
        a.b804821ee8d998c32.a.init(4j.class, 177);
        a = d.a(-1846885639076580184L, 3358153248660860768L, MethodHandles.lookup().lookupClass()).a(117713459117072L);
        b = new Object[16];
        g = new String[16];
        4j.b();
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
            case 0 -> 15;
            case 1 -> 25;
            case 2 -> 30;
            case 3 -> 36;
            case 4 -> 8;
            case 5 -> 17;
            case 6 -> 4;
            case 7 -> 61;
            case 8 -> 41;
            case 9 -> 6;
            case 10 -> 10;
            case 11 -> 43;
            case 12 -> 37;
            case 13 -> 42;
            case 14 -> 9;
            case 15 -> 48;
            case 16 -> 50;
            case 17 -> 51;
            case 18 -> 21;
            case 19 -> 18;
            case 20 -> 24;
            case 21 -> 33;
            case 22 -> 44;
            case 23 -> 40;
            case 24 -> 16;
            case 25 -> 62;
            case 26 -> 28;
            case 27 -> 54;
            case 28 -> 55;
            case 29 -> 19;
            case 30 -> 20;
            case 31 -> 22;
            case 32 -> 32;
            case 33 -> 60;
            case 34 -> 58;
            case 35 -> 31;
            case 36 -> 12;
            case 37 -> 57;
            case 38 -> 34;
            case 39 -> 29;
            case 40 -> 59;
            case 41 -> 0;
            case 42 -> 52;
            case 43 -> 56;
            case 44 -> 3;
            case 45 -> 38;
            case 46 -> 35;
            case 47 -> 49;
            case 48 -> 11;
            case 49 -> 39;
            case 50 -> 53;
            case 51 -> 13;
            case 52 -> 7;
            case 53 -> 47;
            case 54 -> 26;
            case 55 -> 46;
            case 56 -> 5;
            case 57 -> 27;
            case 58 -> 1;
            case 59 -> 63;
            case 60 -> 23;
            case 61 -> 14;
            case 62 -> 2;
            default -> 45;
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
        4j.g[n3] = new String(cArray);
        return n3;
    }

    private static void b() {
        Object[] objectArray = b;
        b[0] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 4j.class, 11768);
        objectArray[1] = Boolean.TYPE;
        4j.g[1] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 4j.class, 11769);
        objectArray[2] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 4j.class, 11770);
        objectArray[3] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 4j.class, 11771);
        objectArray[4] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 4j.class, 11772);
        objectArray[5] = Void.TYPE;
        4j.g[5] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 4j.class, 11773);
        objectArray[6] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 4j.class, 11774);
        objectArray[7] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 4j.class, 11775);
        objectArray[8] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 4j.class, 11776);
        objectArray[9] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 4j.class, 11777);
        objectArray[10] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 4j.class, 11778);
        objectArray[11] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 4j.class, 11779);
        objectArray[12] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 4j.class, 11780);
        objectArray[13] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 4j.class, 11781);
        objectArray[14] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 4j.class, 11782);
        Object[] objectArray2 = objectArray;
        objectArray[15] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 4j.class, 11783);
    }

    private static Class f(long l, long l2) {
        Object object;
        Class<?> clazz;
        block2: {
            clazz = null;
            int n = 4j.e(l, l2);
            object = b[n];
            try {
                if (!(object instanceof String)) break block2;
                4j.b[n] = clazz = Class.forName(g[n]);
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
        Field field = 4j.c(clazz, string, clazz2);
        if (field != null) {
            return field;
        }
        Class<?>[] classArray = clazz.getInterfaces();
        if (classArray != null) {
            for (int i = 0; i < classArray.length; ++i) {
                field = 4j.d(classArray[i], string, clazz2);
                if (field == null) continue;
                return field;
            }
        }
        return null;
    }

    private static Field g(long l, long l2) {
        int n = 4j.e(l, l2);
        Object object = b[n];
        if (object instanceof String) {
            String string = g[n];
            int n2 = string.indexOf(8);
            Class clazz = 4j.f(Long.parseLong(string.substring(0, n2), 36), 0L);
            int n3 = string.indexOf(8, ++n2);
            String string2 = string.substring(n2, n3);
            Class clazz2 = 4j.f(Long.parseLong(string.substring(++n3), 36), 0L);
            Class clazz3 = clazz;
            while (true) {
                Field field;
                if ((field = 4j.c(clazz3, string2, clazz2)) != null) {
                    4j.b[n] = field;
                    return field;
                }
                Class<?>[] classArray = clazz3.getInterfaces();
                if (classArray != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        field = 4j.d(classArray[i], string2, clazz2);
                        if (field == null) continue;
                        4j.b[n] = field;
                        return field;
                    }
                }
                if (clazz3.getName().equals( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 4j.class, 11784))) break;
                if ((clazz3 = clazz3.getSuperclass()) != null) continue;
                clazz3 = 4j.f( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 4j.class, 20596), 0L);
            }
            StringBuffer stringBuffer = new StringBuffer();
            stringBuffer.append( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 4j.class, 11785)).append(clazz.getName()).append(' ').append(clazz2.getName()).append(' ').append(string2);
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
        Method method = 4j.c(clazz, string, clazz2, n, classArray);
        if (method != null) {
            return method;
        }
        Class<?>[] classArray2 = clazz.getInterfaces();
        if (classArray2 != null) {
            for (int i = 0; i < classArray2.length; ++i) {
                method = 4j.d(classArray2[i], string, clazz2, n, classArray);
                if (method == null) continue;
                return method;
            }
        }
        return null;
    }

    private static Method h(long l, long l2) {
        int n = 4j.e(l, l2);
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
                clazz3 = 4j.f(Long.parseLong(string2.substring(0, n3), 36), 0L);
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
                    clazz2 = 4j.f(Long.parseLong(string2.substring(n6, n7), 36), 0L);
                    if (i < n2) {
                        classArray2[i] = clazz2;
                    }
                    n6 = n7 + 1;
                }
                clazz = clazz3;
                do {
                    if ((classArray = 4j.c(clazz, string, clazz2, n2, classArray2)) != null) {
                        4j.b[n] = classArray;
                        return classArray;
                    }
                    if (clazz.getName().equals( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 4j.class, 11786))) break block10;
                } while ((clazz = clazz.getSuperclass()) != null);
                clazz = 4j.f( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 4j.class, 20597), 0L);
            }
            clazz = clazz3;
            while (true) {
                if ((classArray = clazz.getInterfaces()) != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        Method method = 4j.d(classArray[i], string, clazz2, n2, classArray2);
                        if (method == null) continue;
                        4j.b[n] = method;
                        return method;
                    }
                }
                if (clazz.getName().equals( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 4j.class, 11787))) break;
                if ((clazz = clazz.getSuperclass()) != null) continue;
                clazz = 4j.f( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 4j.class, 20598), 0L);
            }
            StringBuffer stringBuffer = new StringBuffer();
            stringBuffer.append( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 4j.class, 11788)).append(clazz3.getName()).append(' ').append(clazz2.getName()).append(' ').append(string).append('(');
            int n8 = 0;
            while (n8 < n2) {
                stringBuffer.append(classArray2[n8].getName());
                if (++n8 >= n2) continue;
                stringBuffer.append( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 4j.class, 11789));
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
            if (c == 'V' || c == 'C' || c == 'L' || c == 'P') {
                field = 4j.g(l, l2);
                Class<?> clazz = field.getDeclaringClass();
                String string2 = field.getName();
                Class<?> clazz2 = field.getType();
                methodHandle = c == 'V' ? lookup.findGetter(clazz, string2, clazz2) : (c == 'C' ? lookup.findSetter(clazz, string2, clazz2) : (c == 'L' ? lookup.findStaticGetter(clazz, string2, clazz2) : lookup.findStaticSetter(clazz, string2, clazz2)));
            } else {
                method = 4j.h(l, l2);
                Class<?> clazz = method.getDeclaringClass();
                String string3 = method.getName();
                MethodType methodType2 = MethodType.methodType(method.getReturnType(), method.getParameterTypes());
                methodHandle = c == 'z' ? lookup.findVirtual(clazz, string3, methodType2) : (c == '\u00cc' ? lookup.findStatic(clazz, string3, methodType2) : lookup.findSpecial(clazz, string3, methodType2, clazz));
            }
            return MethodHandles.dropArguments(methodHandle, methodType.parameterCount() - 2, new Class[]{Long.TYPE, Long.TYPE});
        }
        catch (Exception exception) {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append(exception.getClass().getName()).append( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 4j.class, 11790)).append(field != null ? field.toString() : (method != null ? method.toString() : ( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 4j.class, 11791)))).append( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 4j.class, 11792)).append(exception.toString());
            throw new RuntimeException(stringBuilder.toString());
        }
    }

    private static Object b(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, MethodType methodType, Object[] objectArray) {
        int n = objectArray.length - 2;
        long l = (Long)objectArray[n];
        long l2 = (Long)objectArray[++n];
        MethodHandle methodHandle = 4j.b(lookup, mutableCallSite, string, methodType, l, l2);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(methodHandle, methodType));
        return methodHandle.asSpreader(Object[].class, objectArray.length).invoke(objectArray);
    }

    private static CallSite b(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        try {
            mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(cfr_ldc_0().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string, methodType), methodType));
        }
        catch (Exception exception) {
            throw new RuntimeException(( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 4j.class, 11793)) + ( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 4j.class, 11794)) + string + ( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 4j.class, 11795)) + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle cfr_ldc_0() {
        try {
            return MethodHandles.lookup().findStatic(4j.class, "b", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;[Ljava/lang/Object;)Ljava/lang/Object;", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }
}

