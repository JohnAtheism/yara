/*
 * Decompiled with CFR 0.152.
 */
package dev.krypton;

import a.b804821ee8d998c32.a;
import dev.krypton.3N;
import dev.krypton.3T;
import dev.krypton.4a;
import dev.krypton.4b;
import dev.krypton.4j;
import dev.krypton.5u;
import dev.krypton.Constants;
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

/*
 * Illegal identifiers - consider using --renameillegalidents true
 * Uses jvm11+ dynamic constants - pseudocode provided - see https://www.benf.org/other/cfr/dynamic-constants.html
 */
public class 54
extends 5u {
    private static final 3N 4;
    private 4j 8;
    private static final long b;
    private static final String[] c;
    private static final String[] d;
    private static final Map e;
    private static final long i;
    private static final long[] j;
    private static final Long[] k;
    private static final Map o;
    private static final Object[] p;
    private static final String[] q;
    private static transient /* synthetic */ String eilbrzpcqU = "LW+1JyYu6mHVMTAY5UwneZMFiBc3gyeJo7/AqXBycJU=";

    public 54(long l) {
        long l2 = ((l = b ^ l) ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 54.class, 21922))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 54.class, 21923));
        super(l2);
    }

    @Override
    public native void 0(Object[] var1);

    @Override
    public native void 4();

    @Override
    public native void 3();

    /*
     * Loose catch block
     */
    @3T
    public void 7(4a a2) {
        long l;
        long l2 = l = b ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 54.class, 21924));
        long l3 = (l2 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 54.class, 21925))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 54.class, 21926));
        long l4 = (l2 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 54.class, 21927))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 54.class, 21928));
        long l5 = (l2 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 54.class, 21929))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 54.class, 21930));
        long l6 = (l2 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 54.class, 21931))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 54.class, 21932));
        boolean bl = 4b.4();
        try {
            54 v1;
            block10: {
                block11: {
                    block9: {
                        block8: {
                            v1 = this;
                            if (!bl) break block8;
                            try {
                                block12: {
                                    if (54.e("\u00d8", (Object)54.e("\u00d8", (Object)v1, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 54.class, 21933)), (long)l), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 54.class, 21934)), (long)l) == null) break block9;
                                    break block12;
                                    catch (Exception exception) {
                                        throw 54.a(exception);
                                    }
                                }
                                v1 = this;
                            }
                            catch (Exception exception) {
                                throw 54.a(exception);
                            }
                        }
                        try {
                            if (!bl) break block10;
                            if (54.e("\u00d8", (Object)54.e("\u00d8", (Object)v1, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 54.class, 21935)), (long)l), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 54.class, 21936)), (long)l) != null) break block11;
                        }
                        catch (Exception exception) {
                            throw 54.a(exception);
                        }
                    }
                    Object[] objectArray = new Object[2];
                    objectArray[1] = 54.a("z", (int)( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 54.class, 2433)), (long)(( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 54.class, 21938)) ^ l));
                    objectArray[0] = l4;
                    54.e("O", (Object)54.e("h", (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 54.class, 21937)), (long)l), (Object)objectArray, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 54.class, 21939)), (long)l);
                    Object[] objectArray2 = new Object[2];
                    objectArray2[1] = l5;
                    objectArray2[0] = 54.a("z", (int)( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 54.class, 2434)), (long)(( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 54.class, 21941)) ^ l));
                    54.e("O", (Object)54.e("h", (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 54.class, 21940)), (long)l), (Object)objectArray2, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 54.class, 21942)), (long)l);
                    Object[] objectArray3 = new Object[2];
                    objectArray3[1] = l3;
                    objectArray3[0] = 54.e("h", (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 54.class, 21943)), (long)l);
                    54.e("\u00ba", (Object)objectArray3, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 54.class, 21944)), (long)l);
                    return;
                }
                v1 = this;
            }
            Object[] objectArray = new Object[1];
            objectArray[0] = l6;
            CallSite callSite = 54.e("O", (Object)v1, (Object)objectArray, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 54.class, 21945)), (long)l);
            Object[] objectArray4 = new Object[2];
            objectArray4[1] = callSite;
            objectArray4[0] = l4;
            54.e("O", (Object)54.e("h", (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 54.class, 21946)), (long)l), (Object)objectArray4, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 54.class, 21947)), (long)l);
            Object[] objectArray5 = new Object[2];
            objectArray5[1] = l3;
            objectArray5[0] = 54.e("h", (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 54.class, 21948)), (long)l);
            54.e("\u00ba", (Object)objectArray5, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 54.class, 21949)), (long)l);
        }
        catch (Exception exception) {
            // empty catch block
        }
    }

    private String 6(Object[] objectArray) {
        return "KRYPTON+";
    }

    /*
     * Unable to fully structure code
     */
    static {
        block18: {
            block17: {
                block19: {
                    block16: {
                        block15: {
                            a.init(54.class, 164);
                            54.b = dev.krypton.d.a(3624391065387851888L, -5723999022256884503L, MethodHandles.lookup().lookupClass()).a(228453016384518L);
                            54.p = new Object[63];
                            54.q = new String[63];
                            54.b();
                            54.e = new HashMap<K, V>(13);
                            var16 = 54.b ^ 74025241344692L;
                            var18_1 = Cipher.getInstance("DES/CBC/PKCS5Padding");
                            v0 = SecretKeyFactory.getInstance("DES");
                            v1 = new byte[8];
                            v2 = v1;
                            v1[0] = (byte)(var16 >>> 56);
                            for (var19_2 = 1; var19_2 < 8; ++var19_2) {
                                v2 = v2;
                                v2[var19_2] = (byte)(var16 << var19_2 * 8 >>> 56);
                            }
                            var18_1.init(2, (Key)v0.generateSecret(new DESKeySpec(v2)), new IvParameterSpec(new byte[8]));
                            var25_3 = new String[11];
                            var23_4 = 0;
                            var22_5 = "9R\u0097/\u00d8ab\u0085\u0095]\u00b8\u0010mqN\u00fa\u00d3\u009eG\u00bc\u0000aiO\u0098\u00fc\u00f1\u007f\u00dfA]\u00fb:\u00bd\u00ebr_\u00fc\u00b1\u0094(\u00b0\u0000\u0089\u0019\u00a6wK`\u00c4\u0013mi\u00e0)e\u0006\u009e\u000e\u00c3\u008b\u0086\u0090\u009d\u00b0\u00c4M\u00e3\u00b9\u00ba-\u00c1\u00eb\u00aa\u009aZ\u0010\u00f3Y?~\u0010 ,\u00f0\u009fb\b\u00efW\u0012\u00c3N\u008dz\u00be.? vYJI\u00f2\u009b\u0012\u00c6\u00f9\u00f7\"\u0093\u00e2\fN\u00c1\u0090\u0003\u00aa\u00fe3\u008bV\u00af}N?\u00b9\u00d0\u00ce\rz8\u0088\u0086\u009f\u0088\u0019\u00f7\u0012\u00eb\u00b5#\u0091\u0081\u00c6\u0083@1\b\u008d\u00de\u00d3\u00d3\u0000TA\u00f5\u00f6\u00c6yU\u0095g\u00e4\u008d2\u00b1I\u00bb\u00ec\u0004\u00ac\u00b3\u00c7k%\u00076$VK\u0012!\u00cd?$\u00b6\u0083@\u009eEL\u0085\tXV\u00c1\u0013\u00b2\nT\u00e1N+\u000b\u000b\u00ee\u00f96\u00d4\u00b4\u00a2!=\u00e9\u00b7DE)\u0003 \u00cbsD\u0013\u00eb\u0003\u00af\u00fa\u00e18\u00a5j\u0085\u00d5\u0084N\u00ec\u00ad\u00f1\u00d9\u000e*\u00d0<F [\u00be\u00e6\u0013\u0011\u00a58>\u00ae\u00e2?\u00d1B\u0086\u0098\u00e14\u00bf^\u00c5\u0089\u00d8u\u00b0#\u0004\u00f9\u00df^\u0016\u00c2\u00af\u00b6\u000b\u00ba'\u0090~\u00c4\u0019\u00d1\u0004\u00be\u00ee\u00ecK\u00bb\u00e3\u00cb\u00c2\u008bQ\u00d6-'\u0003=\u00ab\u00af\u0019]4\u0012(\u00f3\u00c6\u00cb\u00ceL\u00b4N\u0085pL\u00f0\u0080\u00e4u3\"iL\u00cb\u009c\u00f7\u00a5\u00cf\u00a5\u00d1$\u00ba\u00c1t\u00cc\u00f8\u00ee\u00f8\u0094\u00f9\u0012\u0093\u00bd\u00af\u0082\u0018\u009f!\u00aa\u008a[<\u00d3`\u00ac\u0098}\u00ed\u0019\u00a3\u008es\u00d6b\u00c9\u0083Y\u00e3\u00dd\u001c";
                            var24_6 = "9R\u0097/\u00d8ab\u0085\u0095]\u00b8\u0010mqN\u00fa\u00d3\u009eG\u00bc\u0000aiO\u0098\u00fc\u00f1\u007f\u00dfA]\u00fb:\u00bd\u00ebr_\u00fc\u00b1\u0094(\u00b0\u0000\u0089\u0019\u00a6wK`\u00c4\u0013mi\u00e0)e\u0006\u009e\u000e\u00c3\u008b\u0086\u0090\u009d\u00b0\u00c4M\u00e3\u00b9\u00ba-\u00c1\u00eb\u00aa\u009aZ\u0010\u00f3Y?~\u0010 ,\u00f0\u009fb\b\u00efW\u0012\u00c3N\u008dz\u00be.? vYJI\u00f2\u009b\u0012\u00c6\u00f9\u00f7\"\u0093\u00e2\fN\u00c1\u0090\u0003\u00aa\u00fe3\u008bV\u00af}N?\u00b9\u00d0\u00ce\rz8\u0088\u0086\u009f\u0088\u0019\u00f7\u0012\u00eb\u00b5#\u0091\u0081\u00c6\u0083@1\b\u008d\u00de\u00d3\u00d3\u0000TA\u00f5\u00f6\u00c6yU\u0095g\u00e4\u008d2\u00b1I\u00bb\u00ec\u0004\u00ac\u00b3\u00c7k%\u00076$VK\u0012!\u00cd?$\u00b6\u0083@\u009eEL\u0085\tXV\u00c1\u0013\u00b2\nT\u00e1N+\u000b\u000b\u00ee\u00f96\u00d4\u00b4\u00a2!=\u00e9\u00b7DE)\u0003 \u00cbsD\u0013\u00eb\u0003\u00af\u00fa\u00e18\u00a5j\u0085\u00d5\u0084N\u00ec\u00ad\u00f1\u00d9\u000e*\u00d0<F [\u00be\u00e6\u0013\u0011\u00a58>\u00ae\u00e2?\u00d1B\u0086\u0098\u00e14\u00bf^\u00c5\u0089\u00d8u\u00b0#\u0004\u00f9\u00df^\u0016\u00c2\u00af\u00b6\u000b\u00ba'\u0090~\u00c4\u0019\u00d1\u0004\u00be\u00ee\u00ecK\u00bb\u00e3\u00cb\u00c2\u008bQ\u00d6-'\u0003=\u00ab\u00af\u0019]4\u0012(\u00f3\u00c6\u00cb\u00ceL\u00b4N\u0085pL\u00f0\u0080\u00e4u3\"iL\u00cb\u009c\u00f7\u00a5\u00cf\u00a5\u00d1$\u00ba\u00c1t\u00cc\u00f8\u00ee\u00f8\u0094\u00f9\u0012\u0093\u00bd\u00af\u0082\u0018\u009f!\u00aa\u008a[<\u00d3`\u00ac\u0098}\u00ed\u0019\u00a3\u008es\u00d6b\u00c9\u0083Y\u00e3\u00dd\u001c".length();
                            var21_7 = 40;
                            var20_8 = -1;
lbl24:
                            // 2 sources

                            while (true) {
                                v3 = ++var20_8;
                                v4 = var22_5.substring(v3, v3 + var21_7);
                                v5 = -1;
                                break block15;
                                break;
                            }
lbl29:
                            // 1 sources

                            while (true) {
                                var25_3[var23_4++] = 54.a(var26_9).intern();
                                if ((var20_8 += var21_7) < var24_6) {
                                    var21_7 = var22_5.charAt(var20_8);
                                    ** continue;
                                }
                                var22_5 = "\rf\u0095n\u00fc\u008dA\u00fa\"G\u0084U~\u0095\u00ceE\u0010\u00d3\u00e3\u00da\u00c0\u00c6\u00e1\u00d0X\u00d9\u001e\u00e6\u00b2\u00b7\u00c6\u00c4\u00cc";
                                var24_6 = "\rf\u0095n\u00fc\u008dA\u00fa\"G\u0084U~\u0095\u00ceE\u0010\u00d3\u00e3\u00da\u00c0\u00c6\u00e1\u00d0X\u00d9\u001e\u00e6\u00b2\u00b7\u00c6\u00c4\u00cc".length();
                                var21_7 = 16;
                                var20_8 = -1;
lbl38:
                                // 2 sources

                                while (true) {
                                    v6 = ++var20_8;
                                    v4 = var22_5.substring(v6, v6 + var21_7);
                                    v5 = 0;
                                    break block15;
                                    break;
                                }
                                break;
                            }
lbl43:
                            // 1 sources

                            while (true) {
                                var25_3[var23_4++] = 54.a(var26_9).intern();
                                if ((var20_8 += var21_7) < var24_6) {
                                    var21_7 = var22_5.charAt(var20_8);
                                    ** continue;
                                }
                                break block16;
                                break;
                            }
                        }
                        var26_9 = var18_1.doFinal(v4.getBytes("ISO-8859-1"));
                        switch (v5) {
                            default: {
                                ** continue;
                            }
                            ** case 0:
lbl55:
                            // 1 sources

                            ** continue;
                        }
                    }
                    54.c = var25_3;
                    54.d = new String[11];
                    var11_10 = Cipher.getInstance("DES/CBC/NoPadding");
                    v7 = SecretKeyFactory.getInstance("DES");
                    v8 = new byte[8];
                    v9 = v8;
                    v8[0] = (byte)(var16 >>> 56);
                    for (var12_11 = 1; var12_11 < 8; ++var12_11) {
                        v9 = v9;
                        v9[var12_11] = (byte)(var16 << var12_11 * 8 >>> 56);
                    }
                    break block19;
lbl69:
                    // 1 sources

                    while (true) {
                        continue;
                        break;
                    }
                }
                var11_10.init(2, (Key)v7.generateSecret(new DESKeySpec(v9)), new IvParameterSpec(new byte[8]));
                var13_12 = 5347689840493343957L;
                var15_13 = var11_10.doFinal(new byte[]{(byte)(var13_12 >>> 56), (byte)(var13_12 >>> 48), (byte)(var13_12 >>> 40), (byte)(var13_12 >>> 32), (byte)(var13_12 >>> 24), (byte)(var13_12 >>> 16), (byte)(var13_12 >>> 8), (byte)var13_12});
                ** while (true)
                54.i = ((long)var15_13[0] & 255L) << 56 | ((long)var15_13[1] & 255L) << 48 | ((long)var15_13[2] & 255L) << 40 | ((long)var15_13[3] & 255L) << 32 | ((long)var15_13[4] & 255L) << 24 | ((long)var15_13[5] & 255L) << 16 | ((long)var15_13[6] & 255L) << 8 | (long)var15_13[7] & 255L;
                54.o = new HashMap<K, V>(13);
                var0_14 = Cipher.getInstance("DES/CBC/NoPadding");
                v10 = SecretKeyFactory.getInstance("DES");
                v11 = new byte[8];
                v12 = v11;
                v11[0] = (byte)(var16 >>> 56);
                for (var1_15 = 1; var1_15 < 8; ++var1_15) {
                    v12 = v12;
                    v12[var1_15] = (byte)(var16 << var1_15 * 8 >>> 56);
                }
                var0_14.init(2, (Key)v10.generateSecret(new DESKeySpec(v12)), new IvParameterSpec(new byte[8]));
                var6_16 = new long[2];
                var3_17 = 0;
                var4_18 = "\u0089\u00ab\u0080\u00d2\u00d3\u0089\u00f8|\u008eOs\u0002\u001e@\u0006\u0006";
                var5_19 = "\u0089\u00ab\u0080\u00d2\u00d3\u0089\u00f8|\u008eOs\u0002\u001e@\u0006\u0006".length();
                var2_20 = 0;
                while (true) {
                    break block17;
                    break;
                }
lbl98:
                // 1 sources

                while (true) {
                    var6_16[v13] = ((long)var10_23[0] & 255L) << 56 | ((long)var10_23[1] & 255L) << 48 | ((long)var10_23[2] & 255L) << 40 | ((long)var10_23[3] & 255L) << 32 | ((long)var10_23[4] & 255L) << 24 | ((long)var10_23[5] & 255L) << 16 | ((long)var10_23[6] & 255L) << 8 | (long)var10_23[7] & 255L;
                    if (var2_20 < var5_19) ** continue;
                    break block18;
                    break;
                }
            }
            var7_21 = var4_18.substring(var2_20, var2_20 += 8).getBytes("ISO-8859-1");
            v13 = var3_17++;
            var8_22 = ((long)var7_21[0] & 255L) << 56 | ((long)var7_21[1] & 255L) << 48 | ((long)var7_21[2] & 255L) << 40 | ((long)var7_21[3] & 255L) << 32 | ((long)var7_21[4] & 255L) << 24 | ((long)var7_21[5] & 255L) << 16 | ((long)var7_21[6] & 255L) << 8 | (long)var7_21[7] & 255L;
            var10_23 = var0_14.doFinal(new byte[]{(byte)(var8_22 >>> 56), (byte)(var8_22 >>> 48), (byte)(var8_22 >>> 40), (byte)(var8_22 >>> 32), (byte)(var8_22 >>> 24), (byte)(var8_22 >>> 16), (byte)(var8_22 >>> 8), (byte)var8_22});
            ** while (true)
        }
        54.j = var6_16;
        54.k = new Long[2];
        54.4 = new 3N();
    }

    private static Exception a(Exception exception) {
        return exception;
    }

    private static String a(byte[] byArray) {
        int n = 0;
        int n2 = byArray.length;
        char[] cArray = new char[n2];
        for (int i = 0; i < n2; ++i) {
            char c;
            int n3 = ( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 54.class, 2437)) & byArray[i];
            if (n3 < 192) {
                cArray[n++] = (char)n3;
                continue;
            }
            if (n3 < 224) {
                c = (char)((char)(n3 & 0x1F) << 6);
                n3 = byArray[++i];
                c = (char)(c | (char)(n3 & 0x3F));
                cArray[n++] = c;
                continue;
            }
            if (i >= n2 - 2) continue;
            c = (char)((char)(n3 & 0xF) << 12);
            n3 = byArray[++i];
            c = (char)(c | (char)(n3 & 0x3F) << 6);
            n3 = byArray[++i];
            c = (char)(c | (char)(n3 & 0x3F));
            cArray[n++] = c;
        }
        return new String(cArray, 0, n);
    }

    private static String a(int n, long l) {
        int n2 = n ^ (int)(l & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 54.class, 21965))) ^ ( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 54.class, 2438));
        if (d[n2] == null) {
            Object[] objectArray;
            try {
                Long l2 = Thread.currentThread().threadId();
                objectArray = (Object[])e.get(l2);
                if (objectArray == null) {
                    objectArray = new Object[]{Cipher.getInstance( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 54.class, 12791)), SecretKeyFactory.getInstance( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 54.class, 12792)), new IvParameterSpec(new byte[8])};
                    e.put(l2, objectArray);
                }
            }
            catch (Exception exception) {
                throw new RuntimeException( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 54.class, 12793), exception);
            }
            byte[] byArray = new byte[8];
            byArray[0] = (byte)(l >>> 56);
            for (int i = 1; i < 8; ++i) {
                byArray[i] = (byte)(l << i * 8 >>> 56);
            }
            DESKeySpec dESKeySpec = new DESKeySpec(byArray);
            SecretKey secretKey = ((SecretKeyFactory)objectArray[1]).generateSecret(dESKeySpec);
            ((Cipher)objectArray[0]).init(2, (Key)secretKey, (IvParameterSpec)objectArray[2]);
            byte[] byArray2 = c[n2].getBytes( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 54.class, 12794));
            54.d[n2] = 54.a(((Cipher)objectArray[0]).doFinal(byArray2));
        }
        return d[n2];
    }

    private static Object a(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, Object[] objectArray) {
        int n = (Integer)objectArray[0];
        long l = (Long)objectArray[1];
        String string2 = 54.a(n, l);
        MethodHandle methodHandle = MethodHandles.constant(String.class, string2);
        mutableCallSite.setTarget(MethodHandles.dropArguments(methodHandle, 0, new Class[]{Integer.TYPE, Long.TYPE}));
        return string2;
    }

    private static CallSite a(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        try {
            mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(cfr_ldc_0().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string), methodType));
        }
        catch (Exception exception) {
            throw new RuntimeException(( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 54.class, 12795)) + ( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 54.class, 12796)) + string + ( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 54.class, 12797)) + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    private static long c(int n, long l) {
        int n2 = n ^ (int)(l & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 54.class, 21966))) ^ ( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 54.class, 2439));
        if (k[n2] == null) {
            byte[] byArray;
            byte[] byArray2 = new byte[]{(byte)(l >>> 56), (byte)(l >>> 48), (byte)(l >>> 40), (byte)(l >>> 32), (byte)(l >>> 24), (byte)(l >>> 16), (byte)(l >>> 8), (byte)l};
            long l2 = j[n2];
            byte[] byArray3 = new byte[]{(byte)(l2 >>> 56), (byte)(l2 >>> 48), (byte)(l2 >>> 40), (byte)(l2 >>> 32), (byte)(l2 >>> 24), (byte)(l2 >>> 16), (byte)(l2 >>> 8), (byte)l2};
            Long l3 = Thread.currentThread().threadId();
            Object[] objectArray = (Object[])o.get(l3);
            try {
                if (objectArray == null) {
                    objectArray = new Object[]{Cipher.getInstance( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 54.class, 12798)), SecretKeyFactory.getInstance( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 54.class, 12799)), new IvParameterSpec(new byte[8])};
                    o.put(l3, objectArray);
                }
                DESKeySpec dESKeySpec = new DESKeySpec(byArray2);
                SecretKey secretKey = ((SecretKeyFactory)objectArray[1]).generateSecret(dESKeySpec);
                Cipher cipher = (Cipher)objectArray[0];
                cipher.init(2, (Key)secretKey, (IvParameterSpec)objectArray[2]);
                byArray = cipher.doFinal(byArray3);
            }
            catch (Exception exception) {
                throw new RuntimeException( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 54.class, 12800), exception);
            }
            long l4 = ((long)byArray[0] & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 54.class, 21967))) << 56 | ((long)byArray[1] & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 54.class, 21968))) << 48 | ((long)byArray[2] & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 54.class, 21969))) << 40 | ((long)byArray[3] & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 54.class, 21970))) << 32 | ((long)byArray[4] & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 54.class, 21971))) << 24 | ((long)byArray[5] & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 54.class, 21972))) << 16 | ((long)byArray[6] & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 54.class, 21973))) << 8 | (long)byArray[7] & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 54.class, 21974));
            54.k[n2] = l4;
        }
        return k[n2];
    }

    private static long c(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, Object[] objectArray) {
        int n = (Integer)objectArray[0];
        long l = (Long)objectArray[1];
        long l2 = 54.c(n, l);
        MethodHandle methodHandle = MethodHandles.constant(Long.TYPE, l2);
        mutableCallSite.setTarget(MethodHandles.dropArguments(methodHandle, 0, new Class[]{Integer.TYPE, Long.TYPE}));
        return l2;
    }

    private static CallSite c(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        try {
            mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(cfr_ldc_1().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string), methodType));
        }
        catch (Exception exception) {
            throw new RuntimeException(( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 54.class, 12801)) + ( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 54.class, 12802)) + string + ( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 54.class, 12803)) + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    private static int e(long l, long l2) {
        int n;
        int n2;
        int n3 = (int)((l ^= l2 << 48 | l2) >>> 46);
        if (q[n3] != null) {
            return n3;
        }
        Object object = p[n3];
        if (!(object instanceof String)) {
            return n3;
        }
        int n4 = 0;
        n4 = switch ((int)(l >>> 42 & 0x3FL)) {
            case 0 -> 31;
            case 1 -> 13;
            case 2 -> 59;
            case 3 -> 49;
            case 4 -> 12;
            case 5 -> 53;
            case 6 -> 55;
            case 7 -> 62;
            case 8 -> 36;
            case 9 -> 24;
            case 10 -> 26;
            case 11 -> 33;
            case 12 -> 34;
            case 13 -> 41;
            case 14 -> 4;
            case 15 -> 27;
            case 16 -> 50;
            case 17 -> 23;
            case 18 -> 37;
            case 19 -> 21;
            case 20 -> 60;
            case 21 -> 38;
            case 22 -> 11;
            case 23 -> 0;
            case 24 -> 51;
            case 25 -> 54;
            case 26 -> 42;
            case 27 -> 8;
            case 28 -> 43;
            case 29 -> 29;
            case 30 -> 16;
            case 31 -> 45;
            case 32 -> 46;
            case 33 -> 63;
            case 34 -> 20;
            case 35 -> 14;
            case 36 -> 1;
            case 37 -> 10;
            case 38 -> 32;
            case 39 -> 18;
            case 40 -> 19;
            case 41 -> 35;
            case 42 -> 61;
            case 43 -> 56;
            case 44 -> 6;
            case 45 -> 22;
            case 46 -> 30;
            case 47 -> 57;
            case 48 -> 48;
            case 49 -> 39;
            case 50 -> 28;
            case 51 -> 58;
            case 52 -> 17;
            case 53 -> 7;
            case 54 -> 40;
            case 55 -> 3;
            case 56 -> 44;
            case 57 -> 25;
            case 58 -> 15;
            case 59 -> 5;
            case 60 -> 9;
            case 61 -> 47;
            case 62 -> 2;
            default -> 52;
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
        54.q[n3] = new String(cArray);
        return n3;
    }

    private static void b() {
        Object[] objectArray = p;
        p[0] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 54.class, 12804);
        objectArray[1] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 54.class, 12805);
        objectArray[2] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 54.class, 12806);
        objectArray[3] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 54.class, 12807);
        objectArray[4] = Void.TYPE;
        54.q[4] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 54.class, 12808);
        objectArray[5] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 54.class, 12809);
        objectArray[6] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 54.class, 12810);
        objectArray[7] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 54.class, 12811);
        objectArray[8] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 54.class, 12812);
        objectArray[9] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 54.class, 12813);
        objectArray[10] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 54.class, 12814);
        objectArray[11] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 54.class, 12815);
        objectArray[12] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 54.class, 12816);
        objectArray[13] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 54.class, 12817);
        objectArray[14] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 54.class, 12818);
        objectArray[15] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 54.class, 12819);
        objectArray[16] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 54.class, 12820);
        objectArray[17] = Long.TYPE;
        54.q[17] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 54.class, 12821);
        objectArray[18] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 54.class, 12822);
        objectArray[19] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 54.class, 12823);
        objectArray[20] = Boolean.TYPE;
        54.q[20] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 54.class, 12824);
        objectArray[21] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 54.class, 12825);
        objectArray[22] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 54.class, 12826);
        objectArray[23] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 54.class, 12827);
        objectArray[24] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 54.class, 12828);
        objectArray[25] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 54.class, 12829);
        objectArray[26] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 54.class, 12830);
        objectArray[27] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 54.class, 12831);
        objectArray[28] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 54.class, 12832);
        objectArray[29] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 54.class, 12833);
        objectArray[30] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 54.class, 12834);
        objectArray[31] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 54.class, 12835);
        objectArray[32] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 54.class, 12836);
        objectArray[33] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 54.class, 12837);
        objectArray[34] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 54.class, 12838);
        objectArray[35] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 54.class, 12839);
        objectArray[36] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 54.class, 12840);
        objectArray[37] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 54.class, 12841);
        objectArray[38] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 54.class, 12842);
        objectArray[39] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 54.class, 12843);
        objectArray[40] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 54.class, 12844);
        objectArray[41] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 54.class, 12845);
        objectArray[42] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 54.class, 12846);
        objectArray[43] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 54.class, 12847);
        objectArray[44] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 54.class, 12848);
        objectArray[45] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 54.class, 12849);
        objectArray[46] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 54.class, 12850);
        objectArray[47] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 54.class, 12851);
        objectArray[48] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 54.class, 12852);
        objectArray[49] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 54.class, 12853);
        objectArray[50] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 54.class, 12854);
        objectArray[51] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 54.class, 12855);
        objectArray[52] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 54.class, 12856);
        objectArray[53] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 54.class, 12857);
        objectArray[54] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 54.class, 12858);
        objectArray[55] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 54.class, 12859);
        objectArray[56] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 54.class, 12860);
        objectArray[57] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 54.class, 12861);
        objectArray[58] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 54.class, 12862);
        objectArray[59] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 54.class, 12863);
        objectArray[60] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 54.class, 12864);
        objectArray[61] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 54.class, 12865);
        Object[] objectArray2 = objectArray;
        objectArray[62] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 54.class, 12866);
    }

    private static Class f(long l, long l2) {
        Object object;
        Class<?> clazz;
        block2: {
            clazz = null;
            int n = 54.e(l, l2);
            object = p[n];
            try {
                if (!(object instanceof String)) break block2;
                54.p[n] = clazz = Class.forName(q[n]);
            }
            catch (Exception exception) {
                throw new RuntimeException(exception.toString());
            }
        }
        clazz = (Class<?>)object;
        return clazz;
    }

    private static native Field c(Class var0, String var1, Class var2);

    private static Field d(Class clazz, String string, Class clazz2) {
        Field field = 54.c(clazz, string, clazz2);
        if (field != null) {
            return field;
        }
        Class<?>[] classArray = clazz.getInterfaces();
        if (classArray != null) {
            for (int i = 0; i < classArray.length; ++i) {
                field = 54.d(classArray[i], string, clazz2);
                if (field == null) continue;
                return field;
            }
        }
        return null;
    }

    private static Field g(long l, long l2) {
        int n = 54.e(l, l2);
        Object object = p[n];
        if (object instanceof String) {
            String string = q[n];
            int n2 = string.indexOf(8);
            Class clazz = 54.f(Long.parseLong(string.substring(0, n2), 36), 0L);
            int n3 = string.indexOf(8, ++n2);
            String string2 = string.substring(n2, n3);
            Class clazz2 = 54.f(Long.parseLong(string.substring(++n3), 36), 0L);
            Class clazz3 = clazz;
            while (true) {
                Field field;
                if ((field = 54.c(clazz3, string2, clazz2)) != null) {
                    54.p[n] = field;
                    return field;
                }
                Class<?>[] classArray = clazz3.getInterfaces();
                if (classArray != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        field = 54.d(classArray[i], string2, clazz2);
                        if (field == null) continue;
                        54.p[n] = field;
                        return field;
                    }
                }
                if (clazz3.getName().equals( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 54.class, 12867))) break;
                if ((clazz3 = clazz3.getSuperclass()) != null) continue;
                clazz3 = 54.f( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 54.class, 21975), 0L);
            }
            StringBuffer stringBuffer = new StringBuffer();
            stringBuffer.append( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 54.class, 12868)).append(clazz.getName()).append(' ').append(clazz2.getName()).append(' ').append(string2);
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
        Method method = 54.c(clazz, string, clazz2, n, classArray);
        if (method != null) {
            return method;
        }
        Class<?>[] classArray2 = clazz.getInterfaces();
        if (classArray2 != null) {
            for (int i = 0; i < classArray2.length; ++i) {
                method = 54.d(classArray2[i], string, clazz2, n, classArray);
                if (method == null) continue;
                return method;
            }
        }
        return null;
    }

    private static Method h(long l, long l2) {
        int n = 54.e(l, l2);
        Object object = p[n];
        if (object instanceof String) {
            Class<?>[] classArray;
            Class clazz;
            Class clazz2;
            Class[] classArray2;
            int n2;
            String string;
            Class clazz3;
            block10: {
                String string2 = q[n];
                int n3 = string2.indexOf(8);
                clazz3 = 54.f(Long.parseLong(string2.substring(0, n3), 36), 0L);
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
                    clazz2 = 54.f(Long.parseLong(string2.substring(n6, n7), 36), 0L);
                    if (i < n2) {
                        classArray2[i] = clazz2;
                    }
                    n6 = n7 + 1;
                }
                clazz = clazz3;
                do {
                    if ((classArray = 54.c(clazz, string, clazz2, n2, classArray2)) != null) {
                        54.p[n] = classArray;
                        return classArray;
                    }
                    if (clazz.getName().equals( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 54.class, 12869))) break block10;
                } while ((clazz = clazz.getSuperclass()) != null);
                clazz = 54.f( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 54.class, 21976), 0L);
            }
            clazz = clazz3;
            while (true) {
                if ((classArray = clazz.getInterfaces()) != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        Method method = 54.d(classArray[i], string, clazz2, n2, classArray2);
                        if (method == null) continue;
                        54.p[n] = method;
                        return method;
                    }
                }
                if (clazz.getName().equals( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 54.class, 12870))) break;
                if ((clazz = clazz.getSuperclass()) != null) continue;
                clazz = 54.f( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 54.class, 21977), 0L);
            }
            StringBuffer stringBuffer = new StringBuffer();
            stringBuffer.append( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 54.class, 12871)).append(clazz3.getName()).append(' ').append(clazz2.getName()).append(' ').append(string).append('(');
            int n8 = 0;
            while (n8 < n2) {
                stringBuffer.append(classArray2[n8].getName());
                if (++n8 >= n2) continue;
                stringBuffer.append( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 54.class, 12872));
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
            if (c == '\u00d8' || c == '\u00d1' || c == 'h' || c == '\u00a2') {
                field = 54.g(l, l2);
                Class<?> clazz = field.getDeclaringClass();
                String string2 = field.getName();
                Class<?> clazz2 = field.getType();
                methodHandle = c == '\u00d8' ? lookup.findGetter(clazz, string2, clazz2) : (c == '\u00d1' ? lookup.findSetter(clazz, string2, clazz2) : (c == 'h' ? lookup.findStaticGetter(clazz, string2, clazz2) : lookup.findStaticSetter(clazz, string2, clazz2)));
            } else {
                method = 54.h(l, l2);
                Class<?> clazz = method.getDeclaringClass();
                String string3 = method.getName();
                MethodType methodType2 = MethodType.methodType(method.getReturnType(), method.getParameterTypes());
                methodHandle = c == 'O' ? lookup.findVirtual(clazz, string3, methodType2) : (c == '\u00ba' ? lookup.findStatic(clazz, string3, methodType2) : lookup.findSpecial(clazz, string3, methodType2, clazz));
            }
            return MethodHandles.dropArguments(methodHandle, methodType.parameterCount() - 2, new Class[]{Long.TYPE, Long.TYPE});
        }
        catch (Exception exception) {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append(exception.getClass().getName()).append( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 54.class, 12873)).append(field != null ? field.toString() : (method != null ? method.toString() : ( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 54.class, 12874)))).append( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 54.class, 12875)).append(exception.toString());
            throw new RuntimeException(stringBuilder.toString());
        }
    }

    private static Object b(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, MethodType methodType, Object[] objectArray) {
        int n = objectArray.length - 2;
        long l = (Long)objectArray[n];
        long l2 = (Long)objectArray[++n];
        MethodHandle methodHandle = 54.b(lookup, mutableCallSite, string, methodType, l, l2);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(methodHandle, methodType));
        return methodHandle.asSpreader(Object[].class, objectArray.length).invoke(objectArray);
    }

    private static CallSite e(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        try {
            mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(cfr_ldc_2().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string, methodType), methodType));
        }
        catch (Exception exception) {
            throw new RuntimeException(( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 54.class, 12876)) + ( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 54.class, 12877)) + string + ( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 54.class, 12878)) + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle cfr_ldc_0() {
        try {
            return MethodHandles.lookup().findStatic(54.class, "a", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/Object;", null));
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
            return MethodHandles.lookup().findStatic(54.class, "c", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)J", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle cfr_ldc_2() {
        try {
            return MethodHandles.lookup().findStatic(54.class, "b", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;[Ljava/lang/Object;)Ljava/lang/Object;", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }
}

