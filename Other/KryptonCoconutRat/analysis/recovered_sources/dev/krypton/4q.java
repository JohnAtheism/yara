/*
 * Decompiled with CFR 0.152.
 */
package dev.krypton;

import dev.krypton.0Z;
import dev.krypton.1Q;
import dev.krypton.2Q;
import dev.krypton.Constants;
import dev.krypton.Ii;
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
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.CompletableFuture;
import java.util.concurrent.ConcurrentHashMap;
import java.util.function.Supplier;
import javax.crypto.Cipher;
import javax.crypto.SecretKey;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;

/*
 * Illegal identifiers - consider using --renameillegalidents true
 * Duplicate member names - consider using --renamedupmembers true
 * Uses jvm11+ dynamic constants - pseudocode provided - see https://www.benf.org/other/cfr/dynamic-constants.html
 */
public abstract class 4q {
    private final byte 4;
    private final List 7;
    private byte 8;
    private Supplier 0;
    private boolean 1;
    private byte[][] 0V;
    private String 5;
    private String 6;
    private byte[][] 3;
    private String 9;
    public static final ConcurrentHashMap 2;
    public static final ConcurrentHashMap 00;
    private static final long c;
    private static final long[] d;
    private static final Integer[] e;
    private static final Map f;
    private static final Object[] j;
    private static final String[] k;

