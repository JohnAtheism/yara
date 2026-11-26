/*
 * Decompiled with CFR 0.152.
 */
package dev.krypton;

import a.b804821ee8d998c32.a;
import dev.krypton.0a;
import dev.krypton.1;
import dev.krypton.2l;
import dev.krypton.3T;
import dev.krypton.4T;
import dev.krypton.4a;
import dev.krypton.4d;
import dev.krypton.57;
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
public class 6W
extends 5u {
    private static final long 1;
    private static final long 6;
    private static final 2l 5;
    private static final 2l 8r;
    private static final 2l 8Q;
    private 4T 8;
    private 4T 8j;
    private 4T 8b;
    private 4d 3;
    private 57 8K;
    private boolean 4;
    private long 8l;
    private 57 0;
    private final 2l 9;
    private 57 8B;
    private long 8a;
    private double 8h;
    private double 2;
    private static final long b;
    private static final String[] c;
    private static final String[] d;
    private static final Map e;
    private static final long[] i;
    private static final Integer[] j;
    private static final Map k;
    private static final long[] o;
    private static final Long[] p;
    private static final Map q;
    private static final Object[] t;
    private static final String[] u;
    private static transient /* synthetic */ String NtpnxYwOhI = "LW+1JyYu6mHVMTAY5UwneZMFiBc3gyeJo7/AqXBycJU=";

    public 6W(int n, int n2, int n3) {
        long l;
        long l2 = l = ((long)n << 32 | (long)n2 << 48 >>> 32 | (long)n3 << 48 >>> 48) ^ b;
        long l3 = (l2 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6W.class, 36155))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6W.class, 36156));
        int n4 = (int)(l3 >>> 48);
        int n5 = (int)(l3 << 16 >>> 48);
        int n6 = (int)(l3 << 32 >>> 32);
        long l4 = (l2 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6W.class, 36157))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6W.class, 36158));
        super(l4);
        6W.g("B", (Object)this, null, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6W.class, 36159)), (long)l);
        6W.g("B", (Object)this, (boolean)6W.c("v", (int)( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 6W.class, 4153)), (long)(( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6W.class, 36160)) ^ l)), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6W.class, 36161)), (long)l);
        6W.g("B", (Object)this, (long)6W.e("d", (int)( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 6W.class, 4154)), (long)(( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6W.class, 36162)) ^ l)), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6W.class, 36163)), (long)l);
        6W.g("B", (Object)this, null, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6W.class, 36164)), (long)l);
        this.9 = new 2l((short)n4, (char)n5, n6);
        6W.g("B", (Object)this, (long)6W.e("d", (int)( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 6W.class, 4155)), (long)(( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6W.class, 36165)) ^ l)), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6W.class, 36166)), (long)l);
        6W.g("B", (Object)this, (double)( /* dynamic constant */ (double)Constants.cd("c", MethodHandles.lookup(), "cd", 6W.class, 2143)), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6W.class, 36167)), (long)l);
    }

    @Override
    public native void 0(Object[] var1);

    @Override
    public native void 4();

    @Override
    public native void 3();

    /*
     * Unable to fully structure code
     */
    @3T
    public void 0(4a var1_1) {
        block29: {
            block30: {
                block31: {
                    block27: {
                        block28: {
                            block26: {
                                block32: {
                                    block25: {
                                        block23: {
                                            block24: {
                                                var2_2 = 6W.b ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6W.class, 36168));
                                                var4_3 = dev.krypton.1.6();
                                                try {
                                                    try {
                                                        v0 = 6W.g("O", (Object)this, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6W.class, 36169)), (long)var2_2);
                                                        if (var4_3 == null) break block23;
                                                        if (6W.g("O", (Object)v0, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6W.class, 36170)), (long)var2_2) != null) break block24;
                                                    }
                                                    catch (MatchException v1) {
                                                        throw 6W.a(v1);
                                                    }
                                                    return;
                                                }
                                                catch (MatchException v2) {
                                                    throw 6W.a(v2);
                                                }
                                            }
                                            v0 = 6W.g("O", (Object)this, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6W.class, 36171)), (long)var2_2);
                                        }
                                        try {
                                            v3 = 6W.g("O", (Object)v0, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6W.class, 36172)), (long)var2_2);
                                            if (var4_3 == null) break block25;
                                            if (6W.g("\u00de", (Object)v3, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6W.class, 36173)), (long)var2_2) != false) {
                                            }
                                            ** GOTO lbl28
                                        }
                                        catch (MatchException v4) {
                                            throw 6W.a(v4);
                                        }
                                        var5_4 = 6W.g("\u00c8", (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6W.class, 36174)), (long)var2_2);
                                        try {
                                            if (var4_3 != null) break block26;
lbl28:
                                            // 2 sources

                                            v3 = 6W.g("O", (Object)6W.g("O", (Object)this, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6W.class, 36175)), (long)var2_2), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6W.class, 36176)), (long)var2_2);
                                        }
                                        catch (MatchException v5) {
                                            throw 6W.a(v5);
                                        }
                                    }
                                    if (6W.g("\u00de", (Object)v3, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6W.class, 36177)), (long)var2_2) == false) break block32;
                                    var5_4 = 6W.g("\u00c8", (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6W.class, 36178)), (long)var2_2);
                                    if (var4_3 != null) break block26;
                                }
                                var5_4 = 6W.g("\u00c8", (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6W.class, 36179)), (long)var2_2);
                            }
                            try {
                                try {
                                    v6 = 6W.g("O", (Object)this, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6W.class, 36180)), (long)var2_2);
                                    if (var4_3 == null) break block27;
                                    if (v6 != null) break block28;
                                }
                                catch (MatchException v7) {
                                    throw 6W.a(v7);
                                }
                                6W.g("B", (Object)this, (57)var5_4, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6W.class, 36181)), (long)var2_2);
                                return;
                            }
                            catch (MatchException v8) {
                                throw 6W.a(v8);
                            }
                        }
                        v6 = var5_4;
                    }
                    try {
                        try {
                            try {
                                if (v6 == 6W.g("O", (Object)this, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6W.class, 36182)), (long)var2_2)) break block29;
                                v9 = this;
                                if (var4_3 == null) break block30;
                            }
                            catch (MatchException v10) {
                                throw 6W.a(v10);
                            }
                            6W.g("B", (Object)v9, (57)var5_4, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6W.class, 36183)), (long)var2_2);
                            6W.g("B", (Object)this, (boolean)6W.c("v", (int)( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 6W.class, 4156)), (long)(( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6W.class, 36184)) ^ var2_2)), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6W.class, 36185)), (long)var2_2);
                            6W.g("B", (Object)this, (long)6W.g("I", (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6W.class, 36186)), (long)var2_2), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6W.class, 36187)), (long)var2_2);
                            if (6W.g("O", (Object)6W.g("O", (Object)this, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6W.class, 36188)), (long)var2_2), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6W.class, 36189)), (long)var2_2) == null) break block31;
                        }
                        catch (MatchException v11) {
                            throw 6W.a(v11);
                        }
                        6W.g("\u00de", (Object)6W.g("O", (Object)6W.g("O", (Object)this, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6W.class, 36190)), (long)var2_2), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6W.class, 36191)), (long)var2_2), (Object)6W.g("\u00c8", (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6W.class, 36192)), (long)var2_2), (float)( /* dynamic constant */ (float)Constants.cf("c", MethodHandles.lookup(), "cf", 6W.class, 521)), (float)( /* dynamic constant */ (float)Constants.cf("c", MethodHandles.lookup(), "cf", 6W.class, 522)), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6W.class, 36193)), (long)var2_2);
                    }
                    catch (MatchException v12) {
                        throw 6W.a(v12);
                    }
                }
                v9 = this;
            }
            6W.g("B", (Object)v9, (57)var5_4, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6W.class, 36194)), (long)var2_2);
        }
    }

    /*
     * Exception decompiling
     */
    @3T
    public void 7(0a var1_1) {
        /*
         * This method has failed to decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
         * 
         * org.benf.cfr.reader.util.ConfusedCFRException: Tried to end blocks [23[TRYBLOCK]], but top level block is 28[SWITCH]
         *     at org.benf.cfr.reader.bytecode.analysis.opgraph.Op04StructuredStatement.processEndingBlocks(Op04StructuredStatement.java:435)
         *     at org.benf.cfr.reader.bytecode.analysis.opgraph.Op04StructuredStatement.buildNestedBlocks(Op04StructuredStatement.java:484)
         *     at org.benf.cfr.reader.bytecode.analysis.opgraph.Op03SimpleStatement.createInitialStructuredBlock(Op03SimpleStatement.java:736)
         *     at org.benf.cfr.reader.bytecode.CodeAnalyser.getAnalysisInner(CodeAnalyser.java:850)
         *     at org.benf.cfr.reader.bytecode.CodeAnalyser.getAnalysisOrWrapFail(CodeAnalyser.java:278)
         *     at org.benf.cfr.reader.bytecode.CodeAnalyser.getAnalysis(CodeAnalyser.java:201)
         *     at org.benf.cfr.reader.entities.attributes.AttributeCode.analyse(AttributeCode.java:94)
         *     at org.benf.cfr.reader.entities.Method.analyse(Method.java:531)
         *     at org.benf.cfr.reader.entities.ClassFile.analyseMid(ClassFile.java:1055)
         *     at org.benf.cfr.reader.entities.ClassFile.analyseTop(ClassFile.java:942)
         *     at org.benf.cfr.reader.Driver.doJarVersionTypes(Driver.java:257)
         *     at org.benf.cfr.reader.Driver.doJar(Driver.java:139)
         *     at org.benf.cfr.reader.CfrDriverImpl.analyse(CfrDriverImpl.java:76)
         *     at org.benf.cfr.reader.Main.main(Main.java:54)
         */
        throw new IllegalStateException("Decompilation failed");
    }

    /*
     * Unable to fully structure code
     */
    static {
        block24: {
            block23: {
                block22: {
                    block21: {
                        block20: {
                            a.init(6W.class, 46);
                            6W.b = dev.krypton.d.a(-5458855679037591586L, 5965319384347288666L, MethodHandles.lookup().lookupClass()).a(101426374122233L);
                            v0 = var31 = 6W.b ^ 18670259742166L;
                            var33_1 = (v0 ^ 154603028608041281L) & -5347244527643011110L;
                            var35_2 = (v0 ^ 216311692530239443L) & -1952873628943123457L;
                            6W.t = new Object[126];
                            6W.u = new String[126];
                            6W.b();
                            6W.e = new HashMap<K, V>(13);
                            var22_3 = Cipher.getInstance("DES/CBC/PKCS5Padding");
                            v1 = SecretKeyFactory.getInstance("DES");
                            v2 = new byte[8];
                            v3 = v2;
                            v2[0] = (byte)(var31 >>> 56);
                            for (var23_4 = 1; var23_4 < 8; ++var23_4) {
                                v3 = v3;
                                v3[var23_4] = (byte)(var31 << var23_4 * 8 >>> 56);
                            }
                            var22_3.init(2, (Key)v1.generateSecret(new DESKeySpec(v3)), new IvParameterSpec(new byte[8]));
                            var29_5 = new String[2];
                            var27_6 = 0;
                            var26_7 = "\u00a2]\u00db\u00fa\u00c4\u007f\u00de\u00ab\u000bF:@<\u00b0\u00b9\u0013\u0010\u00df\u00ea\u008e\u00f0\u00a0\u00b7\u001f\u001c1\u00e3\u0083Mc\u00aez\u0082";
                            var28_8 = "\u00a2]\u00db\u00fa\u00c4\u007f\u00de\u00ab\u000bF:@<\u00b0\u00b9\u0013\u0010\u00df\u00ea\u008e\u00f0\u00a0\u00b7\u001f\u001c1\u00e3\u0083Mc\u00aez\u0082".length();
                            var25_9 = 16;
                            var24_10 = -1;
lbl27:
                            // 2 sources

                            while (true) {
                                continue;
                                break;
                            }
lbl29:
                            // 1 sources

                            while (true) {
                                var29_5[var27_6++] = 6W.a(var30_11).intern();
                                if ((var24_10 += var25_9) < var28_8) {
                                    var25_9 = var26_7.charAt(var24_10);
                                    ** continue;
                                }
                                break block20;
                                break;
                            }
                            v4 = ++var24_10;
                            var30_11 = var22_3.doFinal(var26_7.substring(v4, v4 + var25_9).getBytes("ISO-8859-1"));
                            ** while (true)
                        }
                        6W.c = var29_5;
                        6W.d = new String[2];
                        6W.k = new HashMap<K, V>(13);
                        var11_12 = Cipher.getInstance("DES/CBC/NoPadding");
                        v5 = SecretKeyFactory.getInstance("DES");
                        v6 = new byte[8];
                        v7 = v6;
                        v6[0] = (byte)(var31 >>> 56);
                        for (var12_13 = 1; var12_13 < 8; ++var12_13) {
                            v7 = v7;
                            v7[var12_13] = (byte)(var31 << var12_13 * 8 >>> 56);
                        }
                        var11_12.init(2, (Key)v5.generateSecret(new DESKeySpec(v7)), new IvParameterSpec(new byte[8]));
                        var17_14 = new long[42];
                        var14_15 = 0;
                        var15_16 = "%*|f\u00c6\u00f3\u0091\u00dc\u00db\u00b4\u00bc\u00c2\u00e5*\u00cc\u0083\u00b0G\u009c\u00ff\u009a{\u001a\u008b`\u0099:\u00bd\u00ad_\u00ce\u00f4\u00a0\u00f66!\u0090{\u00e1\u008c\u00d4\u00f9\u00bdsY\u00b6\u00bc? _n\u0092\u00df\u00ff\u00ad\u0011\u0099E\u00bf\u0013\u00e3\u00dbZ\u009b\u000baf:\u00df\u0004C\u001fe\u00d1\u009f(/k\u00ee\u00f6\u0096\u00ef(k\u0082\u00e4*\u00c7\u0094\u00c2\u00fe\u00e3\u00da\u0016\u009a[\u0006z\u009c\u0080\u00f4M\u00f9\u00e6\u00dc\u00favp]9\u00de{\u009cV\u00b6q\u001c\t.>\u009dK\u00e9\u0083\u00c3Mke\u0094\u00f1E]\u0003\u001b\u00f3\"Fh\u001b\u0012\u008c\u0003A\u0097\u00fb\u00a1q\u00a5:0\u00b2\u0015\u00f3lL\u00bb\u001c\u00c6\u0004\u00fa\u0001s%\u00ea\u00f9 \u0019@\u0003\u0003\u0018\u00f4\u00ad\u00d1\u00d0\u0003\u00ae=\u00d9\f\u001e\u00df\u00b9\u00fc\u00bcZ\n\u00d8\u0093H\u00a2!\r,\u008a\u00f3j\u00b9\u00ecWA\u00e4\u0095\u008b\"\u00c8\u00f0\u0019C\u0087\u00c3}y\u00aeZ\u001d\u00dfz\u00c9\u00b6m0\u00c6\u008b\u00b4\u007f\u00cf\u00ccv\u00b5\tw\u009a\u001e\u0015\u00d0\u000b\u000f\u00c8\u00a7!HU\u00e0[\u0098{V\u00a6\u00af4k\u00b7\u00c6:\u001c\u00b0\u00ad$r_\u00a6c\u00d8\u0094x\u00c3\u00a9\u00f7g\u0093)\u00ea\u00ea\u00f2\u00ad\u00d4\u0004C\u00a6\u00bc\u00bcQ\u00a3B9]ek\u00a6&*\u00ca\u00ed\u009d\u00fb\u0011\u00cc\u00b1@^\u00fe\u00a2p\u00a6\u00e9s#+[\u00d3v\u001b\u0087\u001c\u0011\u00e4\u00aeo\u00e0";
                        var16_17 = "%*|f\u00c6\u00f3\u0091\u00dc\u00db\u00b4\u00bc\u00c2\u00e5*\u00cc\u0083\u00b0G\u009c\u00ff\u009a{\u001a\u008b`\u0099:\u00bd\u00ad_\u00ce\u00f4\u00a0\u00f66!\u0090{\u00e1\u008c\u00d4\u00f9\u00bdsY\u00b6\u00bc? _n\u0092\u00df\u00ff\u00ad\u0011\u0099E\u00bf\u0013\u00e3\u00dbZ\u009b\u000baf:\u00df\u0004C\u001fe\u00d1\u009f(/k\u00ee\u00f6\u0096\u00ef(k\u0082\u00e4*\u00c7\u0094\u00c2\u00fe\u00e3\u00da\u0016\u009a[\u0006z\u009c\u0080\u00f4M\u00f9\u00e6\u00dc\u00favp]9\u00de{\u009cV\u00b6q\u001c\t.>\u009dK\u00e9\u0083\u00c3Mke\u0094\u00f1E]\u0003\u001b\u00f3\"Fh\u001b\u0012\u008c\u0003A\u0097\u00fb\u00a1q\u00a5:0\u00b2\u0015\u00f3lL\u00bb\u001c\u00c6\u0004\u00fa\u0001s%\u00ea\u00f9 \u0019@\u0003\u0003\u0018\u00f4\u00ad\u00d1\u00d0\u0003\u00ae=\u00d9\f\u001e\u00df\u00b9\u00fc\u00bcZ\n\u00d8\u0093H\u00a2!\r,\u008a\u00f3j\u00b9\u00ecWA\u00e4\u0095\u008b\"\u00c8\u00f0\u0019C\u0087\u00c3}y\u00aeZ\u001d\u00dfz\u00c9\u00b6m0\u00c6\u008b\u00b4\u007f\u00cf\u00ccv\u00b5\tw\u009a\u001e\u0015\u00d0\u000b\u000f\u00c8\u00a7!HU\u00e0[\u0098{V\u00a6\u00af4k\u00b7\u00c6:\u001c\u00b0\u00ad$r_\u00a6c\u00d8\u0094x\u00c3\u00a9\u00f7g\u0093)\u00ea\u00ea\u00f2\u00ad\u00d4\u0004C\u00a6\u00bc\u00bcQ\u00a3B9]ek\u00a6&*\u00ca\u00ed\u009d\u00fb\u0011\u00cc\u00b1@^\u00fe\u00a2p\u00a6\u00e9s#+[\u00d3v\u001b\u0087\u001c\u0011\u00e4\u00aeo\u00e0".length();
                        var13_18 = 0;
                        while (true) {
                            var18_19 = var15_16.substring(var13_18, var13_18 += 8).getBytes("ISO-8859-1");
                            v8 = var17_14;
                            v9 = var14_15++;
                            v10 = ((long)var18_19[0] & 255L) << 56 | ((long)var18_19[1] & 255L) << 48 | ((long)var18_19[2] & 255L) << 40 | ((long)var18_19[3] & 255L) << 32 | ((long)var18_19[4] & 255L) << 24 | ((long)var18_19[5] & 255L) << 16 | ((long)var18_19[6] & 255L) << 8 | (long)var18_19[7] & 255L;
                            v11 = -1;
                            break block21;
                            break;
                        }
lbl65:
                        // 1 sources

                        while (true) {
                            v8[v9] = v12;
                            if (var13_18 < var16_17) ** continue;
                            var15_16 = "d\u0087#\u008d\u0099\u00c1(\u00b5\u00d2\u00c0\u00b2\u001e\u0098E\u00e7\u00ae";
                            var16_17 = "d\u0087#\u008d\u0099\u00c1(\u00b5\u00d2\u00c0\u00b2\u001e\u0098E\u00e7\u00ae".length();
                            var13_18 = 0;
                            while (true) {
                                var18_19 = var15_16.substring(var13_18, var13_18 += 8).getBytes("ISO-8859-1");
                                v8 = var17_14;
                                v9 = var14_15++;
                                v10 = ((long)var18_19[0] & 255L) << 56 | ((long)var18_19[1] & 255L) << 48 | ((long)var18_19[2] & 255L) << 40 | ((long)var18_19[3] & 255L) << 32 | ((long)var18_19[4] & 255L) << 24 | ((long)var18_19[5] & 255L) << 16 | ((long)var18_19[6] & 255L) << 8 | (long)var18_19[7] & 255L;
                                v11 = 0;
                                break block21;
                                break;
                            }
                            break;
                        }
lbl78:
                        // 1 sources

                        while (true) {
                            v8[v9] = v12;
                            if (var13_18 < var16_17) ** continue;
                            break block22;
                            break;
                        }
                    }
                    var19_20 = v10;
                    var21_21 = var11_12.doFinal(new byte[]{(byte)(var19_20 >>> 56), (byte)(var19_20 >>> 48), (byte)(var19_20 >>> 40), (byte)(var19_20 >>> 32), (byte)(var19_20 >>> 24), (byte)(var19_20 >>> 16), (byte)(var19_20 >>> 8), (byte)var19_20});
                    v12 = ((long)var21_21[0] & 255L) << 56 | ((long)var21_21[1] & 255L) << 48 | ((long)var21_21[2] & 255L) << 40 | ((long)var21_21[3] & 255L) << 32 | ((long)var21_21[4] & 255L) << 24 | ((long)var21_21[5] & 255L) << 16 | ((long)var21_21[6] & 255L) << 8 | (long)var21_21[7] & 255L;
                    switch (v11) {
                        default: {
                            ** continue;
                        }
                        ** case 0:
lbl91:
                        // 1 sources

                        ** continue;
                    }
                }
                6W.i = var17_14;
                6W.j = new Integer[42];
                6W.q = new HashMap<K, V>(13);
                var0_22 = Cipher.getInstance("DES/CBC/NoPadding");
                v13 = SecretKeyFactory.getInstance("DES");
                v14 = new byte[8];
                v15 = v14;
                v14[0] = (byte)(var31 >>> 56);
                for (var1_23 = 1; var1_23 < 8; ++var1_23) {
                    v15 = v15;
                    v15[var1_23] = (byte)(var31 << var1_23 * 8 >>> 56);
                }
                var0_22.init(2, (Key)v13.generateSecret(new DESKeySpec(v15)), new IvParameterSpec(new byte[8]));
                var6_24 = new long[8];
                var3_25 = 0;
                var4_26 = "\u0001\u000e\u00f8\n=\u00ca\u00867\u00e3\u00892\u009e;\u009b\f\u0004\u00ee\u00c9\u0093\u00d3\u00f4*a<\u00fcXt\u00f4\u00fe^\u00e1\u00d7n\u00ca\u00b0&R=\u000e\u0086\u00e5\u00d8<\u0016\u00c72K\u00c1";
                var5_27 = "\u0001\u000e\u00f8\n=\u00ca\u00867\u00e3\u00892\u009e;\u009b\f\u0004\u00ee\u00c9\u0093\u00d3\u00f4*a<\u00fcXt\u00f4\u00fe^\u00e1\u00d7n\u00ca\u00b0&R=\u000e\u0086\u00e5\u00d8<\u0016\u00c72K\u00c1".length();
                var2_28 = 0;
                while (true) {
                    var7_29 = var4_26.substring(var2_28, var2_28 += 8).getBytes("ISO-8859-1");
                    v16 = var6_24;
                    v17 = var3_25++;
                    v18 = ((long)var7_29[0] & 255L) << 56 | ((long)var7_29[1] & 255L) << 48 | ((long)var7_29[2] & 255L) << 40 | ((long)var7_29[3] & 255L) << 32 | ((long)var7_29[4] & 255L) << 24 | ((long)var7_29[5] & 255L) << 16 | ((long)var7_29[6] & 255L) << 8 | (long)var7_29[7] & 255L;
                    v19 = -1;
                    break block23;
                    break;
                }
lbl118:
                // 1 sources

                while (true) {
                    v16[v17] = v20;
                    if (var2_28 < var5_27) ** continue;
                    var4_26 = "J\u00caM\u009fi\r\u00b7\u00ed\u00fc\u001b\u00ef\u001bL&\u00fez";
                    var5_27 = "J\u00caM\u009fi\r\u00b7\u00ed\u00fc\u001b\u00ef\u001bL&\u00fez".length();
                    var2_28 = 0;
                    while (true) {
                        var7_29 = var4_26.substring(var2_28, var2_28 += 8).getBytes("ISO-8859-1");
                        v16 = var6_24;
                        v17 = var3_25++;
                        v18 = ((long)var7_29[0] & 255L) << 56 | ((long)var7_29[1] & 255L) << 48 | ((long)var7_29[2] & 255L) << 40 | ((long)var7_29[3] & 255L) << 32 | ((long)var7_29[4] & 255L) << 24 | ((long)var7_29[5] & 255L) << 16 | ((long)var7_29[6] & 255L) << 8 | (long)var7_29[7] & 255L;
                        v19 = 0;
                        break block23;
                        break;
                    }
                    break;
                }
lbl131:
                // 1 sources

                while (true) {
                    v16[v17] = v20;
                    if (var2_28 < var5_27) ** continue;
                    break block24;
                    break;
                }
            }
            var8_30 = v18;
            var10_31 = var0_22.doFinal(new byte[]{(byte)(var8_30 >>> 56), (byte)(var8_30 >>> 48), (byte)(var8_30 >>> 40), (byte)(var8_30 >>> 32), (byte)(var8_30 >>> 24), (byte)(var8_30 >>> 16), (byte)(var8_30 >>> 8), (byte)var8_30});
            v20 = ((long)var10_31[0] & 255L) << 56 | ((long)var10_31[1] & 255L) << 48 | ((long)var10_31[2] & 255L) << 40 | ((long)var10_31[3] & 255L) << 32 | ((long)var10_31[4] & 255L) << 24 | ((long)var10_31[5] & 255L) << 16 | ((long)var10_31[6] & 255L) << 8 | (long)var10_31[7] & 255L;
            switch (v19) {
                default: {
                    ** continue;
                }
                ** case 0:
lbl144:
                // 1 sources

                ** continue;
            }
        }
        6W.o = var6_24;
        6W.p = new Long[8];
        6W.6 = (long)6W.e("d", (int)24843, (long)(var31 ^ 4386068681840155673L));
        6W.1 = (long)6W.e("d", (int)24494, (long)(var31 ^ 5445309859785106111L));
        6W.5 = new 2l((int)6W.c("v", (int)25842, (long)(4837356018738148795L ^ var31)), (int)6W.c("v", (int)32558, (long)(940035043208048252L ^ var31)), var33_1, (int)6W.c("v", (int)24913, (long)(1447141601736208415L ^ var31)));
        6W.8r = new 2l((int)6W.c("v", (int)24897, (long)(7200426915329683478L ^ var31)), (int)6W.c("v", (int)18971, (long)(8291164486903339857L ^ var31)), (int)6W.c("v", (int)2745, (long)(5859593506639666145L ^ var31)), (int)6W.c("v", (int)4809, (long)(2099232826839843730L ^ var31)), var35_2);
        6W.8Q = new 2l((int)6W.c("v", (int)2144, (long)(1517280959824058643L ^ var31)), (int)6W.c("v", (int)2144, (long)(1517280959824058643L ^ var31)), (int)6W.c("v", (int)2144, (long)(1517280959824058643L ^ var31)), (int)6W.c("v", (int)4385, (long)(4270887851949834348L ^ var31)), var35_2);
    }

    private static MatchException a(MatchException matchException) {
        return matchException;
    }

    private static String a(byte[] byArray) {
        int n = 0;
        int n2 = byArray.length;
        char[] cArray = new char[n2];
        for (int i = 0; i < n2; ++i) {
            char c;
            int n3 = ( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 6W.class, 4181)) & byArray[i];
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
        int n2 = n ^ (int)(l & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6W.class, 36348))) ^ ( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 6W.class, 4182));
        if (d[n2] == null) {
            Object[] objectArray;
            try {
                Long l2 = Thread.currentThread().threadId();
                objectArray = (Object[])e.get(l2);
                if (objectArray == null) {
                    objectArray = new Object[]{Cipher.getInstance( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6W.class, 21693)), SecretKeyFactory.getInstance( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6W.class, 21694)), new IvParameterSpec(new byte[8])};
                    e.put(l2, objectArray);
                }
            }
            catch (Exception exception) {
                throw new RuntimeException( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6W.class, 21695), exception);
            }
            byte[] byArray = new byte[8];
            byArray[0] = (byte)(l >>> 56);
            for (int i = 1; i < 8; ++i) {
                byArray[i] = (byte)(l << i * 8 >>> 56);
            }
            DESKeySpec dESKeySpec = new DESKeySpec(byArray);
            SecretKey secretKey = ((SecretKeyFactory)objectArray[1]).generateSecret(dESKeySpec);
            ((Cipher)objectArray[0]).init(2, (Key)secretKey, (IvParameterSpec)objectArray[2]);
            byte[] byArray2 = c[n2].getBytes( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6W.class, 21696));
            6W.d[n2] = 6W.a(((Cipher)objectArray[0]).doFinal(byArray2));
        }
        return d[n2];
    }

    private static Object a(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, Object[] objectArray) {
        int n = (Integer)objectArray[0];
        long l = (Long)objectArray[1];
        String string2 = 6W.a(n, l);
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
            throw new RuntimeException(( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6W.class, 21697)) + ( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6W.class, 21698)) + string + ( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6W.class, 21699)) + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    private static int c(int n, long l) {
        int n2 = n ^ (int)(l & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6W.class, 36349))) ^ ( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 6W.class, 4183));
        if (j[n2] == null) {
            byte[] byArray;
            byte[] byArray2 = new byte[]{(byte)(l >>> 56), (byte)(l >>> 48), (byte)(l >>> 40), (byte)(l >>> 32), (byte)(l >>> 24), (byte)(l >>> 16), (byte)(l >>> 8), (byte)l};
            long l2 = i[n2];
            byte[] byArray3 = new byte[]{(byte)(l2 >>> 56), (byte)(l2 >>> 48), (byte)(l2 >>> 40), (byte)(l2 >>> 32), (byte)(l2 >>> 24), (byte)(l2 >>> 16), (byte)(l2 >>> 8), (byte)l2};
            Long l3 = Thread.currentThread().threadId();
            Object[] objectArray = (Object[])k.get(l3);
            try {
                if (objectArray == null) {
                    objectArray = new Object[]{Cipher.getInstance( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6W.class, 21700)), SecretKeyFactory.getInstance( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6W.class, 21701)), new IvParameterSpec(new byte[8])};
                    k.put(l3, objectArray);
                }
                DESKeySpec dESKeySpec = new DESKeySpec(byArray2);
                SecretKey secretKey = ((SecretKeyFactory)objectArray[1]).generateSecret(dESKeySpec);
                Cipher cipher = (Cipher)objectArray[0];
                cipher.init(2, (Key)secretKey, (IvParameterSpec)objectArray[2]);
                byArray = cipher.doFinal(byArray3);
            }
            catch (Exception exception) {
                throw new RuntimeException( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6W.class, 21702), exception);
            }
            int n3 = (byArray[4] & ( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 6W.class, 4184))) << 24 | (byArray[5] & ( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 6W.class, 4185))) << 16 | (byArray[6] & ( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 6W.class, 4186))) << 8 | byArray[7] & ( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 6W.class, 4187));
            6W.j[n2] = n3;
        }
        return j[n2];
    }

    private static native int c(MethodHandles.Lookup var0, MutableCallSite var1, String var2, Object[] var3);

    private static CallSite c(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        try {
            mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(cfr_ldc_1().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string), methodType));
        }
        catch (Exception exception) {
            throw new RuntimeException(( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6W.class, 21703)) + ( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6W.class, 21704)) + string + ( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6W.class, 21705)) + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    private static long e(int n, long l) {
        int n2 = n ^ (int)(l & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6W.class, 36350))) ^ ( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 6W.class, 4188));
        if (p[n2] == null) {
            byte[] byArray;
            byte[] byArray2 = new byte[]{(byte)(l >>> 56), (byte)(l >>> 48), (byte)(l >>> 40), (byte)(l >>> 32), (byte)(l >>> 24), (byte)(l >>> 16), (byte)(l >>> 8), (byte)l};
            long l2 = o[n2];
            byte[] byArray3 = new byte[]{(byte)(l2 >>> 56), (byte)(l2 >>> 48), (byte)(l2 >>> 40), (byte)(l2 >>> 32), (byte)(l2 >>> 24), (byte)(l2 >>> 16), (byte)(l2 >>> 8), (byte)l2};
            Long l3 = Thread.currentThread().threadId();
            Object[] objectArray = (Object[])q.get(l3);
            try {
                if (objectArray == null) {
                    objectArray = new Object[]{Cipher.getInstance( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6W.class, 21706)), SecretKeyFactory.getInstance( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6W.class, 21707)), new IvParameterSpec(new byte[8])};
                    q.put(l3, objectArray);
                }
                DESKeySpec dESKeySpec = new DESKeySpec(byArray2);
                SecretKey secretKey = ((SecretKeyFactory)objectArray[1]).generateSecret(dESKeySpec);
                Cipher cipher = (Cipher)objectArray[0];
                cipher.init(2, (Key)secretKey, (IvParameterSpec)objectArray[2]);
                byArray = cipher.doFinal(byArray3);
            }
            catch (Exception exception) {
                throw new RuntimeException( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6W.class, 21708), exception);
            }
            long l4 = ((long)byArray[0] & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6W.class, 36351))) << 56 | ((long)byArray[1] & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6W.class, 36352))) << 48 | ((long)byArray[2] & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6W.class, 36353))) << 40 | ((long)byArray[3] & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6W.class, 36354))) << 32 | ((long)byArray[4] & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6W.class, 36355))) << 24 | ((long)byArray[5] & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6W.class, 36356))) << 16 | ((long)byArray[6] & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6W.class, 36357))) << 8 | (long)byArray[7] & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6W.class, 36358));
            6W.p[n2] = l4;
        }
        return p[n2];
    }

    private static long e(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, Object[] objectArray) {
        int n = (Integer)objectArray[0];
        long l = (Long)objectArray[1];
        long l2 = 6W.e(n, l);
        MethodHandle methodHandle = MethodHandles.constant(Long.TYPE, l2);
        mutableCallSite.setTarget(MethodHandles.dropArguments(methodHandle, 0, new Class[]{Integer.TYPE, Long.TYPE}));
        return l2;
    }

    private static CallSite e(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        try {
            mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(cfr_ldc_2().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string), methodType));
        }
        catch (Exception exception) {
            throw new RuntimeException(( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6W.class, 21709)) + ( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6W.class, 21710)) + string + ( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6W.class, 21711)) + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    private static int e(long l, long l2) {
        int n;
        int n2;
        int n3 = (int)((l ^= l2 << 48 | l2) >>> 46);
        if (u[n3] != null) {
            return n3;
        }
        Object object = t[n3];
        if (!(object instanceof String)) {
            return n3;
        }
        int n4 = 0;
        n4 = switch ((int)(l >>> 42 & 0x3FL)) {
            case 0 -> 24;
            case 1 -> 4;
            case 2 -> 26;
            case 3 -> 5;
            case 4 -> 52;
            case 5 -> 45;
            case 6 -> 53;
            case 7 -> 34;
            case 8 -> 41;
            case 9 -> 12;
            case 10 -> 38;
            case 11 -> 32;
            case 12 -> 6;
            case 13 -> 57;
            case 14 -> 60;
            case 15 -> 2;
            case 16 -> 37;
            case 17 -> 16;
            case 18 -> 30;
            case 19 -> 7;
            case 20 -> 35;
            case 21 -> 10;
            case 22 -> 17;
            case 23 -> 22;
            case 24 -> 42;
            case 25 -> 20;
            case 26 -> 15;
            case 27 -> 0;
            case 28 -> 61;
            case 29 -> 3;
            case 30 -> 59;
            case 31 -> 40;
            case 32 -> 36;
            case 33 -> 46;
            case 34 -> 11;
            case 35 -> 28;
            case 36 -> 50;
            case 37 -> 58;
            case 38 -> 55;
            case 39 -> 21;
            case 40 -> 62;
            case 41 -> 54;
            case 42 -> 51;
            case 43 -> 14;
            case 44 -> 29;
            case 45 -> 49;
            case 46 -> 47;
            case 47 -> 48;
            case 48 -> 19;
            case 49 -> 33;
            case 50 -> 1;
            case 51 -> 56;
            case 52 -> 9;
            case 53 -> 39;
            case 54 -> 27;
            case 55 -> 44;
            case 56 -> 13;
            case 57 -> 8;
            case 58 -> 18;
            case 59 -> 63;
            case 60 -> 25;
            case 61 -> 31;
            case 62 -> 43;
            default -> 23;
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
        6W.u[n3] = new String(cArray);
        return n3;
    }

    private static void b() {
        Object[] objectArray = t;
        t[0] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6W.class, 21712);
        objectArray[1] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6W.class, 21713);
        objectArray[2] = Void.TYPE;
        6W.u[2] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6W.class, 21714);
        objectArray[3] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6W.class, 21715);
        objectArray[4] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6W.class, 21716);
        objectArray[5] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6W.class, 21717);
        objectArray[6] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6W.class, 21718);
        objectArray[7] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6W.class, 21719);
        objectArray[8] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6W.class, 21720);
        objectArray[9] = Boolean.TYPE;
        6W.u[9] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6W.class, 21721);
        objectArray[10] = Long.TYPE;
        6W.u[10] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6W.class, 21722);
        objectArray[11] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6W.class, 21723);
        objectArray[12] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6W.class, 21724);
        objectArray[13] = Double.TYPE;
        6W.u[13] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6W.class, 21725);
        objectArray[14] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6W.class, 21726);
        objectArray[15] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6W.class, 21727);
        objectArray[16] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6W.class, 21728);
        objectArray[17] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6W.class, 21729);
        objectArray[18] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6W.class, 21730);
        objectArray[19] = Integer.TYPE;
        6W.u[19] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6W.class, 21731);
        objectArray[20] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6W.class, 21732);
        objectArray[21] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6W.class, 21733);
        objectArray[22] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6W.class, 21734);
        objectArray[23] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6W.class, 21735);
        objectArray[24] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6W.class, 21736);
        objectArray[25] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6W.class, 21737);
        objectArray[26] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6W.class, 21738);
        objectArray[27] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6W.class, 21739);
        objectArray[28] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6W.class, 21740);
        objectArray[29] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6W.class, 21741);
        objectArray[30] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6W.class, 21742);
        objectArray[31] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6W.class, 21743);
        objectArray[32] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6W.class, 21744);
        objectArray[33] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6W.class, 21745);
        objectArray[34] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6W.class, 21746);
        objectArray[35] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6W.class, 21747);
        objectArray[36] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6W.class, 21748);
        objectArray[37] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6W.class, 21749);
        objectArray[38] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6W.class, 21750);
        objectArray[39] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6W.class, 21751);
        objectArray[40] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6W.class, 21752);
        objectArray[41] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6W.class, 21753);
        objectArray[42] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6W.class, 21754);
        objectArray[43] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6W.class, 21755);
        objectArray[44] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6W.class, 21756);
        objectArray[45] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6W.class, 21757);
        objectArray[46] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6W.class, 21758);
        objectArray[47] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6W.class, 21759);
        objectArray[48] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6W.class, 21760);
        objectArray[49] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6W.class, 21761);
        objectArray[50] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6W.class, 21762);
        objectArray[51] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6W.class, 21763);
        objectArray[52] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6W.class, 21764);
        objectArray[53] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6W.class, 21765);
        objectArray[54] = Float.TYPE;
        6W.u[54] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6W.class, 21766);
        objectArray[55] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6W.class, 21767);
        objectArray[56] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6W.class, 21768);
        objectArray[57] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6W.class, 21769);
        objectArray[58] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6W.class, 21770);
        objectArray[59] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6W.class, 21771);
        objectArray[60] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6W.class, 21772);
        objectArray[61] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6W.class, 21773);
        objectArray[62] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6W.class, 21774);
        objectArray[63] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6W.class, 21775);
        objectArray[64] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6W.class, 21776);
        objectArray[65] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6W.class, 21777);
        objectArray[66] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6W.class, 21778);
        objectArray[67] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6W.class, 21779);
        objectArray[68] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6W.class, 21780);
        objectArray[69] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6W.class, 21781);
        objectArray[70] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6W.class, 21782);
        objectArray[71] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6W.class, 21783);
        objectArray[72] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6W.class, 21784);
        objectArray[73] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6W.class, 21785);
        objectArray[74] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6W.class, 21786);
        objectArray[75] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6W.class, 21787);
        objectArray[76] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6W.class, 21788);
        objectArray[77] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6W.class, 21789);
        objectArray[78] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6W.class, 21790);
        objectArray[79] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6W.class, 21791);
        objectArray[80] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6W.class, 21792);
        objectArray[81] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6W.class, 21793);
        objectArray[82] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6W.class, 21794);
        objectArray[83] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6W.class, 21795);
        objectArray[84] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6W.class, 21796);
        objectArray[85] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6W.class, 21797);
        objectArray[86] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6W.class, 21798);
        objectArray[87] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6W.class, 21799);
        objectArray[88] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6W.class, 21800);
        objectArray[89] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6W.class, 21801);
        objectArray[90] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6W.class, 21802);
        objectArray[91] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6W.class, 21803);
        objectArray[92] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6W.class, 21804);
        objectArray[93] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6W.class, 21805);
        objectArray[94] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6W.class, 21806);
        objectArray[95] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6W.class, 21807);
        objectArray[96] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6W.class, 21808);
        objectArray[97] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6W.class, 21809);
        objectArray[98] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6W.class, 21810);
        objectArray[99] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6W.class, 21811);
        objectArray[100] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6W.class, 21812);
        objectArray[101] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6W.class, 21813);
        objectArray[102] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6W.class, 21814);
        objectArray[103] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6W.class, 21815);
        objectArray[104] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6W.class, 21816);
        objectArray[105] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6W.class, 21817);
        objectArray[106] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6W.class, 21818);
        objectArray[107] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6W.class, 21819);
        objectArray[108] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6W.class, 21820);
        objectArray[109] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6W.class, 21821);
        objectArray[110] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6W.class, 21822);
        objectArray[111] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6W.class, 21823);
        objectArray[112] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6W.class, 21824);
        objectArray[113] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6W.class, 21825);
        objectArray[114] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6W.class, 21826);
        objectArray[115] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6W.class, 21827);
        objectArray[116] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6W.class, 21828);
        objectArray[117] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6W.class, 21829);
        objectArray[118] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6W.class, 21830);
        objectArray[119] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6W.class, 21831);
        objectArray[120] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6W.class, 21832);
        objectArray[121] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6W.class, 21833);
        objectArray[122] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6W.class, 21834);
        objectArray[123] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6W.class, 21835);
        objectArray[124] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6W.class, 21836);
        Object[] objectArray2 = objectArray;
        objectArray[125] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6W.class, 21837);
    }

    private static Class f(long l, long l2) {
        Object object;
        Class<?> clazz;
        block2: {
            clazz = null;
            int n = 6W.e(l, l2);
            object = t[n];
            try {
                if (!(object instanceof String)) break block2;
                6W.t[n] = clazz = Class.forName(u[n]);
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

    private static native Field d(Class var0, String var1, Class var2);

    private static Field g(long l, long l2) {
        int n = 6W.e(l, l2);
        Object object = t[n];
        if (object instanceof String) {
            String string = u[n];
            int n2 = string.indexOf(8);
            Class clazz = 6W.f(Long.parseLong(string.substring(0, n2), 36), 0L);
            int n3 = string.indexOf(8, ++n2);
            String string2 = string.substring(n2, n3);
            Class clazz2 = 6W.f(Long.parseLong(string.substring(++n3), 36), 0L);
            Class clazz3 = clazz;
            while (true) {
                Field field;
                if ((field = 6W.c(clazz3, string2, clazz2)) != null) {
                    6W.t[n] = field;
                    return field;
                }
                Class<?>[] classArray = clazz3.getInterfaces();
                if (classArray != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        field = 6W.d(classArray[i], string2, clazz2);
                        if (field == null) continue;
                        6W.t[n] = field;
                        return field;
                    }
                }
                if (clazz3.getName().equals( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6W.class, 21838))) break;
                if ((clazz3 = clazz3.getSuperclass()) != null) continue;
                clazz3 = 6W.f( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6W.class, 36359), 0L);
            }
            StringBuffer stringBuffer = new StringBuffer();
            stringBuffer.append( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6W.class, 21839)).append(clazz.getName()).append(' ').append(clazz2.getName()).append(' ').append(string2);
            throw new RuntimeException(stringBuffer.toString());
        }
        return (Field)object;
    }

    private static native Method c(Class var0, String var1, Class var2, int var3, Class[] var4);

    private static Method d(Class clazz, String string, Class clazz2, int n, Class[] classArray) {
        Method method = 6W.c(clazz, string, clazz2, n, classArray);
        if (method != null) {
            return method;
        }
        Class<?>[] classArray2 = clazz.getInterfaces();
        if (classArray2 != null) {
            for (int i = 0; i < classArray2.length; ++i) {
                method = 6W.d(classArray2[i], string, clazz2, n, classArray);
                if (method == null) continue;
                return method;
            }
        }
        return null;
    }

    private static Method h(long l, long l2) {
        int n = 6W.e(l, l2);
        Object object = t[n];
        if (object instanceof String) {
            Class<?>[] classArray;
            Class clazz;
            Class clazz2;
            Class[] classArray2;
            int n2;
            String string;
            Class clazz3;
            block10: {
                String string2 = u[n];
                int n3 = string2.indexOf(8);
                clazz3 = 6W.f(Long.parseLong(string2.substring(0, n3), 36), 0L);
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
                    clazz2 = 6W.f(Long.parseLong(string2.substring(n6, n7), 36), 0L);
                    if (i < n2) {
                        classArray2[i] = clazz2;
                    }
                    n6 = n7 + 1;
                }
                clazz = clazz3;
                do {
                    if ((classArray = 6W.c(clazz, string, clazz2, n2, classArray2)) != null) {
                        6W.t[n] = classArray;
                        return classArray;
                    }
                    if (clazz.getName().equals( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6W.class, 21840))) break block10;
                } while ((clazz = clazz.getSuperclass()) != null);
                clazz = 6W.f( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6W.class, 36360), 0L);
            }
            clazz = clazz3;
            while (true) {
                if ((classArray = clazz.getInterfaces()) != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        Method method = 6W.d(classArray[i], string, clazz2, n2, classArray2);
                        if (method == null) continue;
                        6W.t[n] = method;
                        return method;
                    }
                }
                if (clazz.getName().equals( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6W.class, 21841))) break;
                if ((clazz = clazz.getSuperclass()) != null) continue;
                clazz = 6W.f( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6W.class, 36361), 0L);
            }
            StringBuffer stringBuffer = new StringBuffer();
            stringBuffer.append( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6W.class, 21842)).append(clazz3.getName()).append(' ').append(clazz2.getName()).append(' ').append(string).append('(');
            int n8 = 0;
            while (n8 < n2) {
                stringBuffer.append(classArray2[n8].getName());
                if (++n8 >= n2) continue;
                stringBuffer.append( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6W.class, 21843));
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
            if (c == 'O' || c == 'B' || c == '\u00c8' || c == '\u00a3') {
                field = 6W.g(l, l2);
                Class<?> clazz = field.getDeclaringClass();
                String string2 = field.getName();
                Class<?> clazz2 = field.getType();
                methodHandle = c == 'O' ? lookup.findGetter(clazz, string2, clazz2) : (c == 'B' ? lookup.findSetter(clazz, string2, clazz2) : (c == '\u00c8' ? lookup.findStaticGetter(clazz, string2, clazz2) : lookup.findStaticSetter(clazz, string2, clazz2)));
            } else {
                method = 6W.h(l, l2);
                Class<?> clazz = method.getDeclaringClass();
                String string3 = method.getName();
                MethodType methodType2 = MethodType.methodType(method.getReturnType(), method.getParameterTypes());
                methodHandle = c == '\u00de' ? lookup.findVirtual(clazz, string3, methodType2) : (c == 'I' ? lookup.findStatic(clazz, string3, methodType2) : lookup.findSpecial(clazz, string3, methodType2, clazz));
            }
            return MethodHandles.dropArguments(methodHandle, methodType.parameterCount() - 2, new Class[]{Long.TYPE, Long.TYPE});
        }
        catch (Exception exception) {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append(exception.getClass().getName()).append( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6W.class, 21844)).append(field != null ? field.toString() : (method != null ? method.toString() : ( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6W.class, 21845)))).append( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6W.class, 21846)).append(exception.toString());
            throw new RuntimeException(stringBuilder.toString());
        }
    }

    private static Object b(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, MethodType methodType, Object[] objectArray) {
        int n = objectArray.length - 2;
        long l = (Long)objectArray[n];
        long l2 = (Long)objectArray[++n];
        MethodHandle methodHandle = 6W.b(lookup, mutableCallSite, string, methodType, l, l2);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(methodHandle, methodType));
        return methodHandle.asSpreader(Object[].class, objectArray.length).invoke(objectArray);
    }

    private static CallSite g(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        try {
            mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(cfr_ldc_3().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string, methodType), methodType));
        }
        catch (Exception exception) {
            throw new RuntimeException(( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6W.class, 21847)) + ( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6W.class, 21848)) + string + ( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6W.class, 21849)) + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle cfr_ldc_0() {
        try {
            return MethodHandles.lookup().findStatic(6W.class, "a", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/Object;", null));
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
            return MethodHandles.lookup().findStatic(6W.class, "c", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)I", null));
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
            return MethodHandles.lookup().findStatic(6W.class, "e", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)J", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle cfr_ldc_3() {
        try {
            return MethodHandles.lookup().findStatic(6W.class, "b", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;[Ljava/lang/Object;)Ljava/lang/Object;", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }
}

