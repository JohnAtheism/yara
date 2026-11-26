/*
 * Decompiled with CFR 0.152.
 */
package dev.krypton;

import a.b804821ee8d998c32.a;
import dev.krypton.0U;
import dev.krypton.2Q;
import dev.krypton.2g;
import dev.krypton.3T;
import dev.krypton.5u;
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
import java.util.ArrayList;
import java.util.List;
import javax.crypto.Cipher;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;
import net.minecraft.class_1297;
import net.minecraft.class_1299;

/*
 * Illegal identifiers - consider using --renameillegalidents true
 * Uses jvm11+ dynamic constants - pseudocode provided - see https://www.benf.org/other/cfr/dynamic-constants.html
 */
public class 59
extends 5u {
    private static final long b;
    private static final long c;
    private static final Object[] d;
    private static final String[] e;
    private static transient /* synthetic */ String fJNXsvcTzq = "LW+1JyYu6mHVMTAY5UwneZMFiBc3gyeJo7/AqXBycJU=";

    public 59(int n, int n2) {
        long l = ((long)n << 32 | (long)n2 << 32 >>> 32) ^ b;
        long l2 = (l ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 59.class, 22329))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 59.class, 22330));
        super(l2);
    }

    @Override
    public native void 0(Object[] var1);

    @Override
    public native void 4();

    @3T
    public void 7(2g g) {
        long l = b ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 59.class, 22331));
        long l2 = (l ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 59.class, 22332))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 59.class, 22333));
        try {
            Object[] objectArray = new Object[2];
            objectArray[1] = 59.a("\u00d5", (Object)59.a("Z", (Object)g, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 59.class, 22334)), (long)l), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 59.class, 22335)), (long)l);
            objectArray[0] = l2;
            if (59.a("\u00d5", (Object)this, (Object)objectArray, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 59.class, 22336)), (long)l) != false) {
                59.a("\u00d5", (Object)g, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 59.class, 22337)), (long)l);
            }
        }
        catch (2Q q) {
            throw 59.a(q);
        }
    }

    private void 5Z(Object[] objectArray) {
        long l = (Long)objectArray[0];
        long l2 = l = b ^ l;
        long l3 = (l2 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 59.class, 22338))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 59.class, 22339));
        long l4 = (l2 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 59.class, 22340))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 59.class, 22341));
        CallSite callSite = 59.a("Z", (Object)59.a("Z", (Object)this, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 59.class, 22342)), (long)l), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 59.class, 22343)), (long)l);
        try {
            if (callSite == null) {
                return;
            }
        }
        catch (2Q q) {
            throw 59.a(q);
        }
        ArrayList arrayList = new ArrayList();
        59.a("\u00d5", (Object)59.a("\u00d5", (Object)callSite, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 59.class, 22344)), (long)l), arg_0 -> this.0(arrayList, l3, arg_0), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 59.class, 22345)), (long)l);
        59.a("\u00d5", arrayList, arg_0 -> 59.4(l4, arg_0), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 59.class, 22346)), (long)l);
    }

    private boolean 9(Object[] objectArray) {
        Object object;
        block10: {
            block9: {
                block11: {
                    class_1299 class_12992;
                    String[] stringArray;
                    class_1299 class_12993;
                    long l;
                    block8: {
                        l = (Long)objectArray[0];
                        class_12993 = (class_1299)objectArray[1];
                        l = b ^ l;
                        stringArray = 0U.0();
                        try {
                            class_12992 = class_12993;
                            if (stringArray != null) break block8;
                            if (class_12992 == null) break block9;
                        }
                        catch (2Q q) {
                            throw 59.a(q);
                        }
                        class_12992 = class_12993;
                    }
                    try {
                        try {
                            try {
                                object = 59.a("\u00d5", (Object)class_12992, (Object)59.a("\u00ec", (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 59.class, 22347)), (long)l), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 59.class, 22348)), (long)l);
                                if (stringArray != null) break block10;
                                if (object) break block11;
                            }
                            catch (2Q q) {
                                throw 59.a(q);
                            }
                            object = 59.a("\u00d5", (Object)class_12993, (Object)59.a("\u00ec", (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 59.class, 22349)), (long)l), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 59.class, 22350)), (long)l);
                            if (stringArray != null) break block10;
                        }
                        catch (2Q q) {
                            throw 59.a(q);
                        }
                        if (!object) break block9;
                    }
                    catch (2Q q) {
                        throw 59.a(q);
                    }
                }
                object = true;
                break block10;
            }
            object = false;
        }
        return object;
    }

    private static void 4(long l, class_1297 class_12972) {
        block5: {
            class_1297 class_12973;
            block4: {
                l = b ^ l;
                String[] stringArray = 0U.0();
                try {
                    try {
                        class_12973 = class_12972;
                        if (stringArray != null) break block4;
                        if (59.a("\u00d5", (Object)class_12973, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 59.class, 22351)), (long)l) != false) break block5;
                    }
                    catch (2Q q) {
                        throw 59.a(q);
                    }
                    class_12973 = class_12972;
                }
                catch (2Q q) {
                    throw 59.a(q);
                }
            }
            59.a("\u00d5", (Object)class_12973, (Object)59.a("\u00ec", (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 59.class, 22352)), (long)l), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 59.class, 22353)), (long)l);
        }
    }

    private void 0(List list, long l, class_1297 class_12972) {
        block6: {
            long l2 = ((l = b ^ l) ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 59.class, 22354))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 59.class, 22355));
            String[] stringArray = 0U.0();
            try {
                CallSite callSite;
                try {
                    try {
                        if (class_12972 == null) break block6;
                        Object[] objectArray = new Object[2];
                        objectArray[1] = 59.a("\u00d5", (Object)class_12972, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 59.class, 22356)), (long)l);
                        objectArray[0] = l2;
                        callSite = 59.a("\u00d5", (Object)this, (Object)objectArray, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 59.class, 22357)), (long)l);
                        if (stringArray != null) break block6;
                    }
                    catch (2Q q) {
                        throw 59.a(q);
                    }
                    if (callSite == false) break block6;
                }
                catch (2Q q) {
                    throw 59.a(q);
                }
                callSite = 59.a("\u00d5", (Object)list, (Object)class_12972, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 59.class, 22358)), (long)l);
            }
            catch (2Q q) {
                throw 59.a(q);
            }
        }
    }

    /*
     * Enabled aggressive block sorting
     */
    static {
        a.init(59.class, 215);
        b = dev.krypton.d.a(6647715104328037034L, 8663571502568346174L, MethodHandles.lookup().lookupClass()).a(172077962074104L);
        d = new Object[44];
        e = new String[44];
        59.b();
        long l = b ^ 0x3ECEB6CF83F4L;
        Cipher cipher = Cipher.getInstance("DES/CBC/NoPadding");
        SecretKeyFactory secretKeyFactory = SecretKeyFactory.getInstance("DES");
        byte[] byArray = new byte[8];
        byte[] byArray2 = byArray;
        byArray[0] = (byte)(l >>> 56);
        int n = 1;
        while (true) {
            if (n >= 8) {
                cipher.init(2, (Key)secretKeyFactory.generateSecret(new DESKeySpec(byArray2)), new IvParameterSpec(new byte[8]));
                long l2 = 6213885372930435090L;
                byte[] byArray3 = cipher.doFinal(new byte[]{(byte)(l2 >>> 56), (byte)(l2 >>> 48), (byte)(l2 >>> 40), (byte)(l2 >>> 32), (byte)(l2 >>> 24), (byte)(l2 >>> 16), (byte)(l2 >>> 8), (byte)l2});
                c = ((long)byArray3[0] & 0xFFL) << 56 | ((long)byArray3[1] & 0xFFL) << 48 | ((long)byArray3[2] & 0xFFL) << 40 | ((long)byArray3[3] & 0xFFL) << 32 | ((long)byArray3[4] & 0xFFL) << 24 | ((long)byArray3[5] & 0xFFL) << 16 | ((long)byArray3[6] & 0xFFL) << 8 | (long)byArray3[7] & 0xFFL;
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

    private static int e(long l, long l2) {
        int n;
        int n2;
        int n3 = (int)((l ^= l2 << 48 | l2) >>> 46);
        if (e[n3] != null) {
            return n3;
        }
        Object object = d[n3];
        if (!(object instanceof String)) {
            return n3;
        }
        int n4 = 0;
        n4 = switch ((int)(l >>> 42 & 0x3FL)) {
            case 0 -> 49;
            case 1 -> 0;
            case 2 -> 28;
            case 3 -> 56;
            case 4 -> 33;
            case 5 -> 52;
            case 6 -> 30;
            case 7 -> 48;
            case 8 -> 29;
            case 9 -> 59;
            case 10 -> 9;
            case 11 -> 16;
            case 12 -> 51;
            case 13 -> 41;
            case 14 -> 55;
            case 15 -> 22;
            case 16 -> 17;
            case 17 -> 40;
            case 18 -> 45;
            case 19 -> 21;
            case 20 -> 60;
            case 21 -> 61;
            case 22 -> 43;
            case 23 -> 54;
            case 24 -> 11;
            case 25 -> 6;
            case 26 -> 20;
            case 27 -> 44;
            case 28 -> 12;
            case 29 -> 14;
            case 30 -> 35;
            case 31 -> 36;
            case 32 -> 13;
            case 33 -> 32;
            case 34 -> 23;
            case 35 -> 25;
            case 36 -> 24;
            case 37 -> 4;
            case 38 -> 3;
            case 39 -> 46;
            case 40 -> 5;
            case 41 -> 42;
            case 42 -> 38;
            case 43 -> 50;
            case 44 -> 8;
            case 45 -> 47;
            case 46 -> 10;
            case 47 -> 7;
            case 48 -> 63;
            case 49 -> 58;
            case 50 -> 53;
            case 51 -> 19;
            case 52 -> 62;
            case 53 -> 37;
            case 54 -> 15;
            case 55 -> 57;
            case 56 -> 2;
            case 57 -> 27;
            case 58 -> 31;
            case 59 -> 18;
            case 60 -> 26;
            case 61 -> 1;
            case 62 -> 39;
            default -> 34;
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
        59.e[n3] = new String(cArray);
        return n3;
    }

    private static void b() {
        Object[] objectArray = d;
        d[0] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 59.class, 13151);
        objectArray[1] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 59.class, 13152);
        objectArray[2] = Boolean.TYPE;
        59.e[2] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 59.class, 13153);
        objectArray[3] = Void.TYPE;
        59.e[3] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 59.class, 13154);
        objectArray[4] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 59.class, 13155);
        objectArray[5] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 59.class, 13156);
        objectArray[6] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 59.class, 13157);
        objectArray[7] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 59.class, 13158);
        objectArray[8] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 59.class, 13159);
        objectArray[9] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 59.class, 13160);
        objectArray[10] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 59.class, 13161);
        objectArray[11] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 59.class, 13162);
        objectArray[12] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 59.class, 13163);
        objectArray[13] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 59.class, 13164);
        objectArray[14] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 59.class, 13165);
        objectArray[15] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 59.class, 13166);
        objectArray[16] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 59.class, 13167);
        objectArray[17] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 59.class, 13168);
        objectArray[18] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 59.class, 13169);
        objectArray[19] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 59.class, 13170);
        objectArray[20] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 59.class, 13171);
        objectArray[21] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 59.class, 13172);
        objectArray[22] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 59.class, 13173);
        objectArray[23] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 59.class, 13174);
        objectArray[24] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 59.class, 13175);
        objectArray[25] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 59.class, 13176);
        objectArray[26] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 59.class, 13177);
        objectArray[27] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 59.class, 13178);
        objectArray[28] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 59.class, 13179);
        objectArray[29] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 59.class, 13180);
        objectArray[30] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 59.class, 13181);
        objectArray[31] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 59.class, 13182);
        objectArray[32] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 59.class, 13183);
        objectArray[33] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 59.class, 13184);
        objectArray[34] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 59.class, 13185);
        objectArray[35] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 59.class, 13186);
        objectArray[36] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 59.class, 13187);
        objectArray[37] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 59.class, 13188);
        objectArray[38] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 59.class, 13189);
        objectArray[39] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 59.class, 13190);
        objectArray[40] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 59.class, 13191);
        objectArray[41] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 59.class, 13192);
        objectArray[42] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 59.class, 13193);
        Object[] objectArray2 = objectArray;
        objectArray[43] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 59.class, 13194);
    }

    private static Class f(long l, long l2) {
        Object object;
        Class<?> clazz;
        block2: {
            clazz = null;
            int n = 59.e(l, l2);
            object = d[n];
            try {
                if (!(object instanceof String)) break block2;
                59.d[n] = clazz = Class.forName(e[n]);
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
        Field field = 59.c(clazz, string, clazz2);
        if (field != null) {
            return field;
        }
        Class<?>[] classArray = clazz.getInterfaces();
        if (classArray != null) {
            for (int i = 0; i < classArray.length; ++i) {
                field = 59.d(classArray[i], string, clazz2);
                if (field == null) continue;
                return field;
            }
        }
        return null;
    }

    private static Field g(long l, long l2) {
        int n = 59.e(l, l2);
        Object object = d[n];
        if (object instanceof String) {
            String string = e[n];
            int n2 = string.indexOf(8);
            Class clazz = 59.f(Long.parseLong(string.substring(0, n2), 36), 0L);
            int n3 = string.indexOf(8, ++n2);
            String string2 = string.substring(n2, n3);
            Class clazz2 = 59.f(Long.parseLong(string.substring(++n3), 36), 0L);
            Class clazz3 = clazz;
            while (true) {
                Field field;
                if ((field = 59.c(clazz3, string2, clazz2)) != null) {
                    59.d[n] = field;
                    return field;
                }
                Class<?>[] classArray = clazz3.getInterfaces();
                if (classArray != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        field = 59.d(classArray[i], string2, clazz2);
                        if (field == null) continue;
                        59.d[n] = field;
                        return field;
                    }
                }
                if (clazz3.getName().equals( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 59.class, 13195))) break;
                if ((clazz3 = clazz3.getSuperclass()) != null) continue;
                clazz3 = 59.f( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 59.class, 22359), 0L);
            }
            StringBuffer stringBuffer = new StringBuffer();
            stringBuffer.append( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 59.class, 13196)).append(clazz.getName()).append(' ').append(clazz2.getName()).append(' ').append(string2);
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
        Method method = 59.c(clazz, string, clazz2, n, classArray);
        if (method != null) {
            return method;
        }
        Class<?>[] classArray2 = clazz.getInterfaces();
        if (classArray2 != null) {
            for (int i = 0; i < classArray2.length; ++i) {
                method = 59.d(classArray2[i], string, clazz2, n, classArray);
                if (method == null) continue;
                return method;
            }
        }
        return null;
    }

    private static Method h(long l, long l2) {
        int n = 59.e(l, l2);
        Object object = d[n];
        if (object instanceof String) {
            Class<?>[] classArray;
            Class clazz;
            Class clazz2;
            Class[] classArray2;
            int n2;
            String string;
            Class clazz3;
            block10: {
                String string2 = e[n];
                int n3 = string2.indexOf(8);
                clazz3 = 59.f(Long.parseLong(string2.substring(0, n3), 36), 0L);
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
                    clazz2 = 59.f(Long.parseLong(string2.substring(n6, n7), 36), 0L);
                    if (i < n2) {
                        classArray2[i] = clazz2;
                    }
                    n6 = n7 + 1;
                }
                clazz = clazz3;
                do {
                    if ((classArray = 59.c(clazz, string, clazz2, n2, classArray2)) != null) {
                        59.d[n] = classArray;
                        return classArray;
                    }
                    if (clazz.getName().equals( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 59.class, 13197))) break block10;
                } while ((clazz = clazz.getSuperclass()) != null);
                clazz = 59.f( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 59.class, 22360), 0L);
            }
            clazz = clazz3;
            while (true) {
                if ((classArray = clazz.getInterfaces()) != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        Method method = 59.d(classArray[i], string, clazz2, n2, classArray2);
                        if (method == null) continue;
                        59.d[n] = method;
                        return method;
                    }
                }
                if (clazz.getName().equals( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 59.class, 13198))) break;
                if ((clazz = clazz.getSuperclass()) != null) continue;
                clazz = 59.f( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 59.class, 22361), 0L);
            }
            StringBuffer stringBuffer = new StringBuffer();
            stringBuffer.append( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 59.class, 13199)).append(clazz3.getName()).append(' ').append(clazz2.getName()).append(' ').append(string).append('(');
            int n8 = 0;
            while (n8 < n2) {
                stringBuffer.append(classArray2[n8].getName());
                if (++n8 >= n2) continue;
                stringBuffer.append( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 59.class, 13200));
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
            if (c == 'Z' || c == '\u00dd' || c == '\u00ec' || c == '\u00cd') {
                field = 59.g(l, l2);
                Class<?> clazz = field.getDeclaringClass();
                String string2 = field.getName();
                Class<?> clazz2 = field.getType();
                methodHandle = c == 'Z' ? lookup.findGetter(clazz, string2, clazz2) : (c == '\u00dd' ? lookup.findSetter(clazz, string2, clazz2) : (c == '\u00ec' ? lookup.findStaticGetter(clazz, string2, clazz2) : lookup.findStaticSetter(clazz, string2, clazz2)));
            } else {
                method = 59.h(l, l2);
                Class<?> clazz = method.getDeclaringClass();
                String string3 = method.getName();
                MethodType methodType2 = MethodType.methodType(method.getReturnType(), method.getParameterTypes());
                methodHandle = c == '\u00d5' ? lookup.findVirtual(clazz, string3, methodType2) : (c == 'r' ? lookup.findStatic(clazz, string3, methodType2) : lookup.findSpecial(clazz, string3, methodType2, clazz));
            }
            return MethodHandles.dropArguments(methodHandle, methodType.parameterCount() - 2, new Class[]{Long.TYPE, Long.TYPE});
        }
        catch (Exception exception) {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append(exception.getClass().getName()).append( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 59.class, 13201)).append(field != null ? field.toString() : (method != null ? method.toString() : ( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 59.class, 13202)))).append( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 59.class, 13203)).append(exception.toString());
            throw new RuntimeException(stringBuilder.toString());
        }
    }

    private static Object b(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, MethodType methodType, Object[] objectArray) {
        int n = objectArray.length - 2;
        long l = (Long)objectArray[n];
        long l2 = (Long)objectArray[++n];
        MethodHandle methodHandle = 59.b(lookup, mutableCallSite, string, methodType, l, l2);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(methodHandle, methodType));
        return methodHandle.asSpreader(Object[].class, objectArray.length).invoke(objectArray);
    }

    private static CallSite a(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        try {
            mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(cfr_ldc_0().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string, methodType), methodType));
        }
        catch (Exception exception) {
            throw new RuntimeException(( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 59.class, 13204)) + ( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 59.class, 13205)) + string + ( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 59.class, 13206)) + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle cfr_ldc_0() {
        try {
            return MethodHandles.lookup().findStatic(59.class, "b", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;[Ljava/lang/Object;)Ljava/lang/Object;", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }
}

