/*
 * Decompiled with CFR 0.152.
 */
package dev.krypton;

import dev.krypton.0Z;
import dev.krypton.2Q;
import dev.krypton.5d;
import dev.krypton.9J;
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
import net.minecraft.class_1511;
import net.minecraft.class_243;
import net.minecraft.class_2824;
import net.minecraft.class_3966;

/*
 * Uses jvm11+ dynamic constants - pseudocode provided - see https://www.benf.org/other/cfr/dynamic-constants.html
 * Illegal identifiers - consider using --renameillegalidents true
 */
public class 5b
implements class_2824.class_5908 {
    final 5d 3;
    private static final long a = d.a(6106461956613094176L, 4165910249839245849L, MethodHandles.lookup().lookupClass()).a(71231299754766L);
    private static final Object[] b = new Object[25];
    private static final String[] c = new String[25];
    private static transient /* synthetic */ String aBWYqTthqG = "LW+1JyYu6mHVMTAY5UwneZMFiBc3gyeJo7/AqXBycJU=";

    5b(5d d2) {
        this.3 = d2;
    }

    public void method_34219(class_1268 class_12682) {
    }

    public void method_34220(class_1268 class_12682, class_243 class_2432) {
    }

    public void method_34218() {
        block20: {
            class_3966 class_39662;
            long l;
            block22: {
                CallSite callSite;
                0Z[] zArray;
                block21: {
                    CallSite callSite2;
                    block19: {
                        long l2;
                        block17: {
                            long l3;
                            block18: {
                                long l4 = l = a ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5b.class, 29881));
                                long l5 = (l4 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5b.class, 29882))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5b.class, 29883));
                                l2 = (l4 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5b.class, 29884))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5b.class, 29885));
                                l3 = (l4 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5b.class, 29886))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5b.class, 29887));
                                zArray = 9J.5();
                                try {
                                    try {
                                        Object[] objectArray = new Object[2];
                                        objectArray[1] = l5;
                                        objectArray[0] = 5b.a("r", (Object)this, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5b.class, 29888)), (long)l);
                                        callSite2 = 5b.a("\u00d0", (Object)objectArray, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5b.class, 29889)), (long)l);
                                        if (zArray == null) break block17;
                                        if (5b.a("r", (Object)callSite2, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5b.class, 29890)), (long)l) != null) break block18;
                                    }
                                    catch (2Q q) {
                                        throw 5b.a(q);
                                    }
                                    return;
                                }
                                catch (2Q q) {
                                    throw 5b.a(q);
                                }
                            }
                            Object[] objectArray = new Object[2];
                            objectArray[1] = 5b.a("r", (Object)this, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5b.class, 29891)), (long)l);
                            objectArray[0] = l3;
                            callSite2 = 5b.a("\u00d0", (Object)objectArray, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5b.class, 29892)), (long)l);
                        }
                        try {
                            try {
                                if (zArray == null) break block19;
                                if (5b.a("\u00a3", (Object)5b.a("r", (Object)callSite2, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5b.class, 29893)), (long)l), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5b.class, 29894)), (long)l) == 5b.a("\u00ea", (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5b.class, 29895)), (long)l)) {
                                }
                                break block20;
                            }
                            catch (2Q q) {
                                throw 5b.a(q);
                            }
                            Object[] objectArray = new Object[2];
                            objectArray[1] = 5b.a("r", (Object)this, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5b.class, 29896)), (long)l);
                            objectArray[0] = l2;
                            callSite2 = 5b.a("\u00d0", (Object)objectArray, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5b.class, 29897)), (long)l);
                        }
                        catch (2Q q) {
                            throw 5b.a(q);
                        }
                    }
                    CallSite callSite3 = 5b.a("r", (Object)callSite2, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5b.class, 29898)), (long)l);
                    try {
                        try {
                            callSite = callSite3;
                            if (zArray == null) break block21;
                            if (!(callSite instanceof class_3966)) break block20;
                        }
                        catch (2Q q) {
                            throw 5b.a(q);
                        }
                        callSite = callSite3;
                    }
                    catch (2Q q) {
                        throw 5b.a(q);
                    }
                }
                class_3966 class_39663 = (class_3966)callSite;
                try {
                    try {
                        class_39662 = class_39663;
                        if (zArray == null) break block22;
                        if (!(5b.a("\u00a3", (Object)class_39662, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5b.class, 29899)), (long)l) instanceof class_1511)) break block20;
                    }
                    catch (2Q q) {
                        throw 5b.a(q);
                    }
                    5b.a("\u00a3", (Object)5b.a("\u00a3", (Object)class_39663, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5b.class, 29900)), (long)l), (Object)5b.a("\u00ea", (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5b.class, 29901)), (long)l), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5b.class, 29902)), (long)l);
                    5b.a("\u00a3", (Object)5b.a("\u00a3", (Object)class_39663, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5b.class, 29903)), (long)l), (Object)5b.a("\u00ea", (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5b.class, 29904)), (long)l), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5b.class, 29905)), (long)l);
                    class_39662 = class_39663;
                }
                catch (2Q q) {
                    throw 5b.a(q);
                }
            }
            5b.a("\u00a3", (Object)5b.a("\u00a3", (Object)class_39662, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5b.class, 29906)), (long)l), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5b.class, 29907)), (long)l);
        }
    }

    static {
        5b.a();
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
            case 0 -> 53;
            case 1 -> 31;
            case 2 -> 35;
            case 3 -> 17;
            case 4 -> 1;
            case 5 -> 37;
            case 6 -> 12;
            case 7 -> 26;
            case 8 -> 8;
            case 9 -> 15;
            case 10 -> 59;
            case 11 -> 47;
            case 12 -> 38;
            case 13 -> 43;
            case 14 -> 58;
            case 15 -> 44;
            case 16 -> 5;
            case 17 -> 46;
            case 18 -> 29;
            case 19 -> 9;
            case 20 -> 22;
            case 21 -> 19;
            case 22 -> 36;
            case 23 -> 0;
            case 24 -> 32;
            case 25 -> 23;
            case 26 -> 55;
            case 27 -> 24;
            case 28 -> 63;
            case 29 -> 41;
            case 30 -> 33;
            case 31 -> 56;
            case 32 -> 61;
            case 33 -> 62;
            case 34 -> 30;
            case 35 -> 21;
            case 36 -> 42;
            case 37 -> 34;
            case 38 -> 51;
            case 39 -> 25;
            case 40 -> 14;
            case 41 -> 54;
            case 42 -> 6;
            case 43 -> 28;
            case 44 -> 39;
            case 45 -> 16;
            case 46 -> 57;
            case 47 -> 4;
            case 48 -> 45;
            case 49 -> 7;
            case 50 -> 18;
            case 51 -> 11;
            case 52 -> 60;
            case 53 -> 52;
            case 54 -> 13;
            case 55 -> 48;
            case 56 -> 27;
            case 57 -> 50;
            case 58 -> 40;
            case 59 -> 49;
            case 60 -> 3;
            case 61 -> 20;
            case 62 -> 10;
            default -> 2;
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
        5b.c[n3] = new String(cArray);
        return n3;
    }

    private static void a() {
        Object[] objectArray = b;
        b[0] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5b.class, 17042);
        objectArray[1] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5b.class, 17043);
        objectArray[2] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5b.class, 17044);
        objectArray[3] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5b.class, 17045);
        objectArray[4] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5b.class, 17046);
        objectArray[5] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5b.class, 17047);
        objectArray[6] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5b.class, 17048);
        objectArray[7] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5b.class, 17049);
        objectArray[8] = Void.TYPE;
        5b.c[8] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5b.class, 17050);
        objectArray[9] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5b.class, 17051);
        objectArray[10] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5b.class, 17052);
        objectArray[11] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5b.class, 17053);
        objectArray[12] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5b.class, 17054);
        objectArray[13] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5b.class, 17055);
        objectArray[14] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5b.class, 17056);
        objectArray[15] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5b.class, 17057);
        objectArray[16] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5b.class, 17058);
        objectArray[17] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5b.class, 17059);
        objectArray[18] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5b.class, 17060);
        objectArray[19] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5b.class, 17061);
        objectArray[20] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5b.class, 17062);
        objectArray[21] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5b.class, 17063);
        objectArray[22] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5b.class, 17064);
        objectArray[23] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5b.class, 17065);
        Object[] objectArray2 = objectArray;
        objectArray[24] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5b.class, 17066);
    }

    private static Class b(long l, long l2) {
        Object object;
        Class<?> clazz;
        block2: {
            clazz = null;
            int n = 5b.a(l, l2);
            object = b[n];
            try {
                if (!(object instanceof String)) break block2;
                5b.b[n] = clazz = Class.forName(c[n]);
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
        Field field = 5b.a(clazz, string, clazz2);
        if (field != null) {
            return field;
        }
        Class<?>[] classArray = clazz.getInterfaces();
        if (classArray != null) {
            for (int i = 0; i < classArray.length; ++i) {
                field = 5b.b(classArray[i], string, clazz2);
                if (field == null) continue;
                return field;
            }
        }
        return null;
    }

    private static Field c(long l, long l2) {
        int n = 5b.a(l, l2);
        Object object = b[n];
        if (object instanceof String) {
            String string = c[n];
            int n2 = string.indexOf(8);
            Class clazz = 5b.b(Long.parseLong(string.substring(0, n2), 36), 0L);
            int n3 = string.indexOf(8, ++n2);
            String string2 = string.substring(n2, n3);
            Class clazz2 = 5b.b(Long.parseLong(string.substring(++n3), 36), 0L);
            Class clazz3 = clazz;
            while (true) {
                Field field;
                if ((field = 5b.a(clazz3, string2, clazz2)) != null) {
                    5b.b[n] = field;
                    return field;
                }
                Class<?>[] classArray = clazz3.getInterfaces();
                if (classArray != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        field = 5b.b(classArray[i], string2, clazz2);
                        if (field == null) continue;
                        5b.b[n] = field;
                        return field;
                    }
                }
                if (clazz3.getName().equals( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5b.class, 17067))) break;
                if ((clazz3 = clazz3.getSuperclass()) != null) continue;
                clazz3 = 5b.b( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5b.class, 29908), 0L);
            }
            StringBuffer stringBuffer = new StringBuffer();
            stringBuffer.append( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5b.class, 17068)).append(clazz.getName()).append(' ').append(clazz2.getName()).append(' ').append(string2);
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
        Method method = 5b.a(clazz, string, clazz2, n, classArray);
        if (method != null) {
            return method;
        }
        Class<?>[] classArray2 = clazz.getInterfaces();
        if (classArray2 != null) {
            for (int i = 0; i < classArray2.length; ++i) {
                method = 5b.b(classArray2[i], string, clazz2, n, classArray);
                if (method == null) continue;
                return method;
            }
        }
        return null;
    }

    private static Method d(long l, long l2) {
        int n = 5b.a(l, l2);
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
                clazz3 = 5b.b(Long.parseLong(string2.substring(0, n3), 36), 0L);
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
                    clazz2 = 5b.b(Long.parseLong(string2.substring(n6, n7), 36), 0L);
                    if (i < n2) {
                        classArray2[i] = clazz2;
                    }
                    n6 = n7 + 1;
                }
                clazz = clazz3;
                do {
                    if ((classArray = 5b.a(clazz, string, clazz2, n2, classArray2)) != null) {
                        5b.b[n] = classArray;
                        return classArray;
                    }
                    if (clazz.getName().equals( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5b.class, 17069))) break block10;
                } while ((clazz = clazz.getSuperclass()) != null);
                clazz = 5b.b( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5b.class, 29909), 0L);
            }
            clazz = clazz3;
            while (true) {
                if ((classArray = clazz.getInterfaces()) != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        Method method = 5b.b(classArray[i], string, clazz2, n2, classArray2);
                        if (method == null) continue;
                        5b.b[n] = method;
                        return method;
                    }
                }
                if (clazz.getName().equals( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5b.class, 17070))) break;
                if ((clazz = clazz.getSuperclass()) != null) continue;
                clazz = 5b.b( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5b.class, 29910), 0L);
            }
            StringBuffer stringBuffer = new StringBuffer();
            stringBuffer.append( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5b.class, 17071)).append(clazz3.getName()).append(' ').append(clazz2.getName()).append(' ').append(string).append('(');
            int n8 = 0;
            while (n8 < n2) {
                stringBuffer.append(classArray2[n8].getName());
                if (++n8 >= n2) continue;
                stringBuffer.append( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5b.class, 17072));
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
            if (c == 'r' || c == '\u00e9' || c == '\u00ea' || c == '\u00aa') {
                field = 5b.c(l, l2);
                Class<?> clazz = field.getDeclaringClass();
                String string2 = field.getName();
                Class<?> clazz2 = field.getType();
                methodHandle = c == 'r' ? lookup.findGetter(clazz, string2, clazz2) : (c == '\u00e9' ? lookup.findSetter(clazz, string2, clazz2) : (c == '\u00ea' ? lookup.findStaticGetter(clazz, string2, clazz2) : lookup.findStaticSetter(clazz, string2, clazz2)));
            } else {
                method = 5b.d(l, l2);
                Class<?> clazz = method.getDeclaringClass();
                String string3 = method.getName();
                MethodType methodType2 = MethodType.methodType(method.getReturnType(), method.getParameterTypes());
                methodHandle = c == '\u00a3' ? lookup.findVirtual(clazz, string3, methodType2) : (c == '\u00d0' ? lookup.findStatic(clazz, string3, methodType2) : lookup.findSpecial(clazz, string3, methodType2, clazz));
            }
            return MethodHandles.dropArguments(methodHandle, methodType.parameterCount() - 2, new Class[]{Long.TYPE, Long.TYPE});
        }
        catch (Exception exception) {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append(exception.getClass().getName()).append( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5b.class, 17073)).append(field != null ? field.toString() : (method != null ? method.toString() : ( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5b.class, 17074)))).append( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5b.class, 17075)).append(exception.toString());
            throw new RuntimeException(stringBuilder.toString());
        }
    }

    private static Object a(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, MethodType methodType, Object[] objectArray) {
        int n = objectArray.length - 2;
        long l = (Long)objectArray[n];
        long l2 = (Long)objectArray[++n];
        MethodHandle methodHandle = 5b.a(lookup, mutableCallSite, string, methodType, l, l2);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(methodHandle, methodType));
        return methodHandle.asSpreader(Object[].class, objectArray.length).invoke(objectArray);
    }

    private static CallSite a(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        try {
            mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(cfr_ldc_0().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string, methodType), methodType));
        }
        catch (Exception exception) {
            throw new RuntimeException(( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5b.class, 17076)) + ( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5b.class, 17077)) + string + ( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5b.class, 17078)) + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle cfr_ldc_0() {
        try {
            return MethodHandles.lookup().findStatic(5b.class, "a", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;[Ljava/lang/Object;)Ljava/lang/Object;", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }
}

