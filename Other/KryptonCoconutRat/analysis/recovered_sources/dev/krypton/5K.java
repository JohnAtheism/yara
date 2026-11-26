/*
 * Decompiled with CFR 0.152.
 */
package dev.krypton;

import a.b804821ee8d998c32.a;
import dev.krypton.1K;
import dev.krypton.1p;
import dev.krypton.2Q;
import dev.krypton.2f;
import dev.krypton.3T;
import dev.krypton.4T;
import dev.krypton.4X;
import dev.krypton.4b;
import dev.krypton.4e;
import dev.krypton.4j;
import dev.krypton.4w;
import dev.krypton.5u;
import dev.krypton.d;
import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodHandles;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.security.Key;
import java.util.HashMap;
import java.util.Map;
import javax.crypto.Cipher;
import javax.crypto.SecretKey;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;
import net.minecraft.class_3944;

/*
 * Illegal identifiers - consider using --renameillegalidents true
 */
public class 5K
extends 5u {
    public static final 4T 2M;
    public static final 4X 1;
    public static final 4X 2D;
    public static final 4j 6;
    public static final 4j 9;
    public static final 4j 2N;
    public static final 4e 8;
    public static final 4e 2u;
    public static final 4j 3;
    public static final 4e 2;
    public static final 4X 5;
    public static final 4X 2l;
    public static final 4e 2a;
    public static final 4j 4;
    private 4j 0;
    private static final long b;
    private static final long[] c;
    private static final Integer[] d;
    private static final Map e;
    private static final Object[] i;
    private static final String[] j;
    private static transient /* synthetic */ String zHCCdfsTTW = "LW+1JyYu6mHVMTAY5UwneZMFiBc3gyeJo7/AqXBycJU=";

    public 5K(long l) {
        long l2 = ((l = b ^ l) ^ 0x9042A12513B8B93L) & 0xD68AA97FFF756F7EL;
        super(l2);
    }

    @Override
    public native void 0(Object[] var1);

    public native void 66(Object[] var1);

    private static void 6Q(Object[] objectArray) {
        long l;
        int n = (Integer)objectArray[0];
        int n2 = (Integer)objectArray[1];
        int n3 = (Integer)objectArray[2];
        long l2 = l = ((long)n << 48 | (long)n2 << 32 >>> 16 | (long)n3 << 48 >>> 48) ^ b;
        long l3 = (l2 ^ 0x2044DD54423309C9L) & 0xCF9A7FCCF4B1FFF3L;
        long l4 = (l2 ^ 0x24A2CBD2708F102CL) & 0x5B592E7E1F7FA6DBL;
        long l5 = (l2 ^ 0x40401D4953B6B181L) & 0x9DAFFF3FBFED7676L;
        Object[] objectArray2 = new Object[1];
        objectArray2[0] = l5;
        Object[] objectArray3 = new Object[2];
        objectArray3[1] = 5K.c("\u00c6", (Object)((Object)((1K)((Object)5K.c("\u00fb", (Object)5K.c("\u00de", (long)-2460522261940801952L, (long)l), (Object)objectArray2, (long)-2466402232964691211L, (long)l)))), (long)-2467367922876787508L, (long)l);
        objectArray3[0] = l4;
        5K.c("\u00f1", (Object)objectArray3, (long)-2467228838975870561L, (long)l);
        Object[] objectArray4 = new Object[1];
        objectArray4[0] = l5;
        Object[] objectArray5 = new Object[2];
        objectArray5[1] = (4w)((Object)5K.c("\u00fb", (Object)5K.c("\u00de", (long)-2466610244340944612L, (long)l), (Object)objectArray4, (long)-2466402232964691211L, (long)l));
        objectArray5[0] = l3;
        5K.c("\u00f1", (Object)objectArray5, (long)-2460634105669467557L, (long)l);
    }

    @Override
    public native void 4();

    @Override
    public native void 3();

    @3T
    public void 8(2f f) {
        block12: {
            Object object;
            long l;
            block13: {
                boolean bl;
                long l2;
                block11: {
                    l = b ^ 0x5B43BBE8C90FL;
                    l2 = (l ^ 0x10024E492092EE35L) & 0x6C65EFFFE9F79B1DL;
                    bl = 4b.4();
                    try {
                        try {
                            object = 5K.c("\u00c6", (Object)5K.c("\u00de", (long)-7125590775586014069L, (long)l), (long)-7125705486883962782L, (long)l);
                            if (!bl) break block11;
                            if (object == false) break block12;
                        }
                        catch (2Q q) {
                            throw 5K.a(q);
                        }
                        object = 5K.c("\u00c6", (Object)f, (long)-7124843717585798544L, (long)l) instanceof class_3944;
                    }
                    catch (2Q q) {
                        throw 5K.a(q);
                    }
                }
                try {
                    try {
                        if (!bl) break block13;
                        if (object == false) break block12;
                    }
                    catch (2Q q) {
                        throw 5K.a(q);
                    }
                    object = 5K.c("\u00fb", (Object)5K.c("\u00c6", (Object)this, (long)-7125484226753838962L, (long)l), (long)l2, (long)-7125032837597846147L, (long)l);
                }
                catch (2Q q) {
                    throw 5K.a(q);
                }
            }
            try {
                if (object != false) {
                    5K.c("\u00fb", (Object)f, (long)-7125213432981677059L, (long)l);
                }
            }
            catch (2Q q) {
                throw 5K.a(q);
            }
        }
    }

    private static void 2(long l) {
        long l2 = l = b ^ l;
        long l3 = (l2 ^ 0xE0505C67853237F5L) & 0x15ABFFF1EFE2DEDFL;
        long l4 = (l2 ^ 0xB0801CC89EDF0C99L) & 0x96C7FAFBFDF7476L;
        Object[] objectArray = new Object[1];
        objectArray[0] = l4;
        Object[] objectArray2 = new Object[2];
        objectArray2[1] = (4w)((Object)5K.c("\u00fb", (Object)5K.c("\u00de", (long)-2029762181117194484L, (long)l), (Object)objectArray, (long)-2029551966297525019L, (long)l));
        objectArray2[0] = l3;
        5K.c("\u00f1", (Object)objectArray2, (long)-2032791044598825909L, (long)l);
    }

    private static void 6(long l) {
        long l2 = l = b ^ l;
        long l3 = (l2 ^ 0xC942760037DE1F61L) & 0x3611297FDFF7F6DFL;
        long l4 = (l2 ^ 0x614B74BB46DE644L) & 0x50E17FAFBF5DED76L;
        Object[] objectArray = new Object[1];
        objectArray[0] = l4;
        Object[] objectArray2 = new Object[2];
        objectArray2[1] = 5K.c("\u00c6", (Object)((Object)((1K)((Object)5K.c("\u00fb", (Object)5K.c("\u00de", (long)-7883741532333104851L, (long)l), (Object)objectArray, (long)-7887844817094212168L, (long)l)))), (long)-7886067789068952703L, (long)l);
        objectArray2[0] = l3;
        5K.c("\u00f1", (Object)objectArray2, (long)-7885927588442986798L, (long)l);
    }

    /*
     * Unable to fully structure code
     */
    static {
        block9: {
            block8: {
                a.init(5K.class, 63);
                5K.b = dev.krypton.d.a(-4514784992980420451L, -1742582089803862553L, MethodHandles.lookup().lookupClass()).a(36686331962710L);
                v0 = var11 = 5K.b ^ 135063830876371L;
                var13_1 = (v0 ^ 2882372953900388151L) & -3063855169555968002L;
                v1 = (v0 ^ 2017983334821127086L) & 7167185134265429499L;
                var15_2 = (int)(v1 >>> 56);
                var16_3 = (int)(v1 << 8 >>> 32);
                var17_4 = (int)(v1 << 40 >>> 40);
                var18_5 = (v0 ^ -4592053694743255029L) & 3939065276609064415L;
                var20_6 = (v0 ^ -8786347695077399000L) & 6461825246860406491L;
                5K.i = new Object[94];
                5K.j = new String[94];
                5K.b();
                5K.e = new HashMap<K, V>(13);
                var0_7 = Cipher.getInstance("DES/CBC/NoPadding");
                v2 = SecretKeyFactory.getInstance("DES");
                v3 = new byte[8];
                v4 = v3;
                v3[0] = (byte)(var11 >>> 56);
                for (var1_8 = 1; var1_8 < 8; ++var1_8) {
                    v4 = v4;
                    v4[var1_8] = (byte)(var11 << var1_8 * 8 >>> 56);
                }
                var0_7.init(2, (Key)v2.generateSecret(new DESKeySpec(v4)), new IvParameterSpec(new byte[8]));
                var6_9 = new long[37];
                var3_10 = 0;
                var4_11 = "AO\u00de\u00ca\u0090DW'\u00a2u@\u00c0J\u009c\u00c8\u00b5iM\u00dc\u00d1\u00c3\u0006\u0097\"\u009aZ\u00bf\u0012&_H\u0088\u00e5\u00c4`\u00c51\u0091\u0090\u00f6\u00c6\u001c\"\u0088\u00b7nm\u001e%\f\u0003\u00c6\u0085\u001eY\u00e2\u000fc\u00d2\u00f3\u009d\u0000I\u00a0\u00e5\u00b7\u00ba\u001e\u0089\b \u00c2\u009e\f\u00ed\u00cc\u008a\u00c0\u000b!\u0085\f\u00c9`O\u00d5\u009c\rz\u00acK\u0099\u00c6\u009bj\u0002g\u00d2\u00e1\u00acJ+\u00c5\u00f7\u00b6\u00c0D|\u00f5\u00b05\u0084%\u0011\u00aa\u00e7\u001eo\u008e\u00a2PQy\b\u00b4\u0000N\u00f09\u00ae\u00b2\t\u00f1D\u0093\u00a5\u00e7\u0006\u00a3I<\u00d4vxe\u00b2\u00a1\u00f6\u007f\u00cf\u0015O\u00f1)M\u0093\u00d2\u0001\u00ec\u00ccR\u00d3\u00fec\u0096(N\u00b8\u009e\u008eH\u001a\u00dd\u00c2`\u00c0\u00b3\u00de.*\u0086S\u00ee\u0097\u00df\u00efX\u0000\u001eE\u00bd!\u00d6\u009b\u0013\u0001\u008d\u00d8df\u0085\u00cd\u00cd\u0088\u0016\u00e7G0\u00f2\u00ba\u00a3\u001f\u0014\u00d1\u00ff\u00a75WA!W\u00aa(\u00e0\u00e0\u00d4i(\u00dd\u00ce\u00df\u009c\u00b6L\u00f4I6\u00f2l\u0015\u00b08m{R<\u009a\u0089D\u00dc\u000f\t%)AA\u00a8#?\u00d4\u00b6\u00f6\u00aa\u0013\u0093\u0019\u000e\u00bd\t\u00af25\\\u0006\u0011\u007f\u0090\u00ab\u00fe\u00e5";
                var5_12 = "AO\u00de\u00ca\u0090DW'\u00a2u@\u00c0J\u009c\u00c8\u00b5iM\u00dc\u00d1\u00c3\u0006\u0097\"\u009aZ\u00bf\u0012&_H\u0088\u00e5\u00c4`\u00c51\u0091\u0090\u00f6\u00c6\u001c\"\u0088\u00b7nm\u001e%\f\u0003\u00c6\u0085\u001eY\u00e2\u000fc\u00d2\u00f3\u009d\u0000I\u00a0\u00e5\u00b7\u00ba\u001e\u0089\b \u00c2\u009e\f\u00ed\u00cc\u008a\u00c0\u000b!\u0085\f\u00c9`O\u00d5\u009c\rz\u00acK\u0099\u00c6\u009bj\u0002g\u00d2\u00e1\u00acJ+\u00c5\u00f7\u00b6\u00c0D|\u00f5\u00b05\u0084%\u0011\u00aa\u00e7\u001eo\u008e\u00a2PQy\b\u00b4\u0000N\u00f09\u00ae\u00b2\t\u00f1D\u0093\u00a5\u00e7\u0006\u00a3I<\u00d4vxe\u00b2\u00a1\u00f6\u007f\u00cf\u0015O\u00f1)M\u0093\u00d2\u0001\u00ec\u00ccR\u00d3\u00fec\u0096(N\u00b8\u009e\u008eH\u001a\u00dd\u00c2`\u00c0\u00b3\u00de.*\u0086S\u00ee\u0097\u00df\u00efX\u0000\u001eE\u00bd!\u00d6\u009b\u0013\u0001\u008d\u00d8df\u0085\u00cd\u00cd\u0088\u0016\u00e7G0\u00f2\u00ba\u00a3\u001f\u0014\u00d1\u00ff\u00a75WA!W\u00aa(\u00e0\u00e0\u00d4i(\u00dd\u00ce\u00df\u009c\u00b6L\u00f4I6\u00f2l\u0015\u00b08m{R<\u009a\u0089D\u00dc\u000f\t%)AA\u00a8#?\u00d4\u00b6\u00f6\u00aa\u0013\u0093\u0019\u000e\u00bd\t\u00af25\\\u0006\u0011\u007f\u0090\u00ab\u00fe\u00e5".length();
                var2_13 = 0;
                while (true) {
                    var7_14 = var4_11.substring(var2_13, var2_13 += 8).getBytes("ISO-8859-1");
                    v5 = var6_9;
                    v6 = var3_10++;
                    v7 = ((long)var7_14[0] & 255L) << 56 | ((long)var7_14[1] & 255L) << 48 | ((long)var7_14[2] & 255L) << 40 | ((long)var7_14[3] & 255L) << 32 | ((long)var7_14[4] & 255L) << 24 | ((long)var7_14[5] & 255L) << 16 | ((long)var7_14[6] & 255L) << 8 | (long)var7_14[7] & 255L;
                    v8 = -1;
                    break block8;
                    break;
                }
lbl39:
                // 1 sources

                while (true) {
                    v5[v6] = v9;
                    if (var2_13 < var5_12) ** continue;
                    var4_11 = "w\u00f3\u00d5Be\u008c\u0095\u00f62\u0090\u00fc\u00c7k\u008a\u00c6|";
                    var5_12 = "w\u00f3\u00d5Be\u008c\u0095\u00f62\u0090\u00fc\u00c7k\u008a\u00c6|".length();
                    var2_13 = 0;
                    while (true) {
                        var7_14 = var4_11.substring(var2_13, var2_13 += 8).getBytes("ISO-8859-1");
                        v5 = var6_9;
                        v6 = var3_10++;
                        v7 = ((long)var7_14[0] & 255L) << 56 | ((long)var7_14[1] & 255L) << 48 | ((long)var7_14[2] & 255L) << 40 | ((long)var7_14[3] & 255L) << 32 | ((long)var7_14[4] & 255L) << 24 | ((long)var7_14[5] & 255L) << 16 | ((long)var7_14[6] & 255L) << 8 | (long)var7_14[7] & 255L;
                        v8 = 0;
                        break block8;
                        break;
                    }
                    break;
                }
lbl52:
                // 1 sources

                while (true) {
                    v5[v6] = v9;
                    if (var2_13 < var5_12) ** continue;
                    break block9;
                    break;
                }
            }
            var8_15 = v7;
            var10_16 = var0_7.doFinal(new byte[]{(byte)(var8_15 >>> 56), (byte)(var8_15 >>> 48), (byte)(var8_15 >>> 40), (byte)(var8_15 >>> 32), (byte)(var8_15 >>> 24), (byte)(var8_15 >>> 16), (byte)(var8_15 >>> 8), (byte)var8_15});
            v9 = ((long)var10_16[0] & 255L) << 56 | ((long)var10_16[1] & 255L) << 48 | ((long)var10_16[2] & 255L) << 40 | ((long)var10_16[3] & 255L) << 32 | ((long)var10_16[4] & 255L) << 24 | ((long)var10_16[5] & 255L) << 16 | ((long)var10_16[6] & 255L) << 8 | (long)var10_16[7] & 255L;
            switch (v8) {
                default: {
                    ** continue;
                }
                ** case 0:
lbl65:
                // 1 sources

                ** continue;
            }
        }
        5K.c = var6_9;
        5K.d = new Integer[37];
        5K.2M = new 4T(var18_5, (int)5K.a("s", (int)5717, (long)(1169821852661352570L ^ var11)), (int)5K.a("s", (int)19895, (long)(3369251187329946509L ^ var11)), (int)5K.a("s", (int)28586, (long)(987641429647323531L ^ var11)), (int)5K.a("s", (int)5848, (long)(9209530972956068068L ^ var11)));
        5K.1 = new 4X((int)5K.a("s", (int)30813, (long)(717746436713014884L ^ var11)), var13_1, 0.5, 1.2, 1.1, 0.1);
        5K.2D = new 4X((int)5K.a("s", (int)31497, (long)(1943315983546934561L ^ var11)), var13_1, 0.0, 255.0, 170.0, 1.0);
        5K.6 = new 4j((int)5K.a("s", (int)20449, (long)(8399559360572641759L ^ var11)), var20_6, false);
        5K.9 = new 4j((int)5K.a("s", (int)29872, (long)(7021052261109328516L ^ var11)), var20_6, false);
        5K.2N = new 4j((int)5K.a("s", (int)1240, (long)(8971572930748816123L ^ var11)), var20_6, true);
        5K.8 = new 4e((byte)var15_2, (int)5K.a("s", (int)20724, (long)(7509566400531353289L ^ var11)), (Enum)5K.c("\u00de", (long)350162842884571965L, (long)var11), var16_3, 1K.class, var17_4);
        5K.2u = new 4e((byte)var15_2, (int)5K.a("s", (int)2397, (long)(5413493342770501466L ^ var11)), (Enum)5K.c("\u00de", (long)342671098336670318L, (long)var11), var16_3, 4w.class, var17_4);
        5K.3 = new 4j((int)5K.a("s", (int)14074, (long)(4683864453259700478L ^ var11)), var20_6, true);
        5K.2 = new 4e((byte)var15_2, (int)5K.a("s", (int)24651, (long)(7087468353524498017L ^ var11)), (Enum)5K.c("\u00de", (long)342935971756966013L, (long)var11), var16_3, 1p.class, var17_4);
        5K.5 = new 4X((int)5K.a("s", (int)31024, (long)(5019263111766304518L ^ var11)), var13_1, 1.0, 4.0, 2.5, 0.25);
        5K.2l = new 4X((int)5K.a("s", (int)22047, (long)(8105883160654366748L ^ var11)), var13_1, 1.0, 10.0, 5.0, 1.0);
        5K.2a = new 4e((byte)var15_2, (int)5K.a("s", (int)11367, (long)(4438871845299597891L ^ var11)), (Enum)5K.c("\u00de", (long)344068285777997948L, (long)var11), var16_3, 4b.class, var17_4);
        5K.4 = new 4j((int)5K.a("s", (int)10887, (long)(1628976752901960887L ^ var11)), var20_6, true);
    }

    private static 2Q a(2Q q) {
        return q;
    }

    private static int a(int n, long l) {
        int n2 = n ^ (int)(l & 0x7FFFL) ^ 0x1AF6;
        if (d[n2] == null) {
            byte[] byArray;
            byte[] byArray2 = new byte[]{(byte)(l >>> 56), (byte)(l >>> 48), (byte)(l >>> 40), (byte)(l >>> 32), (byte)(l >>> 24), (byte)(l >>> 16), (byte)(l >>> 8), (byte)l};
            long l2 = c[n2];
            byte[] byArray3 = new byte[]{(byte)(l2 >>> 56), (byte)(l2 >>> 48), (byte)(l2 >>> 40), (byte)(l2 >>> 32), (byte)(l2 >>> 24), (byte)(l2 >>> 16), (byte)(l2 >>> 8), (byte)l2};
            Long l3 = Thread.currentThread().threadId();
            Object[] objectArray = (Object[])e.get(l3);
            try {
                if (objectArray == null) {
                    objectArray = new Object[]{Cipher.getInstance("DES/CBC/NoPadding"), SecretKeyFactory.getInstance("DES"), new IvParameterSpec(new byte[8])};
                    e.put(l3, objectArray);
                }
                DESKeySpec dESKeySpec = new DESKeySpec(byArray2);
                SecretKey secretKey = ((SecretKeyFactory)objectArray[1]).generateSecret(dESKeySpec);
                Cipher cipher = (Cipher)objectArray[0];
                cipher.init(2, (Key)secretKey, (IvParameterSpec)objectArray[2]);
                byArray = cipher.doFinal(byArray3);
            }
            catch (Exception exception) {
                throw new RuntimeException("dev/krypton/5K", exception);
            }
            int n3 = (byArray[4] & 0xFF) << 24 | (byArray[5] & 0xFF) << 16 | (byArray[6] & 0xFF) << 8 | byArray[7] & 0xFF;
            5K.d[n2] = n3;
        }
        return d[n2];
    }

    private static int a(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, Object[] objectArray) {
        int n = (Integer)objectArray[0];
        long l = (Long)objectArray[1];
        int n2 = 5K.a(n, l);
        MethodHandle methodHandle = MethodHandles.constant(Integer.TYPE, n2);
        mutableCallSite.setTarget(MethodHandles.dropArguments(methodHandle, 0, new Class[]{Integer.TYPE, Long.TYPE}));
        return n2;
    }

    private static CallSite a(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        try {
            mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(cfr_ldc_0().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string), methodType));
        }
        catch (Exception exception) {
            throw new RuntimeException("dev/krypton/5K" + " : " + string + " : " + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    private static int e(long l, long l2) {
        int n;
        int n2;
        int n3 = (int)((l ^= l2 << 48 | l2) >>> 46);
        if (j[n3] != null) {
            return n3;
        }
        Object object = i[n3];
        if (!(object instanceof String)) {
            return n3;
        }
        int n4 = 0;
        n4 = switch ((int)(l >>> 42 & 0x3FL)) {
            case 0 -> 26;
            case 1 -> 51;
            case 2 -> 14;
            case 3 -> 60;
            case 4 -> 57;
            case 5 -> 33;
            case 6 -> 1;
            case 7 -> 37;
            case 8 -> 13;
            case 9 -> 36;
            case 10 -> 3;
            case 11 -> 55;
            case 12 -> 22;
            case 13 -> 17;
            case 14 -> 4;
            case 15 -> 30;
            case 16 -> 53;
            case 17 -> 58;
            case 18 -> 23;
            case 19 -> 7;
            case 20 -> 39;
            case 21 -> 35;
            case 22 -> 11;
            case 23 -> 34;
            case 24 -> 12;
            case 25 -> 48;
            case 26 -> 18;
            case 27 -> 20;
            case 28 -> 44;
            case 29 -> 46;
            case 30 -> 41;
            case 31 -> 15;
            case 32 -> 16;
            case 33 -> 50;
            case 34 -> 19;
            case 35 -> 54;
            case 36 -> 40;
            case 37 -> 63;
            case 38 -> 31;
            case 39 -> 42;
            case 40 -> 0;
            case 41 -> 56;
            case 42 -> 45;
            case 43 -> 5;
            case 44 -> 61;
            case 45 -> 28;
            case 46 -> 29;
            case 47 -> 43;
            case 48 -> 10;
            case 49 -> 25;
            case 50 -> 38;
            case 51 -> 59;
            case 52 -> 52;
            case 53 -> 49;
            case 54 -> 62;
            case 55 -> 2;
            case 56 -> 6;
            case 57 -> 24;
            case 58 -> 9;
            case 59 -> 21;
            case 60 -> 27;
            case 61 -> 32;
            case 62 -> 8;
            default -> 47;
        };
        int[] nArray = new int[6];
        int n5 = 0;
        while (n5 < 6) {
            n2 = 7 * (5 - n5);
            n = (int)(l >>> n2 & 0x7FL);
            if ((n -= n4) < 0) {
                n += 128;
            }
            nArray[n5] = n;
            ++n5;
        }
        char[] cArray = ((String)object).toCharArray();
        n2 = 0;
        while (n2 < cArray.length) {
            n = nArray[n2 % nArray.length];
            if (n == 0) break;
            cArray[n2] = (char)(cArray[n2] ^ n);
            ++n2;
        }
        5K.j[n3] = new String(cArray);
        return n3;
    }

    private static void b() {
        Object[] objectArray = i;
        i[0] = "vpyF4Zke{\u00071\u0006'F";
        objectArray[1] = "#9";
        objectArray[2] = "\u0000Zl}cw\u001dOn<f+QJ";
        objectArray[3] = ";\u0001(lQ_N!#c@\u0010//(hDJ[";
        objectArray[4] = Long.TYPE;
        5K.j[4] = "java/lang/Long";
        objectArray[5] = ";43mR\u007f&!1,W#m\u0014";
        objectArray[6] = "5\u0015f`\r\"(\u0000d!\b~dF";
        objectArray[7] = Boolean.TYPE;
        5K.j[7] = "java/lang/Boolean";
        objectArray[8] = "zsy2r)gf{swu,A";
        objectArray[9] = "<|J\u0006u\u001dI\\A\tdR(RJ\u0002`\b\\";
        objectArray[10] = "\u000f\n\tdx,\u0011\u0002\u0013+56\u000b\b\nw$<\u000b\u001fQF94\u0015\u0007\u001aq7;\t\u000e9p\",\u0017\u000e";
        objectArray[11] = "\b\u0019\u0002ER0\b\u0019\u0015\u0019^?\u0012R\u0015\u0007^*\u0015#EZ\u000f";
        objectArray[12] = "\nKM\u0017k\\\nKZKgS\u0010\u0000ZUgF\u0017q\r\n1";
        objectArray[13] = Void.TYPE;
        5K.j[13] = "java/lang/Void";
        objectArray[14] = "-\u0019b,P\u001bX9i#AT97b(E\u000eM";
        objectArray[15] = ":^8M \u007f'K:\f%#gU";
        objectArray[16] = "\u00059=eh)p\u00196jyf\u0011\u0017=a}<e";
        objectArray[17] = "yR\u0007':O\fr\f(+\u0000m|\u0007#/Z\u0019";
        objectArray[18] = "/zEKf!2oG\nc}~T";
        objectArray[19] = "6\u0011AtV\b+\u0004C5STf,";
        objectArray[20] = "u44&7yh!6g2%%4";
        objectArray[21] = "h^_/KfuK]nN:8o";
        objectArray[22] = "X,oV\u0012RE9m\u0017\u0017\u000e\b#";
        objectArray[23] = "\u0011yV;c\u0007\flTzf[Lt";
        objectArray[24] = "Wg?gr)\"G4hcfCI?cg<7";
        objectArray[25] = "_(\u0019\u0006Ix*\b\u0012\tX7K\u0006\u0019\u0002\\m?";
        objectArray[26] = "UT]}\u0003}HA_<\u0006!\u0005@";
        objectArray[27] = "Q0@c\t1Z?Q,u(U?W`K8";
        objectArray[28] = "w3[\u000bKFi;AD*Qw7N\u001e\u0016";
        objectArray[29] = "\u007f0\u0011\u0007k#t?\u0000H\n-\u007f4\u0004\u0012";
        objectArray[30] = "\u0007\u00126*Hcr2=%Y,\u0013<6.]vg";
        objectArray[31] = "\u0011Vbc+~dvil:1\u0005xbg>kq";
        objectArray[32] = "hPT0mBuEVqh\u001e>S";
        objectArray[33] = "\u0003XFV=\"\u0003XQ\n1-\u0019\u0013Q\u001418\u001eb\u0000Mi}";
        objectArray[34] = "z\u0000&\u001dZ%g\u0015$\\_y,:";
        objectArray[35] = "'-$#B\u0014:8&bGHpp";
        objectArray[36] = "l\u0003\b\u0014\u0018J\u0019#\u0003\u001b\t\u0005x-\b\u0010\r_\f";
        objectArray[37] = "d\u0005\u001az\u001a\u0002\u0011%\u0011u\u000bMp+\u001a~\u000f\u0017\u0004";
        objectArray[38] = "A\u007f\u0010+A\u007fJp\u0001d*}^s";
        objectArray[39] = "u\u0010T\u0016bvh\u0005VWg* >";
        objectArray[40] = "\u0005\f\n-9X\u000e\u0003\u001bbD@\u001d\u0004\u0012+";
        objectArray[41] = "2y~b?a/l|#:=g(";
        objectArray[42] = "\u001e\u0016C!\\\u0006k6H.MI\n8C%I\u0013~";
        objectArray[43] = "m/$\u00176\u001ep:&V3B8:";
        objectArray[44] = "\u001aD3@}#\u0007Q1\u0001x\u007fJV";
        objectArray[45] = "\r!B\u001a\u0014p\u00104@[\u0011,]&";
        objectArray[46] = "70/G\u0006\u000bB\u0010$H\u0017D#\u001e/C\u0013\u001eW";
        objectArray[47] = "dnSI\u001e&s4\u000fIq#k\u000f\u0004E\u0011ul~\u000eV\r%";
        objectArray[48] = "7 mM\u0001\u0002 z1Mn\r\\,=P\u0002]`\u007f8\u0015\u0007";
        objectArray[49] = "\u001d\"xRg\u0005\u0003%5]\u001bTz''\u0018f\u0016\u001af,[!iKht\u0005#P\u0011*6[\u001b";
        objectArray[50] = "\u0011b\nYI>]'\u0010\u001eu?/'\u001b\u001c\bqOf\u0010_O\u000e\u00106\u000b\u0016\u001f`F4\u0014Xu";
        objectArray[51] = "nR^$}-5X\r2\u001b#W\u0017E0q$>\u0012Smi";
        objectArray[52] = "|\u0015\tS\bnkOUSgkRt_JY!m\u0012\bS\n?";
        objectArray[53] = "G<V\\bC\f0UW]\n=,\u0000\u000e3\u0005Dg\f\r8";
        objectArray[54] = "vS\u0014x[`:F\u0010H\u0016^~\u0006N#\u0018&(XNq";
        objectArray[55] = "Zx<}Hn\u001awpx2*f8ckOl\u0006yh(\b\u0013Ww0v\n*\r5r(2";
        objectArray[56] = "b%=3o_\"*q6\u0015G3fl8yud'0f$\"o*18-\u001b5hsf\u0015";
        objectArray[57] = "\u0018\u0018@HaP\u000fB\u001cH\u000eTs\u0017\u0014\u001a5P\u001d\u0001K\u0015e";
        objectArray[58] = "8\u00104I\u0003t/JhIlq\u001fqcE\f'0\u0000iV\u0010w";
        objectArray[59] = "\u0016\u007f\u0015S{<\u0001%IS\u00149\u0014\u001eCZko\u001d\"\u0010_.j";
        objectArray[60] = "\u0003KE\u000eF\u001c\u0014\u0011\u0019\u000e)\u001d1*\u0001\u0002S^\u0017J@\t\u0010\u0019h\u001bNQN\u001bQA\f\u0013\u0010#";
        objectArray[61] = "%2\u001a\u0005\u0007eq{R\u0004:,L?\u0005\u0006Gh,~\u000eE\u0000\u0017}pV\u001b\u0002.'2\u0014E:";
        objectArray[62] = "a\u0005:X\u0005):\u000fiNc!X\u00007P\u001eg8A<\u0013Y\u0018iOdM[!3\r&\u0013c";
        objectArray[63] = "Kr\u0003\u0007@\bNd^\u001fx\u000f\u0015g\u0001\u0001/XK7XmH\u0010\u001a7\t\u0001F\u0005\nf";
        objectArray[64] = "F4A1]VI,\u0005$b\f;)]\"\r\u000bY&Ef\u0018";
        objectArray[65] = "\u0004QD\nsk\u0013\u000b\u0018\n\u001clo^\u0010X'k\u0001HOWw";
        objectArray[66] = "8\u0019gN9`/C;NVcS\u00163\u001cm`=\u0000l\u0013=";
        objectArray[67] = "UXt\u0014\b+\u0017C.F1y9=.\u001a\u0000,\u0014@n\u0015L)";
        objectArray[68] = "+b\u001a&\u001d\u0002iy@t$P]\u0007A*\u0014\u0000(?@x_\t";
        objectArray[69] = "0y<\u0007\u0017i'#`\u0007xl[ul\u001a\u00146g&i_\u0011";
        objectArray[70] = "]q],7*\u001fj\u0007~\u000e}f/^{?x\rmE!m";
        objectArray[71] = "\u000fdCQ$V\u0018>\u001fQKTdi\u0016S'\n\u0015c\u0005Ow";
        objectArray[72] = "U@\u0000\u000e/\bTH^REM0\u0015\u0013Z/\u0005\tM\u0018S4";
        objectArray[73] = "<Sq/N\u001a~H+}wH;6'o\u0019LkZ)z\t\u001d";
        objectArray[74] = "zu%vZ\u0019m/yv5\u001cl\u0014s\u007fJJq( z\u000fO";
        objectArray[75] = "Mtz}\u0011\u001dZ.&}~\u001b&y/\u007f\u0012AWs<cB";
        objectArray[76] = "<_S!yH \u0018\u00046\u0000\u0012@\\\u001dbrZ+@Z5e";
        objectArray[77] = "t<T'D-*2@9~k\u0012n\u0002~\u0019i+4@<GQ";
        objectArray[78] = "R\u0004_\u001c\\\rD[PLc\\<P\u0006\u0016Z\u001dU\u0013\u001d^^c\u0001V_N[[\u0000\u0004\u0014Gc";
        objectArray[79] = "V`G@f7\u0005e\u0002E\u00065;tVV{t[5]\u0015<\u000bB`[\\j1Dd\u0004N\u0006";
        objectArray[80] = "^\u0001+Pl\u001bWU\u007fTSU1W/\u000b5VC^{_1";
        objectArray[81] = "Bp\f:o\u0011\t|\u000f1PY8`O4hQHt\f=m";
        objectArray[82] = "s\fcJ^\rv\u001a>Rf\u0001!\beG\n3vE4\u001f^d|\u0005k\u001d\n\br\u0010{LfU|Ib\u0018_\u000f>\u000b< ";
        objectArray[83] = "2\u0011gl~\u00076\u0006lmG\bI\u00143w:G)U84}8x[`j\u007f\u0001\"\u0019\"4G";
        objectArray[84] = ":K{\u0000qi-\u0011'\u0000\u001egQD/R%i?Rp]u";
        objectArray[85] = "9e$\u0012;\u000e{~~@\u0002T\u0002\u007f,Y\u007f\u001ab>'\u001a8ekr3Z?\u0017?;{[\u0002";
        objectArray[86] = "\u0005!F\u0016('\u001e,OCSxdqNG>,\u0016tS\u00037F\u0005!F\u0016('\u001e,OCS";
        objectArray[87] = "DDD\u0017.\u0005\u0006_\u001eE\u0017W\u007f^L\\j\u0011\u001f\u001fG\u001f-nA\u001b]\u0019+^\r^G^\u0017";
        objectArray[88] = "u^au\u0015\n}Kbqs\u001dzHmy\t\nQVv^\u000e\u0003s1s\u007f\u001c\u0004sZ{|\u0003V\u0017Rww\u0010\u0003|ZthBg";
        objectArray[89] = "6!w$9\u0016-,~qBFWoa5?\b7.jvxw6!w$9\u0016-,~qB";
        objectArray[90] = "JR'B(\u0012\u0011XtTN\u001csW*J3\\\u0013\u0016!\tt#HAu\t0J\u000bZ=\rN";
        objectArray[91] = "\t\u0003d\u0012cg\u001eY8\u0012\fb$b1\u001f<c]\f'@33";
        objectArray[92] = "wts4?A5}duT\u0015\tgs)$C`%z>e";
        Object[] objectArray2 = objectArray;
        objectArray[93] = "H5h7^g\u0013?;!8gq0e?E)\u0011qn|\u0002V@\u007f6\"\u0000o\u001a=t|8";
    }

    private static Class f(long l, long l2) {
        Object object;
        Class<?> clazz;
        block2: {
            clazz = null;
            int n = 5K.e(l, l2);
            object = i[n];
            try {
                if (!(object instanceof String)) break block2;
                5K.i[n] = clazz = Class.forName(j[n]);
            }
            catch (Exception exception) {
                throw new RuntimeException(exception.toString());
            }
        }
        clazz = (Class<?>)object;
        return clazz;
    }

    private static Field c(Class clazz, String string, Class clazz2) {
        for (Field field : clazz.getDeclaredFields()) {
            if (!field.getName().equals(string) || field.getType() != clazz2) continue;
            return field;
        }
        return null;
    }

    private static Field d(Class clazz, String string, Class clazz2) {
        Field field = 5K.c(clazz, string, clazz2);
        if (field != null) {
            return field;
        }
        Class<?>[] classArray = clazz.getInterfaces();
        if (classArray != null) {
            for (int i = 0; i < classArray.length; ++i) {
                field = 5K.d(classArray[i], string, clazz2);
                if (field == null) continue;
                return field;
            }
        }
        return null;
    }

    private static Field g(long l, long l2) {
        int n = 5K.e(l, l2);
        Object object = i[n];
        if (object instanceof String) {
            String string = j[n];
            int n2 = string.indexOf(8);
            Class clazz = 5K.f(Long.parseLong(string.substring(0, n2), 36), 0L);
            int n3 = string.indexOf(8, ++n2);
            String string2 = string.substring(n2, n3);
            Class clazz2 = 5K.f(Long.parseLong(string.substring(++n3), 36), 0L);
            Class clazz3 = clazz;
            while (true) {
                Field field;
                if ((field = 5K.c(clazz3, string2, clazz2)) != null) {
                    5K.i[n] = field;
                    return field;
                }
                Class<?>[] classArray = clazz3.getInterfaces();
                if (classArray != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        field = 5K.d(classArray[i], string2, clazz2);
                        if (field == null) continue;
                        5K.i[n] = field;
                        return field;
                    }
                }
                if (clazz3.getName().equals("java.lang.Object")) break;
                if ((clazz3 = clazz3.getSuperclass()) != null) continue;
                clazz3 = 5K.f(2100204423952893L, 0L);
            }
            StringBuffer stringBuffer = new StringBuffer();
            stringBuffer.append("NoSuchFieldException in ").append(clazz.getName()).append(' ').append(clazz2.getName()).append(' ').append(string2);
            throw new RuntimeException(stringBuffer.toString());
        }
        return (Field)object;
    }

    private static Method c(Class clazz, String string, Class clazz2, int n, Class[] classArray) {
        block0: for (Method method : clazz.getDeclaredMethods()) {
            Class<?>[] classArray2;
            if (!method.getName().equals(string) || method.getReturnType() != clazz2 || (classArray2 = method.getParameterTypes()).length != n) continue;
            for (int i = 0; i < n; ++i) {
                if (classArray2[i] != classArray[i]) continue block0;
            }
            return method;
        }
        return null;
    }

    private static Method d(Class clazz, String string, Class clazz2, int n, Class[] classArray) {
        Method method = 5K.c(clazz, string, clazz2, n, classArray);
        if (method != null) {
            return method;
        }
        Class<?>[] classArray2 = clazz.getInterfaces();
        if (classArray2 != null) {
            for (int i = 0; i < classArray2.length; ++i) {
                method = 5K.d(classArray2[i], string, clazz2, n, classArray);
                if (method == null) continue;
                return method;
            }
        }
        return null;
    }

    private static Method h(long l, long l2) {
        int n = 5K.e(l, l2);
        Object object = i[n];
        if (object instanceof String) {
            Class<?>[] classArray;
            Class clazz;
            Class clazz2;
            Class[] classArray2;
            int n2;
            String string;
            Class clazz3;
            block10: {
                String string2 = j[n];
                int n3 = string2.indexOf(8);
                clazz3 = 5K.f(Long.parseLong(string2.substring(0, n3), 36), 0L);
                int n4 = string2.indexOf(8, ++n3);
                string = string2.substring(n3, n4);
                int n5 = -1;
                int n6 = n4;
                do {
                    ++n5;
                    ++n6;
                } while ((n6 = string2.indexOf(8, n6)) > -1);
                n2 = n5 - 1;
                classArray2 = new Class[n2];
                clazz2 = null;
                n6 = n4 + 1;
                for (int i = 0; i < n5; ++i) {
                    int n7 = string2.indexOf(8, n6);
                    clazz2 = 5K.f(Long.parseLong(string2.substring(n6, n7), 36), 0L);
                    if (i < n2) {
                        classArray2[i] = clazz2;
                    }
                    n6 = n7 + 1;
                }
                clazz = clazz3;
                do {
                    if ((classArray = 5K.c(clazz, string, clazz2, n2, classArray2)) != null) {
                        5K.i[n] = classArray;
                        return classArray;
                    }
                    if (clazz.getName().equals("java.lang.Object")) break block10;
                } while ((clazz = clazz.getSuperclass()) != null);
                clazz = 5K.f(2100204423952893L, 0L);
            }
            clazz = clazz3;
            while (true) {
                if ((classArray = clazz.getInterfaces()) != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        Method method = 5K.d(classArray[i], string, clazz2, n2, classArray2);
                        if (method == null) continue;
                        5K.i[n] = method;
                        return method;
                    }
                }
                if (clazz.getName().equals("java.lang.Object")) break;
                if ((clazz = clazz.getSuperclass()) != null) continue;
                clazz = 5K.f(2100204423952893L, 0L);
            }
            StringBuffer stringBuffer = new StringBuffer();
            stringBuffer.append("NoSuchMethodException in ").append(clazz3.getName()).append(' ').append(clazz2.getName()).append(' ').append(string).append('(');
            int n8 = 0;
            while (n8 < n2) {
                stringBuffer.append(classArray2[n8].getName());
                if (++n8 >= n2) continue;
                stringBuffer.append(", ");
            }
            stringBuffer.append(')');
            throw new RuntimeException(stringBuffer.toString());
        }
        return (Method)object;
    }

    private static MethodHandle b(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, MethodType methodType, long l, long l2) {
        char c = string.charAt(0);
        MethodHandle methodHandle = null;
        Field field = null;
        Method method = null;
        try {
            if (c == '\u00c6' || c == '\u00e7' || c == '\u00de' || c == '\u00ec') {
                field = 5K.g(l, l2);
                Class<?> clazz = field.getDeclaringClass();
                String string2 = field.getName();
                Class<?> clazz2 = field.getType();
                methodHandle = c == '\u00c6' ? lookup.findGetter(clazz, string2, clazz2) : (c == '\u00e7' ? lookup.findSetter(clazz, string2, clazz2) : (c == '\u00de' ? lookup.findStaticGetter(clazz, string2, clazz2) : lookup.findStaticSetter(clazz, string2, clazz2)));
            } else {
                method = 5K.h(l, l2);
                Class<?> clazz = method.getDeclaringClass();
                String string3 = method.getName();
                MethodType methodType2 = MethodType.methodType(method.getReturnType(), method.getParameterTypes());
                methodHandle = c == '\u00fb' ? lookup.findVirtual(clazz, string3, methodType2) : (c == '\u00f1' ? lookup.findStatic(clazz, string3, methodType2) : lookup.findSpecial(clazz, string3, methodType2, clazz));
            }
            return MethodHandles.dropArguments(methodHandle, methodType.parameterCount() - 2, new Class[]{Long.TYPE, Long.TYPE});
        }
        catch (Exception exception) {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append(exception.getClass().getName()).append(" : ").append(field != null ? field.toString() : (method != null ? method.toString() : " null ")).append(" : ").append(exception.toString());
            throw new RuntimeException(stringBuilder.toString());
        }
    }

    private static Object b(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, MethodType methodType, Object[] objectArray) {
        int n = objectArray.length - 2;
        long l = (Long)objectArray[n];
        long l2 = (Long)objectArray[++n];
        MethodHandle methodHandle = 5K.b(lookup, mutableCallSite, string, methodType, l, l2);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(methodHandle, methodType));
        return methodHandle.asSpreader(Object[].class, objectArray.length).invoke(objectArray);
    }

    private static CallSite c(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        try {
            mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(cfr_ldc_1().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string, methodType), methodType));
        }
        catch (Exception exception) {
            throw new RuntimeException("dev/krypton/5K" + " : " + string + " : " + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle cfr_ldc_0() {
        try {
            return MethodHandles.lookup().findStatic(5K.class, "a", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)I", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle cfr_ldc_1() {
        try {
            return MethodHandles.lookup().findStatic(5K.class, "b", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;[Ljava/lang/Object;)Ljava/lang/Object;", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }
}

