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
import java.util.Map;

/*
 * Illegal identifiers - consider using --renameillegalidents true
 */
public class 7h
extends Enum {
    public static final 7h 9;
    public static final 7h 5T;
    public static final 7h 8;
    public static final 7h 5;
    public static final 7h 4;
    public static final 7h 0;
    public static final 7h 6;
    public static final 7h 7;
    public static final 7h 3;
    public static final 7h 2;
    public static final 7h 5d;
    public static final 7h 1;
    private static final 7h[] 54;
    private static final long a;
    private static final long[] b;
    private static final Integer[] c;
    private static final Map d;
    private static final Object[] e;
    private static final String[] f;

    public static native 7h[] values();

    public static native 7h valueOf(String var0);

    /*
     * WARNING - Possible parameter corruption
     * WARNING - void declaration
     */
    private 7h() {
        void var2_-1;
        void var1_-1;
    }

    private static native 7h[] 3();

    static {
        a.b804821ee8d998c32.a.init(7h.class, 192);
        7h.1aae2b53c640884();
    }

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

    private static native /* synthetic */ void 1aae2b53c640884();
}

