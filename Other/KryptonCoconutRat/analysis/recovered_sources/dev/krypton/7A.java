/*
 * Decompiled with CFR 0.152.
 */
package dev.krypton;

import a.b804821ee8d998c32.a;
import dev.krypton.2H;
import dev.krypton.2Q;
import dev.krypton.3G;
import dev.krypton.3k;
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
public class 7A {
    private static final long a;
    private static final Object[] b;
    private static final String[] c;
    private static transient /* synthetic */ String xgDJrwOkFa = "LW+1JyYu6mHVMTAY5UwneZMFiBc3gyeJo7/AqXBycJU=";

    private 7A() {
    }

    /*
     * Enabled force condition propagation
     * Lifted jumps to return sites
     */
    public static double 9(Object[] objectArray) {
        int n;
        int n2;
        3G g;
        long l;
        long l2;
        block5: {
            l2 = (Long)objectArray[1];
            l = (Long)objectArray[3];
            g = (3G)objectArray[0];
            n2 = (Integer)objectArray[2];
            l2 = a ^ l2;
            int n3 = 2H.1();
            try {
                n = n2;
                if (n3 == 0) break block5;
                if (n < 0) return  /* dynamic constant */ (double)Constants.cd("c", MethodHandles.lookup(), "cd", 7A.class, 2462);
            }
            catch (2Q q) {
                throw 7A.a(q);
            }
            n = n2;
        }
        try {
            if (n >= 7A.a("M", (Object)7A.a("M", (Object)g, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 7A.class, 43017)), (long)l2), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 7A.class, 43018)), (long)l2)) {
                return  /* dynamic constant */ (double)Constants.cd("c", MethodHandles.lookup(), "cd", 7A.class, 2462);
            }
        }
        catch (2Q q) {
            throw 7A.a(q);
        }
        CallSite callSite = 7A.a("O", (double)((double)(l - 7A.a("M", (Object)((3k)((Object)7A.a("M", (Object)7A.a("M", (Object)g, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 7A.class, 43019)), (long)l2), (int)n2, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 7A.class, 43020)), (long)l2))), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 7A.class, 43021)), (long)l2)) / ( /* dynamic constant */ (double)Constants.cd("c", MethodHandles.lookup(), "cd", 7A.class, 2463))), (double)( /* dynamic constant */ (double)Constants.cd("c", MethodHandles.lookup(), "cd", 7A.class, 2464)), (double)( /* dynamic constant */ (double)Constants.cd("c", MethodHandles.lookup(), "cd", 7A.class, 2465)), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 7A.class, 43022)), (long)l2);
        return (double)7A.a("O", (double)(( /* dynamic constant */ (double)Constants.cd("c", MethodHandles.lookup(), "cd", 7A.class, 2466)) - callSite), (double)( /* dynamic constant */ (double)Constants.cd("c", MethodHandles.lookup(), "cd", 7A.class, 2467)), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 7A.class, 43023)), (long)l2);
    }

    public static boolean 2(Object[] objectArray) {
        Object object;
        block10: {
            block12: {
                block11: {
                    3G g = (3G)objectArray[0];
                    long l = (Long)objectArray[1];
                    int n = (Integer)objectArray[2];
                    l = a ^ l;
                    int n2 = 2H.1();
                    try {
                        try {
                            try {
                                try {
                                    try {
                                        object = n;
                                        if (n2 == 0) break block10;
                                        if (object < 0) break block11;
                                    }
                                    catch (2Q q) {
                                        throw 7A.a(q);
                                    }
                                    object = n;
                                    if (n2 == 0) break block10;
                                }
                                catch (2Q q) {
                                    throw 7A.a(q);
                                }
                                if (object >= 7A.a("M", (Object)7A.a("M", (Object)g, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 7A.class, 43024)), (long)l), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 7A.class, 43025)), (long)l)) break block11;
                            }
                            catch (2Q q) {
                                throw 7A.a(q);
                            }
                            object = 7A.a("M", (Object)7A.a("M", (Object)((3k)((Object)7A.a("M", (Object)7A.a("M", (Object)g, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 7A.class, 43026)), (long)l), (int)n, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 7A.class, 43027)), (long)l))), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 7A.class, 43028)), (long)l), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 7A.class, 43029)), (long)l);
                            if (n2 == 0) break block10;
                        }
                        catch (2Q q) {
                            throw 7A.a(q);
                        }
                        if (object == 0) break block12;
                    }
                    catch (2Q q) {
                        throw 7A.a(q);
                    }
                }
                object = 1;
                break block10;
            }
            object = 0;
        }
        return (boolean)object;
    }

    static {
        a.b804821ee8d998c32.a.init(7A.class, 1);
        a = d.a(-5888200180250082717L, 509690708375429779L, MethodHandles.lookup().lookupClass()).a(157822105610957L);
        b = new Object[18];
        c = new String[18];
        7A.a();
    }

    private static 2Q a(2Q q) {
        return q;
    }

    private static native int a(long var0, long var2);

    private static void a() {
        Object[] objectArray = b;
        b[0] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 7A.class, 25975);
        objectArray[1] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 7A.class, 25976);
        objectArray[2] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 7A.class, 25977);
        objectArray[3] = Boolean.TYPE;
        7A.c[3] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 7A.class, 25978);
        objectArray[4] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 7A.class, 25979);
        objectArray[5] = Integer.TYPE;
        7A.c[5] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 7A.class, 25980);
        objectArray[6] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 7A.class, 25981);
        objectArray[7] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 7A.class, 25982);
        objectArray[8] = Double.TYPE;
        7A.c[8] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 7A.class, 25983);
        objectArray[9] = Long.TYPE;
        7A.c[9] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 7A.class, 25984);
        objectArray[10] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 7A.class, 25985);
        objectArray[11] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 7A.class, 25986);
        objectArray[12] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 7A.class, 25987);
        objectArray[13] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 7A.class, 25988);
        objectArray[14] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 7A.class, 25989);
        objectArray[15] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 7A.class, 25990);
        objectArray[16] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 7A.class, 25991);
        Object[] objectArray2 = objectArray;
        objectArray[17] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 7A.class, 25992);
    }

    private static Class b(long l, long l2) {
        Object object;
        Class<?> clazz;
        block2: {
            clazz = null;
            int n = 7A.a(l, l2);
            object = b[n];
            try {
                if (!(object instanceof String)) break block2;
                7A.b[n] = clazz = Class.forName(c[n]);
            }
            catch (Exception exception) {
                throw new RuntimeException(exception.toString());
            }
        }
        clazz = (Class<?>)object;
        return clazz;
    }

    private static native Field a(Class var0, String var1, Class var2);

    private static native Field b(Class var0, String var1, Class var2);

    private static Field c(long l, long l2) {
        int n = 7A.a(l, l2);
        Object object = b[n];
        if (object instanceof String) {
            String string = c[n];
            int n2 = string.indexOf(8);
            Class clazz = 7A.b(Long.parseLong(string.substring(0, n2), 36), 0L);
            int n3 = string.indexOf(8, ++n2);
            String string2 = string.substring(n2, n3);
            Class clazz2 = 7A.b(Long.parseLong(string.substring(++n3), 36), 0L);
            Class clazz3 = clazz;
            while (true) {
                Field field;
                if ((field = 7A.a(clazz3, string2, clazz2)) != null) {
                    7A.b[n] = field;
                    return field;
                }
                Class<?>[] classArray = clazz3.getInterfaces();
                if (classArray != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        field = 7A.b(classArray[i], string2, clazz2);
                        if (field == null) continue;
                        7A.b[n] = field;
                        return field;
                    }
                }
                if (clazz3.getName().equals( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 7A.class, 25993))) break;
                if ((clazz3 = clazz3.getSuperclass()) != null) continue;
                clazz3 = 7A.b( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 7A.class, 43030), 0L);
            }
            StringBuffer stringBuffer = new StringBuffer();
            stringBuffer.append( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 7A.class, 25994)).append(clazz.getName()).append(' ').append(clazz2.getName()).append(' ').append(string2);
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
        Method method = 7A.a(clazz, string, clazz2, n, classArray);
        if (method != null) {
            return method;
        }
        Class<?>[] classArray2 = clazz.getInterfaces();
        if (classArray2 != null) {
            for (int i = 0; i < classArray2.length; ++i) {
                method = 7A.b(classArray2[i], string, clazz2, n, classArray);
                if (method == null) continue;
                return method;
            }
        }
        return null;
    }

    private static Method d(long l, long l2) {
        int n = 7A.a(l, l2);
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
                clazz3 = 7A.b(Long.parseLong(string2.substring(0, n3), 36), 0L);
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
                    clazz2 = 7A.b(Long.parseLong(string2.substring(n6, n7), 36), 0L);
                    if (i < n2) {
                        classArray2[i] = clazz2;
                    }
                    n6 = n7 + 1;
                }
                clazz = clazz3;
                do {
                    if ((classArray = 7A.a(clazz, string, clazz2, n2, classArray2)) != null) {
                        7A.b[n] = classArray;
                        return classArray;
                    }
                    if (clazz.getName().equals( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 7A.class, 25995))) break block10;
                } while ((clazz = clazz.getSuperclass()) != null);
                clazz = 7A.b( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 7A.class, 43031), 0L);
            }
            clazz = clazz3;
            while (true) {
                if ((classArray = clazz.getInterfaces()) != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        Method method = 7A.b(classArray[i], string, clazz2, n2, classArray2);
                        if (method == null) continue;
                        7A.b[n] = method;
                        return method;
                    }
                }
                if (clazz.getName().equals( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 7A.class, 25996))) break;
                if ((clazz = clazz.getSuperclass()) != null) continue;
                clazz = 7A.b( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 7A.class, 43032), 0L);
            }
            StringBuffer stringBuffer = new StringBuffer();
            stringBuffer.append( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 7A.class, 25997)).append(clazz3.getName()).append(' ').append(clazz2.getName()).append(' ').append(string).append('(');
            int n8 = 0;
            while (n8 < n2) {
                stringBuffer.append(classArray2[n8].getName());
                if (++n8 >= n2) continue;
                stringBuffer.append( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 7A.class, 25998));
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
            if (c == 's' || c == 'W' || c == 't' || c == '$') {
                field = 7A.c(l, l2);
                Class<?> clazz = field.getDeclaringClass();
                String string2 = field.getName();
                Class<?> clazz2 = field.getType();
                methodHandle = c == 's' ? lookup.findGetter(clazz, string2, clazz2) : (c == 'W' ? lookup.findSetter(clazz, string2, clazz2) : (c == 't' ? lookup.findStaticGetter(clazz, string2, clazz2) : lookup.findStaticSetter(clazz, string2, clazz2)));
            } else {
                method = 7A.d(l, l2);
                Class<?> clazz = method.getDeclaringClass();
                String string3 = method.getName();
                MethodType methodType2 = MethodType.methodType(method.getReturnType(), method.getParameterTypes());
                methodHandle = c == 'M' ? lookup.findVirtual(clazz, string3, methodType2) : (c == 'O' ? lookup.findStatic(clazz, string3, methodType2) : lookup.findSpecial(clazz, string3, methodType2, clazz));
            }
            return MethodHandles.dropArguments(methodHandle, methodType.parameterCount() - 2, new Class[]{Long.TYPE, Long.TYPE});
        }
        catch (Exception exception) {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append(exception.getClass().getName()).append( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 7A.class, 25999)).append(field != null ? field.toString() : (method != null ? method.toString() : ( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 7A.class, 26000)))).append( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 7A.class, 26001)).append(exception.toString());
            throw new RuntimeException(stringBuilder.toString());
        }
    }

    private static native Object a(MethodHandles.Lookup var0, MutableCallSite var1, String var2, MethodType var3, Object[] var4);

    private static CallSite a(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        try {
            mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(cfr_ldc_0().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string, methodType), methodType));
        }
        catch (Exception exception) {
            throw new RuntimeException(( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 7A.class, 26002)) + ( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 7A.class, 26003)) + string + ( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 7A.class, 26004)) + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle cfr_ldc_0() {
        try {
            return MethodHandles.lookup().findStatic(7A.class, "a", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;[Ljava/lang/Object;)Ljava/lang/Object;", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }
}

