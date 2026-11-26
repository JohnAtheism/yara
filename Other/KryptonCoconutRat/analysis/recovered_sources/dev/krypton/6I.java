/*
 * Decompiled with CFR 0.152.
 */
package dev.krypton;

import a.b804821ee8d998c32.a;
import dev.krypton.1U;
import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodHandles;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.lang.reflect.Field;
import java.lang.reflect.Method;

/*
 * Illegal identifiers - consider using --renameillegalidents true
 */
public class 6I
extends Record {
    private final 1U 4;
    private final String 1;
    private final String 9;
    private final String 2;
    private final String 5;
    private final boolean 0;
    private static final long a;
    private static final Object[] b;
    private static final String[] c;
    private static transient /* synthetic */ String RCSlTghywq = "LW+1JyYu6mHVMTAY5UwneZMFiBc3gyeJo7/AqXBycJU=";

    private 6I(1U u, String string, String string2, String string3, String string4, boolean bl) {
        this.4 = u;
        this.1 = string;
        this.9 = string2;
        this.2 = string3;
        this.5 = string4;
        this.0 = bl;
    }

    @Override
    public final native String toString();

    @Override
    public final native int hashCode();

    @Override
    public final native boolean equals(Object var1);

    public native 1U 9();

    public native String 8();

    public native String 4();

    public native String 1();

    public native String 7();

    public native boolean 0();

    static {
        a.b804821ee8d998c32.a.init(6I.class, 129);
        6I.1aae28a1cbe1aab();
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

    private static native /* synthetic */ void 1aae28a1cbe1aab();
}

