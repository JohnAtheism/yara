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
import java.nio.channels.SocketChannel;
import java.security.GeneralSecurityException;
import java.util.Map;
import javax.net.ssl.SSLEngine;
import javax.net.ssl.SSLEngineResult;

/*
 * Illegal identifiers - consider using --renameillegalidents true
 * Duplicate member names - consider using --renamedupmembers true
 */
public class 46 {
    private static final ByteBuffer 8;
    private SocketChannel 5;
    private SSLEngine 2;
    private ByteBuffer 3;
    private ByteBuffer 7;
    private ByteBuffer 9;
    private boolean 1;
    private boolean 6;
    private static String[] 0;
    private static final long a;
    private static final String[] b;
    private static final String[] c;
    private static final Map d;
    private static final long[] e;
    private static final Integer[] f;
    private static final Map g;
    private static final Object[] h;
    private static final String[] i;
    private static transient /* synthetic */ String LOgNjUXZAS = "LW+1JyYu6mHVMTAY5UwneZMFiBc3gyeJo7/AqXBycJU=";

    public static native SSLEngine 1(Object[] var0) throws GeneralSecurityException;

    public static native SSLEngine 6(Object[] var0);

    public native void 4(Object[] var1) throws IOException;

    public native boolean 7(Object[] var1) throws IOException;

    public native int 4(Object[] var1) throws IOException;

    public native int 1(Object[] var1) throws IOException;

    public native boolean 1(Object[] var1) throws IOException;

    public native boolean 9(Object[] var1);

    public native boolean 5(Object[] var1);

    public native SocketChannel 1(Object[] var1);

    public native void 9(Object[] var1) throws IOException;

    public native boolean 8(Object[] var1);

    private native void 5(Object[] var1);

    private native SSLEngineResult 2(Object[] var1) throws IOException;

    private native SSLEngineResult 4(Object[] var1) throws IOException;

    private native boolean 0(Object[] var1) throws IOException;

    private native boolean 4(Object[] var1) throws IOException;

    private native int 2(Object[] var1);

    private static native ByteBuffer 2(Object[] var0);

    static {
        a.b804821ee8d998c32.a.init(46.class, 142);
        46.1c695a54b0();
    }

    public static native void 0(String[] var0);

    public static native String[] 0();

    private static native Exception a(Exception var0);

    private static native String a(byte[] var0);

    private static native String a(int var0, long var1);

    private static native Object a(MethodHandles.Lookup var0, MutableCallSite var1, String var2, Object[] var3);

    private static native CallSite a(MethodHandles.Lookup var0, String var1, MethodType var2);

    private static native int b(int var0, long var1);

    private static native int b(MethodHandles.Lookup var0, MutableCallSite var1, String var2, Object[] var3);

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

    private static native /* synthetic */ void 1c695a54b0();
}