    public 4q(int n, long l) {
        long l2 = ((l = c ^ l) ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 4q.class, 21100))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 4q.class, 21101));
        int n2 = (int)(l2 >>> 32);
        int n3 = (int)(l2 << 32 >>> 48);
        int n4 = (int)(l2 << 48 >>> 48);
        this.7 = new ArrayList();
        4q.c("s", (Object)this, () -> 4q.8(n2, (char)n3, (char)n4), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 4q.class, 21102)), (long)l);
        4q.c("s", (Object)this, (boolean)4q.a("f", (int)( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 4q.class, 2322)), (long)(( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 4q.class, 21103)) ^ l)), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 4q.class, 21104)), (long)l);
        4q.c("s", (Object)this, (String)( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 4q.class, 12212)), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 4q.class, 21105)), (long)l);
        4q.c("s", (Object)this, (String)( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 4q.class, 12213)), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 4q.class, 21106)), (long)l);
        4q.c("s", (Object)this, (String)( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 4q.class, 12214)), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 4q.class, 21107)), (long)l);
        this.4 = (byte)n;
    }

    public abstract boolean 1(Object[] var1);

    public abstract void 3(Object[] var1);

    public abstract void 9(Object[] var1);

    public abstract void 0(Object[] var1);

    public byte 1(Object[] objectArray) {
        long l = (Long)objectArray[0];
        l = c ^ l;
        return (byte)4q.c("K", (Object)this, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 4q.class, 21108)), (long)l);
    }

    public byte 5(Object[] objectArray) {
        long l = (Long)objectArray[0];
        l = c ^ l;
        return (byte)4q.c("K", (Object)this, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 4q.class, 21109)), (long)l);
    }

    public void 8(Object[] objectArray) {
        long l = (Long)objectArray[0];
        l = c ^ l;
        4q.c("s", (Object)this, (byte)((Integer)objectArray[1]).intValue(), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 4q.class, 21110)), (long)l);
        4q.c("s", (Object)this, null, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 4q.class, 21111)), (long)l);
        4q.c("s", (Object)this, null, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 4q.class, 21112)), (long)l);
    }

    public CompletableFuture 9(Object[] objectArray) {
        long l = (Long)objectArray[0];
        long l2 = (l ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 4q.class, 21113))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 4q.class, 21114));
        Object[] objectArray2 = new Object[3];
        objectArray2[2] = (int)4q.c("K", (Object)this, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 4q.class, 21116)), (long)l);
        objectArray2[1] = (int)4q.c("K", (Object)this, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 4q.class, 21115)), (long)l);
        objectArray2[0] = l2;
        return 4q.c("x", (Object)objectArray2, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 4q.class, 21117)), (long)l);
    }

    public String 0(Object[] objectArray) {
        return Ii.text(this, false);
    }

    public String 2(Object[] objectArray) {
        return Ii.text(this, true);
    }

    public static void 1(Object[] objectArray) {
        int n = (Integer)objectArray[1];
        int n2 = (Integer)objectArray[6];
        long l = (Long)objectArray[2];
        int n3 = (Integer)objectArray[0];
        byte[] byArray = (byte[])objectArray[3];
        byte[] byArray2 = (byte[])objectArray[5];
        byte[] byArray3 = (byte[])objectArray[4];
        long l2 = ((l = c ^ l) ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 4q.class, 21126))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 4q.class, 21127));
        int n4 = (n3 & 4q.a("f", (int)( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 4q.class, 2323)), (long)(( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 4q.class, 21128)) ^ l))) << 4q.a("f", (int)( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 4q.class, 2324)), (long)(( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 4q.class, 21129)) ^ l)) | n & 4q.a("f", (int)( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 4q.class, 2325)), (long)(( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 4q.class, 21130)) ^ l));
        byte[] byArray4 = new byte[]{(byte)(n3 & 4q.a("f", (int)( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 4q.class, 2326)), (long)(( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 4q.class, 21131)) ^ l))), (byte)(n & 4q.a("f", (int)( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 4q.class, 2327)), (long)(( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 4q.class, 21132)) ^ l)))};
        byte[] byArray5 = new byte[]{(byte)(n2 >>> 4q.a("f", (int)( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 4q.class, 2328)), (long)(( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 4q.class, 21133)) ^ l))), (byte)(n2 >>> 4q.a("f", (int)( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 4q.class, 2329)), (long)(( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 4q.class, 21134)) ^ l))), (byte)(n2 >>> 4q.a("f", (int)( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 4q.class, 2330)), (long)(( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 4q.class, 21135)) ^ l))), (byte)n2};
        int n5 = 1Q.3();
        byte[][] byArrayArray = new byte[4q.a("f", (int)( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 4q.class, 2331)), (long)(( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 4q.class, 21136)) ^ l))][];
        byArrayArray[0] = byArray;
        byArrayArray[1] = byArray3;
        byArrayArray[2] = byArray2;
        byArrayArray[3] = byArray4;
        byArrayArray[4] = byArray5;
        Object[] objectArray2 = new Object[1];
        objectArray2[0] = l2;
        byArrayArray[5] = (byte[])4q.c("x", (Object)objectArray2, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 4q.class, 21137)), (long)l);
        byte[][] byArrayArray2 = byArrayArray;
        try {
            4q.c("\u00f2", (Object)((CompletableFuture)((Object)4q.c("\u00f2", (Object)4q.c("W", (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 4q.class, 21138)), (long)l), (Object)4q.c("x", (int)n4, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 4q.class, 21139)), (long)l), 4q::3, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 4q.class, 21140)), (long)l))), (Object)byArrayArray2, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 4q.class, 21141)), (long)l);
            if (0Z.5() == null) {
                1Q.6(++n5);
            }
        }
        catch (2Q q) {
            throw 4q.a(q);
        }
    }

    public static void 4(Object[] objectArray) {
        long l = (Long)objectArray[4];
        int n = (Integer)objectArray[6];
        byte[] byArray = (byte[])objectArray[5];
        int n2 = (Integer)objectArray[2];
        byte[] byArray2 = (byte[])objectArray[3];
        int n3 = (Integer)objectArray[1];
        int n4 = (Integer)objectArray[0];
        long l2 = ((l = c ^ l) ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 4q.class, 21142))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 4q.class, 21143));
        int n5 = (n4 & 4q.a("f", (int)( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 4q.class, 2332)), (long)(( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 4q.class, 21144)) ^ l))) << 4q.a("f", (int)( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 4q.class, 2333)), (long)(( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 4q.class, 21145)) ^ l)) | (n3 & 4q.a("f", (int)( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 4q.class, 2334)), (long)(( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 4q.class, 21146)) ^ l))) << 4q.a("f", (int)( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 4q.class, 2335)), (long)(( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 4q.class, 21147)) ^ l)) | n2 & 4q.a("f", (int)( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 4q.class, 2336)), (long)(( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 4q.class, 21148)) ^ l));
        byte[] byArray3 = new byte[]{(byte)(n4 & 4q.a("f", (int)( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 4q.class, 2337)), (long)(( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 4q.class, 21149)) ^ l))), (byte)(n3 & 4q.a("f", (int)( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 4q.class, 2338)), (long)(( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 4q.class, 21150)) ^ l))), (byte)(n2 & 4q.a("f", (int)( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 4q.class, 2339)), (long)(( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 4q.class, 21151)) ^ l)))};
        byte[] byArray4 = new byte[]{(byte)(n >>> 4q.a("f", (int)( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 4q.class, 2340)), (long)(( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 4q.class, 21152)) ^ l))), (byte)(n >>> 4q.a("f", (int)( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 4q.class, 2341)), (long)(( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 4q.class, 21153)) ^ l))), (byte)(n >>> 4q.a("f", (int)( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 4q.class, 2342)), (long)(( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 4q.class, 21154)) ^ l))), (byte)n};
        byte[][] byArrayArray = new byte[5][];
        byArrayArray[0] = byArray2;
        byArrayArray[1] = byArray;
        byArrayArray[2] = byArray3;
        byArrayArray[3] = byArray4;
        Object[] objectArray2 = new Object[1];
        objectArray2[0] = l2;
        byArrayArray[4] = (byte[])4q.c("x", (Object)objectArray2, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 4q.class, 21155)), (long)l);
        byte[][] byArrayArray2 = byArrayArray;
        int n6 = 1Q.5();
        try {
            4q.c("\u00f2", (Object)((CompletableFuture)((Object)4q.c("\u00f2", (Object)4q.c("W", (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 4q.class, 21156)), (long)l), (Object)4q.c("x", (int)n5, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 4q.class, 21157)), (long)l), 4q::3, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 4q.class, 21158)), (long)l))), (Object)byArrayArray2, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 4q.class, 21159)), (long)l);
            if (n6 == 0) {
                0Z.7(new String[5]);
            }
        }
        catch (2Q q) {
            throw 4q.a(q);
        }
    }

    static CompletableFuture 3(Object[] objectArray) {
        byte by = ((Integer)objectArray[2]).intValue();
        long l = (Long)objectArray[0];
        byte by2 = ((Integer)objectArray[1]).intValue();
        long l2 = ((l = c ^ l) ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 4q.class, 21160))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 4q.class, 21161));
        int n = (by2 & 4q.a("f", (int)( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 4q.class, 2343)), (long)(( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 4q.class, 21162)) ^ l))) << 4q.a("f", (int)( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 4q.class, 2344)), (long)(( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 4q.class, 21163)) ^ l)) | by & 4q.a("f", (int)( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 4q.class, 2345)), (long)(( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 4q.class, 21164)) ^ l));
        return (CompletableFuture)((Object)4q.c("\u00f2", (Object)4q.c("W", (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 4q.class, 21165)), (long)l), (Object)4q.c("x", (int)n, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 4q.class, 21166)), (long)l), arg_0 -> 4q.2(l2, by2, by, arg_0), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 4q.class, 21167)), (long)l));
    }

    static CompletableFuture 0(Object[] objectArray) {
        long l = (Long)objectArray[0];
        byte by = ((Integer)objectArray[2]).intValue();
        int n = (Integer)objectArray[3];
        byte by2 = ((Integer)objectArray[1]).intValue();
        long l2 = ((l = c ^ l) ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 4q.class, 21168))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 4q.class, 21169));
        int n2 = (by2 & 4q.a("f", (int)( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 4q.class, 2346)), (long)(( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 4q.class, 21170)) ^ l))) << 4q.a("f", (int)( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 4q.class, 2347)), (long)(( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 4q.class, 21171)) ^ l)) | (by & 4q.a("f", (int)( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 4q.class, 2348)), (long)(( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 4q.class, 21172)) ^ l))) << 4q.a("f", (int)( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 4q.class, 2349)), (long)(( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 4q.class, 21173)) ^ l)) | n & 4q.a("f", (int)( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 4q.class, 2350)), (long)(( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 4q.class, 21174)) ^ l));
        return (CompletableFuture)((Object)4q.c("\u00f2", (Object)4q.c("W", (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 4q.class, 21175)), (long)l), (Object)4q.c("x", (int)n2, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 4q.class, 21176)), (long)l), arg_0 -> 4q.4(by2, l2, by, n, arg_0), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 4q.class, 21177)), (long)l));
    }

    private static int 2(Object[] objectArray) {
        byte[] byArray = (byte[])objectArray[0];
        long l = (Long)objectArray[1];
        l = c ^ l;
        return (byArray[0] & 4q.a("f", (int)( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 4q.class, 2351)), (long)(( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 4q.class, 21178)) ^ l))) << 4q.a("f", (int)( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 4q.class, 2352)), (long)(( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 4q.class, 21179)) ^ l)) | (byArray[1] & 4q.a("f", (int)( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 4q.class, 2353)), (long)(( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 4q.class, 21180)) ^ l))) << 4q.a("f", (int)( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 4q.class, 2354)), (long)(( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 4q.class, 21181)) ^ l)) | (byArray[2] & 4q.a("f", (int)( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 4q.class, 2355)), (long)(( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 4q.class, 21182)) ^ l))) << 4q.a("f", (int)( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 4q.class, 2356)), (long)(( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 4q.class, 21183)) ^ l)) | byArray[3] & 4q.a("f", (int)( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 4q.class, 2357)), (long)(( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 4q.class, 21184)) ^ l));
    }

    /*
     * Loose catch block
     */
    private boolean 8(Object[] objectArray) {
        boolean bl;
        block27: {
            CallSite callSite;
            byte[][] byArray;
            long l;
            long l2;
            block28: {
                int n;
                byte[][] byArray2;
                int n2;
                CallSite callSite2;
                int n3;
                long l3;
                block24: {
                    block25: {
                        block26: {
                            block22: {
                                block23: {
                                    block21: {
                                        l2 = (Long)objectArray[0];
                                        long l4 = l2 = c ^ l2;
                                        long l5 = (l4 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 4q.class, 21185))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 4q.class, 21186));
                                        l = (l4 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 4q.class, 21187))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 4q.class, 21188));
                                        l3 = (l4 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 4q.class, 21189))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 4q.class, 21190));
                                        n3 = (4q.c("K", (Object)this, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 4q.class, 21191)), (long)l2) & 4q.a("f", (int)( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 4q.class, 2358)), (long)(( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 4q.class, 21192)) ^ l2))) << 4q.a("f", (int)( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 4q.class, 2359)), (long)(( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 4q.class, 21193)) ^ l2)) | 4q.c("K", (Object)this, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 4q.class, 21194)), (long)l2) & 4q.a("f", (int)( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 4q.class, 2360)), (long)(( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 4q.class, 21195)) ^ l2));
                                        Object[] objectArray2 = new Object[3];
                                        objectArray2[2] = (int)4q.c("K", (Object)this, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 4q.class, 21197)), (long)l2);
                                        objectArray2[1] = (int)4q.c("K", (Object)this, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 4q.class, 21196)), (long)l2);
                                        objectArray2[0] = l5;
                                        callSite2 = 4q.c("x", (Object)objectArray2, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 4q.class, 21198)), (long)l2);
                                        n2 = 1Q.5();
                                        try {
                                            CallSite callSite3;
                                            block29: {
                                                byArray = (byte[][])4q.c("\u00f2", (Object)callSite2, null, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 4q.class, 21199)), (long)l2);
                                                if (byArray != null) break block21;
                                                callSite3 = 4q.c("\u00f2", (Object)callSite2, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 4q.class, 21200)), (long)l2);
                                                if (n2 == 0) break block21;
                                                break block29;
                                                catch (Throwable throwable) {
                                                    throw 4q.a(throwable);
                                                }
                                            }
                                            try {
                                                block30: {
                                                    if (callSite3 == false) break block21;
                                                    break block30;
                                                    catch (Throwable throwable) {
                                                        throw 4q.a(throwable);
                                                    }
                                                }
                                                callSite3 = 4q.c("\u00f2", (Object)4q.c("W", (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 4q.class, 21201)), (long)l2), (Object)4q.c("x", (int)n3, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 4q.class, 21202)), (long)l2), (Object)callSite2, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 4q.class, 21203)), (long)l2);
                                            }
                                            catch (Throwable throwable) {
                                                throw 4q.a(throwable);
                                            }
                                        }
                                        catch (Throwable throwable) {
                                            4q.c("\u00f2", (Object)4q.c("W", (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 4q.class, 21204)), (long)l2), (Object)4q.c("x", (int)n3, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 4q.class, 21205)), (long)l2), (Object)callSite2, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 4q.class, 21206)), (long)l2);
                                            return false;
                                        }
                                    }
                                    try {
                                        try {
                                            byArray2 = byArray;
                                            if (l2 >= ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 4q.class, 21207)) || n2 == 0) break block22;
                                            if (byArray2 != null) break block23;
                                        }
                                        catch (Throwable throwable) {
                                            throw 4q.a(throwable);
                                        }
                                        return false;
                                    }
                                    catch (Throwable throwable) {
                                        throw 4q.a(throwable);
                                    }
                                }
                                byArray2 = byArray;
                            }
                            try {
                                try {
                                    n = n2;
                                    if (l2 >= ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 4q.class, 21208))) break block24;
                                    if (n == 0) break block25;
                                    if (byArray2 != 4q.c("K", (Object)this, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 4q.class, 21209)), (long)l2)) break block26;
                                }
                                catch (Throwable throwable) {
                                    throw 4q.a(throwable);
                                }
                                return true;
                            }
                            catch (Throwable throwable) {
                                throw 4q.a(throwable);
                            }
                        }
                        byArray2 = byArray;
                    }
                    n = 4;
                }
                Object[] objectArray3 = new Object[2];
                objectArray3[1] = l3;
                objectArray3[0] = byArray2[n];
                callSite = 4q.c("x", (Object)objectArray3, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 4q.class, 21210)), (long)l2);
                try {
                    try {
                        CallSite callSite4 = callSite;
                        if (( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 4q.class, 21211)) > l2) {
                            if (n2 == 0) break block27;
                            callSite4 = 4q.c("x", (Object)new Object[]{(int)callSite4}, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 4q.class, 21212)), (long)l2);
                        }
                        if (callSite4 != false) break block28;
                    }
                    catch (Throwable throwable) {
                        throw 4q.a(throwable);
                    }
                    4q.c("\u00f2", (Object)4q.c("W", (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 4q.class, 21213)), (long)l2), (Object)4q.c("x", (int)n3, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 4q.class, 21214)), (long)l2), (Object)callSite2, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 4q.class, 21215)), (long)l2);
                    return false;
                }
                catch (Throwable throwable) {
                    throw 4q.a(throwable);
                }
            }
            Object[] objectArray4 = new Object[7];
            objectArray4[6] = (int)callSite;
            objectArray4[5] = l;
            objectArray4[4] = byArray[1];
            objectArray4[3] = 0;
            objectArray4[2] = byArray[3];
            objectArray4[1] = byArray[0];
            objectArray4[0] = byArray[5];
            4q.c("s", (Object)this, (String)((Object)4q.c("x", (Object)objectArray4, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 4q.class, 21216)), (long)l2)), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 4q.class, 21217)), (long)l2);
            Object[] objectArray5 = new Object[7];
            objectArray5[6] = (int)callSite;
            objectArray5[5] = l;
            objectArray5[4] = byArray[2];
            objectArray5[3] = 1;
            objectArray5[2] = byArray[3];
            objectArray5[1] = byArray[0];
            objectArray5[0] = byArray[5];
            4q.c("s", (Object)this, (String)((Object)4q.c("x", (Object)objectArray5, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 4q.class, 21218)), (long)l2)), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 4q.class, 21219)), (long)l2);
            4q.c("s", (Object)this, (byte[][])byArray, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 4q.class, 21220)), (long)l2);
            bl = true;
        }
        return bl;
    }

    /*
     * Loose catch block
     */
    String 4(Object[] objectArray) {
        long l;
        block27: {
            CallSite callSite;
            byte[][] byArray;
            long l2;
            block28: {
                int n;
                byte[][] byArray2;
                int n2;
                CallSite callSite2;
                int n3;
                long l3;
                block24: {
                    block25: {
                        block26: {
                            block22: {
                                block23: {
                                    block21: {
                                        l = (Long)objectArray[1];
                                        int n4 = (Integer)objectArray[0];
                                        long l4 = l = c ^ l;
                                        l2 = (l4 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 4q.class, 21221))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 4q.class, 21222));
                                        long l5 = (l4 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 4q.class, 21223))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 4q.class, 21224));
                                        l3 = (l4 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 4q.class, 21225))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 4q.class, 21226));
                                        n3 = (4q.c("K", (Object)this, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 4q.class, 21227)), (long)l) & 4q.a("f", (int)( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 4q.class, 2361)), (long)(( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 4q.class, 21228)) ^ l))) << 4q.a("f", (int)( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 4q.class, 2362)), (long)(( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 4q.class, 21229)) ^ l)) | (4q.c("K", (Object)this, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 4q.class, 21230)), (long)l) & 4q.a("f", (int)( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 4q.class, 2363)), (long)(( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 4q.class, 21231)) ^ l))) << 4q.a("f", (int)( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 4q.class, 2364)), (long)(( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 4q.class, 21232)) ^ l)) | n4 & 4q.a("f", (int)( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 4q.class, 2365)), (long)(( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 4q.class, 21233)) ^ l));
                                        Object[] objectArray2 = new Object[4];
                                        objectArray2[3] = n4;
                                        objectArray2[2] = (int)4q.c("K", (Object)this, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 4q.class, 21235)), (long)l);
                                        objectArray2[1] = (int)4q.c("K", (Object)this, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 4q.class, 21234)), (long)l);
                                        objectArray2[0] = l5;
                                        callSite2 = 4q.c("x", (Object)objectArray2, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 4q.class, 21236)), (long)l);
                                        n2 = 1Q.5();
                                        try {
                                            CallSite callSite3;
                                            block29: {
                                                byArray = (byte[][])4q.c("\u00f2", (Object)callSite2, null, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 4q.class, 21237)), (long)l);
                                                if (byArray != null) break block21;
                                                callSite3 = 4q.c("\u00f2", (Object)callSite2, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 4q.class, 21238)), (long)l);
                                                if (n2 == 0) break block21;
                                                break block29;
                                                catch (Throwable throwable) {
                                                    throw 4q.a(throwable);
                                                }
                                            }
                                            try {
                                                block30: {
                                                    if (callSite3 == false) break block21;
                                                    break block30;
                                                    catch (Throwable throwable) {
                                                        throw 4q.a(throwable);
                                                    }
                                                }
                                                callSite3 = 4q.c("\u00f2", (Object)4q.c("W", (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 4q.class, 21239)), (long)l), (Object)4q.c("x", (int)n3, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 4q.class, 21240)), (long)l), (Object)callSite2, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 4q.class, 21241)), (long)l);
                                            }
                                            catch (Throwable throwable) {
                                                throw 4q.a(throwable);
                                            }
                                        }
                                        catch (Throwable throwable) {
                                            4q.c("\u00f2", (Object)4q.c("W", (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 4q.class, 21242)), (long)l), (Object)4q.c("x", (int)n3, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 4q.class, 21243)), (long)l), (Object)callSite2, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 4q.class, 21244)), (long)l);
                                            return  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 4q.class, 12217);
                                        }
                                    }
                                    try {
                                        try {
                                            byArray2 = byArray;
                                            if (l >= ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 4q.class, 21245)) || n2 == 0) break block22;
                                            if (byArray2 != null) break block23;
                                        }
                                        catch (Throwable throwable) {
                                            throw 4q.a(throwable);
                                        }
                                        return  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 4q.class, 12218);
                                    }
                                    catch (Throwable throwable) {
                                        throw 4q.a(throwable);
                                    }
                                }
                                byArray2 = byArray;
                            }
                            try {
                                try {
                                    n = n2;
                                    if (( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 4q.class, 21246)) <= l) break block24;
                                    if (n == 0) break block25;
                                    if (byArray2 != 4q.c("K", (Object)this, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 4q.class, 21247)), (long)l)) break block26;
                                }
                                catch (Throwable throwable) {
                                    throw 4q.a(throwable);
                                }
                                return 4q.c("K", (Object)this, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 4q.class, 21248)), (long)l);
                            }
                            catch (Throwable throwable) {
                                throw 4q.a(throwable);
                            }
                        }
                        byArray2 = byArray;
                    }
                    n = 3;
                }
                Object[] objectArray3 = new Object[2];
                objectArray3[1] = l3;
                objectArray3[0] = byArray2[n];
                callSite = 4q.c("x", (Object)objectArray3, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 4q.class, 21249)), (long)l);
                try {
                    try {
                        Object object = n2;
                        if (( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 4q.class, 21250)) > l) {
                            if (object == 0) break block27;
                            object = 4q.c("x", (Object)new Object[]{(int)callSite}, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 4q.class, 21251)), (long)l);
                        }
                        if (object != 0) break block28;
                    }
                    catch (Throwable throwable) {
                        throw 4q.a(throwable);
                    }
                    4q.c("\u00f2", (Object)4q.c("W", (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 4q.class, 21252)), (long)l), (Object)4q.c("x", (int)n3, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 4q.class, 21253)), (long)l), (Object)callSite2, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 4q.class, 21254)), (long)l);
                    return  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 4q.class, 12219);
                }
                catch (Throwable throwable) {
                    throw 4q.a(throwable);
                }
            }
            Object[] objectArray4 = new Object[7];
            objectArray4[6] = (int)callSite;
            objectArray4[5] = l2;
            objectArray4[4] = byArray[1];
            objectArray4[3] = 1;
            objectArray4[2] = byArray[2];
            objectArray4[1] = byArray[0];
            objectArray4[0] = byArray[4];
            4q.c("s", (Object)this, (String)((Object)4q.c("x", (Object)objectArray4, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 4q.class, 21255)), (long)l)), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 4q.class, 21256)), (long)l);
            4q.c("s", (Object)this, (byte[][])byArray, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 4q.class, 21257)), (long)l);
        }
        return 4q.c("K", (Object)this, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 4q.class, 21258)), (long)l);
    }

    public boolean 6(Object[] objectArray) {
        long l = (Long)objectArray[0];
        l = c ^ l;
        return (boolean)4q.c("\u00f2", (Object)((Boolean)((Object)4q.c("\u00f2", (Object)4q.c("K", (Object)this, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 4q.class, 21259)), (long)l), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 4q.class, 21260)), (long)l))), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 4q.class, 21261)), (long)l);
    }

    public 4q 9(Object[] objectArray) {
        long l = (Long)objectArray[1];
        l = c ^ l;
        4q.c("s", (Object)this, (Supplier)((Supplier)objectArray[0]), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 4q.class, 21262)), (long)l);
        return this;
    }

    public boolean 9(Object[] objectArray) {
        long l = (Long)objectArray[0];
        l = c ^ l;
        return (boolean)4q.c("K", (Object)this, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 4q.class, 21263)), (long)l);
    }

    public 4q 3(Object[] objectArray) {
        long l = (Long)objectArray[0];
        4q.c("s", (Object)this, (boolean)4q.a("f", (int)( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 4q.class, 2366)), (long)(( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 4q.class, 21264)) ^ l)), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 4q.class, 21265)), (long)l);
        return this;
    }

    public 4q 6(Runnable runnable) {
        long l = c ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 4q.class, 21266));
        4q.c("\u00f2", (Object)4q.c("K", (Object)this, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 4q.class, 21267)), (long)l), (Object)runnable, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 4q.class, 21268)), (long)l);
        return this;
    }

    protected void 6(Object[] objectArray) {
        long l = (Long)objectArray[0];
        l = c ^ l;
        int n = 1Q.3();
        CallSite callSite = 4q.c("\u00f2", (Object)4q.c("K", (Object)this, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 4q.class, 21269)), (long)l), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 4q.class, 21270)), (long)l);
        while (4q.c("\u00f2", (Object)callSite, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 4q.class, 21271)), (long)l) != false) {
            Runnable runnable = (Runnable)((Object)4q.c("\u00f2", (Object)callSite, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 4q.class, 21272)), (long)l));
            4q.c("\u00f2", (Object)runnable, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 4q.class, 21273)), (long)l);
            if (n == 0) continue;
        }
    }

    /*
     * Unable to fully structure code
     * Could not resolve type clashes
     */
    private static CompletableFuture 4(byte var0, long var1_1, byte var3_2, int var4_3, Integer var5_4) {
        block14: {
            block10: {
                block11: {
                    block12: {
                        var6_5 = ((var1_1 = 4q.c ^ var1_1) ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 4q.class, 21274))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 4q.class, 21275));
                        var8_6 = 1Q.5();
                        var9_7 = new CompletableFuture<T>();
                        if (var8_6 == 0) break block11;
                        if (4q.c("W", (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 4q.class, 21276)), (long)var1_1) == null) ** GOTO lbl18
                        break block12;
                        catch (Throwable v0) {
                            throw 4q.a(v0);
                        }
                    }
                    try {
                        block13: {
                            if (4q.c("W", (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 4q.class, 21277)), (long)var1_1) != null) break block10;
                            break block13;
                            catch (Throwable v1) {
                                throw 4q.a(v1);
                            }
                        }
                        4q.c("\u00f2", var9_7, null, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 4q.class, 21278)), (long)var1_1);
                    }
                    catch (Throwable v2) {
                        throw 4q.a(v2);
                    }
                }
                v3 /* !! */  = var8_6;
                if (( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 4q.class, 21279)) <= var1_1) ** GOTO lbl31
                if (v3 /* !! */  != 0) break block14;
            }
            try {
                v3 /* !! */  = (int)4q.a("f", (int)( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 4q.class, 2367)), (long)(( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 4q.class, 21280)) ^ var1_1));
