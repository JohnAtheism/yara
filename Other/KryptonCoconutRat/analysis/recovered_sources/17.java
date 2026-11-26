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
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentLinkedQueue;
import java.util.function.Consumer;

/*
 * Illegal identifiers - consider using --renameillegalidents true
 * Duplicate member names - consider using --renamedupmembers true
 */
public class 17 {
    private 46 6;
    private final List 5;
    private Consumer 2;
    private final ByteBuffer 4;
    private final ConcurrentLinkedQueue 1;
    private boolean 9;
    private int 8;
    private ByteBuffer 0;
    private static final long a;
    private static final String b;
    private static final long[] c;
    private static final Integer[] d;
    private static final Map e;
    private static final Object[] f;
    private static final String[] g;
    private static transient /* synthetic */ String lBHnPHkWwW = "LW+1JyYu6mHVMTAY5UwneZMFiBc3gyeJo7/AqXBycJU=";

    public 17(long l) {
        l = a ^ l;
        this.5 = new ArrayList();
        this.4 = 17.b("E", (int)17.a("a", (int)21856, (long)(0x68DCC03D5405F7FAL ^ l)), (long)1303396456163630883L, (long)l);
        this.1 = new ConcurrentLinkedQueue();
        17.b("\u00da", (Object)this, (boolean)17.a("a", (int)15263, (long)(0x75BEE7C673E69900L ^ l)), (long)1302642341844573173L, (long)l);
        17.b("\u00da", (Object)this, (int)17.a("a", (int)23197, (long)(0x7C8B347B7B577803L ^ l)), (long)1301598393064991655L, (long)l);
    }

    public native void 8(Object[] var1);

    public native void 7(Object[] var1);

    public native void 4(Object[] var1);

    public native void 5(Object[] var1);

    public native void 9(Object[] var1) throws IOException;

    public native void 3(Object[] var1) throws IOException;

    public native void 6(Object[] var1);

    public native boolean 7(Object[] var1);

    static {
        a.b804821ee8d998c32.a.init(17.class, 2);
        17.1ad7bbd363();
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

    private static native /* synthetic */ void 1ad7bbd363();
}

