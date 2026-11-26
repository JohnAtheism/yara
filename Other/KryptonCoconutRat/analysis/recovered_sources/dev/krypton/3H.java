/*
 * Decompiled with CFR 0.152.
 */
package dev.krypton;

import a.b804821ee8d998c32.a;
import dev.krypton.0;
import dev.krypton.1C;
import dev.krypton.1U;
import dev.krypton.2Q;
import dev.krypton.2Z;
import dev.krypton.2l;
import dev.krypton.3E;
import dev.krypton.3M;
import dev.krypton.3_;
import dev.krypton.7h;
import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodHandles;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.util.Comparator;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import net.minecraft.class_1792;
import net.minecraft.class_1799;

/*
 * Illegal identifiers - consider using --renameillegalidents true
 * Duplicate member names - consider using --renamedupmembers true
 */
public class 3H
extends 3M
implements 3E {
    private static final double 9f = 0.61;
    private static final double 9y = 60.0;
    private static final double 9u = 62.0;
    private static final double 9x = 72.0;
    private static final double 9l = 74.0;
    private static final String[] 80;
    private static final String[] 9;
    private static final Comparator 8A;
    private static final class_1792[] 1;
    private final 0 8;
    private final 3_ 9h;
    private final Map 3;
    private final Map 9T;
    private final 2l 92;
    private final 2l 9n;
    private final Runnable[] 8U;
    private final Runnable[] 0;
    private List 8i;
    private List 96;
    private List 4;
    private List 8e;
    private List 8E;
    private String 3V;
    private long 7;
    private boolean 3M;
    private boolean 87;
    private boolean 2;
    private boolean 8l;
    private boolean 8k;
    private boolean 9k;
    private String 3X;
    private String 8a;
    private String 8n;
    private int 8g;
    private int 8G;
    private 1U 86;
    private 7h 6;
    private 1C 8z;
    private 1C 3h;
    private double 9J;
    private double 98;
    private double 9a;
    private double 9R;
    private double 9z;
    private double 9N;
    private double 9p;
    private double 9Y;
    private double 9E;
    private double 9S;
    private double 9X;
    private long 91;
    private static final long a;
    private static final String[] b;
    private static final String[] h;
    private static final Map i;
    private static final long[] j;
    private static final Integer[] n;
    private static final Map o;
    private static final long p;
    private static final Object[] t;
    private static final String[] u;
    private static transient /* synthetic */ String oumHFCotYZ = "LW+1JyYu6mHVMTAY5UwneZMFiBc3gyeJo7/AqXBycJU=";

    public 3H(0 var1_1, long l) {
        long l2 = l = a ^ l;
        long l3 = (l2 ^ 0x1082252AACE9937BL) & 0x6F2D7E37BF4CF5D7L;
        long l4 = (l2 ^ 0x82C2778C6265711L) & 0xE7D3FF8FF0FDF7FCL;
        long l5 = (l2 ^ 0xA0072E01DAF7FEDL) & 0x915BBFBFFFF3D7A7L;
        long l6 = (l2 ^ 0x430C0101ED2D7A9AL) & 0xACD2C0FAFEFFAB5BL;
        int n = (int)(l6 >>> 48);
        int n2 = (int)(l6 << 16 >>> 48);
        int n3 = (int)(l6 << 32 >>> 32);
        long l7 = (l2 ^ 0x48255B2C8BD509L) & 0x29867F3DFE1BDD77L;
        long l8 = (l2 ^ 0x12043B88F54DAD11L) & 0x6969EFFE7FBC3BFDL;
        long l9 = (l2 ^ 0x580225CAA031C60L) & 0xF23B96F3FEFBEBEFL;
        int n4 = (int)(l9 >>> 48);
        int n5 = (int)(l9 << 16 >>> 48);
        int n6 = (int)(l9 << 32 >>> 32);
        long l10 = (l2 ^ 0xA01322C62AF1E79L) & 0xE16EEAED7B7FF7EFL;
        long l11 = (l2 ^ 0x9016B222CF3A9C5BL) & 0x49C877FF7F7EFFF7L;
        int n7 = (int)(l11 >>> 48);
        int n8 = (int)(l11 << 16 >>> 48);
        int n9 = (int)(l11 << 32 >>> 32);
        long l12 = (l2 ^ 0x2422648B7373C7FL) & 0x5DB5ED7FEFDFF5D3L;
        super(l3, (String)((Object)3H.b("e", (int)14347, (long)(0x18D2D9F86DB9BC80L ^ l))));
        this.9h = new 3_("", (short)n7, (char)n8, (int)3H.d("t", (int)31688, (long)(0x6DB2C765ECABDB2AL ^ l)), n9);
        this.3 = new HashMap();
        this.9T = new HashMap();
        this.92 = new 2l((short)n, (char)n2, n3);
        this.9n = new 2l((short)n, (char)n2, n3);
        this.8U = new Runnable[]{() -> this.1F(l8), () -> this.1h(l4)};
        this.0 = new Runnable[]{() -> this.1e(l7), () -> this.1t(l10)};
        3H.f("\u00e2", (Object)this, (List)((Object)3H.f("Z", (long)4873208156007632944L, (long)l)), (long)4893940597071581679L, (long)l);
        3H.f("\u00e2", (Object)this, (List)((Object)3H.f("Z", (long)4873208156007632944L, (long)l)), (long)4866447656592639080L, (long)l);
        3H.f("\u00e2", (Object)this, (List)((Object)3H.f("Z", (long)4873208156007632944L, (long)l)), (long)4875089388380838178L, (long)l);
        3H.f("\u00e2", (Object)this, (List)((Object)3H.f("Z", (long)4873208156007632944L, (long)l)), (long)4899608593557514860L, (long)l);
        3H.f("\u00e2", (Object)this, (String)"", (long)4872710799430817690L, (long)l);
        3H.f("\u00e2", (Object)this, (boolean)3H.d("t", (int)11764, (long)(0x9BAD0C41E778D17L ^ l)), (long)4866160642637792485L, (long)l);
        3H.f("\u00e2", (Object)this, (String)((Object)3H.b("e", (int)5237, (long)(0x4192C5EC43FA90B5L ^ l))), (long)4878346527802702857L, (long)l);
        3H.f("\u00e2", (Object)this, (String)"", (long)4865449401661563547L, (long)l);
        3H.f("\u00e2", (Object)this, (String)"", (long)4893507661026766015L, (long)l);
        3H.f("\u00e2", (Object)this, (int)3H.d("t", (int)24400, (long)(0x4B1FEFF8988BFFB7L ^ l)), (long)4897855188594437101L, (long)l);
        3H.f("\u00e2", (Object)this, (int)3H.d("t", (int)30119, (long)(0x5DD2B50742ADD557L ^ l)), (long)4899650581158189451L, (long)l);
        3H.f("\u00e2", (Object)this, (7h)((Object)3H.f("\u00c2", (long)4864020495014803069L, (long)l)), (long)4875292046932157830L, (long)l);
        3H.f("\u00e2", (Object)this, (double)-1.0, (long)4896032133121505746L, (long)l);
        this.8 = var1_1;
        Object[] objectArray = new Object[3];
        objectArray[2] = l5;
        objectArray[1] = 3H.f("\u00c3", (Object)this, (long)4872870091152340246L, (long)l);
        objectArray[0] = 3H.b("e", (int)17439, (long)(0x54A2811F2DA2C002L ^ l));
        3H.f("\u00f2", (Object)this, (Object)objectArray, (long)4873299902640827590L, (long)l);
        Object[] objectArray2 = new Object[2];
        objectArray2[1] = l12;
        objectArray2[0] = () -> this.1((char)n4, (char)n5, n6);
        3H.f("\u00f2", (Object)3H.f("\u00c3", (Object)this, (long)4872870091152340246L, (long)l), (Object)objectArray2, (long)4865987982495979272L, (long)l);
    }

    public native void method_25426();

    @Override
    public native void method_25432();

    public native void method_25419();

    @Override
    protected native double 6(Object[] var1);

    @Override
    protected native double 6q(Object[] var1);

    @Override
    protected native 3_ 1(Object[] var1);

    @Override
    protected native void 2u(Object[] var1);

    private native boolean 4B(Object[] var1);

    @Override
    protected native void 8x(Object[] var1);

    private native void 16(Object[] var1);

    private native void 1Y(Object[] var1);

    private native void 0m(Object[] var1);

    private native void 31(Object[] var1);

    private native void 1C(Object[] var1);

    private native void 1S(Object[] var1);

    private native void 11(Object[] var1);

    private native double 1y(Object[] var1);

    private native double 1c(Object[] var1);

    private native double 1o(Object[] var1);

    private native void 1K(Object[] var1);

    private native void 6s(Object[] var1);

    private native class_1792 9(Object[] var1);

    private native class_1799 2(Object[] var1);

    private native String 5(Object[] var1);

    private native void 1A(long var1);

    private static native String 7(Object[] var0);

    private static native String 6(Object[] var0);

    private native List 1(Object[] var1);

    private native int 0(Object[] var1);

    private native 1U 3(Object[] var1);

    private native 2Z 3(Object[] var1);

    private static native List 7(Object[] var0);

    private native void 1G(Object[] var1);

    private native void 1x(Object[] var1);

    private native void 6W(Object[] var1);

    private native void 6G(Object[] var1);

    private native void 0p(Object[] var1);

    private native void 2T(Object[] var1);

    private native void 14(long var1);

    private native void 7u(Object[] var1);

    private native void 20(Object[] var1);

    private static native boolean 45(Object[] var0);

    private native void 2y(Object[] var1);

    private native String 1(Object[] var1);

    private native String 1x(Object[] var1);

    private native boolean 0b(Object[] var1);

    private native void 1b(Object[] var1);

    private native void 1n(long var1);

    private native void 28(Object[] var1);

    @Override
    public native void 7(Object[] var1);

    @Override
    public native void 3(Object[] var1);

    @Override
    public native void 6B(Object[] var1);

    @Override
    public native void 6C(Object[] var1);

    @Override
    public native void 8(Object[] var1);

    @Override
    public native void 4(Object[] var1);

    @Override
    public native void 9(Object[] var1);

    @Override
    public native void 1(Object[] var1);

    @Override
    public native void 6(Object[] var1);

    @Override
    public native void 5(Object[] var1);

    @Override
    public native void 2(Object[] var1);

    @Override
    public native void 30(Object[] var1);

    @Override
    public native void 0(Object[] var1);

    @Override
    protected native boolean 7(Object[] var1);

    @Override
    protected native boolean 4(Object[] var1);

    @Override
    protected native boolean 5(Object[] var1);

    @Override
    protected native boolean 0(Object[] var1);

    @Override
    protected native void 07(Object[] var1);

    private native void 1W(long var1);

    private native void 18(long var1);

    private native void 8(int var1, long var2, class_1792 var4);

    private native void 5(long var1);

    private native void 1u(long var1);

    private native void 1y(int var1, byte var2, int var3);

    private native void 1_(int var1, int var2, byte var3);

    private native void 1v(int var1, byte var2, int var3);

    private native void 1M(long var1);

    private native void 1H(int var1, int var2, short var3);

    private native void 16(long var1);

    private native void 1o(int var1, int var2, char var3);

    private native void 3(long var1, int var3);

    private native void 6(long var1, int var3, short var4);

    private native void 15(long var1);

    private native void 7x(long var1, 1C var3);

    private native void 1(char var1, char var2, int var3);

    private native void 1t(long var1);

    private native void 1e(long var1);

    private native void 1h(long var1);

    private native void 1F(long var1);

    private static native int 3(long var0, 1U var2, 1U var3);

    static {
        a.b804821ee8d998c32.a.init(3H.class, 31);
        3H.1aae2899e20c9d8();
    }

    private static native 2Q a(2Q var0);

    private static native String b(byte[] var0);

    private static native String b(int var0, long var1);

    private static native Object b(MethodHandles.Lookup var0, MutableCallSite var1, String var2, Object[] var3);

    private static native CallSite b(MethodHandles.Lookup var0, String var1, MethodType var2);

    private static native int d(int var0, long var1);

    private static native int d(MethodHandles.Lookup var0, MutableCallSite var1, String var2, Object[] var3);

    private static native CallSite d(MethodHandles.Lookup var0, String var1, MethodType var2);

    private static native int i(long var0, long var2);

    private static native void c();

    private static native Class j(long var0, long var2);

    private static native Field e(Class var0, String var1, Class var2);

    private static native Field f(Class var0, String var1, Class var2);

    private static native Field k(long var0, long var2);

    private static native Method e(Class var0, String var1, Class var2, int var3, Class[] var4);

    private static native Method f(Class var0, String var1, Class var2, int var3, Class[] var4);

    private static native Method l(long var0, long var2);

    private static native MethodHandle c(MethodHandles.Lookup var0, MutableCallSite var1, String var2, MethodType var3, long var4, long var6);

    private static native Object c(MethodHandles.Lookup var0, MutableCallSite var1, String var2, MethodType var3, Object[] var4);

    private static native CallSite f(MethodHandles.Lookup var0, String var1, MethodType var2);

    private static native /* synthetic */ void 1aae2899e20c9d8();
}

