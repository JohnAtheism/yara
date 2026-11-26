/*
 * Decompiled with CFR 0.152.
 */
package dev.krypton;

import a.b804821ee8d998c32.a;
import dev.krypton.0Z;
import dev.krypton.2Q;
import dev.krypton.2i;
import dev.krypton.3T;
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
import net.minecraft.class_2885;

/*
 * Illegal identifiers - consider using --renameillegalidents true
 * Uses jvm11+ dynamic constants - pseudocode provided - see https://www.benf.org/other/cfr/dynamic-constants.html
 */
public class 50
extends 5u {
    private static final long b;
    private static final long c;
    private static final Object[] d;
    private static final String[] e;
    private static transient /* synthetic */ String FkBgaDyYBi = "LW+1JyYu6mHVMTAY5UwneZMFiBc3gyeJo7/AqXBycJU=";

    public 50(long l) {
        long l2 = ((l = b ^ l) ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 50.class, 21686))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 50.class, 21687));
        super(l2);
    }

    @Override
    public native void 0(Object[] var1);

    /*
     * Enabled force condition propagation
     * Lifted jumps to return sites
     */
    @3T
    public void 5(2i i) {
        50 v31;
        CallSite callSite;
        long l;
        block68: {
            CallSite callSite2;
            block65: {
                0Z[] zArray;
                block66: {
                    CallSite callSite3;
                    block67: {
                        CallSite callSite4;
                        CallSite callSite5;
                        CallSite callSite6;
                        block62: {
                            CallSite callSite7;
                            block63: {
                                CallSite callSite8;
                                block64: {
                                    CallSite callSite9;
                                    block61: {
                                        class_2885 class_28852;
                                        block60: {
                                            50 v4;
                                            block59: {
                                                block58: {
                                                    CallSite callSite10;
                                                    block57: {
                                                        l = b ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 50.class, 21688));
                                                        zArray = 9J.5();
                                                        callSite = 50.a("\u00e8", (Object)i, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 50.class, 21689)), (long)l);
                                                        try {
                                                            try {
                                                                callSite10 = callSite;
                                                                if (zArray == null) break block57;
                                                                if (!(callSite10 instanceof class_2885)) return;
                                                            }
                                                            catch (2Q q) {
                                                                throw 50.a(q);
                                                            }
                                                            callSite10 = callSite;
                                                        }
                                                        catch (2Q q) {
                                                            throw 50.a(q);
                                                        }
                                                    }
                                                    class_28852 = (class_2885)callSite10;
                                                    try {
                                                        if (zArray == null) {
                                                            return;
                                                        }
                                                    }
                                                    catch (2Q q) {
                                                        throw 50.a(q);
                                                    }
                                                    try {
                                                        try {
                                                            v4 = this;
                                                            if (zArray == null) break block58;
                                                            if (50.a("\u00e8", (Object)50.a("\u00e8", (Object)v4, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 50.class, 21690)), (long)l), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 50.class, 21691)), (long)l) == null) return;
                                                        }
                                                        catch (2Q q) {
                                                            throw 50.a(q);
                                                        }
                                                        v4 = this;
                                                    }
                                                    catch (2Q q) {
                                                        throw 50.a(q);
                                                    }
                                                }
                                                try {
                                                    try {
                                                        if (zArray == null) break block59;
                                                        if (50.a("\u00e8", (Object)50.a("\u00e8", (Object)v4, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 50.class, 21692)), (long)l), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 50.class, 21693)), (long)l) == null) return;
                                                    }
                                                    catch (2Q q) {
                                                        throw 50.a(q);
                                                    }
                                                    v4 = this;
                                                }
                                                catch (2Q q) {
                                                    throw 50.a(q);
                                                }
                                            }
                                            try {
                                                if (50.a("\u00d4", (Object)50.a("\u00e8", (Object)v4, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 50.class, 21694)), (long)l), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 50.class, 21695)), (long)l) != false) {
                                                    return;
                                                }
                                            }
                                            catch (2Q q) {
                                                throw 50.a(q);
                                            }
                                            try {
                                                try {
                                                    if (50.a("\u00d4", (Object)class_28852, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 50.class, 21696)), (long)l) == 50.a("\u00d6", (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 50.class, 21697)), (long)l) && 50.a("\u00d4", (Object)50.a("\u00e8", (Object)50.a("\u00e8", (Object)this, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 50.class, 21698)), (long)l), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 50.class, 21699)), (long)l), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 50.class, 21700)), (long)l) == false) break block60;
                                                    return;
                                                }
                                                catch (2Q q) {
                                                    throw 50.a(q);
                                                }
                                            }
                                            catch (2Q q) {
                                                throw 50.a(q);
                                            }
                                        }
                                        callSite = 50.a("\u00d4", (Object)50.a("\u00d4", (Object)class_28852, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 50.class, 21701)), (long)l), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 50.class, 21702)), (long)l);
                                        callSite7 = 50.a("\u00d4", (Object)50.a("\u00e8", (Object)50.a("\u00e8", (Object)this, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 50.class, 21703)), (long)l), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 50.class, 21704)), (long)l), (Object)callSite, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 50.class, 21705)), (long)l);
                                        try {
                                            try {
                                                callSite9 = callSite7;
                                                if (zArray == null) break block61;
                                                if (50.a("\u00d4", (Object)callSite9, (Object)50.a("\u00d6", (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 50.class, 21706)), (long)l), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 50.class, 21707)), (long)l) == false) return;
                                            }
                                            catch (2Q q) {
                                                throw 50.a(q);
                                            }
                                            callSite9 = callSite7;
                                        }
                                        catch (2Q q) {
                                            throw 50.a(q);
                                        }
                                    }
                                    try {
                                        if (50.a("\u00d4", (Object)((Integer)((Object)50.a("\u00d4", (Object)callSite9, (Object)50.a("\u00d6", (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 50.class, 21708)), (long)l), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 50.class, 21709)), (long)l))), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 50.class, 21710)), (long)l) == false) {
                                            return;
                                        }
                                    }
                                    catch (2Q q) {
                                        throw 50.a(q);
                                    }
                                    callSite6 = 50.a("\u00d4", (Object)50.a("\u00e8", (Object)50.a("\u00e8", (Object)this, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 50.class, 21711)), (long)l), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 50.class, 21712)), (long)l), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 50.class, 21713)), (long)l);
                                    callSite5 = 50.a("\u00d4", (Object)50.a("\u00e8", (Object)50.a("\u00e8", (Object)this, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 50.class, 21714)), (long)l), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 50.class, 21715)), (long)l), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 50.class, 21716)), (long)l);
                                    try {
                                        try {
                                            try {
                                                try {
                                                    callSite4 = 50.a("\u00d4", (Object)50.a("\u00e8", (Object)50.a("\u00e8", (Object)this, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 50.class, 21717)), (long)l), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 50.class, 21718)), (long)l), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 50.class, 21719)), (long)l);
                                                    if (zArray == null) break block62;
                                                    if (callSite4 == false) break block63;
                                                }
                                                catch (2Q q) {
                                                    throw 50.a(q);
                                                }
                                                callSite8 = callSite6;
                                                if (zArray == null) break block64;
                                            }
                                            catch (2Q q) {
                                                throw 50.a(q);
                                            }
                                            if (50.a("\u00d4", (Object)callSite8, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 50.class, 21720)), (long)l) == false) return;
                                        }
                                        catch (2Q q) {
                                            throw 50.a(q);
                                        }
                                        callSite8 = callSite5;
                                    }
                                    catch (2Q q) {
                                        throw 50.a(q);
                                    }
                                }
                                try {
                                    callSite4 = 50.a("\u00d4", (Object)callSite8, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 50.class, 21721)), (long)l);
                                    if (zArray == null) break block62;
                                    if (callSite4 != false) break block63;
                                    return;
                                }
                                catch (2Q q) {
                                    throw 50.a(q);
                                }
                            }
                            try {
                                callSite2 = 50.a("\u00d4", (Object)callSite7, (Object)50.a("\u00d6", (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 50.class, 21722)), (long)l), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 50.class, 21723)), (long)l);
                                if (zArray == null) break block65;
                                callSite4 = 50.a("\u00d4", (Object)((Integer)((Object)callSite2)), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 50.class, 21724)), (long)l);
                            }
                            catch (2Q q) {
                                throw 50.a(q);
                            }
                        }
                        try {
                            try {
                                try {
                                    try {
                                        if (callSite4 >= 4) break block66;
                                        callSite2 = callSite6;
                                        callSite3 = 50.a("\u00d6", (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 50.class, 21725)), (long)l);
                                        if (zArray == null) break block67;
                                    }
                                    catch (2Q q) {
                                        throw 50.a(q);
                                    }
                                    if (50.a("\u00d4", (Object)callSite2, (Object)callSite3, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 50.class, 21726)), (long)l) != false) return;
                                }
                                catch (2Q q) {
                                    throw 50.a(q);
                                }
                                callSite2 = callSite5;
                                if (zArray == null) break block65;
                            }
                            catch (2Q q) {
                                throw 50.a(q);
                            }
                            callSite3 = 50.a("\u00d6", (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 50.class, 21727)), (long)l);
                        }
                        catch (2Q q) {
                            throw 50.a(q);
                        }
                    }
                    try {
                        if (50.a("\u00d4", (Object)callSite2, (Object)callSite3, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 50.class, 21728)), (long)l) != false) {
                            return;
                        }
                    }
                    catch (2Q q) {
                        throw 50.a(q);
                    }
                }
                try {
                    v31 = this;
                    if (zArray == null) break block68;
                    callSite2 = 50.a("\u00d4", (Object)50.a("\u00d4", (Object)50.a("\u00e8", (Object)50.a("\u00e8", (Object)v31, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 50.class, 21729)), (long)l), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 50.class, 21730)), (long)l), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 50.class, 21731)), (long)l), (Object)50.a("\u00d6", (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 50.class, 21732)), (long)l), (Object)callSite, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 50.class, 21733)), (long)l);
                }
                catch (2Q q) {
                    throw 50.a(q);
                }
            }
            try {
                if (50.a("\u00d4", (Object)((Boolean)((Object)callSite2)), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 50.class, 21734)), (long)l) != false) {
                    return;
                }
            }
            catch (2Q q) {
                throw 50.a(q);
            }
            v31 = this;
        }
        50.a("\u00d4", (Object)50.a("\u00e8", (Object)50.a("\u00e8", (Object)v31, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 50.class, 21735)), (long)l), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 50.class, 21736)), (long)l), (Object)callSite, (Object)50.a("\u00d4", (Object)50.a("\u00d6", (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 50.class, 21737)), (long)l), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 50.class, 21738)), (long)l), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 50.class, 21739)), (long)l);
    }

    /*
     * Enabled aggressive block sorting
     */
    static {
        a.init(50.class, 26);
        b = dev.krypton.d.a(2890727496797156944L, -197651661684480788L, MethodHandles.lookup().lookupClass()).a(52764972981704L);
        d = new Object[62];
        e = new String[62];
        50.b();
        long l = b ^ 0x112BD46EEB6EL;
        Cipher cipher = Cipher.getInstance("DES/CBC/NoPadding");
        SecretKeyFactory secretKeyFactory = SecretKeyFactory.getInstance("DES");
        byte[] byArray = new byte[8];
        byte[] byArray2 = byArray;
        byArray[0] = (byte)(l >>> 56);
        int n = 1;
        while (true) {
            if (n >= 8) {
                cipher.init(2, (Key)secretKeyFactory.generateSecret(new DESKeySpec(byArray2)), new IvParameterSpec(new byte[8]));
                long l2 = -2763529385445658014L;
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
            case 0 -> 61;
            case 1 -> 36;
            case 2 -> 52;
            case 3 -> 8;
            case 4 -> 16;
            case 5 -> 1;
            case 6 -> 10;
            case 7 -> 48;
            case 8 -> 47;
            case 9 -> 29;
            case 10 -> 45;
            case 11 -> 37;
            case 12 -> 53;
            case 13 -> 56;
            case 14 -> 50;
            case 15 -> 4;
            case 16 -> 49;
            case 17 -> 27;
            case 18 -> 14;
            case 19 -> 2;
            case 20 -> 9;
            case 21 -> 55;
            case 22 -> 60;
            case 23 -> 3;
            case 24 -> 32;
            case 25 -> 59;
            case 26 -> 22;
            case 27 -> 44;
            case 28 -> 17;
            case 29 -> 23;
            case 30 -> 54;
            case 31 -> 62;
            case 32 -> 39;
            case 33 -> 31;
            case 34 -> 19;
            case 35 -> 58;
            case 36 -> 41;
            case 37 -> 20;
            case 38 -> 0;
            case 39 -> 57;
            case 40 -> 25;
            case 41 -> 21;
            case 42 -> 18;
            case 43 -> 51;
            case 44 -> 11;
            case 45 -> 40;
            case 46 -> 43;
            case 47 -> 34;
            case 48 -> 26;
            case 49 -> 46;
            case 50 -> 24;
            case 51 -> 63;
            case 52 -> 12;
            case 53 -> 33;
            case 54 -> 5;
            case 55 -> 35;
            case 56 -> 6;
            case 57 -> 7;
            case 58 -> 42;
            case 59 -> 38;
            case 60 -> 28;
            case 61 -> 15;
            case 62 -> 13;
            default -> 30;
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
        50.e[n3] = new String(cArray);
        return n3;
    }

    private static void b() {
        Object[] objectArray = d;
        d[0] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 50.class, 12606);
        objectArray[1] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 50.class, 12607);
        objectArray[2] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 50.class, 12608);
        objectArray[3] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 50.class, 12609);
        objectArray[4] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 50.class, 12610);
        objectArray[5] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 50.class, 12611);
        objectArray[6] = Boolean.TYPE;
        50.e[6] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 50.class, 12612);
        objectArray[7] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 50.class, 12613);
        objectArray[8] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 50.class, 12614);
        objectArray[9] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 50.class, 12615);
        objectArray[10] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 50.class, 12616);
        objectArray[11] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 50.class, 12617);
        objectArray[12] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 50.class, 12618);
        objectArray[13] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 50.class, 12619);
        objectArray[14] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 50.class, 12620);
        objectArray[15] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 50.class, 12621);
        objectArray[16] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 50.class, 12622);
        objectArray[17] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 50.class, 12623);
        objectArray[18] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 50.class, 12624);
        objectArray[19] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 50.class, 12625);
        objectArray[20] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 50.class, 12626);
        objectArray[21] = Integer.TYPE;
        50.e[21] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 50.class, 12627);
        objectArray[22] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 50.class, 12628);
        objectArray[23] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 50.class, 12629);
        objectArray[24] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 50.class, 12630);
        objectArray[25] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 50.class, 12631);
        objectArray[26] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 50.class, 12632);
        objectArray[27] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 50.class, 12633);
        objectArray[28] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 50.class, 12634);
        objectArray[29] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 50.class, 12635);
        objectArray[30] = Void.TYPE;
        50.e[30] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 50.class, 12636);
        objectArray[31] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 50.class, 12637);
        objectArray[32] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 50.class, 12638);
        objectArray[33] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 50.class, 12639);
        objectArray[34] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 50.class, 12640);
        objectArray[35] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 50.class, 12641);
        objectArray[36] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 50.class, 12642);
        objectArray[37] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 50.class, 12643);
        objectArray[38] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 50.class, 12644);
        objectArray[39] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 50.class, 12645);
        objectArray[40] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 50.class, 12646);
        objectArray[41] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 50.class, 12647);
        objectArray[42] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 50.class, 12648);
        objectArray[43] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 50.class, 12649);
        objectArray[44] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 50.class, 12650);
        objectArray[45] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 50.class, 12651);
        objectArray[46] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 50.class, 12652);
        objectArray[47] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 50.class, 12653);
        objectArray[48] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 50.class, 12654);
        objectArray[49] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 50.class, 12655);
        objectArray[50] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 50.class, 12656);
        objectArray[51] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 50.class, 12657);
        objectArray[52] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 50.class, 12658);
        objectArray[53] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 50.class, 12659);
        objectArray[54] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 50.class, 12660);
        objectArray[55] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 50.class, 12661);
        objectArray[56] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 50.class, 12662);
        objectArray[57] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 50.class, 12663);
        objectArray[58] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 50.class, 12664);
        objectArray[59] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 50.class, 12665);
        objectArray[60] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 50.class, 12666);
        Object[] objectArray2 = objectArray;
        objectArray[61] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 50.class, 12667);
    }

    private static Class f(long l, long l2) {
        Object object;
        Class<?> clazz;
        block2: {
            clazz = null;
            int n = 50.e(l, l2);
            object = d[n];
            try {
                if (!(object instanceof String)) break block2;
                50.d[n] = clazz = Class.forName(e[n]);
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

    private static native Field d(Class var0, String var1, Class var2);

    private static Field g(long l, long l2) {
        int n = 50.e(l, l2);
        Object object = d[n];
        if (object instanceof String) {
            String string = e[n];
            int n2 = string.indexOf(8);
            Class clazz = 50.f(Long.parseLong(string.substring(0, n2), 36), 0L);
            int n3 = string.indexOf(8, ++n2);
            String string2 = string.substring(n2, n3);
            Class clazz2 = 50.f(Long.parseLong(string.substring(++n3), 36), 0L);
            Class clazz3 = clazz;
            while (true) {
                Field field;
                if ((field = 50.c(clazz3, string2, clazz2)) != null) {
                    50.d[n] = field;
                    return field;
                }
                Class<?>[] classArray = clazz3.getInterfaces();
                if (classArray != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        field = 50.d(classArray[i], string2, clazz2);
                        if (field == null) continue;
                        50.d[n] = field;
                        return field;
                    }
                }
                if (clazz3.getName().equals( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 50.class, 12668))) break;
                if ((clazz3 = clazz3.getSuperclass()) != null) continue;
                clazz3 = 50.f( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 50.class, 21740), 0L);
            }
            StringBuffer stringBuffer = new StringBuffer();
            stringBuffer.append( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 50.class, 12669)).append(clazz.getName()).append(' ').append(clazz2.getName()).append(' ').append(string2);
            throw new RuntimeException(stringBuffer.toString());
        }
        return (Field)object;
    }

    private static native Method c(Class var0, String var1, Class var2, int var3, Class[] var4);

    private static Method d(Class clazz, String string, Class clazz2, int n, Class[] classArray) {
        Method method = 50.c(clazz, string, clazz2, n, classArray);
        if (method != null) {
            return method;
        }
        Class<?>[] classArray2 = clazz.getInterfaces();
        if (classArray2 != null) {
            for (int i = 0; i < classArray2.length; ++i) {
                method = 50.d(classArray2[i], string, clazz2, n, classArray);
                if (method == null) continue;
                return method;
            }
        }
        return null;
    }

    private static Method h(long l, long l2) {
        int n = 50.e(l, l2);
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
                clazz3 = 50.f(Long.parseLong(string2.substring(0, n3), 36), 0L);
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
                    clazz2 = 50.f(Long.parseLong(string2.substring(n6, n7), 36), 0L);
                    if (i < n2) {
                        classArray2[i] = clazz2;
                    }
                    n6 = n7 + 1;
                }
                clazz = clazz3;
                do {
                    if ((classArray = 50.c(clazz, string, clazz2, n2, classArray2)) != null) {
                        50.d[n] = classArray;
                        return classArray;
                    }
                    if (clazz.getName().equals( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 50.class, 12670))) break block10;
                } while ((clazz = clazz.getSuperclass()) != null);
                clazz = 50.f( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 50.class, 21741), 0L);
            }
            clazz = clazz3;
            while (true) {
                if ((classArray = clazz.getInterfaces()) != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        Method method = 50.d(classArray[i], string, clazz2, n2, classArray2);
                        if (method == null) continue;
                        50.d[n] = method;
                        return method;
                    }
                }
                if (clazz.getName().equals( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 50.class, 12671))) break;
                if ((clazz = clazz.getSuperclass()) != null) continue;
                clazz = 50.f( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 50.class, 21742), 0L);
            }
            StringBuffer stringBuffer = new StringBuffer();
            stringBuffer.append( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 50.class, 12672)).append(clazz3.getName()).append(' ').append(clazz2.getName()).append(' ').append(string).append('(');
            int n8 = 0;
            while (n8 < n2) {
                stringBuffer.append(classArray2[n8].getName());
                if (++n8 >= n2) continue;
                stringBuffer.append( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 50.class, 12673));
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
            if (c == '\u00e8' || c == 'e' || c == '\u00d6' || c == 'W') {
                field = 50.g(l, l2);
                Class<?> clazz = field.getDeclaringClass();
                String string2 = field.getName();
                Class<?> clazz2 = field.getType();
                methodHandle = c == '\u00e8' ? lookup.findGetter(clazz, string2, clazz2) : (c == 'e' ? lookup.findSetter(clazz, string2, clazz2) : (c == '\u00d6' ? lookup.findStaticGetter(clazz, string2, clazz2) : lookup.findStaticSetter(clazz, string2, clazz2)));
            } else {
                method = 50.h(l, l2);
                Class<?> clazz = method.getDeclaringClass();
                String string3 = method.getName();
                MethodType methodType2 = MethodType.methodType(method.getReturnType(), method.getParameterTypes());
                methodHandle = c == '\u00d4' ? lookup.findVirtual(clazz, string3, methodType2) : (c == 'H' ? lookup.findStatic(clazz, string3, methodType2) : lookup.findSpecial(clazz, string3, methodType2, clazz));
            }
            return MethodHandles.dropArguments(methodHandle, methodType.parameterCount() - 2, new Class[]{Long.TYPE, Long.TYPE});
        }
        catch (Exception exception) {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append(exception.getClass().getName()).append( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 50.class, 12674)).append(field != null ? field.toString() : (method != null ? method.toString() : ( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 50.class, 12675)))).append( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 50.class, 12676)).append(exception.toString());
            throw new RuntimeException(stringBuilder.toString());
        }
    }

    private static native Object b(MethodHandles.Lookup var0, MutableCallSite var1, String var2, MethodType var3, Object[] var4);

    private static CallSite a(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        try {
            mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(cfr_ldc_0().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string, methodType), methodType));
        }
        catch (Exception exception) {
            throw new RuntimeException(( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 50.class, 12677)) + ( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 50.class, 12678)) + string + ( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 50.class, 12679)) + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle cfr_ldc_0() {
        try {
            return MethodHandles.lookup().findStatic(50.class, "b", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;[Ljava/lang/Object;)Ljava/lang/Object;", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }
}

