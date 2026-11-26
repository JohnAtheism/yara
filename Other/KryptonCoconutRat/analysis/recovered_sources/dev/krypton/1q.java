/*
 * Decompiled with CFR 0.152.
 */
package dev.krypton;

import a.b804821ee8d998c32.a;
import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodHandles;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.lang.reflect.Field;
import java.lang.reflect.Method;

/*
 * Illegal identifiers - consider using --renameillegalidents true
 * Duplicate member names - consider using --renamedupmembers true
 */
public class 1q
extends Record {
    private final String 8;
    private final String 1;
    private final double 2;
    private final double 6;
    private static final long a;
    private static final Object[] b;
    private static final String[] c;
    private static transient /* synthetic */ String fTPNuEIWrD = "LW+1JyYu6mHVMTAY5UwneZMFiBc3gyeJo7/AqXBycJU=";

    private 1q(String string, String string2, double d2, double d3) {
        this.8 = string;
        this.1 = string2;
        this.2 = d2;
        this.6 = d3;
    }

    @Override
    public final native String toString();

    @Override
    public final native int hashCode();

    @Override
    public final native boolean equals(Object var1);

    public native String 3();

    public native String 2();

    public native double 2();

    public native double 7();

    static {
        a.b804821ee8d998c32.a.init(1q.class, 71);
        1q.1aae289840cff9b();
    }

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

    private static native /* synthetic */ void 1aae289840cff9b();
}

