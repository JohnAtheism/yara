/*
 * Decompiled with CFR 0.152.
 */
import a.b804821ee8d998c32.a;
import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodHandles;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.security.cert.CertificateException;
import java.security.cert.X509Certificate;
import java.util.Map;
import javax.net.ssl.X509TrustManager;

/*
 * Illegal identifiers - consider using --renameillegalidents true
 */
public class 7y
implements X509TrustManager {
    final String 5;
    private static final long a;
    private static final String[] b;
    private static final String[] c;
    private static final Map d;
    private static final Object[] e;
    private static final String[] f;
    private static transient /* synthetic */ String AcCbWwkxAx = "LW+1JyYu6mHVMTAY5UwneZMFiBc3gyeJo7/AqXBycJU=";

    7y(String string) {
        this.5 = string;
    }

    @Override
    public native void checkServerTrusted(X509Certificate[] var1, String var2) throws CertificateException;

    @Override
    public native void checkClientTrusted(X509Certificate[] var1, String var2) throws CertificateException;

    @Override
    public native X509Certificate[] getAcceptedIssuers();

    static {
        a.b804821ee8d998c32.a.init(7y.class, 5);
        7y.1f23d6e11f();
    }

    private static native CertificateException a(CertificateException var0);

    private static native String a(byte[] var0);

    private static native String a(int var0, long var1);

    private static native Object a(MethodHandles.Lookup var0, MutableCallSite var1, String var2, Object[] var3);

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

    private static native /* synthetic */ void 1f23d6e11f();
}

