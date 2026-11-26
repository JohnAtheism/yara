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
 */
public class 9h
extends Enum {
    public static final 9h 0;
    public static final 9h 7;
    public static final 9h 6;
    public static final 9h 1;
    public static final 9h 2;
    public static final 9h 4;
    public final String 8;
    public final String 5;
    private static final /* synthetic */ 9h[] 3;
    private static int 9;
    private static final long a;
    private static final long b;
    private static final Object[] c;
    private static final String[] d;

    public static native 9h[] values();

    public static native 9h valueOf(String var0);

    /*
     * WARNING - void declaration
     */
    private 9h() {
        void var4_1;
        void var3_2;
        void var2_-1;
        void var1_-1;
        this.8 = var3_2;
        this.5 = var4_1;
    }

    public native String toString();

    private static native /* synthetic */ 9h[] 2();

    static {
        a.b804821ee8d998c32.a.init(9h.class, 195);
        9h.1aae29ad6e5831c();
    }

    public static native void 4(int var0);

    public static native int 2();

    public static native int 3();

    private static native String a(byte[] var0);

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

    private static native /* synthetic */ void 1aae29ad6e5831c();
}

