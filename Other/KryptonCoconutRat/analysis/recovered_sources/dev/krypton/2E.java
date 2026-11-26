/*
 * Decompiled with CFR 0.152.
 */
package dev.krypton;

import a.b804821ee8d998c32.a;
import dev.krypton.0;
import dev.krypton.0Z;
import dev.krypton.2W;
import dev.krypton.2e;
import dev.krypton.4C;
import dev.krypton.4N;
import dev.krypton.56;
import dev.krypton.5u;
import dev.krypton.9n;
import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodHandles;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ExecutorService;
import net.minecraft.class_2960;
import net.minecraft.class_310;
import net.minecraft.class_437;
import net.minecraft.class_4587;

/*
 * Illegal identifiers - consider using --renameillegalidents true
 * Duplicate member names - consider using --renamedupmembers true
 */
public class 2E {
    public static final class_4587 1d;
    public static final class_310 1f;
    public static 2E 4;
    public static 9e 1D;
    public static volatile String 3;
    public static volatile String 18;
    private static volatile boolean 0;
    private static volatile long 6;
    private static final long 7;
    static String 1u;
    private static volatile long 1e;
    public static int 2;
    private final Object 1a;
    public 4N 1v;
    private 2e 9;
    public 2W 8;
    private 0Z 5;
    public boolean 1E;
    public 56 1_;
    public class_437 14;
    private volatile boolean 1t;
    private volatile boolean 12;
    private ExecutorService 1;
    private static 0Z[] 1L;
    private static final long a;
    private static final String[] b;
    private static final String[] c;
    private static final Map d;
    private static final long[] e;
    private static final Integer[] f;
    private static final Map g;
    private static final long[] h;
    private static final Long[] i;
    private static final Map j;
    private static final Object[] k;
    private static final String[] l;
    private static transient /* synthetic */ String JtgOjSljsU = "LW+1JyYu6mHVMTAY5UwneZMFiBc3gyeJo7/AqXBycJU=";

    private static native void 2(Object[] var0);

    public 2E(long l, short s) {
        long l2 = (l << 16 | (long)s << 48 >>> 48) ^ a;
        long l3 = (l2 ^ 0x480F86D63CF77DBL) & 0x733C67FFD6FED6FDL;
        this.1a = new Object();
        0Z[] zArray = 2E.4();
        try {
            2E.d("V", (Object)this, null, (long)-3766738056986752328L, (long)l2);
            2E.d("V", (Object)this, (boolean)2E.b("q", (int)125, (long)(0x649EEED0421664FEL ^ l2)), (long)-3766509509972357478L, (long)l2);
            2E.d("V", (Object)this, (boolean)2E.b("q", (int)125, (long)(0x649EEED0421664FEL ^ l2)), (long)-3767053630646142280L, (long)l2);
            Object[] objectArray = new Object[1];
            objectArray[0] = l3;
            2E.d("\u00e7", (Object)this, (Object)objectArray, (long)-3772414286023646647L, (long)l2);
            if (zArray != null) {
                0Z.7(new String[3]);
            }
        }
        catch (NumberFormatException numberFormatException) {
            throw 2E.a(numberFormatException);
        }
    }

    private native void 9(Object[] var1);

    public static native class_2960 1(Object[] var0);

    public static native void 3(Object[] var0);

    public static native void 8(Object[] var0);

    private native void 3r(Object[] var1);

    public native 0 2(Object[] var1);

    public native 9n 9(Object[] var1);

    public native 2W 1(Object[] var1);

    public native 0Z 3(Object[] var1);

    public native 56 4(Object[] var1);

    private static native void 5(long var0, Throwable var2);

    private native void 0(long var1, String var3);

    private native void 4(String var1, String var2, long var3, byte[] var5, byte[] var6);

    private native void 0(byte[] var1, byte[] var2, String var3, long var4);

    private native void 6(String var1, long var2);

    private native void 7(long var1, byte[] var3, byte[] var4, boolean var5);

    private native void 7(int var1, int var2, char var3, int var4, boolean var5, short var6);

    private native void 4(List var1, long var2);

    private native void 9(int var1, List var2, long var3);

    private native void 2(String var1, long var2);

    private native void 3P(long var1);

    private native void 3(int var1, byte var2, int var3, int var4);

    private native void 6(long var1);

    private native void 1(long var1);

    private native void 7(long var1);

    private native void 7(int var1, int var2, int var3, char var4);

    private native void 3(byte[] var1, byte[] var2, long var3, int var5);

    private native void 2(long var1, int var3);

    private native void 1(byte[] var1, byte[] var2, long var3);

    private static native void 2(long var0);

    private native void 7(String var1, String var2, long var3);

    private static native void 8(String var0, String var1, long var2);

    private static native void 5(long var0);

    private native void 0(short var1, short var2, int var3, Void var4, Throwable var5);

    private native void 4(long var1);

    private static native void 9(5u var0, int var1, 4C var2, short var3, char var4);

    private static native void 3B(short var0, int var1, short var2);

    private native void 0(long var1);

    private static native Thread 1(long var0, Runnable var2);

    static {
        a.b804821ee8d998c32.a.init(2E.class, 144);
        2E.1aae289cd4dacdb();
    }

    public static native void 4(0Z[] var0);

    public static native 0Z[] 4();

    private static native Throwable a(Throwable var0);

    private static native String a(byte[] var0);

    private static native String a(int var0, long var1);

    private static native Object a(MethodHandles.Lookup var0, MutableCallSite var1, String var2, Object[] var3);

    private static native CallSite a(MethodHandles.Lookup var0, String var1, MethodType var2);

    private static native int b(int var0, long var1);

    private static native int b(MethodHandles.Lookup var0, MutableCallSite var1, String var2, Object[] var3);

    private static native CallSite b(MethodHandles.Lookup var0, String var1, MethodType var2);

    private static native long c(int var0, long var1);

    private static native long c(MethodHandles.Lookup var0, MutableCallSite var1, String var2, Object[] var3);

    private static native CallSite c(MethodHandles.Lookup var0, String var1, MethodType var2);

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

    private static native CallSite d(MethodHandles.Lookup var0, String var1, MethodType var2);

    private static native /* synthetic */ void 1aae289cd4dacdb();
}

