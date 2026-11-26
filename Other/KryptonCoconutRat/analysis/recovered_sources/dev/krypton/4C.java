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
public class 4C
extends 4q {
    private final boolean 5;
    private final int 9;
    private int 3;
    private boolean 1;
    private static final long a;
    private static final Object[] b;
    private static final String[] g;
    private static transient /* synthetic */ String qNkXkjgbnS = "LW+1JyYu6mHVMTAY5UwneZMFiBc3gyeJo7/AqXBycJU=";

    public 4C(int n, int n2, int n3, int n4, boolean bl, short s) {
        long l = ((long)n3 << 32 | (long)n4 << 48 >>> 32 | (long)s << 48 >>> 48) ^ a;
        long l2 = (l ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 4C.class, 19652))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 4C.class, 19653));
        super(n, l2);
        4C.b("\u00ea", (Object)this, (int)n2, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 4C.class, 19654)), (long)l);
        this.9 = n2;
        this.5 = bl;
    }

    public boolean 5(Object[] objectArray) {
        long l = (Long)objectArray[0];
        l = a ^ l;
        return (boolean)4C.b("\u00e8", (Object)this, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 4C.class, 19655)), (long)l);
    }

    public boolean 7(Object[] objectArray) {
        long l = (Long)objectArray[0];
        l = a ^ l;
        return (boolean)4C.b("\u00e8", (Object)this, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 4C.class, 19656)), (long)l);
    }

    public void 2(Object[] objectArray) {
        long l = (Long)objectArray[0];
        l = a ^ l;
        4C.b("\u00ea", (Object)this, (boolean)((Boolean)objectArray[1]), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 4C.class, 19657)), (long)l);
    }

    public int 5(Object[] objectArray) {
        long l = (Long)objectArray[0];
        l = a ^ l;
        return (int)4C.b("\u00e8", (Object)this, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 4C.class, 19658)), (long)l);
    }

    public int 0(Object[] objectArray) {
        long l = (Long)objectArray[0];
        l = a ^ l;
        return (int)4C.b("\u00e8", (Object)this, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 4C.class, 19659)), (long)l);
    }

    public void 5(Object[] objectArray) {
        long l = (Long)objectArray[1];
        long l2 = ((l = a ^ l) ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 4C.class, 19660))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 4C.class, 19661));
        4C.b("\u00ea", (Object)this, (int)((Integer)objectArray[0]), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 4C.class, 19662)), (long)l);
        Object[] objectArray2 = new Object[1];
        objectArray2[0] = l2;
        4C.b("I", (Object)this, (Object)objectArray2, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 4C.class, 19663)), (long)l);
    }

    public void 7(Object[] objectArray) {
        Object object;
        4C c;
        long l;
        block2: {
            block3: {
                l = (Long)objectArray[0];
                l = a ^ l;
                int n = 1Q.5();
                try {
                    c = this;
                    object = 4C.b("\u00e8", (Object)this, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 4C.class, 19664)), (long)l);
                    if (n == 0) break block2;
                    if (object != false) break block3;
                }
                catch (2Q q) {
                    throw 4C.a(q);
                }
                object = true;
                break block2;
            }
            object = false;
        }
        4C.b("\u00ea", (Object)c, (boolean)object, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 4C.class, 19665)), (long)l);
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
                        object = 4C.b("\u00e8", (Object)this, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 4C.class, 19666)), (long)l);
                        Object object2 = n;
                        if (( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 4C.class, 19667)) > l) {
                            if (object2 == 0) break block5;
                            object2 = 4C.b("\u00e8", (Object)this, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 4C.class, 19668)), (long)l);
                        }
                        if (object != object2) break block6;
                    }
                    catch (2Q q) {
                        throw 4C.a(q);
                    }
                    object = true;
                    break block5;
                }
                catch (2Q q) {
                    throw 4C.a(q);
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
        int n = (Integer)objectArray[1];
        long l = (Long)objectArray[0];
        long l2 = l << 16 | (long)n << 48 >>> 48;
        long l3 = (l2 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 4C.class, 19669))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 4C.class, 19670));
        Object[] objectArray2 = new Object[2];
        objectArray2[1] = l3;
        objectArray2[0] = (int)4C.b("\u00e8", (Object)this, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 4C.class, 19671)), (long)l2);
        4C.b("I", (Object)this, (Object)objectArray2, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 4C.class, 19672)), (long)l2);
    }

    static {
        a.b804821ee8d998c32.a.init(4C.class, 136);
        a = d.a(9209000340250389674L, 4826715744524522856L, MethodHandles.lookup().lookupClass()).a(106736695554678L);
        b = new Object[19];
        g = new String[19];
        4C.b();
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
            case 0 -> 40;
            case 1 -> 45;
            case 2 -> 39;
            case 3 -> 3;
            case 4 -> 32;
            case 5 -> 28;
            case 6 -> 2;
            case 7 -> 12;
            case 8 -> 25;
            case 9 -> 33;
            case 10 -> 41;
            case 11 -> 43;
            case 12 -> 52;
            case 13 -> 18;
            case 14 -> 14;
            case 15 -> 26;
            case 16 -> 60;
            case 17 -> 55;
            case 18 -> 0;
            case 19 -> 6;
            case 20 -> 15;
            case 21 -> 62;
            case 22 -> 42;
            case 23 -> 17;
            case 24 -> 20;
            case 25 -> 13;
            case 26 -> 22;
            case 27 -> 57;
            case 28 -> 16;
            case 29 -> 5;
            case 30 -> 53;
            case 31 -> 29;
            case 32 -> 58;
            case 33 -> 56;
            case 34 -> 11;
            case 35 -> 24;
            case 36 -> 23;
            case 37 -> 9;
            case 38 -> 31;
            case 39 -> 34;
            case 40 -> 21;
            case 41 -> 1;
            case 42 -> 8;
            case 43 -> 30;
            case 44 -> 54;
            case 45 -> 37;
            case 46 -> 4;
            case 47 -> 10;
            case 48 -> 38;
            case 49 -> 19;
            case 50 -> 51;
            case 51 -> 61;
            case 52 -> 59;
            case 53 -> 7;
            case 54 -> 44;
            case 55 -> 63;
            case 56 -> 27;
            case 57 -> 49;
            case 58 -> 35;
            case 59 -> 47;
            case 60 -> 36;
            case 61 -> 48;
            case 62 -> 50;
            default -> 46;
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
        4C.g[n3] = new String(cArray);
        return n3;
    }

    private static void b() {
        Object[] objectArray = b;
        b[0] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 4C.class, 10868);
        objectArray[1] = Boolean.TYPE;
        4C.g[1] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 4C.class, 10869);
        objectArray[2] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 4C.class, 10870);
        objectArray[3] = Void.TYPE;
        4C.g[3] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 4C.class, 10871);
        objectArray[4] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 4C.class, 10872);
        objectArray[5] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 4C.class, 10873);
        objectArray[6] = Integer.TYPE;
        4C.g[6] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 4C.class, 10874);
        objectArray[7] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 4C.class, 10875);
        objectArray[8] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 4C.class, 10876);
        objectArray[9] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 4C.class, 10877);
        objectArray[10] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 4C.class, 10878);
        objectArray[11] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 4C.class, 10879);
        objectArray[12] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 4C.class, 10880);
        objectArray[13] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 4C.class, 10881);
        objectArray[14] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 4C.class, 10882);
        objectArray[15] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 4C.class, 10883);
        objectArray[16] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 4C.class, 10884);
        objectArray[17] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 4C.class, 10885);
        Object[] objectArray2 = objectArray;
        objectArray[18] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 4C.class, 10886);
    }

    private static Class f(long l, long l2) {
        Object object;
        Class<?> clazz;
        block2: {
            clazz = null;
            int n = 4C.e(l, l2);
            object = b[n];
            try {
                if (!(object instanceof String)) break block2;
                4C.b[n] = clazz = Class.forName(g[n]);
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
        Field field = 4C.c(clazz, string, clazz2);
        if (field != null) {
            return field;
        }
        Class<?>[] classArray = clazz.getInterfaces();
        if (classArray != null) {
            for (int i = 0; i < classArray.length; ++i) {
                field = 4C.d(classArray[i], string, clazz2);
                if (field == null) continue;
                return field;
            }
        }
        return null;
    }

    private static Field g(long l, long l2) {
        int n = 4C.e(l, l2);
        Object object = b[n];
        if (object instanceof String) {
            String string = g[n];
            int n2 = string.indexOf(8);
            Class clazz = 4C.f(Long.parseLong(string.substring(0, n2), 36), 0L);
            int n3 = string.indexOf(8, ++n2);
            String string2 = string.substring(n2, n3);
            Class clazz2 = 4C.f(Long.parseLong(string.substring(++n3), 36), 0L);
            Class clazz3 = clazz;
            while (true) {
                Field field;
                if ((field = 4C.c(clazz3, string2, clazz2)) != null) {
                    4C.b[n] = field;
                    return field;
                }
                Class<?>[] classArray = clazz3.getInterfaces();
                if (classArray != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        field = 4C.d(classArray[i], string2, clazz2);
                        if (field == null) continue;
                        4C.b[n] = field;
                        return field;
                    }
                }
                if (clazz3.getName().equals( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 4C.class, 10887))) break;
                if ((clazz3 = clazz3.getSuperclass()) != null) continue;
                clazz3 = 4C.f( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 4C.class, 19673), 0L);
            }
            StringBuffer stringBuffer = new StringBuffer();
            stringBuffer.append( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 4C.class, 10888)).append(clazz.getName()).append(' ').append(clazz2.getName()).append(' ').append(string2);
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
        Method method = 4C.c(clazz, string, clazz2, n, classArray);
        if (method != null) {
            return method;
        }
        Class<?>[] classArray2 = clazz.getInterfaces();
        if (classArray2 != null) {
            for (int i = 0; i < classArray2.length; ++i) {
                method = 4C.d(classArray2[i], string, clazz2, n, classArray);
                if (method == null) continue;
                return method;
            }
        }
        return null;
    }

    private static Method h(long l, long l2) {
        int n = 4C.e(l, l2);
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
                clazz3 = 4C.f(Long.parseLong(string2.substring(0, n3), 36), 0L);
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
                    clazz2 = 4C.f(Long.parseLong(string2.substring(n6, n7), 36), 0L);
                    if (i < n2) {
                        classArray2[i] = clazz2;
                    }
                    n6 = n7 + 1;
                }
                clazz = clazz3;
                do {
                    if ((classArray = 4C.c(clazz, string, clazz2, n2, classArray2)) != null) {
                        4C.b[n] = classArray;
                        return classArray;
                    }
                    if (clazz.getName().equals( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 4C.class, 10889))) break block10;
                } while ((clazz = clazz.getSuperclass()) != null);
                clazz = 4C.f( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 4C.class, 19674), 0L);
            }
            clazz = clazz3;
            while (true) {
                if ((classArray = clazz.getInterfaces()) != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        Method method = 4C.d(classArray[i], string, clazz2, n2, classArray2);
                        if (method == null) continue;
                        4C.b[n] = method;
                        return method;
                    }
                }
                if (clazz.getName().equals( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 4C.class, 10890))) break;
                if ((clazz = clazz.getSuperclass()) != null) continue;
                clazz = 4C.f( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 4C.class, 19675), 0L);
            }
            StringBuffer stringBuffer = new StringBuffer();
            stringBuffer.append( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 4C.class, 10891)).append(clazz3.getName()).append(' ').append(clazz2.getName()).append(' ').append(string).append('(');
            int n8 = 0;
            while (n8 < n2) {
                stringBuffer.append(classArray2[n8].getName());
                if (++n8 >= n2) continue;
                stringBuffer.append( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 4C.class, 10892));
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
            if (c == '\u00e8' || c == '\u00ea' || c == 'i' || c == '\u00cf') {
                field = 4C.g(l, l2);
                Class<?> clazz = field.getDeclaringClass();
                String string2 = field.getName();
                Class<?> clazz2 = field.getType();
                methodHandle = c == '\u00e8' ? lookup.findGetter(clazz, string2, clazz2) : (c == '\u00ea' ? lookup.findSetter(clazz, string2, clazz2) : (c == 'i' ? lookup.findStaticGetter(clazz, string2, clazz2) : lookup.findStaticSetter(clazz, string2, clazz2)));
            } else {
                method = 4C.h(l, l2);
                Class<?> clazz = method.getDeclaringClass();
                String string3 = method.getName();
                MethodType methodType2 = MethodType.methodType(method.getReturnType(), method.getParameterTypes());
                methodHandle = c == 'I' ? lookup.findVirtual(clazz, string3, methodType2) : (c == '\u00f8' ? lookup.findStatic(clazz, string3, methodType2) : lookup.findSpecial(clazz, string3, methodType2, clazz));
            }
            return MethodHandles.dropArguments(methodHandle, methodType.parameterCount() - 2, new Class[]{Long.TYPE, Long.TYPE});
        }
        catch (Exception exception) {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append(exception.getClass().getName()).append( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 4C.class, 10893)).append(field != null ? field.toString() : (method != null ? method.toString() : ( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 4C.class, 10894)))).append( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 4C.class, 10895)).append(exception.toString());
            throw new RuntimeException(stringBuilder.toString());
        }
    }

    private static Object b(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, MethodType methodType, Object[] objectArray) {
        int n = objectArray.length - 2;
        long l = (Long)objectArray[n];
        long l2 = (Long)objectArray[++n];
        MethodHandle methodHandle = 4C.b(lookup, mutableCallSite, string, methodType, l, l2);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(methodHandle, methodType));
        return methodHandle.asSpreader(Object[].class, objectArray.length).invoke(objectArray);
    }

    private static CallSite b(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        try {
            mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(cfr_ldc_0().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string, methodType), methodType));
        }
        catch (Exception exception) {
            throw new RuntimeException(( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 4C.class, 10896)) + ( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 4C.class, 10897)) + string + ( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 4C.class, 10898)) + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle cfr_ldc_0() {
        try {
            return MethodHandles.lookup().findStatic(4C.class, "b", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;[Ljava/lang/Object;)Ljava/lang/Object;", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }
}

