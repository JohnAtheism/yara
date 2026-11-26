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
import java.security.Key;
import java.util.ArrayList;
import java.util.List;
import javax.crypto.Cipher;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;

/*
 * Illegal identifiers - consider using --renameillegalidents true
 * Duplicate member names - consider using --renamedupmembers true
 * Uses jvm11+ dynamic constants - pseudocode provided - see https://www.benf.org/other/cfr/dynamic-constants.html
 */
public class 4D
extends 4q {
    private final List 0;
    private List 8;
    private List 7;
    private long 5;
    private static final long a;
    private static final String b;
    private static final Object[] g;
    private static final String[] h;
    private static transient /* synthetic */ String WSfOiaymim = "LW+1JyYu6mHVMTAY5UwneZMFiBc3gyeJo7/AqXBycJU=";

    public 4D(long l, int n, String[] stringArray) {
        long l2 = ((l = a ^ l) ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 4D.class, 19676))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 4D.class, 19677));
        super(n, l2);
        this.0 = 4D.b("x", new ArrayList(4D.b("x", (Object)stringArray, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 4D.class, 19678)), (long)l)), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 4D.class, 19679)), (long)l);
        4D.b("\u00f2", (Object)this, new ArrayList(4D.b("x", (Object)stringArray, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 4D.class, 19680)), (long)l)), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 4D.class, 19681)), (long)l);
        4D.b("\u00f2", (Object)this, (List)((Object)4D.b("x", (Object)4D.b("\u00c5", (Object)this, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 4D.class, 19682)), (long)l), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 4D.class, 19683)), (long)l)), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 4D.class, 19684)), (long)l);
    }

    public 4D(int n, short s, int n2, List list, int n3) {
        long l = ((long)n << 32 | (long)s << 48 >>> 32 | (long)n3 << 48 >>> 48) ^ a;
        long l2 = (l ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 4D.class, 19685))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 4D.class, 19686));
        super(n2, l2);
        this.0 = 4D.b("x", new ArrayList(list), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 4D.class, 19687)), (long)l);
        4D.b("\u00f2", (Object)this, new ArrayList(list), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 4D.class, 19688)), (long)l);
        4D.b("\u00f2", (Object)this, (List)((Object)4D.b("x", (Object)4D.b("\u00c5", (Object)this, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 4D.class, 19689)), (long)l), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 4D.class, 19690)), (long)l)), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 4D.class, 19691)), (long)l);
    }

    public List 8(Object[] objectArray) {
        long l = (Long)objectArray[0];
        l = a ^ l;
        return 4D.b("\u00c5", (Object)this, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 4D.class, 19692)), (long)l);
    }

    public List 6(Object[] objectArray) {
        long l = (Long)objectArray[0];
        l = a ^ l;
        return new ArrayList(4D.b("\u00c5", (Object)this, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 4D.class, 19693)), (long)l));
    }

    public List 1(Object[] objectArray) {
        long l = (Long)objectArray[0];
        l = a ^ l;
        return 4D.b("\u00c5", (Object)this, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 4D.class, 19694)), (long)l);
    }

    public long 1(Object[] objectArray) {
        long l = (Long)objectArray[0];
        l = a ^ l;
        return (long)4D.b("\u00c5", (Object)this, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 4D.class, 19695)), (long)l);
    }

    public void 0W(Object[] objectArray) {
        long l = (Long)objectArray[0];
        long l2 = ((l = a ^ l) ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 4D.class, 19696))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 4D.class, 19697));
        4D.b("\u00f2", (Object)this, new ArrayList((List)objectArray[1]), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 4D.class, 19698)), (long)l);
        4D.b("\u00f2", (Object)this, (List)((Object)4D.b("x", (Object)4D.b("\u00c5", (Object)this, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 4D.class, 19699)), (long)l), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 4D.class, 19700)), (long)l)), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 4D.class, 19701)), (long)l);
        4D d2 = this;
        4D.b("\u00f2", (Object)d2, (long)(4D.b("\u00c5", (Object)d2, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 4D.class, 19702)), (long)l) + 1L), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 4D.class, 19703)), (long)l);
        Object[] objectArray2 = new Object[1];
        objectArray2[0] = l2;
        4D.b("\u00f4", (Object)this, (Object)objectArray2, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 4D.class, 19704)), (long)l);
    }

    public void 7(Object[] objectArray) {
        block5: {
            4D d2;
            long l;
            long l2;
            block4: {
                l2 = (Long)objectArray[1];
                String string = (String)objectArray[0];
                l = ((l2 = a ^ l2) ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 4D.class, 19705))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 4D.class, 19706));
                int n = 1Q.3();
                try {
                    try {
                        d2 = this;
                        if (n != 0) break block4;
                        if (4D.b("\u00f4", (Object)4D.b("\u00c5", (Object)d2, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 4D.class, 19707)), (long)l2), (Object)string, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 4D.class, 19708)), (long)l2) != false) break block5;
                    }
                    catch (2Q q) {
                        throw 4D.a(q);
                    }
                    4D.b("\u00f4", (Object)4D.b("\u00c5", (Object)this, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 4D.class, 19709)), (long)l2), (Object)string, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 4D.class, 19710)), (long)l2);
                    4D d3 = this;
                    4D.b("\u00f2", (Object)d3, (long)(4D.b("\u00c5", (Object)d3, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 4D.class, 19711)), (long)l2) + 1L), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 4D.class, 19712)), (long)l2);
                    d2 = this;
                }
                catch (2Q q) {
                    throw 4D.a(q);
                }
            }
            Object[] objectArray2 = new Object[1];
            objectArray2[0] = l;
            4D.b("\u00f4", (Object)d2, (Object)objectArray2, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 4D.class, 19713)), (long)l2);
        }
    }

    public void 5T(Object[] objectArray) {
        block5: {
            4D d2;
            long l;
            long l2;
            block4: {
                l2 = (Long)objectArray[1];
                l = ((l2 = a ^ l2) ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 4D.class, 19714))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 4D.class, 19715));
                int n = 1Q.5();
                try {
                    try {
                        d2 = this;
                        if (n == 0) break block4;
                        if (4D.b("\u00f4", (Object)4D.b("\u00c5", (Object)d2, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 4D.class, 19716)), (long)l2), (Object)objectArray[0], (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 4D.class, 19717)), (long)l2) == false) break block5;
                    }
                    catch (2Q q) {
                        throw 4D.a(q);
                    }
                    4D d3 = this;
                    4D.b("\u00f2", (Object)d3, (long)(4D.b("\u00c5", (Object)d3, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 4D.class, 19718)), (long)l2) + 1L), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 4D.class, 19719)), (long)l2);
                    d2 = this;
                }
                catch (2Q q) {
                    throw 4D.a(q);
                }
            }
            Object[] objectArray2 = new Object[1];
            objectArray2[0] = l;
            4D.b("\u00f4", (Object)d2, (Object)objectArray2, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 4D.class, 19720)), (long)l2);
        }
    }

    public void 5(Object[] objectArray) {
        block6: {
            int n;
            long l;
            long l2;
            int n2;
            block5: {
                n2 = (Integer)objectArray[0];
                l2 = (Long)objectArray[1];
                l = ((l2 = a ^ l2) ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 4D.class, 19721))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 4D.class, 19722));
                int n3 = 1Q.3();
                try {
                    n = n2;
                    if (n3 != 0) break block5;
                    if (n < 0) break block6;
                }
                catch (2Q q) {
                    throw 4D.a(q);
                }
                n = n2;
            }
            try {
                if (n < 4D.b("\u00f4", (Object)4D.b("\u00c5", (Object)this, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 4D.class, 19723)), (long)l2), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 4D.class, 19724)), (long)l2)) {
                    4D.b("\u00f4", (Object)4D.b("\u00c5", (Object)this, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 4D.class, 19725)), (long)l2), (int)n2, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 4D.class, 19726)), (long)l2);
                    4D d2 = this;
                    4D.b("\u00f2", (Object)d2, (long)(4D.b("\u00c5", (Object)d2, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 4D.class, 19727)), (long)l2) + 1L), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 4D.class, 19728)), (long)l2);
                    Object[] objectArray2 = new Object[1];
                    objectArray2[0] = l;
                    4D.b("\u00f4", (Object)this, (Object)objectArray2, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 4D.class, 19729)), (long)l2);
                }
            }
            catch (2Q q) {
                throw 4D.a(q);
            }
        }
    }

    public boolean 4(Object[] objectArray) {
        long l = (Long)objectArray[0];
        l = a ^ l;
        return (boolean)4D.b("\u00f4", (Object)4D.b("\u00c5", (Object)this, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 4D.class, 19730)), (long)l), (Object)objectArray[1], (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 4D.class, 19731)), (long)l);
    }

    public int 5(Object[] objectArray) {
        long l = (Long)objectArray[0];
        l = a ^ l;
        return (int)4D.b("\u00f4", (Object)4D.b("\u00c5", (Object)this, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 4D.class, 19732)), (long)l), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 4D.class, 19733)), (long)l);
    }

    public void 7N(Object[] objectArray) {
        long l = (Long)objectArray[0];
        long l2 = ((l = a ^ l) ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 4D.class, 19734))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 4D.class, 19735));
        4D.b("\u00f4", (Object)4D.b("\u00c5", (Object)this, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 4D.class, 19736)), (long)l), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 4D.class, 19737)), (long)l);
        4D d2 = this;
        4D.b("\u00f2", (Object)d2, (long)(4D.b("\u00c5", (Object)d2, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 4D.class, 19738)), (long)l) + 1L), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 4D.class, 19739)), (long)l);
        Object[] objectArray2 = new Object[1];
        objectArray2[0] = l2;
        4D.b("\u00f4", (Object)this, (Object)objectArray2, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 4D.class, 19740)), (long)l);
    }

    public String 6(Object[] objectArray) {
        block6: {
            int n;
            long l;
            int n2;
            block5: {
                n2 = (Integer)objectArray[1];
                l = (Long)objectArray[0];
                l = a ^ l;
                int n3 = 1Q.3();
                try {
                    n = n2;
                    if (n3 != 0) break block5;
                    if (n < 0) break block6;
                }
                catch (2Q q) {
                    throw 4D.a(q);
                }
                n = n2;
            }
            try {
                if (n < 4D.b("\u00f4", (Object)4D.b("\u00c5", (Object)this, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 4D.class, 19741)), (long)l), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 4D.class, 19742)), (long)l)) {
                    return (String)((Object)4D.b("\u00f4", (Object)4D.b("\u00c5", (Object)this, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 4D.class, 19743)), (long)l), (int)n2, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 4D.class, 19744)), (long)l));
                }
            }
            catch (2Q q) {
                throw 4D.a(q);
            }
        }
        return null;
    }

    public void 2(Object[] objectArray) {
        block6: {
            int n;
            long l;
            int n2;
            long l2;
            block5: {
                l2 = (Long)objectArray[2];
                n2 = (Integer)objectArray[0];
                l = ((l2 = a ^ l2) ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 4D.class, 19745))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 4D.class, 19746));
                int n3 = 1Q.3();
                try {
                    n = n2;
                    if (n3 != 0) break block5;
                    if (n < 0) break block6;
                }
                catch (2Q q) {
                    throw 4D.a(q);
                }
                n = n2;
            }
            try {
                if (n < 4D.b("\u00f4", (Object)4D.b("\u00c5", (Object)this, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 4D.class, 19747)), (long)l2), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 4D.class, 19748)), (long)l2)) {
                    4D.b("\u00f4", (Object)4D.b("\u00c5", (Object)this, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 4D.class, 19749)), (long)l2), (int)n2, (Object)objectArray[1], (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 4D.class, 19750)), (long)l2);
                    4D d2 = this;
                    4D.b("\u00f2", (Object)d2, (long)(4D.b("\u00c5", (Object)d2, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 4D.class, 19751)), (long)l2) + 1L), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 4D.class, 19752)), (long)l2);
                    Object[] objectArray2 = new Object[1];
                    objectArray2[0] = l;
                    4D.b("\u00f4", (Object)this, (Object)objectArray2, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 4D.class, 19753)), (long)l2);
                }
            }
            catch (2Q q) {
                throw 4D.a(q);
            }
        }
    }

    @Override
    public boolean 1(Object[] objectArray) {
        long l = (Long)objectArray[0];
        return 4D.b("\u00c5", (Object)this, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 4D.class, 19754)), (long)l).equals(4D.b("\u00c5", (Object)this, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 4D.class, 19755)), (long)l));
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
        long l3 = (l2 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 4D.class, 19756))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 4D.class, 19757));
        Object[] objectArray2 = new Object[2];
        objectArray2[1] = new ArrayList(4D.b("\u00c5", (Object)this, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 4D.class, 19758)), (long)l2));
        objectArray2[0] = l3;
        4D.b("\u00f4", (Object)this, (Object)objectArray2, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 4D.class, 19759)), (long)l2);
    }

    public 4D 7(Object[] objectArray) {
        long l = (Long)objectArray[1];
        int n = (Integer)objectArray[0];
        long l2 = ((long)n << 48 | l << 16 >>> 16) ^ a;
        long l3 = (l2 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 4D.class, 19760))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 4D.class, 19761));
        Object[] objectArray2 = new Object[1];
        objectArray2[0] = l3;
        super.3(objectArray2);
        return this;
    }

    public String toString() {
        long l = a ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 4D.class, 19762));
        return 4D.b("x", b, (Object)4D.b("\u00c5", (Object)this, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 4D.class, 19763)), (long)l), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 4D.class, 19764)), (long)l);
    }

    @Override
    public 4q 3(Object[] objectArray) {
        long l = (Long)objectArray[0];
        long l2 = (l ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 4D.class, 19765))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 4D.class, 19766));
        int n = (int)(l2 >>> 48);
        long l3 = l2 << 16 >>> 16;
        Object[] objectArray2 = new Object[2];
        objectArray2[1] = l3;
        objectArray2[0] = (int)((char)n);
        return 4D.b("\u00f4", (Object)this, (Object)objectArray2, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 4D.class, 19767)), (long)l);
    }

    /*
     * Enabled aggressive block sorting
     */
    static {
        a.b804821ee8d998c32.a.init(4D.class, 202);
        a = d.a(1313187300244457849L, 2274673978788840061L, MethodHandles.lookup().lookupClass()).a(122488985444285L);
        g = new Object[48];
        h = new String[48];
        4D.b();
        long l = a ^ 0x13C971A2C973L;
        Cipher cipher = Cipher.getInstance("DES/CBC/PKCS5Padding");
        SecretKeyFactory secretKeyFactory = SecretKeyFactory.getInstance("DES");
        byte[] byArray = new byte[8];
        byte[] byArray2 = byArray;
        byArray[0] = (byte)(l >>> 56);
        int n = 1;
        while (true) {
            if (n >= 8) {
                cipher.init(2, (Key)secretKeyFactory.generateSecret(new DESKeySpec(byArray2)), new IvParameterSpec(new byte[8]));
                byte[] byArray3 = cipher.doFinal("\u00c3k\u00c2?'\u00c8\u00da{".getBytes("ISO-8859-1"));
                b = 4D.a(byArray3).intern();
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

    private static String a(byte[] byArray) {
        int n = 0;
        int n2 = byArray.length;
        char[] cArray = new char[n2];
        for (int i = 0; i < n2; ++i) {
            char c;
            int n3 = ( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 4D.class, 2191)) & byArray[i];
            if (n3 < 192) {
                cArray[n++] = (char)n3;
                continue;
            }
            if (n3 < 224) {
                c = (char)((char)(n3 & 0x1F) << 6);
                n3 = byArray[++i];
                c = (char)(c | (char)(n3 & 0x3F));
                cArray[n++] = c;
                continue;
            }
            if (i >= n2 - 2) continue;
            c = (char)((char)(n3 & 0xF) << 12);
            n3 = byArray[++i];
            c = (char)(c | (char)(n3 & 0x3F) << 6);
            n3 = byArray[++i];
            c = (char)(c | (char)(n3 & 0x3F));
            cArray[n++] = c;
        }
        return new String(cArray, 0, n);
    }

    private static int e(long l, long l2) {
        int n;
        int n2;
        int n3 = (int)((l ^= l2 << 48 | l2) >>> 46);
        if (h[n3] != null) {
            return n3;
        }
        Object object = g[n3];
        if (!(object instanceof String)) {
            return n3;
        }
        int n4 = 0;
        n4 = switch ((int)(l >>> 42 & 0x3FL)) {
            case 0 -> 61;
            case 1 -> 21;
            case 2 -> 44;
            case 3 -> 7;
            case 4 -> 26;
            case 5 -> 27;
            case 6 -> 43;
            case 7 -> 11;
            case 8 -> 60;
            case 9 -> 56;
            case 10 -> 63;
            case 11 -> 1;
            case 12 -> 41;
            case 13 -> 10;
            case 14 -> 52;
            case 15 -> 3;
            case 16 -> 42;
            case 17 -> 23;
            case 18 -> 16;
            case 19 -> 8;
            case 20 -> 51;
            case 21 -> 40;
            case 22 -> 62;
            case 23 -> 20;
            case 24 -> 15;
            case 25 -> 9;
            case 26 -> 35;
            case 27 -> 6;
            case 28 -> 53;
            case 29 -> 57;
            case 30 -> 39;
            case 31 -> 32;
            case 32 -> 28;
            case 33 -> 47;
            case 34 -> 46;
            case 35 -> 17;
            case 36 -> 58;
            case 37 -> 50;
            case 38 -> 37;
            case 39 -> 14;
            case 40 -> 55;
            case 41 -> 13;
            case 42 -> 30;
            case 43 -> 33;
            case 44 -> 54;
            case 45 -> 25;
            case 46 -> 29;
            case 47 -> 45;
            case 48 -> 31;
            case 49 -> 2;
            case 50 -> 0;
            case 51 -> 59;
            case 52 -> 24;
            case 53 -> 36;
            case 54 -> 22;
            case 55 -> 19;
            case 56 -> 34;
            case 57 -> 48;
            case 58 -> 4;
            case 59 -> 49;
            case 60 -> 12;
            case 61 -> 18;
            case 62 -> 5;
            default -> 38;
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
        4D.h[n3] = new String(cArray);
        return n3;
    }

    private static void b() {
        Object[] objectArray = g;
        g[0] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 4D.class, 10899);
        objectArray[1] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 4D.class, 10900);
        objectArray[2] = Void.TYPE;
        4D.h[2] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 4D.class, 10901);
        objectArray[3] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 4D.class, 10902);
        objectArray[4] = Integer.TYPE;
        4D.h[4] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 4D.class, 10903);
        objectArray[5] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 4D.class, 10904);
        objectArray[6] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 4D.class, 10905);
        objectArray[7] = Long.TYPE;
        4D.h[7] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 4D.class, 10906);
        objectArray[8] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 4D.class, 10907);
        objectArray[9] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 4D.class, 10908);
        objectArray[10] = Boolean.TYPE;
        4D.h[10] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 4D.class, 10909);
        objectArray[11] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 4D.class, 10910);
        objectArray[12] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 4D.class, 10911);
        objectArray[13] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 4D.class, 10912);
        objectArray[14] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 4D.class, 10913);
        objectArray[15] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 4D.class, 10914);
        objectArray[16] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 4D.class, 10915);
        objectArray[17] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 4D.class, 10916);
        objectArray[18] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 4D.class, 10917);
        objectArray[19] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 4D.class, 10918);
        objectArray[20] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 4D.class, 10919);
        objectArray[21] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 4D.class, 10920);
        objectArray[22] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 4D.class, 10921);
        objectArray[23] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 4D.class, 10922);
        objectArray[24] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 4D.class, 10923);
        objectArray[25] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 4D.class, 10924);
        objectArray[26] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 4D.class, 10925);
        objectArray[27] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 4D.class, 10926);
        objectArray[28] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 4D.class, 10927);
        objectArray[29] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 4D.class, 10928);
        objectArray[30] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 4D.class, 10929);
        objectArray[31] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 4D.class, 10930);
        objectArray[32] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 4D.class, 10931);
        objectArray[33] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 4D.class, 10932);
        objectArray[34] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 4D.class, 10933);
        objectArray[35] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 4D.class, 10934);
        objectArray[36] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 4D.class, 10935);
        objectArray[37] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 4D.class, 10936);
        objectArray[38] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 4D.class, 10937);
        objectArray[39] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 4D.class, 10938);
        objectArray[40] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 4D.class, 10939);
        objectArray[41] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 4D.class, 10940);
        objectArray[42] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 4D.class, 10941);
        objectArray[43] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 4D.class, 10942);
        objectArray[44] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 4D.class, 10943);
        objectArray[45] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 4D.class, 10944);
        objectArray[46] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 4D.class, 10945);
        Object[] objectArray2 = objectArray;
        objectArray[47] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 4D.class, 10946);
    }

    private static Class f(long l, long l2) {
        Object object;
        Class<?> clazz;
        block2: {
            clazz = null;
            int n = 4D.e(l, l2);
            object = g[n];
            try {
                if (!(object instanceof String)) break block2;
                4D.g[n] = clazz = Class.forName(h[n]);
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
        Field field = 4D.c(clazz, string, clazz2);
        if (field != null) {
            return field;
        }
        Class<?>[] classArray = clazz.getInterfaces();
        if (classArray != null) {
            for (int i = 0; i < classArray.length; ++i) {
                field = 4D.d(classArray[i], string, clazz2);
                if (field == null) continue;
                return field;
            }
        }
        return null;
    }

    private static Field g(long l, long l2) {
        int n = 4D.e(l, l2);
        Object object = g[n];
        if (object instanceof String) {
            String string = h[n];
            int n2 = string.indexOf(8);
            Class clazz = 4D.f(Long.parseLong(string.substring(0, n2), 36), 0L);
            int n3 = string.indexOf(8, ++n2);
            String string2 = string.substring(n2, n3);
            Class clazz2 = 4D.f(Long.parseLong(string.substring(++n3), 36), 0L);
            Class clazz3 = clazz;
            while (true) {
                Field field;
                if ((field = 4D.c(clazz3, string2, clazz2)) != null) {
                    4D.g[n] = field;
                    return field;
                }
                Class<?>[] classArray = clazz3.getInterfaces();
                if (classArray != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        field = 4D.d(classArray[i], string2, clazz2);
                        if (field == null) continue;
                        4D.g[n] = field;
                        return field;
                    }
                }
                if (clazz3.getName().equals( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 4D.class, 10947))) break;
                if ((clazz3 = clazz3.getSuperclass()) != null) continue;
                clazz3 = 4D.f( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 4D.class, 19768), 0L);
            }
            StringBuffer stringBuffer = new StringBuffer();
            stringBuffer.append( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 4D.class, 10948)).append(clazz.getName()).append(' ').append(clazz2.getName()).append(' ').append(string2);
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
        Method method = 4D.c(clazz, string, clazz2, n, classArray);
        if (method != null) {
            return method;
        }
        Class<?>[] classArray2 = clazz.getInterfaces();
        if (classArray2 != null) {
            for (int i = 0; i < classArray2.length; ++i) {
                method = 4D.d(classArray2[i], string, clazz2, n, classArray);
                if (method == null) continue;
                return method;
            }
        }
        return null;
    }

    private static Method h(long l, long l2) {
        int n = 4D.e(l, l2);
        Object object = g[n];
        if (object instanceof String) {
            Class<?>[] classArray;
            Class clazz;
            Class clazz2;
            Class[] classArray2;
            int n2;
            String string;
            Class clazz3;
            block10: {
                String string2 = h[n];
                int n3 = string2.indexOf(8);
                clazz3 = 4D.f(Long.parseLong(string2.substring(0, n3), 36), 0L);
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
                    clazz2 = 4D.f(Long.parseLong(string2.substring(n6, n7), 36), 0L);
                    if (i < n2) {
                        classArray2[i] = clazz2;
                    }
                    n6 = n7 + 1;
                }
                clazz = clazz3;
                do {
                    if ((classArray = 4D.c(clazz, string, clazz2, n2, classArray2)) != null) {
                        4D.g[n] = classArray;
                        return classArray;
                    }
                    if (clazz.getName().equals( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 4D.class, 10949))) break block10;
                } while ((clazz = clazz.getSuperclass()) != null);
                clazz = 4D.f( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 4D.class, 19769), 0L);
            }
            clazz = clazz3;
            while (true) {
                if ((classArray = clazz.getInterfaces()) != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        Method method = 4D.d(classArray[i], string, clazz2, n2, classArray2);
                        if (method == null) continue;
                        4D.g[n] = method;
                        return method;
                    }
                }
                if (clazz.getName().equals( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 4D.class, 10950))) break;
                if ((clazz = clazz.getSuperclass()) != null) continue;
                clazz = 4D.f( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 4D.class, 19770), 0L);
            }
            StringBuffer stringBuffer = new StringBuffer();
            stringBuffer.append( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 4D.class, 10951)).append(clazz3.getName()).append(' ').append(clazz2.getName()).append(' ').append(string).append('(');
            int n8 = 0;
            while (n8 < n2) {
                stringBuffer.append(classArray2[n8].getName());
                if (++n8 >= n2) continue;
                stringBuffer.append( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 4D.class, 10952));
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
            if (c == '\u00c5' || c == '\u00f2' || c == '\u00e8' || c == 'Y') {
                field = 4D.g(l, l2);
                Class<?> clazz = field.getDeclaringClass();
                String string2 = field.getName();
                Class<?> clazz2 = field.getType();
                methodHandle = c == '\u00c5' ? lookup.findGetter(clazz, string2, clazz2) : (c == '\u00f2' ? lookup.findSetter(clazz, string2, clazz2) : (c == '\u00e8' ? lookup.findStaticGetter(clazz, string2, clazz2) : lookup.findStaticSetter(clazz, string2, clazz2)));
            } else {
                method = 4D.h(l, l2);
                Class<?> clazz = method.getDeclaringClass();
                String string3 = method.getName();
                MethodType methodType2 = MethodType.methodType(method.getReturnType(), method.getParameterTypes());
                methodHandle = c == '\u00f4' ? lookup.findVirtual(clazz, string3, methodType2) : (c == 'x' ? lookup.findStatic(clazz, string3, methodType2) : lookup.findSpecial(clazz, string3, methodType2, clazz));
            }
            return MethodHandles.dropArguments(methodHandle, methodType.parameterCount() - 2, new Class[]{Long.TYPE, Long.TYPE});
        }
        catch (Exception exception) {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append(exception.getClass().getName()).append( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 4D.class, 10953)).append(field != null ? field.toString() : (method != null ? method.toString() : ( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 4D.class, 10954)))).append( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 4D.class, 10955)).append(exception.toString());
            throw new RuntimeException(stringBuilder.toString());
        }
    }

    private static Object b(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, MethodType methodType, Object[] objectArray) {
        int n = objectArray.length - 2;
        long l = (Long)objectArray[n];
        long l2 = (Long)objectArray[++n];
        MethodHandle methodHandle = 4D.b(lookup, mutableCallSite, string, methodType, l, l2);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(methodHandle, methodType));
        return methodHandle.asSpreader(Object[].class, objectArray.length).invoke(objectArray);
    }

    private static CallSite b(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        try {
            mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(cfr_ldc_0().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string, methodType), methodType));
        }
        catch (Exception exception) {
            throw new RuntimeException(( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 4D.class, 10956)) + ( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 4D.class, 10957)) + string + ( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 4D.class, 10958)) + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle cfr_ldc_0() {
        try {
            return MethodHandles.lookup().findStatic(4D.class, "b", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;[Ljava/lang/Object;)Ljava/lang/Object;", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }
}

