/*
 * Decompiled with CFR 0.152.
 */
package dev.krypton;

import a.b804821ee8d998c32.a;
import com.mojang.authlib.GameProfile;
import dev.krypton.0Z;
import dev.krypton.2Q;
import dev.krypton.Constants;
import dev.krypton.d;
import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodHandles;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.util.UUID;
import net.minecraft.class_1657;
import net.minecraft.class_310;
import net.minecraft.class_638;
import net.minecraft.class_640;
import net.minecraft.class_745;
import org.jetbrains.annotations.Nullable;

/*
 * Illegal identifiers - consider using --renameillegalidents true
 * Uses jvm11+ dynamic constants - pseudocode provided - see https://www.benf.org/other/cfr/dynamic-constants.html
 */
public class 1
extends class_745 {
    private final UUID 2;
    @Nullable
    private class_640 6;
    private static 0Z[] 1;
    private static final long a;
    private static final Object[] b;
    private static final String[] c;
    private static transient /* synthetic */ String UjVxkHqQAY = "LW+1JyYu6mHVMTAY5UwneZMFiBc3gyeJo7/AqXBycJU=";

    public 1(short s, short s2, int n, class_1657 class_16572, float f, boolean bl) {
        long l = ((long)s << 48 | (long)s2 << 48 >>> 16 | (long)n << 32 >>> 32) ^ a;
        super((class_638)dev.krypton.1.a("\u00e0", (Object)class_310.method_1551(), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", dev.krypton.1.class, 1612)), (long)l), new GameProfile(UUID.randomUUID(), class_16572.method_5477().getString()));
        this.2 = dev.krypton.1.a("D", (Object)class_16572, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", dev.krypton.1.class, 1613)), (long)l);
        dev.krypton.1.a("D", (Object)((Object)this), (double)dev.krypton.1.a("D", (Object)class_16572, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", dev.krypton.1.class, 1614)), (long)l), (double)dev.krypton.1.a("D", (Object)class_16572, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", dev.krypton.1.class, 1615)), (long)l), (double)dev.krypton.1.a("D", (Object)class_16572, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", dev.krypton.1.class, 1616)), (long)l), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", dev.krypton.1.class, 1617)), (long)l);
        dev.krypton.1.a("D", (Object)((Object)this), (float)dev.krypton.1.a("D", (Object)class_16572, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", dev.krypton.1.class, 1618)), (long)l), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", dev.krypton.1.class, 1619)), (long)l);
        dev.krypton.1.a("D", (Object)((Object)this), (float)dev.krypton.1.a("D", (Object)class_16572, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", dev.krypton.1.class, 1620)), (long)l), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", dev.krypton.1.class, 1621)), (long)l);
        dev.krypton.1.a("\u00d2", (Object)((Object)this), (float)dev.krypton.1.a("D", (Object)class_16572, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", dev.krypton.1.class, 1622)), (long)l), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", dev.krypton.1.class, 1623)), (long)l);
        0Z[] zArray = dev.krypton.1.6();
        dev.krypton.1.a("\u00d2", (Object)((Object)this), (float)dev.krypton.1.a("D", (Object)class_16572, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", dev.krypton.1.class, 1624)), (long)l), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", dev.krypton.1.class, 1625)), (long)l);
        dev.krypton.1.a("D", (Object)((Object)this), (float)dev.krypton.1.a("D", (Object)class_16572, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", dev.krypton.1.class, 1626)), (long)l), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", dev.krypton.1.class, 1627)), (long)l);
        dev.krypton.1.a("\u00d2", (Object)((Object)this), (float)dev.krypton.1.a("D", (Object)class_16572, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", dev.krypton.1.class, 1628)), (long)l), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", dev.krypton.1.class, 1629)), (long)l);
        dev.krypton.1.a("D", (Object)((Object)this), (float)dev.krypton.1.a("D", (Object)class_16572, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", dev.krypton.1.class, 1630)), (long)l), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", dev.krypton.1.class, 1631)), (long)l);
        dev.krypton.1.a("\u00d2", (Object)((Object)this), (float)dev.krypton.1.a("D", (Object)class_16572, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", dev.krypton.1.class, 1632)), (long)l), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", dev.krypton.1.class, 1633)), (long)l);
        dev.krypton.1.a("D", (Object)((Object)this), (Object)dev.krypton.1.a("D", (Object)class_16572, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", dev.krypton.1.class, 1634)), (long)l), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", dev.krypton.1.class, 1635)), (long)l);
        dev.krypton.1.a("D", (Object)((Object)this), (float)f, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", dev.krypton.1.class, 1636)), (long)l);
        dev.krypton.1.a("D", (Object)((Object)this), (boolean)true, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", dev.krypton.1.class, 1637)), (long)l);
        0Z[] zArray2 = zArray;
        if (bl) {
            for (CallSite callSite : dev.krypton.1.a("\u00df", (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", dev.krypton.1.class, 1638)), (long)l)) {
                dev.krypton.1.a("D", (Object)((Object)this), (Object)callSite, (Object)dev.krypton.1.a("D", (Object)dev.krypton.1.a("D", (Object)class_16572, (Object)callSite, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", dev.krypton.1.class, 1639)), (long)l), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", dev.krypton.1.class, 1640)), (long)l), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", dev.krypton.1.class, 1641)), (long)l);
                if (zArray2 != null) continue;
            }
        }
    }

    public void 1(Object[] objectArray) {
        long l = (Long)objectArray[0];
        l = a ^ l;
        dev.krypton.1.a("D", (Object)((Object)this), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", dev.krypton.1.class, 1642)), (long)l);
        dev.krypton.1.a("D", (Object)dev.krypton.1.a("\u00e0", (Object)dev.krypton.1.a("\u00df", (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", dev.krypton.1.class, 1643)), (long)l), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", dev.krypton.1.class, 1644)), (long)l), (Object)((Object)this), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", dev.krypton.1.class, 1645)), (long)l);
    }

    public void 6(Object[] objectArray) {
        block4: {
            long l;
            block5: {
                l = (Long)objectArray[0];
                l = a ^ l;
                0Z[] zArray = dev.krypton.1.6();
                CallSite callSite = dev.krypton.1.a("\u00df", (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", dev.krypton.1.class, 1646)), (long)l);
                try {
                    try {
                        if (zArray == null) break block4;
                        if (dev.krypton.1.a("\u00e0", (Object)callSite, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", dev.krypton.1.class, 1647)), (long)l) == null) break block5;
                    }
                    catch (2Q q) {
                        throw dev.krypton.1.a(q);
                    }
                    dev.krypton.1.a("D", (Object)dev.krypton.1.a("\u00e0", (Object)callSite, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", dev.krypton.1.class, 1648)), (long)l), (int)dev.krypton.1.a("D", (Object)((Object)this), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", dev.krypton.1.class, 1649)), (long)l), (Object)dev.krypton.1.a("s", (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", dev.krypton.1.class, 1650)), (long)l), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", dev.krypton.1.class, 1651)), (long)l);
                }
                catch (2Q q) {
                    throw dev.krypton.1.a(q);
                }
            }
            dev.krypton.1.a("D", (Object)((Object)this), (Object)dev.krypton.1.a("s", (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", dev.krypton.1.class, 1652)), (long)l), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", dev.krypton.1.class, 1653)), (long)l);
        }
    }

    @Nullable
    protected class_640 method_3123() {
        1 v0;
        long l;
        block5: {
            block6: {
                l = a ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", dev.krypton.1.class, 1654));
                0Z[] zArray = dev.krypton.1.6();
                try {
                    v0 = this;
                    if (zArray == null) break block5;
                    if (dev.krypton.1.a("\u00e0", (Object)((Object)v0), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", dev.krypton.1.class, 1655)), (long)l) != null) break block6;
                }
                catch (2Q q) {
                    throw dev.krypton.1.a(q);
                }
                CallSite callSite = dev.krypton.1.a("\u00df", (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", dev.krypton.1.class, 1656)), (long)l);
                try {
                    if (dev.krypton.1.a("D", (Object)callSite, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", dev.krypton.1.class, 1657)), (long)l) != null) {
                        dev.krypton.1.a("\u00d2", (Object)((Object)this), (class_640)dev.krypton.1.a("D", (Object)dev.krypton.1.a("D", (Object)callSite, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", dev.krypton.1.class, 1658)), (long)l), (Object)dev.krypton.1.a("\u00e0", (Object)((Object)this), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", dev.krypton.1.class, 1659)), (long)l), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", dev.krypton.1.class, 1660)), (long)l), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", dev.krypton.1.class, 1661)), (long)l);
                    }
                }
                catch (2Q q) {
                    throw dev.krypton.1.a(q);
                }
            }
            v0 = this;
        }
        return dev.krypton.1.a("\u00e0", (Object)((Object)v0), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", dev.krypton.1.class, 1662)), (long)l);
    }

    public static void 1(0Z[] zArray) {
        1 = zArray;
    }

    public static 0Z[] 6() {
        return 1;
    }

    static {
        a.b804821ee8d998c32.a.init(1.class, 44);
        a = d.a(1135952782418431693L, 7017217765782840344L, MethodHandles.lookup().lookupClass()).a(38745856497945L);
        b = new Object[56];
        c = new String[56];
        dev.krypton.1.a();
        if (dev.krypton.1.6() == null) {
            dev.krypton.1.1(new 0Z[2]);
        }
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
            case 0 -> 7;
            case 1 -> 56;
            case 2 -> 19;
            case 3 -> 54;
            case 4 -> 48;
            case 5 -> 44;
            case 6 -> 33;
            case 7 -> 29;
            case 8 -> 41;
            case 9 -> 51;
            case 10 -> 46;
            case 11 -> 43;
            case 12 -> 9;
            case 13 -> 59;
            case 14 -> 30;
            case 15 -> 36;
            case 16 -> 2;
            case 17 -> 34;
            case 18 -> 45;
            case 19 -> 16;
            case 20 -> 26;
            case 21 -> 1;
            case 22 -> 22;
            case 23 -> 62;
            case 24 -> 49;
            case 25 -> 40;
            case 26 -> 21;
            case 27 -> 39;
            case 28 -> 4;
            case 29 -> 28;
            case 30 -> 60;
            case 31 -> 13;
            case 32 -> 61;
            case 33 -> 31;
            case 34 -> 6;
            case 35 -> 55;
            case 36 -> 18;
            case 37 -> 25;
            case 38 -> 11;
            case 39 -> 50;
            case 40 -> 14;
            case 41 -> 0;
            case 42 -> 35;
            case 43 -> 15;
            case 44 -> 20;
            case 45 -> 47;
            case 46 -> 53;
            case 47 -> 42;
            case 48 -> 17;
            case 49 -> 8;
            case 50 -> 57;
            case 51 -> 27;
            case 52 -> 5;
            case 53 -> 32;
            case 54 -> 10;
            case 55 -> 3;
            case 56 -> 37;
            case 57 -> 63;
            case 58 -> 38;
            case 59 -> 23;
            case 60 -> 24;
            case 61 -> 52;
            case 62 -> 12;
            default -> 58;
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
        dev.krypton.1.c[n3] = new String(cArray);
        return n3;
    }

    private static void a() {
        Object[] objectArray = b;
        b[0] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", dev.krypton.1.class, 1476);
        objectArray[1] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", dev.krypton.1.class, 1477);
        objectArray[2] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", dev.krypton.1.class, 1478);
        objectArray[3] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", dev.krypton.1.class, 1479);
        objectArray[4] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", dev.krypton.1.class, 1480);
        objectArray[5] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", dev.krypton.1.class, 1481);
        objectArray[6] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", dev.krypton.1.class, 1482);
        objectArray[7] = Void.TYPE;
        dev.krypton.1.c[7] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", dev.krypton.1.class, 1483);
        objectArray[8] = Float.TYPE;
        dev.krypton.1.c[8] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", dev.krypton.1.class, 1484);
        objectArray[9] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", dev.krypton.1.class, 1485);
        objectArray[10] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", dev.krypton.1.class, 1486);
        objectArray[11] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", dev.krypton.1.class, 1487);
        objectArray[12] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", dev.krypton.1.class, 1488);
        objectArray[13] = Double.TYPE;
        dev.krypton.1.c[13] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", dev.krypton.1.class, 1489);
        objectArray[14] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", dev.krypton.1.class, 1490);
        objectArray[15] = Boolean.TYPE;
        dev.krypton.1.c[15] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", dev.krypton.1.class, 1491);
        objectArray[16] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", dev.krypton.1.class, 1492);
        objectArray[17] = Integer.TYPE;
        dev.krypton.1.c[17] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", dev.krypton.1.class, 1493);
        objectArray[18] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", dev.krypton.1.class, 1494);
        objectArray[19] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", dev.krypton.1.class, 1495);
        objectArray[20] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", dev.krypton.1.class, 1496);
        objectArray[21] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", dev.krypton.1.class, 1497);
        objectArray[22] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", dev.krypton.1.class, 1498);
        objectArray[23] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", dev.krypton.1.class, 1499);
        objectArray[24] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", dev.krypton.1.class, 1500);
        objectArray[25] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", dev.krypton.1.class, 1501);
        objectArray[26] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", dev.krypton.1.class, 1502);
        objectArray[27] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", dev.krypton.1.class, 1503);
        objectArray[28] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", dev.krypton.1.class, 1504);
        objectArray[29] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", dev.krypton.1.class, 1505);
        objectArray[30] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", dev.krypton.1.class, 1506);
        objectArray[31] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", dev.krypton.1.class, 1507);
        objectArray[32] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", dev.krypton.1.class, 1508);
        objectArray[33] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", dev.krypton.1.class, 1509);
        objectArray[34] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", dev.krypton.1.class, 1510);
        objectArray[35] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", dev.krypton.1.class, 1511);
        objectArray[36] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", dev.krypton.1.class, 1512);
        objectArray[37] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", dev.krypton.1.class, 1513);
        objectArray[38] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", dev.krypton.1.class, 1514);
        objectArray[39] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", dev.krypton.1.class, 1515);
        objectArray[40] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", dev.krypton.1.class, 1516);
        objectArray[41] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", dev.krypton.1.class, 1517);
        objectArray[42] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", dev.krypton.1.class, 1518);
        objectArray[43] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", dev.krypton.1.class, 1519);
        objectArray[44] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", dev.krypton.1.class, 1520);
        objectArray[45] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", dev.krypton.1.class, 1521);
        objectArray[46] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", dev.krypton.1.class, 1522);
        objectArray[47] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", dev.krypton.1.class, 1523);
        objectArray[48] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", dev.krypton.1.class, 1524);
        objectArray[49] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", dev.krypton.1.class, 1525);
        objectArray[50] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", dev.krypton.1.class, 1526);
        objectArray[51] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", dev.krypton.1.class, 1527);
        objectArray[52] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", dev.krypton.1.class, 1528);
        objectArray[53] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", dev.krypton.1.class, 1529);
        objectArray[54] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", dev.krypton.1.class, 1530);
        Object[] objectArray2 = objectArray;
        objectArray[55] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", dev.krypton.1.class, 1531);
    }

    private static Class b(long l, long l2) {
        Object object;
        Class<?> clazz;
        block2: {
            clazz = null;
            int n = dev.krypton.1.a(l, l2);
            object = b[n];
            try {
                if (!(object instanceof String)) break block2;
                dev.krypton.1.b[n] = clazz = Class.forName(c[n]);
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
        Field field = dev.krypton.1.a(clazz, string, clazz2);
        if (field != null) {
            return field;
        }
        Class<?>[] classArray = clazz.getInterfaces();
        if (classArray != null) {
            for (int i = 0; i < classArray.length; ++i) {
                field = dev.krypton.1.b(classArray[i], string, clazz2);
                if (field == null) continue;
                return field;
            }
        }
        return null;
    }

    private static Field c(long l, long l2) {
        int n = dev.krypton.1.a(l, l2);
        Object object = b[n];
        if (object instanceof String) {
            String string = c[n];
            int n2 = string.indexOf(8);
            Class clazz = dev.krypton.1.b(Long.parseLong(string.substring(0, n2), 36), 0L);
            int n3 = string.indexOf(8, ++n2);
            String string2 = string.substring(n2, n3);
            Class clazz2 = dev.krypton.1.b(Long.parseLong(string.substring(++n3), 36), 0L);
            Class clazz3 = clazz;
            while (true) {
                Field field;
                if ((field = dev.krypton.1.a(clazz3, string2, clazz2)) != null) {
                    dev.krypton.1.b[n] = field;
                    return field;
                }
                Class<?>[] classArray = clazz3.getInterfaces();
                if (classArray != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        field = dev.krypton.1.b(classArray[i], string2, clazz2);
                        if (field == null) continue;
                        dev.krypton.1.b[n] = field;
                        return field;
                    }
                }
                if (clazz3.getName().equals( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", dev.krypton.1.class, 1532))) break;
                if ((clazz3 = clazz3.getSuperclass()) != null) continue;
                clazz3 = dev.krypton.1.b( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", dev.krypton.1.class, 1663), 0L);
            }
            StringBuffer stringBuffer = new StringBuffer();
            stringBuffer.append( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", dev.krypton.1.class, 1533)).append(clazz.getName()).append(' ').append(clazz2.getName()).append(' ').append(string2);
            throw new RuntimeException(stringBuffer.toString());
        }
        return (Field)object;
    }

    private static native Method a(Class var0, String var1, Class var2, int var3, Class[] var4);

    private static Method b(Class clazz, String string, Class clazz2, int n, Class[] classArray) {
        Method method = dev.krypton.1.a(clazz, string, clazz2, n, classArray);
        if (method != null) {
            return method;
        }
        Class<?>[] classArray2 = clazz.getInterfaces();
        if (classArray2 != null) {
            for (int i = 0; i < classArray2.length; ++i) {
                method = dev.krypton.1.b(classArray2[i], string, clazz2, n, classArray);
                if (method == null) continue;
                return method;
            }
        }
        return null;
    }

    private static Method d(long l, long l2) {
        int n = dev.krypton.1.a(l, l2);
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
                clazz3 = dev.krypton.1.b(Long.parseLong(string2.substring(0, n3), 36), 0L);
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
                    clazz2 = dev.krypton.1.b(Long.parseLong(string2.substring(n6, n7), 36), 0L);
                    if (i < n2) {
                        classArray2[i] = clazz2;
                    }
                    n6 = n7 + 1;
                }
                clazz = clazz3;
                do {
                    if ((classArray = dev.krypton.1.a(clazz, string, clazz2, n2, classArray2)) != null) {
                        dev.krypton.1.b[n] = classArray;
                        return classArray;
                    }
                    if (clazz.getName().equals( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", dev.krypton.1.class, 1534))) break block10;
                } while ((clazz = clazz.getSuperclass()) != null);
                clazz = dev.krypton.1.b( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", dev.krypton.1.class, 1664), 0L);
            }
            clazz = clazz3;
            while (true) {
                if ((classArray = clazz.getInterfaces()) != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        Method method = dev.krypton.1.b(classArray[i], string, clazz2, n2, classArray2);
                        if (method == null) continue;
                        dev.krypton.1.b[n] = method;
                        return method;
                    }
                }
                if (clazz.getName().equals( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", dev.krypton.1.class, 1535))) break;
                if ((clazz = clazz.getSuperclass()) != null) continue;
                clazz = dev.krypton.1.b( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", dev.krypton.1.class, 1665), 0L);
            }
            StringBuffer stringBuffer = new StringBuffer();
            stringBuffer.append( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", dev.krypton.1.class, 1536)).append(clazz3.getName()).append(' ').append(clazz2.getName()).append(' ').append(string).append('(');
            int n8 = 0;
            while (n8 < n2) {
                stringBuffer.append(classArray2[n8].getName());
                if (++n8 >= n2) continue;
                stringBuffer.append( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", dev.krypton.1.class, 1537));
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
            if (c == '\u00e0' || c == '\u00d2' || c == 's' || c == 'y') {
                field = dev.krypton.1.c(l, l2);
                Class<?> clazz = field.getDeclaringClass();
                String string2 = field.getName();
                Class<?> clazz2 = field.getType();
                methodHandle = c == '\u00e0' ? lookup.findGetter(clazz, string2, clazz2) : (c == '\u00d2' ? lookup.findSetter(clazz, string2, clazz2) : (c == 's' ? lookup.findStaticGetter(clazz, string2, clazz2) : lookup.findStaticSetter(clazz, string2, clazz2)));
            } else {
                method = dev.krypton.1.d(l, l2);
                Class<?> clazz = method.getDeclaringClass();
                String string3 = method.getName();
                MethodType methodType2 = MethodType.methodType(method.getReturnType(), method.getParameterTypes());
                methodHandle = c == 'D' ? lookup.findVirtual(clazz, string3, methodType2) : (c == '\u00df' ? lookup.findStatic(clazz, string3, methodType2) : lookup.findSpecial(clazz, string3, methodType2, clazz));
            }
            return MethodHandles.dropArguments(methodHandle, methodType.parameterCount() - 2, new Class[]{Long.TYPE, Long.TYPE});
        }
        catch (Exception exception) {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append(exception.getClass().getName()).append( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", dev.krypton.1.class, 1538)).append(field != null ? field.toString() : (method != null ? method.toString() : ( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", dev.krypton.1.class, 1539)))).append( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", dev.krypton.1.class, 1540)).append(exception.toString());
            throw new RuntimeException(stringBuilder.toString());
        }
    }

    private static Object a(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, MethodType methodType, Object[] objectArray) {
        int n = objectArray.length - 2;
        long l = (Long)objectArray[n];
        long l2 = (Long)objectArray[++n];
        MethodHandle methodHandle = dev.krypton.1.a(lookup, mutableCallSite, string, methodType, l, l2);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(methodHandle, methodType));
        return methodHandle.asSpreader(Object[].class, objectArray.length).invoke(objectArray);
    }

    private static CallSite a(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        try {
            mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(cfr_ldc_0().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string, methodType), methodType));
        }
        catch (Exception exception) {
            throw new RuntimeException(( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", dev.krypton.1.class, 1541)) + ( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", dev.krypton.1.class, 1542)) + string + ( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", dev.krypton.1.class, 1543)) + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle cfr_ldc_0() {
        try {
            return MethodHandles.lookup().findStatic(1.class, "a", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;[Ljava/lang/Object;)Ljava/lang/Object;", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }
}

