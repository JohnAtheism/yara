/*
 * Decompiled with CFR 0.152.
 */
package dev.krypton;

import a.b804821ee8d998c32.a;
import dev.krypton.4b;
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
public class 7q
implements 1I {
    private final 1I 7;
    private float 1;
    private static final long a;
    private static final Object[] b;
    private static final String[] c;
    private static transient /* synthetic */ String hZestJjPzJ = "LW+1JyYu6mHVMTAY5UwneZMFiBc3gyeJo7/AqXBycJU=";

    public 7q(long l, 1I i) {
        l = a ^ l;
        7q.a("\u00fc", (Object)this, (float)( /* dynamic constant */ (float)Constants.cf("c", MethodHandles.lookup(), "cf", 7q.class, 823)), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 7q.class, 44575)), (long)l);
        this.7 = i;
    }

    public void 3(Object[] objectArray) {
        long l = (Long)objectArray[0];
        l = a ^ l;
        7q.a("\u00fc", (Object)this, (float)7q.a("z", (float)( /* dynamic constant */ (float)Constants.cf("c", MethodHandles.lookup(), "cf", 7q.class, 824)), (float)7q.a("z", (float)( /* dynamic constant */ (float)Constants.cf("c", MethodHandles.lookup(), "cf", 7q.class, 825)), (float)((Float)objectArray[1]).floatValue(), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 7q.class, 44576)), (long)l), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 7q.class, 44577)), (long)l), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 7q.class, 44578)), (long)l);
    }

    @Override
    public void 1(3i i) throws 6w {
        long l = a ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 7q.class, 44579));
        7q.a("\u00ed", (Object)this, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 7q.class, 44580)), (long)l).1(i);
    }

    @Override
    public boolean 4() {
        long l = a ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 7q.class, 44581));
        return 7q.a("\u00ed", (Object)this, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 7q.class, 44582)), (long)l).4();
    }

    /*
     * Unable to fully structure code
     */
    @Override
    public void 9(short[] var1_1, int var2_2, int var3_3) throws 6w {
        block11: {
            block9: {
                block10: {
                    var4_4 = 7q.a ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 7q.class, 44583));
                    var6_5 = 4b.1();
                    try {
                        v0 = this;
                        if (var6_5) break block9;
                        if (7q.a("\u00ed", (Object)v0, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 7q.class, 44584)), (long)var4_4) < ( /* dynamic constant */ (float)Constants.cf("c", MethodHandles.lookup(), "cf", 7q.class, 826))) {
                        }
                        ** GOTO lbl25
                    }
                    catch (6w v1) {
                        throw 7q.a(v1);
                    }
                    var7_6 = new short[var3_3];
                    for (var8_7 = 0; var8_7 < var3_3; ++var8_7) {
                        try {
                            var7_6[var8_7] = (short)((float)var1_1[var2_2 + var8_7] * 7q.a("\u00ed", (Object)this, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 7q.class, 44585)), (long)var4_4));
                            if (!var6_5) {
                                if (!var6_5) continue;
                                break;
                            }
                            break block10;
                        }
                        catch (6w v2) {
                            throw 7q.a(v2);
                        }
                    }
                    7q.a("\u00ed", (Object)this, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 7q.class, 44586)), (long)var4_4).9(var7_6, 0, var3_3);
                }
                try {
                    if (!var6_5) break block11;
lbl25:
                    // 2 sources

                    v0 = 7q.a("\u00ed", (Object)this, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 7q.class, 44587)), (long)var4_4);
                }
                catch (6w v3) {
                    throw 7q.a(v3);
                }
            }
            v0.9(var1_1, var2_2, var3_3);
        }
    }

    @Override
    public void 4() {
        long l = a ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 7q.class, 44588));
        7q.a("\u00ed", (Object)this, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 7q.class, 44589)), (long)l).4();
    }

    @Override
    public void 2() {
        long l = a ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 7q.class, 44590));
        7q.a("\u00ed", (Object)this, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 7q.class, 44591)), (long)l).2();
    }

    @Override
    public int 6() {
        long l = a ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 7q.class, 44592));
        return 7q.a("\u00ed", (Object)this, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 7q.class, 44593)), (long)l).6();
    }

    static {
        a.b804821ee8d998c32.a.init(7q.class, 109);
        a = d.a(-6221165310355251739L, 3666021552893899975L, MethodHandles.lookup().lookupClass()).a(127016075884307L);
        b = new Object[9];
        c = new String[9];
        7q.a();
    }

    private static 6w a(6w w) {
        return w;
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
            case 0 -> 45;
            case 1 -> 34;
            case 2 -> 0;
            case 3 -> 4;
            case 4 -> 31;
            case 5 -> 57;
            case 6 -> 47;
            case 7 -> 17;
            case 8 -> 10;
            case 9 -> 56;
            case 10 -> 46;
            case 11 -> 40;
            case 12 -> 53;
            case 13 -> 16;
            case 14 -> 13;
            case 15 -> 29;
            case 16 -> 37;
            case 17 -> 52;
            case 18 -> 61;
            case 19 -> 14;
            case 20 -> 30;
            case 21 -> 60;
            case 22 -> 62;
            case 23 -> 28;
            case 24 -> 8;
            case 25 -> 18;
            case 26 -> 55;
            case 27 -> 32;
            case 28 -> 42;
            case 29 -> 43;
            case 30 -> 49;
            case 31 -> 9;
            case 32 -> 38;
            case 33 -> 6;
            case 34 -> 35;
            case 35 -> 54;
            case 36 -> 2;
            case 37 -> 58;
            case 38 -> 11;
            case 39 -> 51;
            case 40 -> 12;
            case 41 -> 22;
            case 42 -> 36;
            case 43 -> 63;
            case 44 -> 48;
            case 45 -> 41;
            case 46 -> 39;
            case 47 -> 20;
            case 48 -> 19;
            case 49 -> 15;
            case 50 -> 27;
            case 51 -> 50;
            case 52 -> 23;
            case 53 -> 5;
            case 54 -> 59;
            case 55 -> 44;
            case 56 -> 24;
            case 57 -> 3;
            case 58 -> 1;
            case 59 -> 33;
            case 60 -> 25;
            case 61 -> 26;
            case 62 -> 21;
            default -> 7;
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
        7q.c[n3] = new String(cArray);
        return n3;
    }

    private static void a() {
        Object[] objectArray = b;
        b[0] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 7q.class, 27222);
        objectArray[1] = Float.TYPE;
        7q.c[1] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 7q.class, 27223);
        objectArray[2] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 7q.class, 27224);
        objectArray[3] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 7q.class, 27225);
        objectArray[4] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 7q.class, 27226);
        objectArray[5] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 7q.class, 27227);
        objectArray[6] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 7q.class, 27228);
        objectArray[7] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 7q.class, 27229);
        Object[] objectArray2 = objectArray;
        objectArray[8] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 7q.class, 27230);
    }

    private static Class b(long l, long l2) {
        Object object;
        Class<?> clazz;
        block2: {
            clazz = null;
            int n = 7q.a(l, l2);
            object = b[n];
            try {
                if (!(object instanceof String)) break block2;
                7q.b[n] = clazz = Class.forName(c[n]);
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
        Field field = 7q.a(clazz, string, clazz2);
        if (field != null) {
            return field;
        }
        Class<?>[] classArray = clazz.getInterfaces();
        if (classArray != null) {
            for (int i = 0; i < classArray.length; ++i) {
                field = 7q.b(classArray[i], string, clazz2);
                if (field == null) continue;
                return field;
            }
        }
        return null;
    }

    private static Field c(long l, long l2) {
        int n = 7q.a(l, l2);
        Object object = b[n];
        if (object instanceof String) {
            String string = c[n];
            int n2 = string.indexOf(8);
            Class clazz = 7q.b(Long.parseLong(string.substring(0, n2), 36), 0L);
            int n3 = string.indexOf(8, ++n2);
            String string2 = string.substring(n2, n3);
            Class clazz2 = 7q.b(Long.parseLong(string.substring(++n3), 36), 0L);
            Class clazz3 = clazz;
            while (true) {
                Field field;
                if ((field = 7q.a(clazz3, string2, clazz2)) != null) {
                    7q.b[n] = field;
                    return field;
                }
                Class<?>[] classArray = clazz3.getInterfaces();
                if (classArray != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        field = 7q.b(classArray[i], string2, clazz2);
                        if (field == null) continue;
                        7q.b[n] = field;
                        return field;
                    }
                }
                if (clazz3.getName().equals( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 7q.class, 27231))) break;
                if ((clazz3 = clazz3.getSuperclass()) != null) continue;
                clazz3 = 7q.b( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 7q.class, 44594), 0L);
            }
            StringBuffer stringBuffer = new StringBuffer();
            stringBuffer.append( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 7q.class, 27232)).append(clazz.getName()).append(' ').append(clazz2.getName()).append(' ').append(string2);
            throw new RuntimeException(stringBuffer.toString());
        }
        return (Field)object;
    }

    private static native Method a(Class var0, String var1, Class var2, int var3, Class[] var4);

    private static native Method b(Class var0, String var1, Class var2, int var3, Class[] var4);

    private static Method d(long l, long l2) {
        int n = 7q.a(l, l2);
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
                clazz3 = 7q.b(Long.parseLong(string2.substring(0, n3), 36), 0L);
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
                    clazz2 = 7q.b(Long.parseLong(string2.substring(n6, n7), 36), 0L);
                    if (i < n2) {
                        classArray2[i] = clazz2;
                    }
                    n6 = n7 + 1;
                }
                clazz = clazz3;
                do {
                    if ((classArray = 7q.a(clazz, string, clazz2, n2, classArray2)) != null) {
                        7q.b[n] = classArray;
                        return classArray;
                    }
                    if (clazz.getName().equals( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 7q.class, 27233))) break block10;
                } while ((clazz = clazz.getSuperclass()) != null);
                clazz = 7q.b( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 7q.class, 44595), 0L);
            }
            clazz = clazz3;
            while (true) {
                if ((classArray = clazz.getInterfaces()) != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        Method method = 7q.b(classArray[i], string, clazz2, n2, classArray2);
                        if (method == null) continue;
                        7q.b[n] = method;
                        return method;
                    }
                }
                if (clazz.getName().equals( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 7q.class, 27234))) break;
                if ((clazz = clazz.getSuperclass()) != null) continue;
                clazz = 7q.b( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 7q.class, 44596), 0L);
            }
            StringBuffer stringBuffer = new StringBuffer();
            stringBuffer.append( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 7q.class, 27235)).append(clazz3.getName()).append(' ').append(clazz2.getName()).append(' ').append(string).append('(');
            int n8 = 0;
            while (n8 < n2) {
                stringBuffer.append(classArray2[n8].getName());
                if (++n8 >= n2) continue;
                stringBuffer.append( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 7q.class, 27236));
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
            if (c == '\u00ed' || c == '\u00fc' || c == 'V' || c == '\u00ee') {
                field = 7q.c(l, l2);
                Class<?> clazz = field.getDeclaringClass();
                String string2 = field.getName();
                Class<?> clazz2 = field.getType();
                methodHandle = c == '\u00ed' ? lookup.findGetter(clazz, string2, clazz2) : (c == '\u00fc' ? lookup.findSetter(clazz, string2, clazz2) : (c == 'V' ? lookup.findStaticGetter(clazz, string2, clazz2) : lookup.findStaticSetter(clazz, string2, clazz2)));
            } else {
                method = 7q.d(l, l2);
                Class<?> clazz = method.getDeclaringClass();
                String string3 = method.getName();
                MethodType methodType2 = MethodType.methodType(method.getReturnType(), method.getParameterTypes());
                methodHandle = c == 'R' ? lookup.findVirtual(clazz, string3, methodType2) : (c == 'z' ? lookup.findStatic(clazz, string3, methodType2) : lookup.findSpecial(clazz, string3, methodType2, clazz));
            }
            return MethodHandles.dropArguments(methodHandle, methodType.parameterCount() - 2, new Class[]{Long.TYPE, Long.TYPE});
        }
        catch (Exception exception) {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append(exception.getClass().getName()).append( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 7q.class, 27237)).append(field != null ? field.toString() : (method != null ? method.toString() : ( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 7q.class, 27238)))).append( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 7q.class, 27239)).append(exception.toString());
            throw new RuntimeException(stringBuilder.toString());
        }
    }

    private static Object a(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, MethodType methodType, Object[] objectArray) {
        int n = objectArray.length - 2;
        long l = (Long)objectArray[n];
        long l2 = (Long)objectArray[++n];
        MethodHandle methodHandle = 7q.a(lookup, mutableCallSite, string, methodType, l, l2);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(methodHandle, methodType));
        return methodHandle.asSpreader(Object[].class, objectArray.length).invoke(objectArray);
    }

    private static CallSite a(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        try {
            mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(cfr_ldc_0().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string, methodType), methodType));
        }
        catch (Exception exception) {
            throw new RuntimeException(( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 7q.class, 27240)) + ( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 7q.class, 27241)) + string + ( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 7q.class, 27242)) + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle cfr_ldc_0() {
        try {
            return MethodHandles.lookup().findStatic(7q.class, "a", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;[Ljava/lang/Object;)Ljava/lang/Object;", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }
}

