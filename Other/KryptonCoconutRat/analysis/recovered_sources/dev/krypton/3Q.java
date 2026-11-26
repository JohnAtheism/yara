/*
 * Decompiled with CFR 0.152.
 */
package dev.krypton;

import dev.krypton.2l;
import dev.krypton.3V;
import dev.krypton.Constants;
import dev.krypton.d;
import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodHandles;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.util.function.Consumer;
import net.minecraft.class_437;

/*
 * Illegal identifiers - consider using --renameillegalidents true
 * Uses jvm11+ dynamic constants - pseudocode provided - see https://www.benf.org/other/cfr/dynamic-constants.html
 */
public class 3Q
extends 3V {
    private final Consumer 4;
    private final class_437 2;
    private static final long a = d.a(-631744697802332780L, 7575119827459632134L, MethodHandles.lookup().lookupClass()).a(235020537180678L);
    private static final Object[] C = new Object[12];
    private static final String[] D = new String[12];
    private static transient /* synthetic */ String cmWrSlCggW = "LW+1JyYu6mHVMTAY5UwneZMFiBc3gyeJo7/AqXBycJU=";

    public 3Q(String string, 2l l, long l2, Consumer consumer, class_437 class_4372) {
        long l3 = ((l2 = a ^ l2) ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", dev.krypton.3Q.class, 13317))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", dev.krypton.3Q.class, 13318));
        super(string, l, l3,  /* dynamic constant */ (double)Constants.cd("c", MethodHandles.lookup(), "cd", dev.krypton.3Q.class, 1281), null);
        this.4 = consumer;
        this.2 = class_4372;
    }

    @Override
    protected void 3A(Object[] objectArray) {
    }

    @Override
    protected void 37(Object[] objectArray) {
        long l = (Long)objectArray[2];
        dev.krypton.3Q.j("g", (Object)dev.krypton.3Q.j("\u00f3", (Object)this, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", dev.krypton.3Q.class, 13319)), (long)l), (Object)objectArray[0], (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", dev.krypton.3Q.class, 13320)), (long)l);
        dev.krypton.3Q.j("g", (Object)dev.krypton.3Q.j("\u00ec", (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", dev.krypton.3Q.class, 13321)), (long)l), (Object)dev.krypton.3Q.j("\u00f3", (Object)this, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", dev.krypton.3Q.class, 13322)), (long)l), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", dev.krypton.3Q.class, 13323)), (long)l);
    }

    @Override
    protected void 3(int n, int n2, short s) {
        long l = (long)n << 32 | (long)n2 << 48 >>> 32 | (long)s << 48 >>> 48;
        dev.krypton.3Q.j("g", (Object)dev.krypton.3Q.j("\u00ec", (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", dev.krypton.3Q.class, 13324)), (long)l), (Object)dev.krypton.3Q.j("\u00f3", (Object)this, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", dev.krypton.3Q.class, 13325)), (long)l), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", dev.krypton.3Q.class, 13326)), (long)l);
    }

    static {
        dev.krypton.3Q.d();
    }

    private static int m(long l, long l2) {
        int n;
        int n2;
        int n3 = (int)((l ^= l2 << 48 | l2) >>> 46);
        if (D[n3] != null) {
            return n3;
        }
        Object object = C[n3];
        if (!(object instanceof String)) {
            return n3;
        }
        int n4 = 0;
        n4 = switch ((int)(l >>> 42 & 0x3FL)) {
            case 0 -> 38;
            case 1 -> 59;
            case 2 -> 0;
            case 3 -> 54;
            case 4 -> 62;
            case 5 -> 31;
            case 6 -> 58;
            case 7 -> 50;
            case 8 -> 3;
            case 9 -> 20;
            case 10 -> 21;
            case 11 -> 46;
            case 12 -> 52;
            case 13 -> 29;
            case 14 -> 5;
            case 15 -> 18;
            case 16 -> 11;
            case 17 -> 6;
            case 18 -> 53;
            case 19 -> 63;
            case 20 -> 8;
            case 21 -> 37;
            case 22 -> 27;
            case 23 -> 41;
            case 24 -> 48;
            case 25 -> 22;
            case 26 -> 43;
            case 27 -> 15;
            case 28 -> 45;
            case 29 -> 7;
            case 30 -> 12;
            case 31 -> 13;
            case 32 -> 28;
            case 33 -> 35;
            case 34 -> 44;
            case 35 -> 2;
            case 36 -> 61;
            case 37 -> 49;
            case 38 -> 30;
            case 39 -> 55;
            case 40 -> 4;
            case 41 -> 36;
            case 42 -> 60;
            case 43 -> 47;
            case 44 -> 10;
            case 45 -> 32;
            case 46 -> 1;
            case 47 -> 26;
            case 48 -> 9;
            case 49 -> 14;
            case 50 -> 25;
            case 51 -> 19;
            case 52 -> 39;
            case 53 -> 23;
            case 54 -> 24;
            case 55 -> 17;
            case 56 -> 40;
            case 57 -> 51;
            case 58 -> 57;
            case 59 -> 16;
            case 60 -> 33;
            case 61 -> 34;
            case 62 -> 56;
            default -> 42;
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
        dev.krypton.3Q.D[n3] = new String(cArray);
        return n3;
    }

    private static void d() {
        Object[] objectArray = C;
        C[0] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", dev.krypton.3Q.class, 7878);
        objectArray[1] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", dev.krypton.3Q.class, 7879);
        objectArray[2] = Void.TYPE;
        dev.krypton.3Q.D[2] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", dev.krypton.3Q.class, 7880);
        objectArray[3] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", dev.krypton.3Q.class, 7881);
        objectArray[4] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", dev.krypton.3Q.class, 7882);
        objectArray[5] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", dev.krypton.3Q.class, 7883);
        objectArray[6] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", dev.krypton.3Q.class, 7884);
        objectArray[7] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", dev.krypton.3Q.class, 7885);
        objectArray[8] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", dev.krypton.3Q.class, 7886);
        objectArray[9] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", dev.krypton.3Q.class, 7887);
        objectArray[10] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", dev.krypton.3Q.class, 7888);
        Object[] objectArray2 = objectArray;
        objectArray[11] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", dev.krypton.3Q.class, 7889);
    }

    private static Class n(long l, long l2) {
        Object object;
        Class<?> clazz;
        block2: {
            clazz = null;
            int n = dev.krypton.3Q.m(l, l2);
            object = C[n];
            try {
                if (!(object instanceof String)) break block2;
                dev.krypton.3Q.C[n] = clazz = Class.forName(D[n]);
            }
            catch (Exception exception) {
                throw new RuntimeException(exception.toString());
            }
        }
        clazz = (Class<?>)object;
        return clazz;
    }

    private static Field g(Class clazz, String string, Class clazz2) {
        for (Field field : clazz.getDeclaredFields()) {
            if (!field.getName().equals(string) || field.getType() != clazz2) continue;
            return field;
        }
        return null;
    }

    private static Field h(Class clazz, String string, Class clazz2) {
        Field field = dev.krypton.3Q.g(clazz, string, clazz2);
        if (field != null) {
            return field;
        }
        Class<?>[] classArray = clazz.getInterfaces();
        if (classArray != null) {
            for (int i = 0; i < classArray.length; ++i) {
                field = dev.krypton.3Q.h(classArray[i], string, clazz2);
                if (field == null) continue;
                return field;
            }
        }
        return null;
    }

    private static Field o(long l, long l2) {
        int n = dev.krypton.3Q.m(l, l2);
        Object object = C[n];
        if (object instanceof String) {
            String string = D[n];
            int n2 = string.indexOf(8);
            Class clazz = dev.krypton.3Q.n(Long.parseLong(string.substring(0, n2), 36), 0L);
            int n3 = string.indexOf(8, ++n2);
            String string2 = string.substring(n2, n3);
            Class clazz2 = dev.krypton.3Q.n(Long.parseLong(string.substring(++n3), 36), 0L);
            Class clazz3 = clazz;
            while (true) {
                Field field;
                if ((field = dev.krypton.3Q.g(clazz3, string2, clazz2)) != null) {
                    dev.krypton.3Q.C[n] = field;
                    return field;
                }
                Class<?>[] classArray = clazz3.getInterfaces();
                if (classArray != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        field = dev.krypton.3Q.h(classArray[i], string2, clazz2);
                        if (field == null) continue;
                        dev.krypton.3Q.C[n] = field;
                        return field;
                    }
                }
                if (clazz3.getName().equals( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", dev.krypton.3Q.class, 7890))) break;
                if ((clazz3 = clazz3.getSuperclass()) != null) continue;
                clazz3 = dev.krypton.3Q.n( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", dev.krypton.3Q.class, 13327), 0L);
            }
            StringBuffer stringBuffer = new StringBuffer();
            stringBuffer.append( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", dev.krypton.3Q.class, 7891)).append(clazz.getName()).append(' ').append(clazz2.getName()).append(' ').append(string2);
            throw new RuntimeException(stringBuffer.toString());
        }
        return (Field)object;
    }

    private static Method g(Class clazz, String string, Class clazz2, int n, Class[] classArray) {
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

    private static Method h(Class clazz, String string, Class clazz2, int n, Class[] classArray) {
        Method method = dev.krypton.3Q.g(clazz, string, clazz2, n, classArray);
        if (method != null) {
            return method;
        }
        Class<?>[] classArray2 = clazz.getInterfaces();
        if (classArray2 != null) {
            for (int i = 0; i < classArray2.length; ++i) {
                method = dev.krypton.3Q.h(classArray2[i], string, clazz2, n, classArray);
                if (method == null) continue;
                return method;
            }
        }
        return null;
    }

    private static Method p(long l, long l2) {
        int n = dev.krypton.3Q.m(l, l2);
        Object object = C[n];
        if (object instanceof String) {
            Class<?>[] classArray;
            Class clazz;
            Class clazz2;
            Class[] classArray2;
            int n2;
            String string;
            Class clazz3;
            block10: {
                String string2 = D[n];
                int n3 = string2.indexOf(8);
                clazz3 = dev.krypton.3Q.n(Long.parseLong(string2.substring(0, n3), 36), 0L);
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
                    clazz2 = dev.krypton.3Q.n(Long.parseLong(string2.substring(n6, n7), 36), 0L);
                    if (i < n2) {
                        classArray2[i] = clazz2;
                    }
                    n6 = n7 + 1;
                }
                clazz = clazz3;
                do {
                    if ((classArray = dev.krypton.3Q.g(clazz, string, clazz2, n2, classArray2)) != null) {
                        dev.krypton.3Q.C[n] = classArray;
                        return classArray;
                    }
                    if (clazz.getName().equals( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", dev.krypton.3Q.class, 7892))) break block10;
                } while ((clazz = clazz.getSuperclass()) != null);
                clazz = dev.krypton.3Q.n( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", dev.krypton.3Q.class, 13328), 0L);
            }
            clazz = clazz3;
            while (true) {
                if ((classArray = clazz.getInterfaces()) != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        Method method = dev.krypton.3Q.h(classArray[i], string, clazz2, n2, classArray2);
                        if (method == null) continue;
                        dev.krypton.3Q.C[n] = method;
                        return method;
                    }
                }
                if (clazz.getName().equals( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", dev.krypton.3Q.class, 7893))) break;
                if ((clazz = clazz.getSuperclass()) != null) continue;
                clazz = dev.krypton.3Q.n( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", dev.krypton.3Q.class, 13329), 0L);
            }
            StringBuffer stringBuffer = new StringBuffer();
            stringBuffer.append( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", dev.krypton.3Q.class, 7894)).append(clazz3.getName()).append(' ').append(clazz2.getName()).append(' ').append(string).append('(');
            int n8 = 0;
            while (n8 < n2) {
                stringBuffer.append(classArray2[n8].getName());
                if (++n8 >= n2) continue;
                stringBuffer.append( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", dev.krypton.3Q.class, 7895));
            }
            stringBuffer.append(')');
            throw new RuntimeException(stringBuffer.toString());
        }
        return (Method)object;
    }

    private static MethodHandle d(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, MethodType methodType, long l, long l2) {
        char c = string.charAt(0);
        MethodHandle methodHandle = null;
        Field field = null;
        Method method = null;
        try {
            if (c == '\u00f3' || c == '\u00df' || c == '\u00ec' || c == '\u00c5') {
                field = dev.krypton.3Q.o(l, l2);
                Class<?> clazz = field.getDeclaringClass();
                String string2 = field.getName();
                Class<?> clazz2 = field.getType();
                methodHandle = c == '\u00f3' ? lookup.findGetter(clazz, string2, clazz2) : (c == '\u00df' ? lookup.findSetter(clazz, string2, clazz2) : (c == '\u00ec' ? lookup.findStaticGetter(clazz, string2, clazz2) : lookup.findStaticSetter(clazz, string2, clazz2)));
            } else {
                method = dev.krypton.3Q.p(l, l2);
                Class<?> clazz = method.getDeclaringClass();
                String string3 = method.getName();
                MethodType methodType2 = MethodType.methodType(method.getReturnType(), method.getParameterTypes());
                methodHandle = c == 'g' ? lookup.findVirtual(clazz, string3, methodType2) : (c == '\u00a4' ? lookup.findStatic(clazz, string3, methodType2) : lookup.findSpecial(clazz, string3, methodType2, clazz));
            }
            return MethodHandles.dropArguments(methodHandle, methodType.parameterCount() - 2, new Class[]{Long.TYPE, Long.TYPE});
        }
        catch (Exception exception) {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append(exception.getClass().getName()).append( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", dev.krypton.3Q.class, 7896)).append(field != null ? field.toString() : (method != null ? method.toString() : ( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", dev.krypton.3Q.class, 7897)))).append( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", dev.krypton.3Q.class, 7898)).append(exception.toString());
            throw new RuntimeException(stringBuilder.toString());
        }
    }

    private static Object d(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, MethodType methodType, Object[] objectArray) {
        int n = objectArray.length - 2;
        long l = (Long)objectArray[n];
        long l2 = (Long)objectArray[++n];
        MethodHandle methodHandle = dev.krypton.3Q.d(lookup, mutableCallSite, string, methodType, l, l2);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(methodHandle, methodType));
        return methodHandle.asSpreader(Object[].class, objectArray.length).invoke(objectArray);
    }

    private static CallSite j(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        try {
            mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(cfr_ldc_0().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string, methodType), methodType));
        }
        catch (Exception exception) {
            throw new RuntimeException(( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", dev.krypton.3Q.class, 7899)) + ( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", dev.krypton.3Q.class, 7900)) + string + ( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", dev.krypton.3Q.class, 7901)) + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle cfr_ldc_0() {
        try {
            return MethodHandles.lookup().findStatic(3Q.class, "d", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;[Ljava/lang/Object;)Ljava/lang/Object;", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }
}

