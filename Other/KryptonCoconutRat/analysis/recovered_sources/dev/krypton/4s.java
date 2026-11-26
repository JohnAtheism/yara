/*
 * Decompiled with CFR 0.152.
 */
package dev.krypton;

import dev.krypton.1Z;
import dev.krypton.2Q;
import dev.krypton.2l;
import dev.krypton.3h;
import dev.krypton.4e;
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
import java.util.HashMap;
import java.util.Map;
import javax.crypto.Cipher;
import javax.crypto.SecretKey;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;
import net.minecraft.class_11908;

/*
 * Illegal identifiers - consider using --renameillegalidents true
 * Uses jvm11+ dynamic constants - pseudocode provided - see https://www.benf.org/other/cfr/dynamic-constants.html
 */
public class 4s {
    private 4e 9;
    private int 4;
    private int 8;
    private int 2;
    private int 7;
    private int 1;
    private int 6;
    private static final int 5;
    private static final int 0;
    private final 2l 3;
    private static final long a;
    private static final long[] b;
    private static final Integer[] c;
    private static final Map d;
    private static final Object[] e;
    private static final String[] f;
    private static transient /* synthetic */ String svzXyaQGwX = "LW+1JyYu6mHVMTAY5UwneZMFiBc3gyeJo7/AqXBycJU=";