lbl31:
                // 2 sources

                v4 = new Object[4];
                v4[3] = new int[]{var0, var3_2, var4_3};
                v4[2] = 4q.c("W", (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 4q.class, 21281)), (long)var1_1);
                v4[1] = var6_5;
                v4[0] = v3 /* !! */ ;
                4q.c("x", (Object)v4, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 4q.class, 21282)), (long)var1_1);
            }
            catch (Throwable var10_8) {
                4q.c("\u00f2", var9_7, null, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 4q.class, 21283)), (long)var1_1);
            }
        }
        return var9_7;
    }

    /*
     * Unable to fully structure code
     * Could not resolve type clashes
     */
    private static CompletableFuture 2(long var0, byte var2_1, byte var3_2, Integer var4_3) {
        block14: {
            block10: {
                block11: {
                    block12: {
                        var5_4 = ((var0 = 4q.c ^ var0) ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 4q.class, 21284))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 4q.class, 21285));
                        var7_5 = 1Q.3();
                        var8_6 = new CompletableFuture<T>();
                        if (var7_5 != 0) break block11;
                        if (4q.c("W", (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 4q.class, 21286)), (long)var0) == null) ** GOTO lbl18
                        break block12;
                        catch (Throwable v0) {
                            throw 4q.a(v0);
                        }
                    }
                    try {
                        block13: {
                            if (4q.c("W", (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 4q.class, 21287)), (long)var0) != null) break block10;
                            break block13;
                            catch (Throwable v1) {
                                throw 4q.a(v1);
                            }
                        }
                        4q.c("\u00f2", var8_6, null, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 4q.class, 21288)), (long)var0);
                    }
                    catch (Throwable v2) {
                        throw 4q.a(v2);
                    }
                }
                v3 /* !! */  = var7_5;
                if (( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 4q.class, 21289)) < var0) ** GOTO lbl31
                if (v3 /* !! */  == 0) break block14;
            }
            try {
                v3 /* !! */  = (int)4q.a("f", (int)( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 4q.class, 2368)), (long)(( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 4q.class, 21290)) ^ var0));
