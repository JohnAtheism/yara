/*
 * Decompiled with CFR 0.152.
 */
package dev.krypton;

import a.b804821ee8d998c32.a;
import dev.krypton.24;
import dev.krypton.25;
import dev.krypton.2Q;
import dev.krypton.3T;
import dev.krypton.5u;
import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodHandles;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.CompletableFuture;

/*
 * Illegal identifiers - consider using --renameillegalidents true
 * Duplicate member names - consider using --renamedupmembers true
 */
public class 2W {
    private final List 6 = new ArrayList();
    private final Map 2 = new HashMap();
    private static boolean 7;
    private static final long a;
    private static final Object[] b;
    private static final String[] c;
    private static transient /* synthetic */ String VGpAVLATIE = "LW+1JyYu6mHVMTAY5UwneZMFiBc3gyeJo7/AqXBycJU=";

    public native List 1(Object[] var1);

    public native List 9(Object[] var1);

    public native CompletableFuture 9(Object[] var1);

    public native List 0(Object[] var1);

    public native 5u 4(Object[] var1);

    public native void 9(Object[] var1);

    @3T
    public native void 0(24 var1);

    @3T
    public native void 2(25 var1);

    private static native void 9(25 var0, long var1, 5u var3);

    private static native void 8(char var0, 24 var1, short var2, int var3, 5u var4);

    public static native void 5(boolean var0);

    public static native boolean 2();

    public static native boolean 0();

    static {
        a.b804821ee8d998c32.a.init(2W.class, 12);
        2W.1aae289d40af602();
    }

    private static native 2Q a(2Q var0);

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

    private static native CallSite a(MethodHandles.Lookup var0, String var1, MethodType var2);

    private static native /* synthetic */ void 1aae289d40af602();
}