    public 4s(long l) {
        long l2 = ((l = a ^ l) ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 4s.class, 21299))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 4s.class, 21300));
        int n = (int)(l2 >>> 48);
        int n2 = (int)(l2 << 16 >>> 48);
        int n3 = (int)(l2 << 32 >>> 32);
        this.3 = new 2l((short)n, (char)n2, n3);
    }

    public boolean 9(Object[] objectArray) {
        boolean bl;
        long l = (Long)objectArray[0];
        l = a ^ l;
        try {
            bl = 4s.b("\u00ee", (Object)this, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 4s.class, 21301)), (long)l) != null;
        }
        catch (2Q q) {
            throw 4s.a(q);
        }
        return bl;
    }

    public void 1(Object[] objectArray) {
        long l = (Long)objectArray[0];
        l = a ^ l;
        4s.b("\u00e4", (Object)this, null, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 4s.class, 21302)), (long)l);
    }

    public void 3(Object[] objectArray) {
        long l = (Long)objectArray[1];
        4e e = (4e)objectArray[0];
        long l2 = l = a ^ l;
        long l3 = (l2 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 4s.class, 21303))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 4s.class, 21304));
        long l4 = (l2 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 4s.class, 21305))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 4s.class, 21306));
        long l5 = (l2 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 4s.class, 21307))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 4s.class, 21308));
        long l6 = (l2 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 4s.class, 21309))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 4s.class, 21310));
        4s.b("\u00e4", (Object)this, (4e)e, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 4s.class, 21311)), (long)l);
        Object[] objectArray2 = new Object[1];
        objectArray2[0] = l5;
        4s.b("\u00e4", (Object)this, (int)4s.b("\u00f8", (int)4s.b("\u00f8", (int)4s.a("d", (int)( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 4s.class, 2374)), (long)(( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 4s.class, 21312)) ^ l)), (int)((Integer)objectArray[4]), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 4s.class, 21313)), (long)l), (int)4s.b("\u00f8", (int)4s.a("d", (int)( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 4s.class, 2375)), (long)(( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 4s.class, 21314)) ^ l)), (int)(4s.b("\u00f8", (Object)objectArray2, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 4s.class, 21315)), (long)l) - 4s.a("d", (int)( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 4s.class, 2376)), (long)(( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 4s.class, 21316)) ^ l))), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 4s.class, 21317)), (long)l), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 4s.class, 21318)), (long)l), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 4s.class, 21319)), (long)l);
        Object[] objectArray3 = new Object[1];
        objectArray3[0] = l6;
        Object[] objectArray4 = new Object[1];
        objectArray4[0] = l3;
        4s.b("\u00e4", (Object)this, (int)4s.b("\u00f8", (int)1, (int)4s.b("\u00f8", (int)4s.b("f", (Object)4s.b("f", (Object)e, (Object)objectArray3, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 4s.class, 21320)), (long)l), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 4s.class, 21321)), (long)l), (int)((4s.b("\u00f8", (Object)objectArray4, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 4s.class, 21322)), (long)l) - 4s.a("d", (int)( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 4s.class, 2377)), (long)(( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 4s.class, 21323)) ^ l))) / 4s.a("d", (int)( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 4s.class, 2378)), (long)(( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 4s.class, 21324)) ^ l))), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 4s.class, 21325)), (long)l), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 4s.class, 21326)), (long)l), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 4s.class, 21327)), (long)l);
        Object[] objectArray5 = new Object[1];
        objectArray5[0] = l5;
        4s.b("\u00e4", (Object)this, (int)4s.b("\u00f8", (int)4s.a("d", (int)( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 4s.class, 2379)), (long)(( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 4s.class, 21328)) ^ l)), (int)4s.b("\u00f8", (int)((Integer)objectArray[2]), (int)(4s.b("\u00f8", (Object)objectArray5, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 4s.class, 21329)), (long)l) - 4s.b("\u00ee", (Object)this, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 4s.class, 21330)), (long)l) - 4s.a("d", (int)( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 4s.class, 2380)), (long)(( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 4s.class, 21331)) ^ l))), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 4s.class, 21332)), (long)l), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 4s.class, 21333)), (long)l), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 4s.class, 21334)), (long)l);
        Object[] objectArray6 = new Object[1];
        objectArray6[0] = l3;
        4s.b("\u00e4", (Object)this, (int)4s.b("\u00f8", (int)4s.a("d", (int)( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 4s.class, 2381)), (long)(( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 4s.class, 21335)) ^ l)), (int)4s.b("\u00f8", (int)((Integer)objectArray[3]), (int)(4s.b("\u00f8", (Object)objectArray6, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 4s.class, 21336)), (long)l) - 4s.b("\u00ee", (Object)this, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 4s.class, 21337)), (long)l) * 4s.a("d", (int)( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 4s.class, 2382)), (long)(( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 4s.class, 21338)) ^ l)) - 4s.a("d", (int)( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 4s.class, 2383)), (long)(( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 4s.class, 21339)) ^ l)) - 4s.a("d", (int)( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 4s.class, 2384)), (long)(( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 4s.class, 21340)) ^ l))), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 4s.class, 21341)), (long)l), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 4s.class, 21342)), (long)l), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 4s.class, 21343)), (long)l);
        Object[] objectArray7 = new Object[1];
        objectArray7[0] = l4;
        4s.b("\u00e4", (Object)this, (int)4s.b("f", (Object)e, (Object)objectArray7, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 4s.class, 21344)), (long)l), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 4s.class, 21345)), (long)l);
        4s.b("\u00e4", (Object)this, (int)4s.b("\u00f8", (int)0, (int)(4s.b("\u00ee", (Object)this, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 4s.class, 21346)), (long)l) - 4s.b("\u00ee", (Object)this, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 4s.class, 21347)), (long)l) + true), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 4s.class, 21348)), (long)l), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 4s.class, 21349)), (long)l);
    }

    /*
     * Unable to fully structure code
     * Could not resolve type clashes
     */
    public void 7(Object[] var1_1) {
        block34: {
            block35: {
                var6_2 = (Integer)var1_1[1];
                var5_3 = (3h)var1_1[0];
                var2_4 = (Long)var1_1[3];
                var4_5 = (Integer)var1_1[2];
                v0 = var2_4 = 4s.a ^ var2_4;
                var7_6 = (v0 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 4s.class, 21350))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 4s.class, 21351));
                var9_7 = (v0 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 4s.class, 21352))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 4s.class, 21353));
                var11_8 = (v0 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 4s.class, 21354))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 4s.class, 21355));
                var13_9 = (v0 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 4s.class, 21356))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 4s.class, 21357));
                var15_10 = (v0 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 4s.class, 21358))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 4s.class, 21359));
                var17_11 = (v0 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 4s.class, 21360))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 4s.class, 21361));
                var19_12 = (v0 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 4s.class, 21362))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 4s.class, 21363));
                var21_13 = (v0 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 4s.class, 21364))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 4s.class, 21365));
                var23_14 = (v0 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 4s.class, 21366))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 4s.class, 21367));
                v1 = (v0 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 4s.class, 21368))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 4s.class, 21369));
                var25_15 = v1 >>> 8;
                var27_16 = (int)(v1 << 56 >>> 56);
                var28_17 = (v0 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 4s.class, 21370))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 4s.class, 21371));
                var30_18 = (v0 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 4s.class, 21372))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 4s.class, 21373));
                var32_19 = (v0 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 4s.class, 21374))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 4s.class, 21375));
                var34_20 = (v0 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 4s.class, 21376))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 4s.class, 21377));
                var36_21 = 1Z.0();
                try {
                    v2 = new Object[1];
                    v2[0] = var17_11;
                    v3 = 4s.b("f", (Object)this, (Object)v2, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 4s.class, 21378)), (long)var2_4);
                    if (var36_21 != 0) break block34;
                    if (v3 != false) break block35;
                }
                catch (2Q v4) {
                    throw 4s.a(v4);
                }
                return;
            }
            v5 = new Object[1];
            v5[0] = var32_19;
            v3 = 4s.b("\u00f8", (Object)v5, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 4s.class, 21379)), (long)var2_4);
        }
        try {
            if (v3 != false) {
                v6 = new Object[2];
                v6[1] = (int)((byte)var27_16);
                v6[0] = var25_15;
                v7 = 4s.b("\u00f8", (Object)v6, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 4s.class, 21380)), (long)var2_4);
            }
        }
        catch (2Q v8) {
            throw 4s.a(v8);
        }
        v9 = new Object[3];
        v9[2] = (int)4s.a("d", (int)( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 4s.class, 2385)), (long)(( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 4s.class, 21382)) ^ var2_4));
        v9[1] = 4s.b("\u00ee", (Object)this, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 4s.class, 21381)), (long)var2_4);
        v9[0] = var28_17;
        v7 = 4s.b("\u00f8", (Object)v9, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 4s.class, 21383)), (long)var2_4);
        var37_22 = v7;
        v10 = new Object[8];
        v10[7] =  /* dynamic constant */ (double)Constants.cd("c", MethodHandles.lookup(), "cd", 4s.class, 1902);
        v10[6] = var37_22;
        v10[5] = var21_13;
        v10[4] =  /* dynamic constant */ (double)Constants.cd("c", MethodHandles.lookup(), "cd", 4s.class, 1901);
        v10[3] = (double)(4s.b("\u00ee", (Object)this, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 4s.class, 21388)), (long)var2_4) + 4s.b("\u00ee", (Object)this, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 4s.class, 21389)), (long)var2_4) * 4s.a("d", (int)( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 4s.class, 2386)), (long)(( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 4s.class, 21390)) ^ var2_4)) + 4s.a("d", (int)( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 4s.class, 2387)), (long)(( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 4s.class, 21391)) ^ var2_4)));
        v10[2] = (double)(4s.b("\u00ee", (Object)this, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 4s.class, 21386)), (long)var2_4) + 4s.b("\u00ee", (Object)this, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 4s.class, 21387)), (long)var2_4));
        v10[1] = (double)4s.b("\u00ee", (Object)this, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 4s.class, 21385)), (long)var2_4);
        v10[0] = (double)4s.b("\u00ee", (Object)this, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 4s.class, 21384)), (long)var2_4);
        4s.b("f", (Object)var5_3, (Object)v10, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 4s.class, 21392)), (long)var2_4);
        var38_23 = 4s.b("\u00ee", (Object)this, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 4s.class, 21393)), (long)var2_4);
        do {
            block43: {
                block44: {
                    block42: {
                        block41: {
                            block38: {
                                block40: {
                                    block39: {
                                        block37: {
                                            v11 = new Object[1];
                                            v11[0] = var13_9;
                                            if (var38_23 >= 4s.b("\u00f8", (int)(4s.b("\u00ee", (Object)this, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 4s.class, 21394)), (long)var2_4) + 4s.b("\u00ee", (Object)this, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 4s.class, 21395)), (long)var2_4)), (int)4s.b("f", (Object)4s.b("f", (Object)4s.b("\u00ee", (Object)this, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 4s.class, 21396)), (long)var2_4), (Object)v11, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 4s.class, 21397)), (long)var2_4), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 4s.class, 21398)), (long)var2_4), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 4s.class, 21399)), (long)var2_4)) break;
                                            var39_24 = 4s.b("\u00ee", (Object)this, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 4s.class, 21400)), (long)var2_4) + 4s.a("d", (int)( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 4s.class, 2388)), (long)(( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 4s.class, 21401)) ^ var2_4)) + (var38_23 - 4s.b("\u00ee", (Object)this, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 4s.class, 21402)), (long)var2_4)) * 4s.a("d", (int)( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 4s.class, 2389)), (long)(( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 4s.class, 21403)) ^ var2_4));
                                            try {
                                                try {
                                                    try {
                                                        v12 = var6_2;
                                                        v13 = this;
                                                        if (var2_4 >= ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 4s.class, 21404)) || var36_21 != 0) break block37;
                                                        if (v12 < 4s.b("\u00ee", (Object)v13, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 4s.class, 21405)), (long)var2_4)) break block38;
                                                    }
                                                    catch (2Q v14) {
                                                        throw 4s.a(v14);
                                                    }
                                                    v12 = var6_2;
                                                    if (( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 4s.class, 21406)) < var2_4 || var36_21 != 0) break block39;
                                                }
                                                catch (2Q v15) {
                                                    throw 4s.a(v15);
                                                }
                                                v13 = this;
                                            }
                                            catch (2Q v16) {
                                                throw 4s.a(v16);
                                            }
                                        }
                                        try {
                                            if (v12 >= 4s.b("\u00ee", (Object)v13, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 4s.class, 21407)), (long)var2_4) + 4s.b("\u00ee", (Object)this, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 4s.class, 21408)), (long)var2_4)) break block38;
                                            v12 = var4_5;
                                        }
                                        catch (2Q v17) {
                                            throw 4s.a(v17);
                                        }
                                    }
                                    try {
                                        try {
                                            v18 /* !! */  = var36_21;
                                            if (( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 4s.class, 21409)) > var2_4) {
                                                if (v18 /* !! */  != 0) break block40;
                                                if (v12 < var39_24) break block38;
                                            }
                                            ** GOTO lbl131
                                        }
                                        catch (2Q v19) {
                                            throw 4s.a(v19);
                                        }
                                        v12 = var4_5;
                                    }
                                    catch (2Q v20) {
                                        throw 4s.a(v20);
                                    }
                                }
                                try {
                                    try {
                                        v18 /* !! */  = var36_21;
lbl131:
                                        // 2 sources

                                        if (( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 4s.class, 21410)) >= var2_4) {
                                            if (v18 /* !! */  != 0) break block41;
                                            v18 /* !! */  = (int)(var39_24 + 4s.a("d", (int)( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 4s.class, 2390)), (long)(( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 4s.class, 21411)) ^ var2_4)));
                                        }
                                        if (v12 >= v18 /* !! */ ) break block38;
                                    }
                                    catch (2Q v21) {
                                        throw 4s.a(v21);
                                    }
                                    v12 = 1;
                                    break block41;
                                }
                                catch (2Q v22) {
                                    throw 4s.a(v22);
                                }
                            }
                            v12 = 0;
                        }
                        var40_25 = v12;
                        try {
                            v23 /* !! */  = var40_25;
                            if (( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 4s.class, 21412)) <= var2_4 || var36_21 != 0) break block42;
                            if (v23 /* !! */  == 0) {
                            }
                            ** GOTO lbl164
                        }
                        catch (2Q v24) {
                            throw 4s.a(v24);
                        }
                        v23 /* !! */  = (int)var38_23;
                    }
                    try {
                        try {
                            v25 = this;
                            if (var2_4 > ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 4s.class, 21413)) || var36_21 != 0) break block43;
                            if (v23 /* !! */  != 4s.b("\u00ee", (Object)v25, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 4s.class, 21414)), (long)var2_4)) break block44;
                        }
                        catch (2Q v26) {
                            throw 4s.a(v26);
                        }
