/*
 * Decompiled with CFR 0.152.
 */
import a.b804821ee8d998c32.a;
import java.io.IOException;
import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodHandles;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.nio.channels.Selector;
import java.nio.channels.SocketChannel;
import java.util.Map;
import java.util.function.Consumer;

/*
 * Illegal identifiers - consider using --renameillegalidents true
 */
public class 9e {
    private String 9;
    private int 1;
    private Selector 7;
    private SocketChannel 8;
    private 46 0;
    private boolean 2;
    private 17 3;
    private Runnable 4;
    private Consumer 6;
    private static final long a;
    private static final String b;
    private static final long[] c;
    private static final Integer[] d;
    private static final Map e;
    private static final Object[] f;
    private static final String[] g;
    private static transient /* synthetic */ String TKzAgIfWqs = "LW+1JyYu6mHVMTAY5UwneZMFiBc3gyeJo7/AqXBycJU=";

    public 9e(long l) {
        l = a ^ l;
        9e.b("P", (Object)this, 9e::3, (long)4354116923960226164L, (long)l);
        9e.b("P", (Object)this, 9e::2, (long)4356633529402844621L, (long)l);
    }

    public native void 6O(Object[] var1);

    private static native byte[] 8(byte[] var0);

    public native void 0(Object[] var1);

    public native void 3(Object[] var1);

    public native void 4(Object[] var1);

    public native void 5(Object[] var1);

    public native void 1(Object[] var1) throws IOException;

    public native void 2(Object[] var1) throws IOException;

    private native void 7y(Object[] var1);

    private native void 7(Object[] var1);

    private native void 4A(Object[] var1);

    private native void 6(Object[] var1) throws IOException;

    private native void 9(Object[] var1) throws IOException;

    public native void 8(Object[] var1) throws IOException;

    private static native void 2(Throwable var0);

    private static native void 3();

    static {
        a.b804821ee8d998c32.a.init(9e.class, 87);
        9e.1fdb3a39a1();
    }

    private static native Exception a(Exception var0);

    private static native String a(byte[] var0);

    private static native int a(int var0, long var1);

    private static native int a(MethodHandles.Lookup var0, MutableCallSite var1, String var2, Object[] var3);

    private static native CallSite a(MethodHandles.Lookup var0, String var1, MethodType var2);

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

    private static native CallSite b(MethodHandles.Lookup var0, String var1, MethodType var2);

    private static native /* synthetic */ void 1fdb3a39a1();
}

