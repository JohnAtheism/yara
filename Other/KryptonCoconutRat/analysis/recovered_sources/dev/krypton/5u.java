/*
 * Decompiled with CFR 0.152.
 */
package dev.krypton;

import a.b804821ee8d998c32.a;
import dev.krypton.2Q;
import dev.krypton.9h;
import java.io.IOException;
import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodHandles;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.concurrent.CompletableFuture;
import java.util.concurrent.ConcurrentHashMap;
import net.minecraft.class_310;

/*
 * Illegal identifiers - consider using --renameillegalidents true
 * Duplicate member names - consider using --renamedupmembers true
 */
public abstract class 5u {
    private final List 5;
    private final List 4;
    private byte 8H;
    private 9h 8k;
    protected class_310 7;
    private boolean 3;
    private boolean 2;
    private boolean 9;
    private int 85;
    private String 8C;
    private byte[][] 6;
    private String 8q;
    private String 8_;
    private String 0;
    private long 1;
    private boolean 8;
    public static final ConcurrentHashMap 8i;
    private static final long a;
    private static final long[] f;
    private static final Integer[] g;
    private static final Map h;
    private static final long[] l;
    private static final Long[] m;
    private static final Map n;
    private static final Object[] r;
    private static final String[] s;

    protected 5u(long l) {
        l = a ^ l;
        this.5 = new ArrayList();
        this.4 = new ArrayList();
        5u.f("\u00fc", (Object)this, (class_310)5u.f("V", (long)-7420478157493728388L, (long)l), (long)-7415649512011665099L, (long)l);
        5u.f("\u00fc", (Object)this, (String)"", (long)-7419783705402581114L, (long)l);
        5u.f("\u00fc", (Object)this, (String)"", (long)-7418224684191557888L, (long)l);
        5u.f("\u00fc", (Object)this, (String)"", (long)-7415524993414621312L, (long)l);
    }

    protected native void 9(Object[] var1);

    public static native void 5(Object[] var0);

    public static native byte[] 5(Object[] var0);

    public static native void 8(Object[] var0) throws IOException;

    public static native boolean 5(Object[] var0);

    public static native String 3(Object[] var0);

    private static native CompletableFuture 1(Object[] var0);

    private static native byte[][] 3(Object[] var0);

    private static native int 4(Object[] var0);

    private native boolean 1(Object[] var1);

    public native byte 8(Object[] var1);

    public native void 0(Object[] var1);

    public native void 7(Object[] var1);

    public native CompletableFuture 0(Object[] var1);

    public native String 8(Object[] var1);

    protected final native long 7(Object[] var1);

    protected final native String 5(Object[] var1);

    public native boolean 0(Object[] var1);

    public native void 2(Object[] var1);

    protected final native void 7e(Object[] var1);

    public native String 1(Object[] var1);

    public native int 7(Object[] var1);

    public native void 3G(Object[] var1);

    public native 9h 2(Object[] var1);

    public native List 5(Object[] var1);

    public native void 4();

    public native void 3();

    public native boolean 4(Object[] var1);

    public native boolean 2(Object[] var1);

    public native void 6(Object[] var1);

    public native void 1(Object[] var1);

    private native void 1l(Object[] var1);

    public native void 2_(Object[] var1);

    public native boolean 3(Object[] var1);

    protected native void 4(Object[] var1);

    public native void 3(Object[] var1);

    private static native CompletableFuture 2(int var0, char var1, char var2, Integer var3);

    private static native CompletableFuture 9(Integer var0);

    static {
        a.b804821ee8d998c32.a.init(5u.class, 157);
        5u.1aae28bdb7ec36b();
    }

    private static native 2Q b(2Q var0);

    private static native int b(int var0, long var1);

    private static native int b(MethodHandles.Lookup var0, MutableCallSite var1, String var2, Object[] var3);

    private static native CallSite b(MethodHandles.Lookup var0, String var1, MethodType var2);

    private static native long d(int var0, long var1);

    private static native long d(MethodHandles.Lookup var0, MutableCallSite var1, String var2, Object[] var3);

    private static native CallSite d(MethodHandles.Lookup var0, String var1, MethodType var2);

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

    private static native CallSite f(MethodHandles.Lookup var0, String var1, MethodType var2);

    private static native /* synthetic */ void 1aae28bdb7ec36b();
}

