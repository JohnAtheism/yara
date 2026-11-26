/*
 * Decompiled with CFR 0.152.
 */
package dev.krypton;

import a.b804821ee8d998c32.a;
import dev.krypton.27;
import dev.krypton.9n;
import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodHandles;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.util.List;
import java.util.Map;

/*
 * Illegal identifiers - consider using --renameillegalidents true
 * Duplicate member names - consider using --renamedupmembers true
 */
public class 2e
implements 9n {
    private volatile List 4;
    private volatile long 5;
    private volatile long 1;
    private volatile long 2;
    private boolean 8;
    private static final long a;
    private static final String[] b;
    private static final String[] c;
    private static final Map d;
    private static final long[] e;
    private static final Integer[] f;
    private static final Map g;
    private static final long[] h;
    private static final Long[] i;
    private static final Map j;
    private static final Object[] k;
    private static final String[] l;
    private static transient /* synthetic */ String xFhhNDavmN = "LW+1JyYu6mHVMTAY5UwneZMFiBc3gyeJo7/AqXBycJU=";

    public 2e(byte by, long l) {
        long l2 = ((long)by << 56 | l << 8 >>> 8) ^ a;
        2e.d("\u00d4", (Object)this, (List)((Object)2e.d("l", (long)-6429274897621447286L, (long)l2)), (long)-6429209107575944904L, (long)l2);
        2e.d("\u00d4", (Object)this, (long)2e.c("c", (int)1861, (long)(0x1E3957F11F2880F5L ^ l2)), (long)-6431138143395012521L, (long)l2);
        2e.d("\u00d4", (Object)this, (long)2e.c("c", (int)8970, (long)(0x30913AB2566824B8L ^ l2)), (long)-6423517604853581899L, (long)l2);
    }

    @Override
    public native void 9(Object[] var1);

    public native void 7(Object[] var1);

    @Override
    public native void 3(Object[] var1);

    @Override
    public native long 9(Object[] var1);

    @Override
    public native List 3(Object[] var1);

    @Override
    public native int 1(Object[] var1);

    @Override
    public native void 5(Object[] var1);

    @Override
    public native void 1(long var1);

    @Override
    public synchronized native void 1(Object[] var1);

    private native void 4(Object[] var1);

    private static native void 2(List var0, long var1);

    private static native int 7(long var0, 27 var2, 27 var3);

    static {
        a.b804821ee8d998c32.a.init(2e.class, 75);
        2e.1aae2895901d037();
    }

    private static native Exception a(Exception var0);

    private static native String a(byte[] var0);

    private static native String a(int var0, long var1);

    private static native Object a(MethodHandles.Lookup var0, MutableCallSite var1, String var2, Object[] var3);

    private static native CallSite a(MethodHandles.Lookup var0, String var1, MethodType var2);

    private static native int b(int var0, long var1);

    private static native int b(MethodHandles.Lookup var0, MutableCallSite var1, String var2, Object[] var3);

    private static native CallSite b(MethodHandles.Lookup var0, String var1, MethodType var2);

    private static native long c(int var0, long var1);

    private static native long c(MethodHandles.Lookup var0, MutableCallSite var1, String var2, Object[] var3);

    private static native CallSite c(MethodHandles.Lookup var0, String var1, MethodType var2);

    private static native int a(long var0, long var2);

    private static native void a();

    private static native Class b(long var0, long var2);

    private static native Field a(Class var0, String var1, Class var2);

    private static native Field b(Class var0, String var1, Class var2);

    private static native Field c(long var0, long var2);

    private static native Method a(Class var0, String var1, Class var2, int var3, Class[] var4);

    private static native Method b(Class var0, String var1, Class var2, int var3, Class[] var4);

    private static native Method d(long var0, long var2);

    private static native MethodHandle a(MethodHandles.Lookup var0, MutableCallSite var1, String var2, MethodType var3, long var4, long var6);

    private static native Object a(MethodHandles.Lookup var0, MutableCallSite var1, String var2, MethodType var3, Object[] var4);

    private static native CallSite d(MethodHandles.Lookup var0, String var1, MethodType var2);

    private static native /* synthetic */ void 1aae2895901d037();
}

