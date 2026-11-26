/*
 * Decompiled with CFR 0.152.
 */
import a.b804821ee8d998c32.a;
import dev.krypton.2Q;
import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodHandles;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.util.Map;

/*
 * Illegal identifiers - consider using --renameillegalidents true
 * Duplicate member names - consider using --renamedupmembers true
 */
public class 8
implements 9V {
    private byte[] 0;
    private long 3;
    private long 4;
    private static final long a;
    private static final long[] b;
    private static final Integer[] c;
    private static final Map d;
    private static final long[] e;
    private static final Long[] f;
    private static final Map g;
    private static final Object[] h;
    private static final String[] i;
    private static transient /* synthetic */ String OpMrUmYwcQ = "LW+1JyYu6mHVMTAY5UwneZMFiBc3gyeJo7/AqXBycJU=";

    public 8(long l) {
        l = a ^ l;
        8.c("\u00fd", (Object)this, (long)8.b("d", (int)28920, (long)(0x2E2806571454BD7AL ^ l)), (long)-758255745205270530L, (long)l);
    }

    public native void 8(Object[] var1);

    public synchronized native void 0(Object[] var1);

    public synchronized native void 4(Object[] var1);

    @Override
    public synchronized native byte[] 0(Object[] var1);

    @Override
    public synchronized native byte[] 8(Object[] var1);

    static {
        a.b804821ee8d998c32.a.init(8.class, 188);
        8.f47a2092();
    }

    private static native 2Q a(2Q var0);

    private static native int a(int var0, long var1);

    private static native int a(MethodHandles.Lookup var0, MutableCallSite var1, String var2, Object[] var3);

    private static native CallSite a(MethodHandles.Lookup var0, String var1, MethodType var2);

    private static native long b(int var0, long var1);

    private static native long b(MethodHandles.Lookup var0, MutableCallSite var1, String var2, Object[] var3);

    private static native CallSite b(MethodHandles.Lookup var0, String var1, MethodType var2);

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

    private static native CallSite c(MethodHandles.Lookup var0, String var1, MethodType var2);

    private static native /* synthetic */ void f47a2092();
}

