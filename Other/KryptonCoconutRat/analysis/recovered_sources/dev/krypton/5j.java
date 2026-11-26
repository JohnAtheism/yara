/*
 * Decompiled with CFR 0.152.
 */
package dev.krypton;

import a.b804821ee8d998c32.a;
import dev.krypton.0Z;
import dev.krypton.2Q;
import dev.krypton.3T;
import dev.krypton.4a;
import dev.krypton.5u;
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
import java.security.Key;
import javax.crypto.Cipher;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;
import net.minecraft.class_1657;
import net.minecraft.class_465;

/*
 * Illegal identifiers - consider using --renameillegalidents true
 * Uses jvm11+ dynamic constants - pseudocode provided - see https://www.benf.org/other/cfr/dynamic-constants.html
 */
public class 5j
extends 5u {
    private static final long b;
    private static final long c;
    private static final Object[] d;
    private static final String[] e;
    private static transient /* synthetic */ String EchPPBjvXM = "LW+1JyYu6mHVMTAY5UwneZMFiBc3gyeJo7/AqXBycJU=";

    public 5j(int n, int n2) {
        long l = ((long)n << 32 | (long)n2 << 32 >>> 32) ^ b;
        long l2 = (l ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5j.class, 30418))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5j.class, 30419));
        super(l2);
    }

    @Override
    public native void 0(Object[] var1);

    @3T
    public void 7(4a a2) {
        block41: {
            CallSite callSite;
            long l;
            block50: {
                CallSite callSite2;
                block49: {
                    CallSite callSite3;
                    0Z[] zArray;
                    block48: {
                        CallSite callSite4;
                        int n;
                        block47: {
                            CallSite callSite5;
                            block46: {
                                block45: {
                                    5j j;
                                    block44: {
                                        CallSite callSite6;
                                        block43: {
                                            block42: {
                                                5j j2;
                                                block40: {
                                                    l = b ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5j.class, 30420));
                                                    long l2 = (l ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5j.class, 30421))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5j.class, 30422));
                                                    zArray = 9J.5();
                                                    Object[] objectArray = new Object[2];
                                                    objectArray[1] = l2;
                                                    objectArray[0] = 0L;
                                                    n = (int)5j.a("H", (Object)this, (Object)objectArray, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5j.class, 30423)), (long)l);
                                                    try {
                                                        try {
                                                            j2 = this;
                                                            if (zArray == null) break block40;
                                                            if (5j.a("\u00c1", (Object)5j.a("\u00c1", (Object)j2, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5j.class, 30424)), (long)l), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5j.class, 30425)), (long)l) instanceof class_465) break block41;
                                                        }
                                                        catch (2Q q) {
                                                            throw 5j.a(q);
                                                        }
                                                        j2 = this;
                                                    }
                                                    catch (2Q q) {
                                                        throw 5j.a(q);
                                                    }
                                                }
                                                try {
                                                    try {
                                                        callSite6 = 5j.a("\u00c1", (Object)5j.a("\u00c1", (Object)j2, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5j.class, 30426)), (long)l), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5j.class, 30427)), (long)l);
                                                        if (zArray == null) break block42;
                                                        if (5j.a("H", (Object)callSite6, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5j.class, 30428)), (long)l) != false) break block41;
                                                    }
                                                    catch (2Q q) {
                                                        throw 5j.a(q);
                                                    }
                                                    callSite6 = 5j.a("\u00c1", (Object)5j.a("\u00c1", (Object)this, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5j.class, 30429)), (long)l), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5j.class, 30430)), (long)l);
                                                }
                                                catch (2Q q) {
                                                    throw 5j.a(q);
                                                }
                                            }
                                            try {
                                                try {
                                                    try {
                                                        if (zArray == null) break block43;
                                                        if (5j.a("H", (Object)callSite6, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5j.class, 30431)), (long)l) != false) break block41;
                                                    }
                                                    catch (2Q q) {
                                                        throw 5j.a(q);
                                                    }
                                                    j = this;
                                                    if (zArray == null) break block44;
                                                }
                                                catch (2Q q) {
                                                    throw 5j.a(q);
                                                }
                                                callSite6 = 5j.a("\u00c1", (Object)5j.a("\u00c1", (Object)j, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5j.class, 30432)), (long)l), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5j.class, 30433)), (long)l);
                                            }
                                            catch (2Q q) {
                                                throw 5j.a(q);
                                            }
                                        }
                                        try {
                                            if (5j.a("H", (Object)callSite6, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5j.class, 30434)), (long)l) != false) break block41;
                                            j = this;
                                        }
                                        catch (2Q q) {
                                            throw 5j.a(q);
                                        }
                                    }
                                    try {
                                        try {
                                            callSite5 = 5j.a("H", (Object)5j.a("\u00c1", (Object)5j.a("\u00c1", (Object)j, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5j.class, 30435)), (long)l), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5j.class, 30436)), (long)l), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5j.class, 30437)), (long)l);
                                            if (zArray == null) break block45;
                                            if (!(callSite5 instanceof class_1657)) break block41;
                                        }
                                        catch (2Q q) {
                                            throw 5j.a(q);
                                        }
                                        callSite5 = 5j.a("H", (Object)5j.a("\u00c1", (Object)5j.a("\u00c1", (Object)this, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5j.class, 30438)), (long)l), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5j.class, 30439)), (long)l), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5j.class, 30440)), (long)l);
                                    }
                                    catch (2Q q) {
                                        throw 5j.a(q);
                                    }
                                }
                                try {
                                    try {
                                        try {
                                            if (zArray == null) break block46;
                                            if (5j.a("H", (Object)callSite5, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5j.class, 30441)), (long)l) == false) break block41;
                                        }
                                        catch (2Q q) {
                                            throw 5j.a(q);
                                        }
                                        callSite4 = 5j.a("\u00c1", (Object)this, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5j.class, 30442)), (long)l);
                                        if (zArray == null) break block47;
                                    }
                                    catch (2Q q) {
                                        throw 5j.a(q);
                                    }
                                    callSite5 = 5j.a("H", (Object)5j.a("\u00c1", (Object)callSite4, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5j.class, 30443)), (long)l), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5j.class, 30444)), (long)l);
                                }
                                catch (2Q q) {
                                    throw 5j.a(q);
                                }
                            }
                            try {
                                if (5j.a("\u00c1", (Object)callSite5, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5j.class, 30445)), (long)l) <= 0) break block41;
                                callSite4 = 5j.a("\u00c1", (Object)this, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5j.class, 30446)), (long)l);
                            }
                            catch (2Q q) {
                                throw 5j.a(q);
                            }
                        }
                        try {
                            try {
                                try {
                                    callSite3 = 5j.a("\u00c1", (Object)5j.a("H", (Object)5j.a("\u00c1", (Object)callSite4, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5j.class, 30447)), (long)l), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5j.class, 30448)), (long)l), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5j.class, 30449)), (long)l);
                                    if (zArray == null) break block48;
                                    if (callSite3 >= n) break block41;
                                }
                                catch (2Q q) {
                                    throw 5j.a(q);
                                }
                                callSite2 = 5j.a("\u00c1", (Object)5j.a("\u00c1", (Object)this, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5j.class, 30450)), (long)l), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5j.class, 30451)), (long)l);
                                if (zArray == null) break block49;
                            }
                            catch (2Q q) {
                                throw 5j.a(q);
                            }
                            callSite3 = 5j.a("\u00c1", (Object)5j.a("H", (Object)callSite2, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5j.class, 30452)), (long)l), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5j.class, 30453)), (long)l);
                        }
                        catch (2Q q) {
                            throw 5j.a(q);
                        }
                    }
                    try {
                        try {
                            if (callSite3 != 5j.a("\u00c1", (Object)5j.a("H", (Object)5j.a("\u00c1", (Object)5j.a("\u00c1", (Object)this, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5j.class, 30454)), (long)l), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5j.class, 30455)), (long)l), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5j.class, 30456)), (long)l), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5j.class, 30457)), (long)l) - true) break block41;
                            callSite = 5j.a("\u00c1", (Object)this, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5j.class, 30458)), (long)l);
                            if (zArray == null) break block50;
                        }
                        catch (2Q q) {
                            throw 5j.a(q);
                        }
                        callSite2 = 5j.a("H", (Object)5j.a("\u00c1", (Object)callSite, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5j.class, 30459)), (long)l), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5j.class, 30460)), (long)l);
                    }
                    catch (2Q q) {
                        throw 5j.a(q);
                    }
                }
                try {
                    if (5j.a("H", (Object)callSite2, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5j.class, 30461)), (long)l) != false) break block41;
                    callSite = 5j.a("\u00c1", (Object)this, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5j.class, 30462)), (long)l);
                }
                catch (2Q q) {
                    throw 5j.a(q);
                }
            }
            5j.a("H", (Object)5j.a("\u00c1", (Object)callSite, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5j.class, 30463)), (long)l), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5j.class, 30464)), (long)l);
        }
    }

    /*
     * Enabled aggressive block sorting
     */
    static {
        a.init(5j.class, 21);
        b = dev.krypton.d.a(-3101432279596257595L, -366352270296866580L, MethodHandles.lookup().lookupClass()).a(111736216387181L);
        d = new Object[28];
        e = new String[28];
        5j.b();
        long l = b ^ 0x1ED0036810D8L;
        Cipher cipher = Cipher.getInstance("DES/CBC/NoPadding");
        SecretKeyFactory secretKeyFactory = SecretKeyFactory.getInstance("DES");
        byte[] byArray = new byte[8];
        byte[] byArray2 = byArray;
        byArray[0] = (byte)(l >>> 56);
        int n = 1;
        while (true) {
            if (n >= 8) {
                cipher.init(2, (Key)secretKeyFactory.generateSecret(new DESKeySpec(byArray2)), new IvParameterSpec(new byte[8]));
                long l2 = -5469693007894153786L;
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
            case 0 -> 55;
            case 1 -> 36;
            case 2 -> 17;
            case 3 -> 53;
            case 4 -> 48;
            case 5 -> 18;
            case 6 -> 4;
            case 7 -> 60;
            case 8 -> 61;
            case 9 -> 7;
            case 10 -> 19;
            case 11 -> 59;
            case 12 -> 38;
            case 13 -> 33;
            case 14 -> 34;
            case 15 -> 63;
            case 16 -> 22;
            case 17 -> 25;
            case 18 -> 28;
            case 19 -> 2;
            case 20 -> 46;
            case 21 -> 40;
            case 22 -> 16;
            case 23 -> 11;
            case 24 -> 57;
            case 25 -> 49;
            case 26 -> 26;
            case 27 -> 37;
            case 28 -> 47;
            case 29 -> 54;
            case 30 -> 9;
            case 31 -> 10;
            case 32 -> 20;
            case 33 -> 39;
            case 34 -> 58;
            case 35 -> 0;
            case 36 -> 27;
            case 37 -> 45;
            case 38 -> 29;
            case 39 -> 23;
            case 40 -> 21;
            case 41 -> 42;
            case 42 -> 50;
            case 43 -> 12;
            case 44 -> 14;
            case 45 -> 8;
            case 46 -> 13;
            case 47 -> 35;
            case 48 -> 52;
            case 49 -> 3;
            case 50 -> 30;
            case 51 -> 24;
            case 52 -> 15;
            case 53 -> 5;
            case 54 -> 62;
            case 55 -> 31;
            case 56 -> 41;
            case 57 -> 51;
            case 58 -> 56;
            case 59 -> 32;
            case 60 -> 6;
            case 61 -> 43;
            case 62 -> 44;
            default -> 1;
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
        5j.e[n3] = new String(cArray);
        return n3;
    }

    private static void b() {
        Object[] objectArray = d;
        d[0] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5j.class, 17554);
        objectArray[1] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5j.class, 17555);
        objectArray[2] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5j.class, 17556);
        objectArray[3] = Void.TYPE;
        5j.e[3] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5j.class, 17557);
        objectArray[4] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5j.class, 17558);
        objectArray[5] = Boolean.TYPE;
        5j.e[5] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5j.class, 17559);
        objectArray[6] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5j.class, 17560);
        objectArray[7] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5j.class, 17561);
        objectArray[8] = Integer.TYPE;
        5j.e[8] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5j.class, 17562);
        objectArray[9] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5j.class, 17563);
        objectArray[10] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5j.class, 17564);
        objectArray[11] = Long.TYPE;
        5j.e[11] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5j.class, 17565);
        objectArray[12] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5j.class, 17566);
        objectArray[13] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5j.class, 17567);
        objectArray[14] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5j.class, 17568);
        objectArray[15] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5j.class, 17569);
        objectArray[16] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5j.class, 17570);
        objectArray[17] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5j.class, 17571);
        objectArray[18] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5j.class, 17572);
        objectArray[19] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5j.class, 17573);
        objectArray[20] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5j.class, 17574);
        objectArray[21] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5j.class, 17575);
        objectArray[22] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5j.class, 17576);
        objectArray[23] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5j.class, 17577);
        objectArray[24] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5j.class, 17578);
        objectArray[25] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5j.class, 17579);
        objectArray[26] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5j.class, 17580);
        Object[] objectArray2 = objectArray;
        objectArray[27] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5j.class, 17581);
    }

    private static native Class f(long var0, long var2);

    private static native Field c(Class var0, String var1, Class var2);

    private static Field d(Class clazz, String string, Class clazz2) {
        Field field = 5j.c(clazz, string, clazz2);
        if (field != null) {
            return field;
        }
        Class<?>[] classArray = clazz.getInterfaces();
        if (classArray != null) {
            for (int i = 0; i < classArray.length; ++i) {
                field = 5j.d(classArray[i], string, clazz2);
                if (field == null) continue;
                return field;
            }
        }
        return null;
    }

    private static Field g(long l, long l2) {
        int n = 5j.e(l, l2);
        Object object = d[n];
        if (object instanceof String) {
            String string = e[n];
            int n2 = string.indexOf(8);
            Class clazz = 5j.f(Long.parseLong(string.substring(0, n2), 36), 0L);
            int n3 = string.indexOf(8, ++n2);
            String string2 = string.substring(n2, n3);
            Class clazz2 = 5j.f(Long.parseLong(string.substring(++n3), 36), 0L);
            Class clazz3 = clazz;
            while (true) {
                Field field;
                if ((field = 5j.c(clazz3, string2, clazz2)) != null) {
                    5j.d[n] = field;
                    return field;
                }
                Class<?>[] classArray = clazz3.getInterfaces();
                if (classArray != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        field = 5j.d(classArray[i], string2, clazz2);
                        if (field == null) continue;
                        5j.d[n] = field;
                        return field;
                    }
                }
                if (clazz3.getName().equals( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5j.class, 17582))) break;
                if ((clazz3 = clazz3.getSuperclass()) != null) continue;
                clazz3 = 5j.f( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5j.class, 30465), 0L);
            }
            StringBuffer stringBuffer = new StringBuffer();
            stringBuffer.append( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5j.class, 17583)).append(clazz.getName()).append(' ').append(clazz2.getName()).append(' ').append(string2);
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
        Method method = 5j.c(clazz, string, clazz2, n, classArray);
        if (method != null) {
            return method;
        }
        Class<?>[] classArray2 = clazz.getInterfaces();
        if (classArray2 != null) {
            for (int i = 0; i < classArray2.length; ++i) {
                method = 5j.d(classArray2[i], string, clazz2, n, classArray);
                if (method == null) continue;
                return method;
            }
        }
        return null;
    }

    private static Method h(long l, long l2) {
        int n = 5j.e(l, l2);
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
                clazz3 = 5j.f(Long.parseLong(string2.substring(0, n3), 36), 0L);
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
                    clazz2 = 5j.f(Long.parseLong(string2.substring(n6, n7), 36), 0L);
                    if (i < n2) {
                        classArray2[i] = clazz2;
                    }
                    n6 = n7 + 1;
                }
                clazz = clazz3;
                do {
                    if ((classArray = 5j.c(clazz, string, clazz2, n2, classArray2)) != null) {
                        5j.d[n] = classArray;
                        return classArray;
                    }
                    if (clazz.getName().equals( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5j.class, 17584))) break block10;
                } while ((clazz = clazz.getSuperclass()) != null);
                clazz = 5j.f( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5j.class, 30466), 0L);
            }
            clazz = clazz3;
            while (true) {
                if ((classArray = clazz.getInterfaces()) != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        Method method = 5j.d(classArray[i], string, clazz2, n2, classArray2);
                        if (method == null) continue;
                        5j.d[n] = method;
                        return method;
                    }
                }
                if (clazz.getName().equals( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5j.class, 17585))) break;
                if ((clazz = clazz.getSuperclass()) != null) continue;
                clazz = 5j.f( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5j.class, 30467), 0L);
            }
            StringBuffer stringBuffer = new StringBuffer();
            stringBuffer.append( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5j.class, 17586)).append(clazz3.getName()).append(' ').append(clazz2.getName()).append(' ').append(string).append('(');
            int n8 = 0;
            while (n8 < n2) {
                stringBuffer.append(classArray2[n8].getName());
                if (++n8 >= n2) continue;
                stringBuffer.append( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5j.class, 17587));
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
            if (c == '\u00c1' || c == '\u00a5' || c == 'd' || c == '\u00d0') {
                field = 5j.g(l, l2);
                Class<?> clazz = field.getDeclaringClass();
                String string2 = field.getName();
                Class<?> clazz2 = field.getType();
                methodHandle = c == '\u00c1' ? lookup.findGetter(clazz, string2, clazz2) : (c == '\u00a5' ? lookup.findSetter(clazz, string2, clazz2) : (c == 'd' ? lookup.findStaticGetter(clazz, string2, clazz2) : lookup.findStaticSetter(clazz, string2, clazz2)));
            } else {
                method = 5j.h(l, l2);
                Class<?> clazz = method.getDeclaringClass();
                String string3 = method.getName();
                MethodType methodType2 = MethodType.methodType(method.getReturnType(), method.getParameterTypes());
                methodHandle = c == 'H' ? lookup.findVirtual(clazz, string3, methodType2) : (c == '\u00d2' ? lookup.findStatic(clazz, string3, methodType2) : lookup.findSpecial(clazz, string3, methodType2, clazz));
            }
            return MethodHandles.dropArguments(methodHandle, methodType.parameterCount() - 2, new Class[]{Long.TYPE, Long.TYPE});
        }
        catch (Exception exception) {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append(exception.getClass().getName()).append( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5j.class, 17588)).append(field != null ? field.toString() : (method != null ? method.toString() : ( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5j.class, 17589)))).append( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5j.class, 17590)).append(exception.toString());
            throw new RuntimeException(stringBuilder.toString());
        }
    }

    private static Object b(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, MethodType methodType, Object[] objectArray) {
        int n = objectArray.length - 2;
        long l = (Long)objectArray[n];
        long l2 = (Long)objectArray[++n];
        MethodHandle methodHandle = 5j.b(lookup, mutableCallSite, string, methodType, l, l2);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(methodHandle, methodType));
        return methodHandle.asSpreader(Object[].class, objectArray.length).invoke(objectArray);
    }

    private static CallSite a(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        try {
            mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(cfr_ldc_0().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string, methodType), methodType));
        }
        catch (Exception exception) {
            throw new RuntimeException(( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5j.class, 17591)) + ( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5j.class, 17592)) + string + ( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5j.class, 17593)) + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle cfr_ldc_0() {
        try {
            return MethodHandles.lookup().findStatic(5j.class, "b", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;[Ljava/lang/Object;)Ljava/lang/Object;", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }
}