lbl31:
                // 2 sources

                v4 = new Object[4];
                v4[3] = new int[]{var2_1, var3_2};
                v4[2] = 4q.c("W", (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 4q.class, 21291)), (long)var0);
                v4[1] = var5_4;
                v4[0] = v3 /* !! */ ;
                4q.c("x", (Object)v4, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 4q.class, 21292)), (long)var0);
            }
            catch (Throwable var9_7) {
                4q.c("\u00f2", var8_6, null, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 4q.class, 21293)), (long)var0);
            }
        }
        return var8_6;
    }

    private static CompletableFuture 3(Integer n) {
        return new CompletableFuture();
    }

    private static Boolean 8(int n, char c, char c2) {
        long l = ((long)n << 32 | (long)c << 48 >>> 32 | (long)c2 << 48 >>> 48) ^ 4q.c;
        return 4q.c("x", (boolean)true, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 4q.class, 21294)), (long)l);
    }

    /*
     * Unable to fully structure code
     */
    static {
        block9: {
            block8: {
                4q.c = dev.krypton.d.a(8996349323691755914L, 2188869757321406249L, MethodHandles.lookup().lookupClass()).a(187173809932456L);
                4q.j = new Object[66];
                4q.k = new String[66];
                4q.a();
                4q.f = new HashMap<K, V>(13);
                var0 = 4q.c ^ 81968409096299L;
                var2_1 = Cipher.getInstance("DES/CBC/NoPadding");
                v0 = SecretKeyFactory.getInstance("DES");
                v1 = new byte[8];
                v2 = v1;
                v1[0] = (byte)(var0 >>> 56);
                for (var3_2 = 1; var3_2 < 8; ++var3_2) {
                    v2 = v2;
                    v2[var3_2] = (byte)(var0 << var3_2 * 8 >>> 56);
                }
                var2_1.init(2, (Key)v0.generateSecret(new DESKeySpec(v2)), new IvParameterSpec(new byte[8]));
                var8_3 = new long[13];
                var5_4 = 0;
                var6_5 = "\u00e1Q\u00b4#\u00e0K\u00ae\u00f8\u00fa\n4\u00b5\u00f3\u00ba\u008b\u00efg\u00c1\u0012\u00a9\u009a\"RY\u008c\u00cb\u0012IP\u00cd\u00de\u0089\u008f\u00a4eMV\u00cd-\u0010\u00ba\u00ea\u00a0\u00d1\u0084\u000e\u0081\u00bf\u00d4d~\u00eet\u008b\u00feJ\u0086\u001dq\u00eax\u0096C\u00f3c\u00f5\u009b|\u00d5{\u00fa\u00e5\u00fd\u0087F\u00b5\u00d8\u00df9{\u0092\u00b5\u00f1;\u000b\u00e2f\u00a7";
                var7_6 = "\u00e1Q\u00b4#\u00e0K\u00ae\u00f8\u00fa\n4\u00b5\u00f3\u00ba\u008b\u00efg\u00c1\u0012\u00a9\u009a\"RY\u008c\u00cb\u0012IP\u00cd\u00de\u0089\u008f\u00a4eMV\u00cd-\u0010\u00ba\u00ea\u00a0\u00d1\u0084\u000e\u0081\u00bf\u00d4d~\u00eet\u008b\u00feJ\u0086\u001dq\u00eax\u0096C\u00f3c\u00f5\u009b|\u00d5{\u00fa\u00e5\u00fd\u0087F\u00b5\u00d8\u00df9{\u0092\u00b5\u00f1;\u000b\u00e2f\u00a7".length();
                var4_7 = 0;
                while (true) {
                    var9_8 = var6_5.substring(var4_7, var4_7 += 8).getBytes("ISO-8859-1");
                    v3 = var8_3;
                    v4 = var5_4++;
                    v5 = ((long)var9_8[0] & 255L) << 56 | ((long)var9_8[1] & 255L) << 48 | ((long)var9_8[2] & 255L) << 40 | ((long)var9_8[3] & 255L) << 32 | ((long)var9_8[4] & 255L) << 24 | ((long)var9_8[5] & 255L) << 16 | ((long)var9_8[6] & 255L) << 8 | (long)var9_8[7] & 255L;
                    v6 = -1;
                    break block8;
                    break;
                }
lbl29:
                // 1 sources

                while (true) {
                    v3[v4] = v7;
                    if (var4_7 < var7_6) ** continue;
                    var6_5 = "b6\u009e\u00a9[\u001d\\[\u00ba\u00a9ne\u00b4\u0015\u00ad\u0019";
                    var7_6 = "b6\u009e\u00a9[\u001d\\[\u00ba\u00a9ne\u00b4\u0015\u00ad\u0019".length();
                    var4_7 = 0;
                    while (true) {
                        var9_8 = var6_5.substring(var4_7, var4_7 += 8).getBytes("ISO-8859-1");
                        v3 = var8_3;
                        v4 = var5_4++;
                        v5 = ((long)var9_8[0] & 255L) << 56 | ((long)var9_8[1] & 255L) << 48 | ((long)var9_8[2] & 255L) << 40 | ((long)var9_8[3] & 255L) << 32 | ((long)var9_8[4] & 255L) << 24 | ((long)var9_8[5] & 255L) << 16 | ((long)var9_8[6] & 255L) << 8 | (long)var9_8[7] & 255L;
                        v6 = 0;
                        break block8;
                        break;
                    }
                    break;
                }
lbl42:
                // 1 sources

                while (true) {
                    v3[v4] = v7;
                    if (var4_7 < var7_6) ** continue;
                    break block9;
                    break;
                }
            }
            var10_9 = v5;
            var12_10 = var2_1.doFinal(new byte[]{(byte)(var10_9 >>> 56), (byte)(var10_9 >>> 48), (byte)(var10_9 >>> 40), (byte)(var10_9 >>> 32), (byte)(var10_9 >>> 24), (byte)(var10_9 >>> 16), (byte)(var10_9 >>> 8), (byte)var10_9});
            v7 = ((long)var12_10[0] & 255L) << 56 | ((long)var12_10[1] & 255L) << 48 | ((long)var12_10[2] & 255L) << 40 | ((long)var12_10[3] & 255L) << 32 | ((long)var12_10[4] & 255L) << 24 | ((long)var12_10[5] & 255L) << 16 | ((long)var12_10[6] & 255L) << 8 | (long)var12_10[7] & 255L;
            switch (v6) {
                default: {
                    ** continue;
                }
                ** case 0:
lbl55:
                // 1 sources

                ** continue;
            }
        }
        4q.d = var8_3;
        4q.e = new Integer[13];
        4q.2 = new ConcurrentHashMap<K, V>();
        4q.00 = new ConcurrentHashMap<K, V>();
    }

    private static Throwable a(Throwable throwable) {
        return throwable;
    }

    private static int a(int n, long l) {
        int n2 = n ^ (int)(l & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 4q.class, 21295))) ^ ( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 4q.class, 2369));
        if (e[n2] == null) {
            byte[] byArray;
            byte[] byArray2 = new byte[]{(byte)(l >>> 56), (byte)(l >>> 48), (byte)(l >>> 40), (byte)(l >>> 32), (byte)(l >>> 24), (byte)(l >>> 16), (byte)(l >>> 8), (byte)l};
            long l2 = d[n2];
            byte[] byArray3 = new byte[]{(byte)(l2 >>> 56), (byte)(l2 >>> 48), (byte)(l2 >>> 40), (byte)(l2 >>> 32), (byte)(l2 >>> 24), (byte)(l2 >>> 16), (byte)(l2 >>> 8), (byte)l2};
            Long l3 = Thread.currentThread().threadId();
            Object[] objectArray = (Object[])f.get(l3);
            try {
                if (objectArray == null) {
                    objectArray = new Object[]{Cipher.getInstance( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 4q.class, 12220)), SecretKeyFactory.getInstance( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 4q.class, 12221)), new IvParameterSpec(new byte[8])};
                    f.put(l3, objectArray);
                }
                DESKeySpec dESKeySpec = new DESKeySpec(byArray2);
                SecretKey secretKey = ((SecretKeyFactory)objectArray[1]).generateSecret(dESKeySpec);
                Cipher cipher = (Cipher)objectArray[0];
                cipher.init(2, (Key)secretKey, (IvParameterSpec)objectArray[2]);
                byArray = cipher.doFinal(byArray3);
            }
            catch (Exception exception) {
                throw new RuntimeException( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 4q.class, 12222), exception);
            }
            int n3 = (byArray[4] & ( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 4q.class, 2370))) << 24 | (byArray[5] & ( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 4q.class, 2371))) << 16 | (byArray[6] & ( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 4q.class, 2372))) << 8 | byArray[7] & ( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 4q.class, 2373));
            4q.e[n2] = n3;
        }
        return e[n2];
    }

    private static int a(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, Object[] objectArray) {
        int n = (Integer)objectArray[0];
        long l = (Long)objectArray[1];
        int n2 = 4q.a(n, l);
        MethodHandle methodHandle = MethodHandles.constant(Integer.TYPE, n2);
        mutableCallSite.setTarget(MethodHandles.dropArguments(methodHandle, 0, new Class[]{Integer.TYPE, Long.TYPE}));
        return n2;
    }

    private static CallSite a(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        try {
            mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(cfr_ldc_0().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string), methodType));
        }
        catch (Exception exception) {
            throw new RuntimeException(( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 4q.class, 12223)) + ( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 4q.class, 12224)) + string + ( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 4q.class, 12225)) + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    private static int a(long l, long l2) {
        int n;
        int n2;
        int n3 = (int)((l ^= l2 << 48 | l2) >>> 46);
        if (k[n3] != null) {
            return n3;
        }
        Object object = j[n3];
        if (!(object instanceof String)) {
            return n3;
        }
        int n4 = 0;
        n4 = switch ((int)(l >>> 42 & 0x3FL)) {
            case 0 -> 10;
            case 1 -> 45;
            case 2 -> 46;
            case 3 -> 19;
            case 4 -> 54;
            case 5 -> 18;
            case 6 -> 37;
            case 7 -> 51;
            case 8 -> 3;
            case 9 -> 40;
            case 10 -> 31;
            case 11 -> 57;
            case 12 -> 28;
            case 13 -> 4;
            case 14 -> 21;
            case 15 -> 36;
            case 16 -> 42;
            case 17 -> 17;
            case 18 -> 7;
            case 19 -> 12;
            case 20 -> 6;
            case 21 -> 1;
            case 22 -> 44;
            case 23 -> 39;
            case 24 -> 41;
            case 25 -> 26;
            case 26 -> 22;
            case 27 -> 60;
            case 28 -> 53;
            case 29 -> 59;
            case 30 -> 38;
            case 31 -> 9;
            case 32 -> 61;
            case 33 -> 33;
            case 34 -> 35;
            case 35 -> 48;
            case 36 -> 30;
            case 37 -> 13;
            case 38 -> 5;
            case 39 -> 34;
            case 40 -> 49;
            case 41 -> 50;
            case 42 -> 58;
            case 43 -> 56;
            case 44 -> 0;
            case 45 -> 23;
            case 46 -> 43;
            case 47 -> 32;
            case 48 -> 16;
            case 49 -> 55;
            case 50 -> 62;
            case 51 -> 24;
            case 52 -> 27;
            case 53 -> 8;
            case 54 -> 47;
            case 55 -> 52;
            case 56 -> 63;
            case 57 -> 2;
            case 58 -> 29;
            case 59 -> 20;
            case 60 -> 15;
            case 61 -> 14;
            case 62 -> 25;
            default -> 11;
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
        4q.k[n3] = new String(cArray);
        return n3;
    }

    private static void a() {
        Object[] objectArray = j;
        j[0] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 4q.class, 12226);
        objectArray[1] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 4q.class, 12227);
        objectArray[2] = Boolean.TYPE;
        4q.k[2] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 4q.class, 12228);
        objectArray[3] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 4q.class, 12229);
        objectArray[4] = Byte.TYPE;
        4q.k[4] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 4q.class, 12230);
        objectArray[5] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 4q.class, 12231);
        objectArray[6] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 4q.class, 12232);
        objectArray[7] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 4q.class, 12233);
        objectArray[8] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 4q.class, 12234);
        objectArray[9] = Void.TYPE;
        4q.k[9] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 4q.class, 12235);
        objectArray[10] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 4q.class, 12236);
        objectArray[11] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 4q.class, 12237);
        objectArray[12] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 4q.class, 12238);
        objectArray[13] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 4q.class, 12239);
        objectArray[14] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 4q.class, 12240);
        objectArray[15] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 4q.class, 12241);
        objectArray[16] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 4q.class, 12242);
        objectArray[17] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 4q.class, 12243);
        objectArray[18] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 4q.class, 12244);
        objectArray[19] = Integer.TYPE;
        4q.k[19] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 4q.class, 12245);
        objectArray[20] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 4q.class, 12246);
        objectArray[21] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 4q.class, 12247);
        objectArray[22] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 4q.class, 12248);
        objectArray[23] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 4q.class, 12249);
        objectArray[24] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 4q.class, 12250);
        objectArray[25] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 4q.class, 12251);
        objectArray[26] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 4q.class, 12252);
        objectArray[27] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 4q.class, 12253);
        objectArray[28] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 4q.class, 12254);
        objectArray[29] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 4q.class, 12255);
        objectArray[30] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 4q.class, 12256);
        objectArray[31] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 4q.class, 12257);
        objectArray[32] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 4q.class, 12258);
        objectArray[33] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 4q.class, 12259);
        objectArray[34] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 4q.class, 12260);
        objectArray[35] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 4q.class, 12261);
        objectArray[36] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 4q.class, 12262);
        objectArray[37] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 4q.class, 12263);
        objectArray[38] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 4q.class, 12264);
        objectArray[39] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 4q.class, 12265);
        objectArray[40] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 4q.class, 12266);
        objectArray[41] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 4q.class, 12267);
        objectArray[42] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 4q.class, 12268);
        objectArray[43] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 4q.class, 12269);
        objectArray[44] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 4q.class, 12270);
        objectArray[45] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 4q.class, 12271);
        objectArray[46] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 4q.class, 12272);
        objectArray[47] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 4q.class, 12273);
        objectArray[48] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 4q.class, 12274);
        objectArray[49] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 4q.class, 12275);
        objectArray[50] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 4q.class, 12276);
        objectArray[51] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 4q.class, 12277);
        objectArray[52] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 4q.class, 12278);
        objectArray[53] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 4q.class, 12279);
        objectArray[54] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 4q.class, 12280);
        objectArray[55] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 4q.class, 12281);
        objectArray[56] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 4q.class, 12282);
        objectArray[57] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 4q.class, 12283);
        objectArray[58] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 4q.class, 12284);
        objectArray[59] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 4q.class, 12285);
        objectArray[60] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 4q.class, 12286);
        objectArray[61] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 4q.class, 12287);
        objectArray[62] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 4q.class, 12288);
        objectArray[63] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 4q.class, 12289);
        objectArray[64] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 4q.class, 12290);
        Object[] objectArray2 = objectArray;
        objectArray[65] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 4q.class, 12291);
    }

    private static Class b(long l, long l2) {
        Object object;
        Class<?> clazz;
        block2: {
            clazz = null;
            int n = 4q.a(l, l2);
            object = j[n];
            try {
                if (!(object instanceof String)) break block2;
                4q.j[n] = clazz = Class.forName(k[n]);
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
        Field field = 4q.a(clazz, string, clazz2);
        if (field != null) {
            return field;
        }
        Class<?>[] classArray = clazz.getInterfaces();
        if (classArray != null) {
            for (int i = 0; i < classArray.length; ++i) {
                field = 4q.b(classArray[i], string, clazz2);
                if (field == null) continue;
                return field;
            }
        }
        return null;
    }

    private static Field c(long l, long l2) {
        int n = 4q.a(l, l2);
        Object object = j[n];
        if (object instanceof String) {
            String string = k[n];
            int n2 = string.indexOf(8);
            Class clazz = 4q.b(Long.parseLong(string.substring(0, n2), 36), 0L);
            int n3 = string.indexOf(8, ++n2);
            String string2 = string.substring(n2, n3);
            Class clazz2 = 4q.b(Long.parseLong(string.substring(++n3), 36), 0L);
            Class clazz3 = clazz;
            while (true) {
                Field field;
                if ((field = 4q.a(clazz3, string2, clazz2)) != null) {
                    4q.j[n] = field;
                    return field;
                }
                Class<?>[] classArray = clazz3.getInterfaces();
                if (classArray != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        field = 4q.b(classArray[i], string2, clazz2);
                        if (field == null) continue;
                        4q.j[n] = field;
                        return field;
                    }
                }
                if (clazz3.getName().equals( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 4q.class, 12292))) break;
                if ((clazz3 = clazz3.getSuperclass()) != null) continue;
                clazz3 = 4q.b( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 4q.class, 21296), 0L);
            }
            StringBuffer stringBuffer = new StringBuffer();
            stringBuffer.append( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 4q.class, 12293)).append(clazz.getName()).append(' ').append(clazz2.getName()).append(' ').append(string2);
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
        Method method = 4q.a(clazz, string, clazz2, n, classArray);
        if (method != null) {
            return method;
        }
        Class<?>[] classArray2 = clazz.getInterfaces();
        if (classArray2 != null) {
            for (int i = 0; i < classArray2.length; ++i) {
                method = 4q.b(classArray2[i], string, clazz2, n, classArray);
                if (method == null) continue;
                return method;
            }
        }
        return null;
    }

    private static Method d(long l, long l2) {
        int n = 4q.a(l, l2);
        Object object = j[n];
        if (object instanceof String) {
            Class<?>[] classArray;
            Class clazz;
            Class clazz2;
            Class[] classArray2;
            int n2;
            String string;
            Class clazz3;
            block10: {
                String string2 = k[n];
                int n3 = string2.indexOf(8);
                clazz3 = 4q.b(Long.parseLong(string2.substring(0, n3), 36), 0L);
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
                    clazz2 = 4q.b(Long.parseLong(string2.substring(n6, n7), 36), 0L);
                    if (i < n2) {
                        classArray2[i] = clazz2;
                    }
                    n6 = n7 + 1;
                }
                clazz = clazz3;
                do {
                    if ((classArray = 4q.a(clazz, string, clazz2, n2, classArray2)) != null) {
                        4q.j[n] = classArray;
                        return classArray;
                    }
                    if (clazz.getName().equals( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 4q.class, 12294))) break block10;
                } while ((clazz = clazz.getSuperclass()) != null);
                clazz = 4q.b( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 4q.class, 21297), 0L);
            }
            clazz = clazz3;
            while (true) {
                if ((classArray = clazz.getInterfaces()) != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        Method method = 4q.b(classArray[i], string, clazz2, n2, classArray2);
                        if (method == null) continue;
                        4q.j[n] = method;
                        return method;
                    }
                }
                if (clazz.getName().equals( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 4q.class, 12295))) break;
                if ((clazz = clazz.getSuperclass()) != null) continue;
                clazz = 4q.b( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 4q.class, 21298), 0L);
            }
            StringBuffer stringBuffer = new StringBuffer();
            stringBuffer.append( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 4q.class, 12296)).append(clazz3.getName()).append(' ').append(clazz2.getName()).append(' ').append(string).append('(');
            int n8 = 0;
            while (n8 < n2) {
                stringBuffer.append(classArray2[n8].getName());
                if (++n8 >= n2) continue;
                stringBuffer.append( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 4q.class, 12297));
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
            if (c == 'K' || c == 's' || c == 'W' || c == '\u00d4') {
                field = 4q.c(l, l2);
                Class<?> clazz = field.getDeclaringClass();
                String string2 = field.getName();
                Class<?> clazz2 = field.getType();
                methodHandle = c == 'K' ? lookup.findGetter(clazz, string2, clazz2) : (c == 's' ? lookup.findSetter(clazz, string2, clazz2) : (c == 'W' ? lookup.findStaticGetter(clazz, string2, clazz2) : lookup.findStaticSetter(clazz, string2, clazz2)));
            } else {
                method = 4q.d(l, l2);
                Class<?> clazz = method.getDeclaringClass();
                String string3 = method.getName();
                MethodType methodType2 = MethodType.methodType(method.getReturnType(), method.getParameterTypes());
                methodHandle = c == '\u00f2' ? lookup.findVirtual(clazz, string3, methodType2) : (c == 'x' ? lookup.findStatic(clazz, string3, methodType2) : lookup.findSpecial(clazz, string3, methodType2, clazz));
            }
            return MethodHandles.dropArguments(methodHandle, methodType.parameterCount() - 2, new Class[]{Long.TYPE, Long.TYPE});
        }
        catch (Exception exception) {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append(exception.getClass().getName()).append( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 4q.class, 12298)).append(field != null ? field.toString() : (method != null ? method.toString() : ( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 4q.class, 12299)))).append( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 4q.class, 12300)).append(exception.toString());
            throw new RuntimeException(stringBuilder.toString());
        }
    }

    private static Object a(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, MethodType methodType, Object[] objectArray) {
        int n = objectArray.length - 2;
        long l = (Long)objectArray[n];
        long l2 = (Long)objectArray[++n];
        MethodHandle methodHandle = 4q.a(lookup, mutableCallSite, string, methodType, l, l2);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(methodHandle, methodType));
        return methodHandle.asSpreader(Object[].class, objectArray.length).invoke(objectArray);
    }

    private static CallSite c(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        try {
            mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(cfr_ldc_1().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string, methodType), methodType));
        }
        catch (Exception exception) {
            throw new RuntimeException(( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 4q.class, 12301)) + ( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 4q.class, 12302)) + string + ( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 4q.class, 12303)) + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle cfr_ldc_0() {
        try {
            return MethodHandles.lookup().findStatic(4q.class, "a", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)I", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle cfr_ldc_1() {
        try {
            return MethodHandles.lookup().findStatic(4q.class, "a", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;[Ljava/lang/Object;)Ljava/lang/Object;", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }
}