lbl164:
                        // 2 sources

                        v27 = new Object[2];
                        v27[1] = var34_20;
                        v27[0] = (int)4s.a("d", (int)( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 4s.class, 2391)), (long)(( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 4s.class, 21415)) ^ var2_4));
                        v28 = new Object[7];
                        v28[6] =  /* dynamic constant */ (double)Constants.cd("c", MethodHandles.lookup(), "cd", 4s.class, 1903);
                        v28[5] = (double)(var39_24 + 4s.a("d", (int)( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 4s.class, 2392)), (long)(( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 4s.class, 21420)) ^ var2_4)));
                        v28[4] = (double)(4s.b("\u00ee", (Object)this, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 4s.class, 21418)), (long)var2_4) + 4s.b("\u00ee", (Object)this, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 4s.class, 21419)), (long)var2_4) - 4);
                        v28[3] = (double)var39_24;
                        v28[2] = var19_12;
                        v28[1] = (double)(4s.b("\u00ee", (Object)this, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 4s.class, 21417)), (long)var2_4) + 4);
                        v28[0] = 4s.b("\u00f8", (Object)v27, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 4s.class, 21416)), (long)var2_4);
                        4s.b("f", (Object)var5_3, (Object)v28, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 4s.class, 21421)), (long)var2_4);
                    }
                    catch (2Q v29) {
                        throw 4s.a(v29);
                    }
                }
                v23 /* !! */  = (int)var38_23;
                v25 = this;
            }
            try {
                v30 = new Object[1];
                v30[0] = var30_18;
                if (v23 /* !! */  == 4s.b("f", (Object)4s.b("\u00ee", (Object)v25, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 4s.class, 21422)), (long)var2_4), (Object)v30, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 4s.class, 21423)), (long)var2_4)) {
                    v31 = new Object[1];
                    v31[0] = var23_14;
                    v32 = new Object[5];
                    v32[4] = var11_8;
                    v32[3] =  /* dynamic constant */ (double)Constants.cd("c", MethodHandles.lookup(), "cd", 4s.class, 1905);
                    v32[2] = (double)var39_24 + ( /* dynamic constant */ (double)Constants.cd("c", MethodHandles.lookup(), "cd", 4s.class, 1904));
                    v32[1] = (double)(4s.b("\u00ee", (Object)this, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 4s.class, 21425)), (long)var2_4) + 4s.a("d", (int)( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 4s.class, 2393)), (long)(( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 4s.class, 21426)) ^ var2_4)));
                    v32[0] = 4s.b("\u00f8", (Object)v31, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 4s.class, 21424)), (long)var2_4);
                    4s.b("f", (Object)var5_3, (Object)v32, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 4s.class, 21427)), (long)var2_4);
                }
            }
            catch (2Q v33) {
                throw 4s.a(v33);
            }
            v34 = new Object[1];
            v34[0] = var13_9;
            v35 = new Object[3];
            v35[2] = (double)(4s.b("\u00ee", (Object)this, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 4s.class, 21432)), (long)var2_4) - 4s.a("d", (int)( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 4s.class, 2394)), (long)(( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 4s.class, 21433)) ^ var2_4)));
            v35[1] = 4s.b("f", (Object)((Enum)4s.b("f", (Object)4s.b("f", (Object)4s.b("\u00ee", (Object)this, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 4s.class, 21428)), (long)var2_4), (Object)v34, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 4s.class, 21429)), (long)var2_4), (int)var38_23, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 4s.class, 21430)), (long)var2_4)), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 4s.class, 21431)), (long)var2_4);
            v35[0] = var15_10;
            var41_26 = 4s.b("f", (Object)var5_3, (Object)v35, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 4s.class, 21434)), (long)var2_4);
            v36 = new Object[3];
            v36[2] =  /* dynamic constant */ (double)Constants.cd("c", MethodHandles.lookup(), "cd", 4s.class, 1906);
            v36[1] = var7_6;
            v36[0] = (double)var39_24;
            v37 = new Object[5];
            v37[4] = 4s.b("R", (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 4s.class, 21438)), (long)var2_4);
            v37[3] = var9_7;
            v37[2] = (double)4s.b("f", (Object)var5_3, (Object)v36, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 4s.class, 21437)), (long)var2_4);
            v37[1] = (double)(4s.b("\u00ee", (Object)this, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 4s.class, 21435)), (long)var2_4) + 4s.a("d", (int)( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 4s.class, 2395)), (long)(( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 4s.class, 21436)) ^ var2_4)));
            v37[0] = var41_26;
            4s.b("f", (Object)var5_3, (Object)v37, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 4s.class, 21439)), (long)var2_4);
            ++var38_23;
        } while (var36_21 == 0);
    }

    public boolean 8(Object[] objectArray) {
        Object object;
        block29: {
            block31: {
                long l;
                long l2;
                block30: {
                    int n;
                    long l3;
                    long l4;
                    int n2;
                    int n3;
                    block27: {
                        int n4;
                        block28: {
                            l2 = (Long)objectArray[2];
                            n4 = (Integer)objectArray[3];
                            n3 = (Integer)objectArray[0];
                            n2 = (Integer)objectArray[1];
                            long l5 = l2 = a ^ l2;
                            l4 = (l5 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 4s.class, 21440))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 4s.class, 21441));
                            long l6 = (l5 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 4s.class, 21442))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 4s.class, 21443));
                            l3 = (l5 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 4s.class, 21444))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 4s.class, 21445));
                            l = (l5 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 4s.class, 21446))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 4s.class, 21447));
                            n = 1Z.5();
                            try {
                                try {
                                    Object[] objectArray2 = new Object[1];
                                    objectArray2[0] = l6;
                                    object = 4s.b("f", (Object)this, (Object)objectArray2, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 4s.class, 21448)), (long)l2);
                                    if (n == 0) break block27;
                                    if (object != false) break block28;
                                }
                                catch (2Q q) {
                                    throw 4s.a(q);
                                }
                                return false;
                            }
                            catch (2Q q) {
                                throw 4s.a(q);
                            }
                        }
                        object = n4;
                    }
                    try {
                        try {
                            try {
                                try {
                                    try {
                                        try {
                                            try {
                                                try {
                                                    try {
                                                        if (n == 0) break block29;
                                                        if (object != false) break block30;
                                                    }
                                                    catch (2Q q) {
                                                        throw 4s.a(q);
                                                    }
                                                    object = n3;
                                                    if (n == 0) break block29;
                                                }
                                                catch (2Q q) {
                                                    throw 4s.a(q);
                                                }
                                                if (object < 4s.b("\u00ee", (Object)this, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 4s.class, 21449)), (long)l2)) break block30;
                                            }
                                            catch (2Q q) {
                                                throw 4s.a(q);
                                            }
                                            object = n3;
                                            if (n == 0) break block29;
                                        }
                                        catch (2Q q) {
                                            throw 4s.a(q);
                                        }
                                        if (object >= 4s.b("\u00ee", (Object)this, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 4s.class, 21450)), (long)l2) + 4s.b("\u00ee", (Object)this, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 4s.class, 21451)), (long)l2)) break block30;
                                    }
                                    catch (2Q q) {
                                        throw 4s.a(q);
                                    }
                                    object = n2;
                                    if (n == 0) break block29;
                                }
                                catch (2Q q) {
                                    throw 4s.a(q);
                                }
                                if (object < 4s.b("\u00ee", (Object)this, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 4s.class, 21452)), (long)l2) + 4s.a("d", (int)( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 4s.class, 2396)), (long)(( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 4s.class, 21453)) ^ l2))) break block30;
                            }
                            catch (2Q q) {
                                throw 4s.a(q);
                            }
                            object = n2;
                            if (n == 0) break block29;
                        }
                        catch (2Q q) {
                            throw 4s.a(q);
                        }
                        if (object >= 4s.b("\u00ee", (Object)this, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 4s.class, 21454)), (long)l2) + 4s.a("d", (int)( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 4s.class, 2397)), (long)(( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 4s.class, 21455)) ^ l2)) + 4s.b("\u00ee", (Object)this, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 4s.class, 21456)), (long)l2) * 4s.a("d", (int)( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 4s.class, 2398)), (long)(( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 4s.class, 21457)) ^ l2))) break block30;
                    }
                    catch (2Q q) {
                        throw 4s.a(q);
                    }
                    reference var16_11 = 4s.b("\u00ee", (Object)this, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 4s.class, 21458)), (long)l2) + (n2 - 4s.b("\u00ee", (Object)this, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 4s.class, 21459)), (long)l2) - 4s.a("d", (int)( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 4s.class, 2399)), (long)(( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 4s.class, 21460)) ^ l2))) / 4s.a("d", (int)( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 4s.class, 2400)), (long)(( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 4s.class, 21461)) ^ l2));
                    try {
                        try {
                            Object object2 = n;
                            if (( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 4s.class, 21462)) >= l2) {
                                if (object2 == 0) break block31;
                                object2 = var16_11;
                            }
                            Object[] objectArray3 = new Object[1];
                            objectArray3[0] = l3;
                            if (object2 >= 4s.b("f", (Object)4s.b("f", (Object)4s.b("\u00ee", (Object)this, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 4s.class, 21463)), (long)l2), (Object)objectArray3, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 4s.class, 21464)), (long)l2), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 4s.class, 21465)), (long)l2)) break block30;
                        }
                        catch (2Q q) {
                            throw 4s.a(q);
                        }
                        Object[] objectArray4 = new Object[2];
                        objectArray4[1] = (int)var16_11;
                        objectArray4[0] = l4;
                        4s.b("f", (Object)4s.b("\u00ee", (Object)this, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 4s.class, 21466)), (long)l2), (Object)objectArray4, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 4s.class, 21467)), (long)l2);
                    }
                    catch (2Q q) {
                        throw 4s.a(q);
                    }
                }
                Object[] objectArray5 = new Object[1];
                objectArray5[0] = l;
                4s.b("f", (Object)this, (Object)objectArray5, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 4s.class, 21468)), (long)l2);
            }
            object = true;
        }
        return (boolean)object;
    }

    public boolean 4(Object[] objectArray) {
        4s s;
        long l;
        double d2;
        long l2;
        block4: {
            block5: {
                l2 = (Long)objectArray[0];
                d2 = (Double)objectArray[1];
                long l3 = l2 = a ^ l2;
                long l4 = (l3 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 4s.class, 21469))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 4s.class, 21470));
                l = (l3 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 4s.class, 21471))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 4s.class, 21472));
                int n = 1Z.0();
                try {
                    try {
                        s = this;
                        if (n != 0) break block4;
                        Object[] objectArray2 = new Object[1];
                        objectArray2[0] = l4;
                        if (4s.b("f", (Object)s, (Object)objectArray2, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 4s.class, 21473)), (long)l2) != false) break block5;
                    }
                    catch (2Q q) {
                        throw 4s.a(q);
                    }
                    return false;
                }
                catch (2Q q) {
                    throw 4s.a(q);
                }
            }
            s = this;
        }
        Object[] objectArray3 = new Object[1];
        objectArray3[0] = l;
        4s.b("\u00e4", (Object)s, (int)4s.b("\u00f8", (int)0, (int)4s.b("\u00f8", (int)(4s.b("f", (Object)4s.b("f", (Object)4s.b("\u00ee", (Object)this, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 4s.class, 21474)), (long)l2), (Object)objectArray3, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 4s.class, 21475)), (long)l2), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 4s.class, 21476)), (long)l2) - 4s.b("\u00ee", (Object)this, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 4s.class, 21477)), (long)l2)), (int)(4s.b("\u00ee", (Object)this, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 4s.class, 21478)), (long)l2) - (int)4s.b("\u00f8", (double)d2, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 4s.class, 21479)), (long)l2)), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 4s.class, 21480)), (long)l2), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 4s.class, 21481)), (long)l2), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 4s.class, 21482)), (long)l2);
        return true;
    }

    /*
     * Unable to fully structure code
     * Could not resolve type clashes
     */
    public boolean 0(Object[] var1_1) {
        block49: {
            block45: {
                block52: {
                    block53: {
                        block50: {
                            block51: {
                                block48: {
                                    block46: {
                                        block43: {
                                            block41: {
                                                block42: {
                                                    var2_2 = (Long)var1_1[0];
                                                    v0 = var2_2 = 4s.a ^ var2_2;
                                                    var5_3 = (v0 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 4s.class, 21483))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 4s.class, 21484));
                                                    var7_4 = (v0 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 4s.class, 21485))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 4s.class, 21486));
                                                    var9_5 = (v0 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 4s.class, 21487))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 4s.class, 21488));
                                                    var11_6 = (v0 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 4s.class, 21489))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 4s.class, 21490));
                                                    var13_7 = 1Z.0();
                                                    try {
                                                        try {
                                                            v1 = new Object[1];
                                                            v1[0] = var7_4;
                                                            v2 = 4s.b("f", (Object)this, (Object)v1, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 4s.class, 21491)), (long)var2_2);
                                                            if (var13_7 != 0) break block41;
                                                            if (v2 != false) break block42;
                                                        }
                                                        catch (2Q v3) {
                                                            throw 4s.a(v3);
                                                        }
                                                        return false;
                                                    }
                                                    catch (2Q v4) {
                                                        throw 4s.a(v4);
                                                    }
                                                }
                                                v2 = 4s.b("f", (Object)((class_11908)var1_1[1]), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 4s.class, 21492)), (long)var2_2);
                                            }
                                            var14_8 = v2;
                                            try {
                                                block44: {
                                                    try {
                                                        try {
                                                            v5 /* !! */  = var14_8;
                                                            if (var2_2 > ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 4s.class, 21493)) || var13_7 != 0) break block43;
                                                            if (v5 /* !! */  != 4s.a("d", (int)( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 4s.class, 2401)), (long)(( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 4s.class, 21494)) ^ var2_2))) break block44;
                                                        }
                                                        catch (2Q v6) {
                                                            throw 4s.a(v6);
                                                        }
                                                        v7 = new Object[1];
                                                        v7[0] = var11_6;
                                                        4s.b("f", (Object)this, (Object)v7, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 4s.class, 21495)), (long)var2_2);
                                                        if (var13_7 == 0) break block45;
                                                    }
                                                    catch (2Q v8) {
                                                        throw 4s.a(v8);
                                                    }
                                                }
                                                v5 /* !! */  = var14_8;
                                            }
                                            catch (2Q v9) {
                                                throw 4s.a(v9);
                                            }
                                        }
                                        try {
                                            block47: {
                                                try {
                                                    try {
                                                        v10 /* !! */  = var13_7;
                                                        if (var2_2 < ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 4s.class, 21496))) {
                                                            if (v10 /* !! */  != 0) break block46;
                                                            if (v5 /* !! */  == 4s.a("d", (int)( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 4s.class, 2402)), (long)(( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 4s.class, 21497)) ^ var2_2))) {
                                                            }
                                                            break block47;
                                                        }
                                                        ** GOTO lbl85
                                                    }
                                                    catch (2Q v11) {
                                                        throw 4s.a(v11);
                                                    }
                                                    v12 = new Object[2];
                                                    v12[1] = (int)4s.b("\u00ee", (Object)this, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 4s.class, 21499)), (long)var2_2);
                                                    v12[0] = var5_3;
                                                    4s.b("f", (Object)4s.b("\u00ee", (Object)this, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 4s.class, 21498)), (long)var2_2), (Object)v12, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 4s.class, 21500)), (long)var2_2);
                                                    v13 = new Object[1];
                                                    v13[0] = var11_6;
                                                    4s.b("f", (Object)this, (Object)v13, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 4s.class, 21501)), (long)var2_2);
                                                    if (var13_7 == 0) break block45;
                                                }
                                                catch (2Q v14) {
                                                    throw 4s.a(v14);
                                                }
                                            }
                                            v5 /* !! */  = var14_8;
                                        }
                                        catch (2Q v15) {
                                            throw 4s.a(v15);
                                        }
                                    }
                                    try {
                                        try {
                                            v10 /* !! */  = var13_7;
lbl85:
                                            // 2 sources

                                            if (var2_2 >= ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 4s.class, 21502))) ** GOTO lbl102
                                            if (v10 /* !! */  != 0) break block48;
                                            if (v5 /* !! */  != 4s.a("d", (int)( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 4s.class, 2403)), (long)(( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 4s.class, 21503)) ^ var2_2))) {
                                            }
                                            ** GOTO lbl109
                                        }
                                        catch (2Q v16) {
                                            throw 4s.a(v16);
                                        }
                                        v5 /* !! */  = var14_8;
                                    }
                                    catch (2Q v17) {
                                        throw 4s.a(v17);
                                    }
                                }
                                try {
                                    try {
                                        try {
                                            try {
                                                v10 /* !! */  = var13_7;
lbl102:
                                                // 2 sources

                                                if (( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 4s.class, 21504)) > var2_2) {
                                                    if (v10 /* !! */  != 0) break block49;
                                                    v10 /* !! */  = (int)4s.a("d", (int)( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 4s.class, 2404)), (long)(( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 4s.class, 21505)) ^ var2_2));
                                                }
                                                if (v5 /* !! */  != v10 /* !! */ ) break block45;
                                            }
                                            catch (2Q v18) {
                                                throw 4s.a(v18);
                                            }
lbl109:
                                            // 2 sources

                                            v19 = this;
                                            v20 = 4s.b("\u00ee", (Object)this, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 4s.class, 21506)), (long)var2_2);
                                            v21 /* !! */  = var14_8;
                                            if (var13_7 != 0) break block50;
                                        }
                                        catch (2Q v22) {
                                            throw 4s.a(v22);
                                        }
                                        if (v21 /* !! */  != 4s.a("d", (int)( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 4s.class, 2405)), (long)(( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 4s.class, 21507)) ^ var2_2))) break block51;
                                    }
                                    catch (2Q v23) {
                                        throw 4s.a(v23);
                                    }
                                    v21 /* !! */  = (CallSite)-1;
                                    break block50;
                                }
                                catch (2Q v24) {
                                    throw 4s.a(v24);
                                }
                            }
                            v21 /* !! */  = (CallSite)true;
                        }
                        try {
                            try {
                                v25 = new Object[1];
                                v25[0] = var9_5;
                                4s.b("\u00e4", (Object)v19, (int)4s.b("\u00f8", (int)(v20 + v21 /* !! */ ), (int)4s.b("f", (Object)4s.b("f", (Object)4s.b("\u00ee", (Object)this, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 4s.class, 21508)), (long)var2_2), (Object)v25, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 4s.class, 21509)), (long)var2_2), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 4s.class, 21510)), (long)var2_2), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 4s.class, 21511)), (long)var2_2), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 4s.class, 21512)), (long)var2_2);
                                v26 = this;
                                if (var2_2 >= ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 4s.class, 21513)) || var13_7 != 0) break block52;
                                if (4s.b("\u00ee", (Object)v26, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 4s.class, 21514)), (long)var2_2) >= 4s.b("\u00ee", (Object)this, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 4s.class, 21515)), (long)var2_2)) break block53;
                            }
                            catch (2Q v27) {
                                throw 4s.a(v27);
                            }
                            4s.b("\u00e4", (Object)this, (int)4s.b("\u00ee", (Object)this, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 4s.class, 21516)), (long)var2_2), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 4s.class, 21517)), (long)var2_2);
                        }
                        catch (2Q v28) {
                            throw 4s.a(v28);
                        }
                    }
                    v26 = this;
                }
                try {
                    try {
                        v5 /* !! */  = 4s.b("\u00ee", (Object)v26, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 4s.class, 21518)), (long)var2_2);
                        v29 /* !! */  = var13_7;
                        if (var2_2 <= ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 4s.class, 21519))) {
                            if (v29 /* !! */  != 0) break block49;
                            v29 /* !! */  = (int)(4s.b("\u00ee", (Object)this, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 4s.class, 21520)), (long)var2_2) + 4s.b("\u00ee", (Object)this, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 4s.class, 21521)), (long)var2_2));
                        }
                        if (v5 /* !! */  < v29 /* !! */ ) break block45;
                    }
                    catch (2Q v30) {
                        throw 4s.a(v30);
                    }
                    4s.b("\u00e4", (Object)this, (int)(4s.b("\u00ee", (Object)this, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 4s.class, 21522)), (long)var2_2) - 4s.b("\u00ee", (Object)this, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 4s.class, 21523)), (long)var2_2) + true), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 4s.class, 21524)), (long)var2_2);
                }
                catch (2Q v31) {
                    throw 4s.a(v31);
                }
            }
            v5 /* !! */  = (CallSite)true;
        }
        return (boolean)v5 /* !! */ ;
    }

    /*
     * Unable to fully structure code
     */
    static {
        block9: {
            block8: {
                4s.a = dev.krypton.d.a(1812899415397345487L, -2420065141956746353L, MethodHandles.lookup().lookupClass()).a(229497602931971L);
                4s.e = new Object[70];
                4s.f = new String[70];
                4s.a();
                4s.d = new HashMap<K, V>(13);
                var0 = 4s.a ^ 105537125656649L;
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
                var8_3 = new long[24];
                var5_4 = 0;
                var6_5 = "\u001d\u008eM\u0082\u00fc\u008a\u00a2nd\u00051$:;\u00b3\u00ee\u00eaFC\u00a69s\u00fc\u00a5\u0018\u0094\u00ac\u008d=\u00b6\u0087\u00b8\u00c6\u00cc\u00b2.\u00fa/\u00a6:\u0090\u00861\u00e5\u00f6~*\u000e\u00b1\u0095H}p\u00ado i\u00eb?\u00cf\u00b9\u000e\u009d\u009d\u0089P\u0091\u00e6\u00e3A9\u00e1\r\u00c9\u0011\u00e9\u00c9+\u00ce\u0018x\u00d5\u0095\u00000\u00ed\u001f#k\u00a6\u00f9d\u0010]Nl\u00b8\u00c7|\u00d4\u0087\u00b9\u00ba\u00c5\u001f\u00fd\u00c1\u0004e6\u00fa\u0090\b\u00c7\f\u00c8\u0003\u00b1c\u001d\u00d8\u00f3\u0016Q1\u00ca\u00cc\u00f9\b\u00fc\u00cd\u00b5m\u00efD\u00a4\u00a4\u001eEC;\u00c5\u009e\u00ffJu\u00d7\u00aei\u00d2\u0086\u00f1\u008btR39{E\u00fe\u00fb\u0002\u0086\u0018\u00c4\u00fe\u0098\u00af\u0080p\u00ffK\u00df4w\u001f";
                var7_6 = "\u001d\u008eM\u0082\u00fc\u008a\u00a2nd\u00051$:;\u00b3\u00ee\u00eaFC\u00a69s\u00fc\u00a5\u0018\u0094\u00ac\u008d=\u00b6\u0087\u00b8\u00c6\u00cc\u00b2.\u00fa/\u00a6:\u0090\u00861\u00e5\u00f6~*\u000e\u00b1\u0095H}p\u00ado i\u00eb?\u00cf\u00b9\u000e\u009d\u009d\u0089P\u0091\u00e6\u00e3A9\u00e1\r\u00c9\u0011\u00e9\u00c9+\u00ce\u0018x\u00d5\u0095\u00000\u00ed\u001f#k\u00a6\u00f9d\u0010]Nl\u00b8\u00c7|\u00d4\u0087\u00b9\u00ba\u00c5\u001f\u00fd\u00c1\u0004e6\u00fa\u0090\b\u00c7\f\u00c8\u0003\u00b1c\u001d\u00d8\u00f3\u0016Q1\u00ca\u00cc\u00f9\b\u00fc\u00cd\u00b5m\u00efD\u00a4\u00a4\u001eEC;\u00c5\u009e\u00ffJu\u00d7\u00aei\u00d2\u0086\u00f1\u008btR39{E\u00fe\u00fb\u0002\u0086\u0018\u00c4\u00fe\u0098\u00af\u0080p\u00ffK\u00df4w\u001f".length();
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
                    var6_5 = "\u00ab\u00f5XG\u00dd\u00da7+\u00e2\u0092[m7O\u00ac\u00e4";
                    var7_6 = "\u00ab\u00f5XG\u00dd\u00da7+\u00e2\u0092[m7O\u00ac\u00e4".length();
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
        4s.b = var8_3;
        4s.c = new Integer[24];
        4s.5 = (int)4s.a("d", (int)27491, (long)(var0 ^ 6380200327313509784L));
        4s.0 = (int)4s.a("d", (int)9759, (long)(var0 ^ 580271419582710015L));
    }

    private static 2Q a(2Q q) {
        return q;
    }

    private static int a(int n, long l) {
        int n2 = n ^ (int)(l & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 4s.class, 21525))) ^ ( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 4s.class, 2406));
        if (c[n2] == null) {
            byte[] byArray;
            byte[] byArray2 = new byte[]{(byte)(l >>> 56), (byte)(l >>> 48), (byte)(l >>> 40), (byte)(l >>> 32), (byte)(l >>> 24), (byte)(l >>> 16), (byte)(l >>> 8), (byte)l};
            long l2 = b[n2];
            byte[] byArray3 = new byte[]{(byte)(l2 >>> 56), (byte)(l2 >>> 48), (byte)(l2 >>> 40), (byte)(l2 >>> 32), (byte)(l2 >>> 24), (byte)(l2 >>> 16), (byte)(l2 >>> 8), (byte)l2};
            Long l3 = Thread.currentThread().threadId();
            Object[] objectArray = (Object[])d.get(l3);
            try {
                if (objectArray == null) {
                    objectArray = new Object[]{Cipher.getInstance( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 4s.class, 12304)), SecretKeyFactory.getInstance( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 4s.class, 12305)), new IvParameterSpec(new byte[8])};
                    d.put(l3, objectArray);
                }
                DESKeySpec dESKeySpec = new DESKeySpec(byArray2);
                SecretKey secretKey = ((SecretKeyFactory)objectArray[1]).generateSecret(dESKeySpec);
                Cipher cipher = (Cipher)objectArray[0];
                cipher.init(2, (Key)secretKey, (IvParameterSpec)objectArray[2]);
                byArray = cipher.doFinal(byArray3);
            }
            catch (Exception exception) {
                throw new RuntimeException( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 4s.class, 12306), exception);
            }
            int n3 = (byArray[4] & ( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 4s.class, 2407))) << 24 | (byArray[5] & ( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 4s.class, 2408))) << 16 | (byArray[6] & ( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 4s.class, 2409))) << 8 | byArray[7] & ( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 4s.class, 2410));
            4s.c[n2] = n3;
        }
        return c[n2];
    }

    private static int a(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, Object[] objectArray) {
        int n = (Integer)objectArray[0];
        long l = (Long)objectArray[1];
        int n2 = 4s.a(n, l);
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
            throw new RuntimeException(( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 4s.class, 12307)) + ( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 4s.class, 12308)) + string + ( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 4s.class, 12309)) + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    private static int a(long l, long l2) {
        int n;
        int n2;
        int n3 = (int)((l ^= l2 << 48 | l2) >>> 46);
        if (f[n3] != null) {
            return n3;
        }
        Object object = e[n3];
        if (!(object instanceof String)) {
            return n3;
        }
        int n4 = 0;
        n4 = switch ((int)(l >>> 42 & 0x3FL)) {
            case 0 -> 47;
            case 1 -> 36;
            case 2 -> 41;
            case 3 -> 39;
            case 4 -> 19;
            case 5 -> 8;
            case 6 -> 35;
            case 7 -> 2;
            case 8 -> 52;
            case 9 -> 21;
            case 10 -> 0;
            case 11 -> 34;
            case 12 -> 58;
            case 13 -> 26;
            case 14 -> 59;
            case 15 -> 44;
            case 16 -> 43;
            case 17 -> 48;
            case 18 -> 45;
            case 19 -> 28;
            case 20 -> 4;
            case 21 -> 30;
            case 22 -> 18;
            case 23 -> 46;
            case 24 -> 6;
            case 25 -> 17;
            case 26 -> 16;
            case 27 -> 61;
            case 28 -> 62;
            case 29 -> 7;
            case 30 -> 40;
            case 31 -> 51;
            case 32 -> 15;
            case 33 -> 24;
            case 34 -> 14;
            case 35 -> 42;
            case 36 -> 20;
            case 37 -> 9;
            case 38 -> 33;
            case 39 -> 3;
            case 40 -> 49;
            case 41 -> 63;
            case 42 -> 60;
            case 43 -> 1;
            case 44 -> 37;
            case 45 -> 57;
            case 46 -> 23;
            case 47 -> 55;
            case 48 -> 25;
            case 49 -> 50;
            case 50 -> 11;
            case 51 -> 29;
            case 52 -> 56;
            case 53 -> 12;
            case 54 -> 10;
            case 55 -> 13;
            case 56 -> 54;
            case 57 -> 31;
            case 58 -> 27;
            case 59 -> 38;
            case 60 -> 32;
            case 61 -> 22;
            case 62 -> 5;
            default -> 53;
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
        4s.f[n3] = new String(cArray);
        return n3;
    }

    private static void a() {
        Object[] objectArray = e;
        e[0] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 4s.class, 12310);
        objectArray[1] = Integer.TYPE;
        4s.f[1] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 4s.class, 12311);
        objectArray[2] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 4s.class, 12312);
        objectArray[3] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 4s.class, 12313);
        objectArray[4] = Void.TYPE;
        4s.f[4] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 4s.class, 12314);
        objectArray[5] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 4s.class, 12315);
        objectArray[6] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 4s.class, 12316);
        objectArray[7] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 4s.class, 12317);
        objectArray[8] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 4s.class, 12318);
        objectArray[9] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 4s.class, 12319);
        objectArray[10] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 4s.class, 12320);
        objectArray[11] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 4s.class, 12321);
        objectArray[12] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 4s.class, 12322);
        objectArray[13] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 4s.class, 12323);
        objectArray[14] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 4s.class, 12324);
        objectArray[15] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 4s.class, 12325);
        objectArray[16] = Double.TYPE;
        4s.f[16] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 4s.class, 12326);
        objectArray[17] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 4s.class, 12327);
        objectArray[18] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 4s.class, 12328);
        objectArray[19] = Boolean.TYPE;
        4s.f[19] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 4s.class, 12329);
        objectArray[20] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 4s.class, 12330);
        objectArray[21] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 4s.class, 12331);
        objectArray[22] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 4s.class, 12332);
        objectArray[23] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 4s.class, 12333);
        objectArray[24] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 4s.class, 12334);
        objectArray[25] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 4s.class, 12335);
        objectArray[26] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 4s.class, 12336);
        objectArray[27] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 4s.class, 12337);
        objectArray[28] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 4s.class, 12338);
        objectArray[29] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 4s.class, 12339);
        objectArray[30] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 4s.class, 12340);
        objectArray[31] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 4s.class, 12341);
        objectArray[32] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 4s.class, 12342);
        objectArray[33] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 4s.class, 12343);
        objectArray[34] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 4s.class, 12344);
        objectArray[35] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 4s.class, 12345);
        objectArray[36] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 4s.class, 12346);
        objectArray[37] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 4s.class, 12347);
        objectArray[38] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 4s.class, 12348);
        objectArray[39] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 4s.class, 12349);
        objectArray[40] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 4s.class, 12350);
        objectArray[41] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 4s.class, 12351);
        objectArray[42] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 4s.class, 12352);
        objectArray[43] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 4s.class, 12353);
        objectArray[44] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 4s.class, 12354);
        objectArray[45] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 4s.class, 12355);
        objectArray[46] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 4s.class, 12356);
        objectArray[47] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 4s.class, 12357);
        objectArray[48] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 4s.class, 12358);
        objectArray[49] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 4s.class, 12359);
        objectArray[50] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 4s.class, 12360);
        objectArray[51] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 4s.class, 12361);
        objectArray[52] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 4s.class, 12362);
        objectArray[53] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 4s.class, 12363);
        objectArray[54] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 4s.class, 12364);
        objectArray[55] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 4s.class, 12365);
        objectArray[56] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 4s.class, 12366);
        objectArray[57] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 4s.class, 12367);
        objectArray[58] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 4s.class, 12368);
        objectArray[59] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 4s.class, 12369);
        objectArray[60] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 4s.class, 12370);
        objectArray[61] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 4s.class, 12371);
        objectArray[62] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 4s.class, 12372);
        objectArray[63] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 4s.class, 12373);
        objectArray[64] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 4s.class, 12374);
        objectArray[65] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 4s.class, 12375);
        objectArray[66] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 4s.class, 12376);
        objectArray[67] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 4s.class, 12377);
        objectArray[68] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 4s.class, 12378);
        Object[] objectArray2 = objectArray;
        objectArray[69] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 4s.class, 12379);
    }

    private static Class b(long l, long l2) {
        Object object;
        Class<?> clazz;
        block2: {
            clazz = null;
            int n = 4s.a(l, l2);
            object = e[n];
            try {
                if (!(object instanceof String)) break block2;
                4s.e[n] = clazz = Class.forName(f[n]);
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
        Field field = 4s.a(clazz, string, clazz2);
        if (field != null) {
            return field;
        }
        Class<?>[] classArray = clazz.getInterfaces();
        if (classArray != null) {
            for (int i = 0; i < classArray.length; ++i) {
                field = 4s.b(classArray[i], string, clazz2);
                if (field == null) continue;
                return field;
            }
        }
        return null;
    }

    private static Field c(long l, long l2) {
        int n = 4s.a(l, l2);
        Object object = e[n];
        if (object instanceof String) {
            String string = f[n];
            int n2 = string.indexOf(8);
            Class clazz = 4s.b(Long.parseLong(string.substring(0, n2), 36), 0L);
            int n3 = string.indexOf(8, ++n2);
            String string2 = string.substring(n2, n3);
            Class clazz2 = 4s.b(Long.parseLong(string.substring(++n3), 36), 0L);
            Class clazz3 = clazz;
            while (true) {
                Field field;
                if ((field = 4s.a(clazz3, string2, clazz2)) != null) {
                    4s.e[n] = field;
                    return field;
                }
                Class<?>[] classArray = clazz3.getInterfaces();
                if (classArray != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        field = 4s.b(classArray[i], string2, clazz2);
                        if (field == null) continue;
                        4s.e[n] = field;
                        return field;
                    }
                }
                if (clazz3.getName().equals( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 4s.class, 12380))) break;
                if ((clazz3 = clazz3.getSuperclass()) != null) continue;
                clazz3 = 4s.b( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 4s.class, 21526), 0L);
            }
            StringBuffer stringBuffer = new StringBuffer();
            stringBuffer.append( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 4s.class, 12381)).append(clazz.getName()).append(' ').append(clazz2.getName()).append(' ').append(string2);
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
        Method method = 4s.a(clazz, string, clazz2, n, classArray);
        if (method != null) {
            return method;
        }
        Class<?>[] classArray2 = clazz.getInterfaces();
        if (classArray2 != null) {
            for (int i = 0; i < classArray2.length; ++i) {
                method = 4s.b(classArray2[i], string, clazz2, n, classArray);
                if (method == null) continue;
                return method;
            }
        }
        return null;
    }

    private static Method d(long l, long l2) {
        int n = 4s.a(l, l2);
        Object object = e[n];
        if (object instanceof String) {
            Class<?>[] classArray;
            Class clazz;
            Class clazz2;
            Class[] classArray2;
            int n2;
            String string;
            Class clazz3;
            block10: {
                String string2 = f[n];
                int n3 = string2.indexOf(8);
                clazz3 = 4s.b(Long.parseLong(string2.substring(0, n3), 36), 0L);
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
                    clazz2 = 4s.b(Long.parseLong(string2.substring(n6, n7), 36), 0L);
                    if (i < n2) {
                        classArray2[i] = clazz2;
                    }
                    n6 = n7 + 1;
                }
                clazz = clazz3;
                do {
                    if ((classArray = 4s.a(clazz, string, clazz2, n2, classArray2)) != null) {
                        4s.e[n] = classArray;
                        return classArray;
                    }
                    if (clazz.getName().equals( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 4s.class, 12382))) break block10;
                } while ((clazz = clazz.getSuperclass()) != null);
                clazz = 4s.b( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 4s.class, 21527), 0L);
            }
            clazz = clazz3;
            while (true) {
                if ((classArray = clazz.getInterfaces()) != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        Method method = 4s.b(classArray[i], string, clazz2, n2, classArray2);
                        if (method == null) continue;
                        4s.e[n] = method;
                        return method;
                    }
                }
                if (clazz.getName().equals( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 4s.class, 12383))) break;
                if ((clazz = clazz.getSuperclass()) != null) continue;
                clazz = 4s.b( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 4s.class, 21528), 0L);
            }
            StringBuffer stringBuffer = new StringBuffer();
            stringBuffer.append( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 4s.class, 12384)).append(clazz3.getName()).append(' ').append(clazz2.getName()).append(' ').append(string).append('(');
            int n8 = 0;
            while (n8 < n2) {
                stringBuffer.append(classArray2[n8].getName());
                if (++n8 >= n2) continue;
                stringBuffer.append( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 4s.class, 12385));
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
            if (c == '\u00ee' || c == '\u00e4' || c == 'R' || c == 'J') {
                field = 4s.c(l, l2);
                Class<?> clazz = field.getDeclaringClass();
                String string2 = field.getName();
                Class<?> clazz2 = field.getType();
                methodHandle = c == '\u00ee' ? lookup.findGetter(clazz, string2, clazz2) : (c == '\u00e4' ? lookup.findSetter(clazz, string2, clazz2) : (c == 'R' ? lookup.findStaticGetter(clazz, string2, clazz2) : lookup.findStaticSetter(clazz, string2, clazz2)));
            } else {
                method = 4s.d(l, l2);
                Class<?> clazz = method.getDeclaringClass();
                String string3 = method.getName();
                MethodType methodType2 = MethodType.methodType(method.getReturnType(), method.getParameterTypes());
                methodHandle = c == 'f' ? lookup.findVirtual(clazz, string3, methodType2) : (c == '\u00f8' ? lookup.findStatic(clazz, string3, methodType2) : lookup.findSpecial(clazz, string3, methodType2, clazz));
            }
            return MethodHandles.dropArguments(methodHandle, methodType.parameterCount() - 2, new Class[]{Long.TYPE, Long.TYPE});
        }
        catch (Exception exception) {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append(exception.getClass().getName()).append( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 4s.class, 12386)).append(field != null ? field.toString() : (method != null ? method.toString() : ( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 4s.class, 12387)))).append( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 4s.class, 12388)).append(exception.toString());
            throw new RuntimeException(stringBuilder.toString());
        }
    }

    private static Object a(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, MethodType methodType, Object[] objectArray) {
        int n = objectArray.length - 2;
        long l = (Long)objectArray[n];
        long l2 = (Long)objectArray[++n];
        MethodHandle methodHandle = 4s.a(lookup, mutableCallSite, string, methodType, l, l2);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(methodHandle, methodType));
        return methodHandle.asSpreader(Object[].class, objectArray.length).invoke(objectArray);
    }

    private static CallSite b(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        try {
            mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(cfr_ldc_1().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string, methodType), methodType));
        }
        catch (Exception exception) {
            throw new RuntimeException(( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 4s.class, 12389)) + ( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 4s.class, 12390)) + string + ( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 4s.class, 12391)) + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle cfr_ldc_0() {
        try {
            return MethodHandles.lookup().findStatic(4s.class, "a", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)I", null));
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
            return MethodHandles.lookup().findStatic(4s.class, "a", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;[Ljava/lang/Object;)Ljava/lang/Object;", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }
}

