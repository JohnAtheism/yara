/*
 * Decompiled with CFR 0.152.
 */
package dev.krypton;

import a.b804821ee8d998c32.a;
import dev.krypton.0K;
import dev.krypton.0Z;
import dev.krypton.1E;
import dev.krypton.2K;
import dev.krypton.2l;
import dev.krypton.3T;
import dev.krypton.3Y;
import dev.krypton.49;
import dev.krypton.4X;
import dev.krypton.4Z;
import dev.krypton.4j;
import dev.krypton.5u;
import dev.krypton.71;
import dev.krypton.7G;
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
import java.util.ArrayList;
import java.util.BitSet;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import java.util.stream.Stream;
import javax.crypto.Cipher;
import javax.crypto.SecretKey;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;
import net.minecraft.class_1923;
import net.minecraft.class_2338;
import net.minecraft.class_243;
import net.minecraft.class_2791;
import net.minecraft.class_2818;
import net.minecraft.class_2919;
import net.minecraft.class_5321;
import net.minecraft.class_5819;
import net.minecraft.class_638;
import net.minecraft.class_6880;

/*
 * Illegal identifiers - consider using --renameillegalidents true
 * Duplicate member names - consider using --renamedupmembers true
 * Uses jvm11+ dynamic constants - pseudocode provided - see https://www.benf.org/other/cfr/dynamic-constants.html
 */
public class 6i
extends 5u {
    private final Map 5;
    private 49 9;
    private 4X 6;
    private 4j 8;
    private 4j 2;
    private 4j 3;
    private 4Z 4;
    private long 1;
    private Map 0;
    private static final long b;
    private static final String[] c;
    private static final String[] d;
    private static final Map e;
    private static final long[] i;
    private static final Integer[] j;
    private static final Map k;
    private static final Object[] o;
    private static final String[] p;
    private static transient /* synthetic */ String oClAunnyYp = "LW+1JyYu6mHVMTAY5UwneZMFiBc3gyeJo7/AqXBycJU=";

    public 6i(long l) {
        long l2 = ((l = b ^ l) ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6i.class, 39383))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6i.class, 39384));
        super(l2);
        this.5 = new ConcurrentHashMap();
    }

    @Override
    public native void 0(Object[] var1);

    @Override
    public native void 4();

    @Override
    public native void 3();

    /*
     * Exception decompiling
     */
    @3T
    public void 6(71 var1_1) {
        /*
         * This method has failed to decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
         * 
         * org.benf.cfr.reader.util.ConfusedCFRException: Tried to end blocks [11[FORLOOP]], but top level block is 4[TRYBLOCK]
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
    private void 6K(Object[] var1_1) {
        block26: {
            block25: {
                var3_2 = (71)var1_1[2];
                var6_3 = (Integer)var1_1[0];
                var4_4 = (Long)var1_1[3];
                v0 = var4_4 = 6i.b ^ var4_4;
                var7_5 = (v0 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6i.class, 39405))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6i.class, 39406));
                var9_6 = (v0 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6i.class, 39407))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6i.class, 39408));
                var11_7 = (v0 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6i.class, 39409))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6i.class, 39410));
                var13_8 = (v0 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6i.class, 39411))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6i.class, 39412));
                var15_9 = (v0 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6i.class, 39413))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6i.class, 39414));
                var17_10 = (v0 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6i.class, 39415))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6i.class, 39416));
                var19_11 = 7G.1();
                var20_12 = 6i.e("O", (int)var6_3, (int)((Integer)var1_1[1]), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6i.class, 39417)), (long)var4_4);
                try {
                    try {
                        v1 = this;
                        if (var19_11 != null) break block25;
                        if (6i.e("\u00d5", (Object)6i.e("\u00c4", (Object)v1, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6i.class, 39418)), (long)var4_4), (Object)6i.e("O", (long)var20_12, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6i.class, 39419)), (long)var4_4), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6i.class, 39420)), (long)var4_4) == false) break block26;
                    }
                    catch (NumberFormatException v2) {
                        throw 6i.a(v2);
                    }
                    v1 = 6i.e("\u00d5", (Object)6i.e("\u00c4", (Object)this, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6i.class, 39421)), (long)var4_4), (Object)6i.e("O", (long)var20_12, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6i.class, 39422)), (long)var4_4), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6i.class, 39423)), (long)var4_4);
                }
                catch (NumberFormatException v3) {
                    throw 6i.a(v3);
                }
            }
            var22_13 = (Map)v1;
            var23_14 = 6i.e("\u00d5", (Object)6i.e("\u00d5", (Object)var22_13, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6i.class, 39424)), (long)var4_4), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6i.class, 39425)), (long)var4_4);
            block12: while (6i.e("\u00d5", (Object)var23_14, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6i.class, 39426)), (long)var4_4) != false) {
                var24_15 = (Map.Entry)6i.e("\u00d5", (Object)var23_14, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6i.class, 39427)), (long)var4_4);
                v4 = 6i.e("\u00d5", (Object)var24_15, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6i.class, 39428)), (long)var4_4);
                block13: while (true) {
                    var25_16 = (0K)v4;
                    var26_17 = false;
                    do {
                        block27: {
                            v5 = new Object[1];
                            v5[0] = var11_7;
                            var27_18 = 6i.e("\u00d5", (Object)6i.e("\u00d5", (Object)6i.e("\u00c4", (Object)this, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6i.class, 39429)), (long)var4_4), (Object)v5, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6i.class, 39430)), (long)var4_4), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6i.class, 39431)), (long)var4_4);
                            block15: while (6i.e("\u00d5", (Object)var27_18, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6i.class, 39432)), (long)var4_4) != false) {
                                var28_19 = (3Y)6i.e("\u00d5", (Object)var27_18, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6i.class, 39433)), (long)var4_4);
                                do {
                                    block29: {
                                        block28: {
                                            try {
                                                try {
                                                    v6 = var19_11;
                                                    if (( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6i.class, 39434)) >= var4_4) {
                                                        if (v6 != null) break block27;
                                                        v6 = var19_11;
                                                    }
                                                    if (var4_4 < ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6i.class, 39435))) {
                                                        if (v6 != null) break block28;
                                                    }
                                                    ** GOTO lbl71
                                                }
                                                catch (NumberFormatException v7) {
                                                    throw 6i.a(v7);
                                                }
                                                v8 = new Object[1];
                                                v8[0] = var9_6;
                                                v9 = new Object[1];
                                                v9[0] = var9_6;
                                                if (6i.e("\u00d5", (Object)6i.e("\u00c4", (Object)var25_16, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6i.class, 39436)), (long)var4_4), (Object)v8, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6i.class, 39437)), (long)var4_4) == 6i.e("\u00d5", (Object)6i.e("\u00d5", (Object)var28_19, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6i.class, 39438)), (long)var4_4), (Object)v9, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6i.class, 39439)), (long)var4_4)) {
                                                }
                                                ** GOTO lbl74
                                            }
                                            catch (NumberFormatException v10) {
                                                throw 6i.a(v10);
                                            }
                                            var26_17 = true;
                                        }
                                        v6 = var19_11;
lbl71:
                                        // 2 sources

                                        if (var4_4 < ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6i.class, 39440))) {
                                            if (v6 == null) break block15;
                                        }
                                        break block29;
lbl74:
                                        // 2 sources

                                        v6 = var19_11;
                                    }
                                    if (v6 == null) continue block15;
                                } while (( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6i.class, 39441)) <= var4_4);
                                break;
                                catch (NumberFormatException v11) {
                                    throw 6i.a(v11);
                                }
                            }
                            try {
                                if (!var26_17) {
                                    continue block12;
                                }
                            }
                            catch (NumberFormatException v12) {
                                throw 6i.a(v12);
                            }
                        }
                        var27_18 = 6i.e("\u00c4", (Object)var25_16, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6i.class, 39442)), (long)var4_4);
                        var28_19 = new 2l((int)6i.e("\u00c4", (Object)var27_18, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6i.class, 39443)), (long)var4_4), (int)6i.e("\u00c4", (Object)var27_18, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6i.class, 39444)), (long)var4_4), (int)6i.e("\u00c4", (Object)var27_18, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6i.class, 39445)), (long)var4_4), (int)6i.c("t", (int)( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 6i.class, 4797)), (long)(( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6i.class, 39446)) ^ var4_4)), var17_10);
                        block17: while (true) {
                            var29_20 = 6i.e("\u00d5", (Object)((Set)6i.e("\u00d5", (Object)var24_15, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6i.class, 39447)), (long)var4_4)), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6i.class, 39448)), (long)var4_4);
                            while (6i.e("\u00d5", (Object)var29_20, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6i.class, 39449)), (long)var4_4) != false) {
                                v4 = (class_243)6i.e("\u00d5", (Object)var29_20, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6i.class, 39450)), (long)var4_4);
                                if (var19_11 != null) continue block13;
                                var30_21 = v4;
                                v13 = new Object[11];
                                v13[10] = var15_9;
                                v13[9] = 0;
                                v13[8] = 6i.e("\u00a5", (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6i.class, 39458)), (long)var4_4);
                                v13[7] = var28_19;
                                v13[6] = var28_19;
                                v13[5] = (double)(6i.e("\u00c4", (Object)var30_21, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6i.class, 39457)), (long)var4_4) + ( /* dynamic constant */ (double)Constants.cd("c", MethodHandles.lookup(), "cd", 6i.class, 2319)));
                                v13[4] = (double)(6i.e("\u00c4", (Object)var30_21, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6i.class, 39456)), (long)var4_4) + ( /* dynamic constant */ (double)Constants.cd("c", MethodHandles.lookup(), "cd", 6i.class, 2318)));
                                v13[3] = (double)(6i.e("\u00c4", (Object)var30_21, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6i.class, 39455)), (long)var4_4) + ( /* dynamic constant */ (double)Constants.cd("c", MethodHandles.lookup(), "cd", 6i.class, 2317)));
                                v13[2] = (double)6i.e("\u00c4", (Object)var30_21, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6i.class, 39454)), (long)var4_4);
                                v13[1] = (double)6i.e("\u00c4", (Object)var30_21, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6i.class, 39453)), (long)var4_4);
                                v13[0] = (double)6i.e("\u00c4", (Object)var30_21, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6i.class, 39452)), (long)var4_4);
                                6i.e("\u00d5", (Object)6i.e("\u00c4", (Object)var3_2, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6i.class, 39451)), (long)var4_4), (Object)v13, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6i.class, 39459)), (long)var4_4);
                                if (var4_4 >= ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6i.class, 39460))) continue block17;
                                if (6i.e("\u00d5", (Object)6i.e("\u00c4", (Object)this, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6i.class, 39461)), (long)var4_4), (long)var13_8, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6i.class, 39462)), (long)var4_4) != false) {
                                    var31_22 = new 2l((int)6i.e("\u00c4", (Object)var27_18, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6i.class, 39463)), (long)var4_4), (int)6i.e("\u00c4", (Object)var27_18, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6i.class, 39464)), (long)var4_4), (int)6i.e("\u00c4", (Object)var27_18, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6i.class, 39465)), (long)var4_4), (int)6i.c("t", (int)( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 6i.class, 4798)), (long)(( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6i.class, 39466)) ^ var4_4)), var17_10);
                                    v14 = new Object[8];
                                    v14[7] = var31_22;
                                    v14[6] = (double)(6i.e("\u00c4", (Object)var30_21, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6i.class, 39476)), (long)var4_4) + ( /* dynamic constant */ (double)Constants.cd("c", MethodHandles.lookup(), "cd", 6i.class, 2322)));
                                    v14[5] = (double)(6i.e("\u00c4", (Object)var30_21, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6i.class, 39475)), (long)var4_4) + ( /* dynamic constant */ (double)Constants.cd("c", MethodHandles.lookup(), "cd", 6i.class, 2321)));
                                    v14[4] = (double)(6i.e("\u00c4", (Object)var30_21, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6i.class, 39474)), (long)var4_4) + ( /* dynamic constant */ (double)Constants.cd("c", MethodHandles.lookup(), "cd", 6i.class, 2320)));
                                    v14[3] = (double)6i.e("\u00c4", (Object)6i.e("\u00a5", (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6i.class, 39472)), (long)var4_4), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6i.class, 39473)), (long)var4_4);
                                    v14[2] = (double)6i.e("\u00c4", (Object)6i.e("\u00a5", (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6i.class, 39470)), (long)var4_4), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6i.class, 39471)), (long)var4_4);
                                    v14[1] = var7_5;
                                    v14[0] = (double)6i.e("\u00c4", (Object)6i.e("\u00a5", (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6i.class, 39468)), (long)var4_4), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6i.class, 39469)), (long)var4_4);
                                    6i.e("\u00d5", (Object)6i.e("\u00c4", (Object)var3_2, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6i.class, 39467)), (long)var4_4), (Object)v14, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6i.class, 39477)), (long)var4_4);
                                }
                                if (var19_11 == null) continue;
                            }
                            break;
                        }
                    } while (var4_4 > ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6i.class, 39478)));
                    break;
                }
                if (var19_11 == null) continue;
            }
        }
    }

    @3T
    public void 6(2K k) {
        0Z[] zArray;
        long l;
        block11: {
            block10: {
                CallSite callSite;
                block9: {
                    l = b ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6i.class, 39479));
                    long l2 = (l ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6i.class, 39480))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6i.class, 39481));
                    zArray = 7G.1();
                    try {
                        try {
                            callSite = 6i.e("\u00d5", (Object)6i.e("\u00c4", (Object)this, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6i.class, 39482)), (long)l), (long)l2, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6i.class, 39483)), (long)l);
                            if (zArray != null) break block9;
                            if (callSite == false) break block10;
                        }
                        catch (NumberFormatException numberFormatException) {
                            throw 6i.a(numberFormatException);
                        }
                        callSite = 6i.e("\u00d5", (Object)6i.e("\u00c4", (Object)k, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6i.class, 39484)), (long)l), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6i.class, 39485)), (long)l);
                    }
                    catch (NumberFormatException numberFormatException) {
                        throw 6i.a(numberFormatException);
                    }
                }
                if (callSite == false) break block11;
            }
            return;
        }
        CallSite callSite = 6i.e("\u00d5", (Object)new class_1923((class_2338)6i.e("\u00c4", (Object)k, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6i.class, 39486)), (long)l)), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6i.class, 39487)), (long)l);
        if (6i.e("\u00d5", (Object)6i.e("\u00c4", (Object)this, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6i.class, 39488)), (long)l), (Object)6i.e("O", (long)callSite, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6i.class, 39489)), (long)l), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6i.class, 39490)), (long)l) != false) {
            CallSite callSite2 = 6i.e("O", (Object)6i.e("\u00c4", (Object)k, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6i.class, 39491)), (long)l), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6i.class, 39492)), (long)l);
            CallSite callSite3 = 6i.e("\u00d5", (Object)6i.e("\u00d5", (Object)((Map)((Object)6i.e("\u00d5", (Object)6i.e("\u00c4", (Object)this, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6i.class, 39493)), (long)l), (Object)6i.e("O", (long)callSite, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6i.class, 39494)), (long)l), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6i.class, 39495)), (long)l))), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6i.class, 39496)), (long)l), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6i.class, 39497)), (long)l);
            while (6i.e("\u00d5", (Object)callSite3, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6i.class, 39498)), (long)l) != false) {
                Set set = (Set)((Object)6i.e("\u00d5", (Object)callSite3, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6i.class, 39499)), (long)l));
                6i.e("\u00d5", (Object)set, (Object)callSite2, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6i.class, 39500)), (long)l);
                if (zArray == null) continue;
            }
        }
    }

    private void 4z(Object[] objectArray) {
        long l = (Long)objectArray[0];
        long l2 = l = b ^ l;
        long l3 = (l2 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6i.class, 39501))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6i.class, 39502));
        long l4 = (l2 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6i.class, 39503))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6i.class, 39504));
        0Z[] zArray = 7G.1();
        try {
            if (6i.e("\u00c4", (Object)6i.e("\u00c4", (Object)this, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6i.class, 39505)), (long)l), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6i.class, 39506)), (long)l) == null) {
                return;
            }
        }
        catch (NumberFormatException numberFormatException) {
            throw 6i.a(numberFormatException);
        }
        Object[] objectArray2 = new Object[1];
        objectArray2[0] = l3;
        CallSite callSite = 6i.e("\u00d5", (Object)6i.e("O", (Object)objectArray2, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6i.class, 39507)), (long)l), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6i.class, 39508)), (long)l);
        while (6i.e("\u00d5", (Object)callSite, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6i.class, 39509)), (long)l) != false) {
            class_2818 class_28182 = (class_2818)6i.e("\u00d5", (Object)callSite, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6i.class, 39510)), (long)l);
            Object[] objectArray3 = new Object[2];
            objectArray3[1] = class_28182;
            objectArray3[0] = l4;
            6i.e("\u00d5", (Object)this, (Object)objectArray3, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6i.class, 39511)), (long)l);
            if (zArray == null) continue;
        }
    }

    private void 44(Object[] objectArray) {
        block5: {
            6i i;
            long l;
            long l2;
            block4: {
                l2 = (Long)objectArray[0];
                long l3 = l2 = b ^ l2;
                long l4 = (l3 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6i.class, 39512))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6i.class, 39513));
                l = (l3 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6i.class, 39514))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6i.class, 39515));
                0Z[] zArray = 7G.1();
                try {
                    try {
                        i = this;
                        if (zArray != null) break block4;
                        Object[] objectArray2 = new Object[1];
                        objectArray2[0] = l4;
                        6i.e("h", (Object)i, (Map)((Object)6i.e("O", (Object)objectArray2, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6i.class, 39516)), (long)l2)), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6i.class, 39517)), (long)l2);
                        6i.e("\u00d5", (Object)6i.e("\u00c4", (Object)this, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6i.class, 39518)), (long)l2), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6i.class, 39519)), (long)l2);
                        if (6i.e("\u00c4", (Object)6i.e("\u00c4", (Object)this, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6i.class, 39520)), (long)l2), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6i.class, 39521)), (long)l2) == null) break block5;
                    }
                    catch (NumberFormatException numberFormatException) {
                        throw 6i.a(numberFormatException);
                    }
                    i = this;
                }
                catch (NumberFormatException numberFormatException) {
                    throw 6i.a(numberFormatException);
                }
            }
            Object[] objectArray3 = new Object[1];
            objectArray3[0] = l;
            6i.e("\u00d5", (Object)i, (Object)objectArray3, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6i.class, 39522)), (long)l2);
        }
    }

    @3T
    public void 6(1E e) {
        long l = b ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6i.class, 39523));
        long l2 = (l ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6i.class, 39524))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6i.class, 39525));
        CallSite callSite = 6i.e("\u00d5", (Object)6i.e("\u00c4", (Object)6i.e("\u00c4", (Object)this, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6i.class, 39526)), (long)l), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6i.class, 39527)), (long)l), (int)6i.e("\u00d5", (Object)6i.e("\u00c4", (Object)e, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6i.class, 39528)), (long)l), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6i.class, 39529)), (long)l), (int)6i.e("\u00d5", (Object)6i.e("\u00c4", (Object)e, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6i.class, 39530)), (long)l), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6i.class, 39531)), (long)l), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6i.class, 39532)), (long)l);
        Object[] objectArray = new Object[2];
        objectArray[1] = callSite;
        objectArray[0] = l2;
        6i.e("\u00d5", (Object)this, (Object)objectArray, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6i.class, 39533)), (long)l);
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private void 2M(Object[] objectArray) {
        6i i;
        Object object;
        long l = (Long)objectArray[0];
        class_2791 class_27912 = (class_2791)objectArray[1];
        long l2 = l = b ^ l;
        long l3 = (l2 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6i.class, 39534))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6i.class, 39535));
        long l4 = (l2 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6i.class, 39536))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6i.class, 39537));
        long l5 = (l2 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6i.class, 39538))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6i.class, 39539));
        long l6 = (l2 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6i.class, 39540))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6i.class, 39541));
        int n = (int)(l6 >>> 32);
        int n2 = (int)(l6 << 32 >>> 32);
        long l7 = (l2 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6i.class, 39542))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6i.class, 39543));
        0Z[] zArray = 7G.1();
        try {
            if (6i.e("\u00c4", (Object)this, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6i.class, 39544)), (long)l) == null) {
                return;
            }
        }
        catch (NumberFormatException numberFormatException) {
            throw 6i.a(numberFormatException);
        }
        CallSite callSite = 6i.e("\u00d5", (Object)class_27912, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6i.class, 39545)), (long)l);
        CallSite callSite2 = 6i.e("\u00d5", (Object)callSite, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6i.class, 39546)), (long)l);
        CallSite callSite3 = 6i.e("\u00c4", (Object)6i.e("\u00c4", (Object)this, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6i.class, 39547)), (long)l), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6i.class, 39548)), (long)l);
        try {
            try {
                if (6i.e("\u00d5", (Object)6i.e("\u00c4", (Object)this, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6i.class, 39549)), (long)l), (Object)6i.e("O", (long)callSite2, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6i.class, 39550)), (long)l), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6i.class, 39551)), (long)l) != false) return;
                if (callSite3 == null) {
                    return;
                }
            }
            catch (NumberFormatException numberFormatException) {
                throw 6i.a(numberFormatException);
            }
        }
        catch (NumberFormatException numberFormatException) {
            throw 6i.a(numberFormatException);
        }
        HashSet hashSet = new HashSet();
        6i.e("\u00d5", (Object)6i.e("O", (Object)callSite, (int)1, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6i.class, 39552)), (long)l), arg_0 -> 6i.8((class_638)callSite3, l4, hashSet, arg_0), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6i.class, 39553)), (long)l);
        Set set = (Set)((Object)6i.e("\u00d5", (Object)6i.e("\u00d5", (Object)6i.e("\u00d5", hashSet, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6i.class, 39554)), (long)l), arg_0 -> this.3(n, n2, arg_0), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6i.class, 39555)), (long)l), (Object)6i.e("O", (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6i.class, 39556)), (long)l), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6i.class, 39557)), (long)l));
        reference var22_16 = 6i.e("\u00c4", (Object)callSite, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6i.class, 39558)), (long)l) << 4;
        reference var23_17 = 6i.e("\u00c4", (Object)callSite, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6i.class, 39559)), (long)l) << 4;
        class_2919 class_29192 = new class_2919((class_5819)6i.e("\u00d5", (Object)6i.e("\u00a5", (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6i.class, 39560)), (long)l), (long)0L, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6i.class, 39561)), (long)l));
        CallSite callSite4 = 6i.e("\u00d5", (Object)class_29192, (long)6i.e("\u00c4", (Object)this, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6i.class, 39562)), (long)l), (int)var22_16, (int)var23_17, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6i.class, 39563)), (long)l);
        HashMap hashMap = new HashMap();
        CallSite callSite5 = 6i.e("\u00d5", (Object)set, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6i.class, 39564)), (long)l);
        block28: while (6i.e("\u00d5", (Object)callSite5, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6i.class, 39565)), (long)l) != false) {
            object = 6i.e("\u00d5", (Object)callSite5, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6i.class, 39566)), (long)l);
            do {
                block43: {
                    if (zArray != null) return;
                    0K k = (0K)object;
                    HashSet hashSet2 = new HashSet();
                    6i.e("\u00d5", (Object)class_29192, (long)callSite4, (int)6i.e("\u00c4", (Object)k, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6i.class, 39567)), (long)l), (int)6i.e("\u00c4", (Object)k, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6i.class, 39568)), (long)l), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6i.class, 39569)), (long)l);
                    CallSite callSite6 = 6i.e("\u00d5", (Object)6i.e("\u00c4", (Object)k, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6i.class, 39570)), (long)l), (Object)class_29192, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6i.class, 39571)), (long)l);
                    int n3 = 0;
                    while (n3 < callSite6) {
                        block42: {
                            block38: {
                                CallSite callSite7;
                                class_2338 class_23382;
                                block39: {
                                    block40: {
                                        reference v6;
                                        block35: {
                                            class_2919 class_29193;
                                            block37: {
                                                block36: {
                                                    try {
                                                        try {
                                                            try {
                                                                try {
                                                                    try {
                                                                        object = k;
                                                                        if (zArray != null) return;
                                                                        reference cfr_temp_0 = 6i.e("\u00c4", (Object)object, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6i.class, 39572)), (long)l) - ( /* dynamic constant */ (float)Constants.cf("c", MethodHandles.lookup(), "cf", 6i.class, 628));
                                                                        v6 = cfr_temp_0 == 0 ? 0 : (cfr_temp_0 > 0 ? 1 : -1);
                                                                        if (zArray != null) break block35;
                                                                    }
                                                                    catch (NumberFormatException numberFormatException) {
                                                                        throw 6i.a(numberFormatException);
                                                                    }
                                                                    if (v6 == false) break block36;
                                                                }
                                                                catch (NumberFormatException numberFormatException) {
                                                                    throw 6i.a(numberFormatException);
                                                                }
                                                                class_29193 = class_29192;
                                                                if (zArray != null) break block37;
                                                            }
                                                            catch (NumberFormatException numberFormatException) {
                                                                throw 6i.a(numberFormatException);
                                                            }
                                                            if (!(6i.e("\u00d5", (Object)class_29193, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6i.class, 39573)), (long)l) >= ( /* dynamic constant */ (float)Constants.cf("c", MethodHandles.lookup(), "cf", 6i.class, 629)) / 6i.e("\u00c4", (Object)k, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6i.class, 39574)), (long)l))) break block36;
                                                            break block38;
                                                        }
                                                        catch (NumberFormatException numberFormatException) {
                                                            throw 6i.a(numberFormatException);
                                                        }
                                                    }
                                                    catch (NumberFormatException numberFormatException) {
                                                        throw 6i.a(numberFormatException);
                                                    }
                                                }
                                                class_29193 = class_29192;
                                            }
                                            v6 = 6i.e("\u00d5", (Object)class_29193, (int)6i.c("t", (int)( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 6i.class, 4799)), (long)(( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6i.class, 39575)) ^ l)), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6i.class, 39576)), (long)l) + var22_16;
                                        }
                                        reference var33_26 = v6;
                                        reference var34_27 = 6i.e("\u00d5", (Object)class_29192, (int)6i.c("t", (int)( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 6i.class, 4800)), (long)(( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6i.class, 39577)) ^ l)), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6i.class, 39578)), (long)l) + var23_17;
                                        CallSite callSite8 = 6i.e("\u00d5", (Object)6i.e("\u00c4", (Object)k, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6i.class, 39579)), (long)l), (Object)class_29192, (Object)6i.e("\u00c4", (Object)k, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6i.class, 39580)), (long)l), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6i.class, 39581)), (long)l);
                                        class_23382 = new class_2338((int)var33_26, (int)callSite8, (int)var34_27);
                                        class_5321 class_53212 = (class_5321)6i.e("\u00d5", (Object)6i.e("\u00d5", (Object)6i.e("\u00d5", (Object)class_27912, (int)var33_26, (int)callSite8, (int)var34_27, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6i.class, 39582)), (long)l), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6i.class, 39583)), (long)l), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6i.class, 39584)), (long)l);
                                        try {
                                            Object[] objectArray2 = new Object[2];
                                            objectArray2[1] = class_53212;
                                            objectArray2[0] = l3;
                                            callSite7 = 6i.e("\u00d5", (Object)6i.e("\u00d5", (Object)this, (Object)objectArray2, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6i.class, 39585)), (long)l), (Object)k, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6i.class, 39586)), (long)l);
                                            if (( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6i.class, 39587)) < l || zArray != null) break block39;
                                            if (callSite7 != false) break block40;
                                        }
                                        catch (NumberFormatException numberFormatException) {
                                            throw 6i.a(numberFormatException);
                                        }
                                        if (( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6i.class, 39588)) >= l) break block38;
                                    }
                                    callSite7 = 6i.e("\u00c4", (Object)k, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6i.class, 39589)), (long)l);
                                }
                                try {
                                    block41: {
                                        try {
                                            try {
                                                if (zArray != null) break block38;
                                                if (callSite7 == false) break block41;
                                            }
                                            catch (NumberFormatException numberFormatException) {
                                                throw 6i.a(numberFormatException);
                                            }
                                            Object[] objectArray3 = new Object[5];
                                            objectArray3[4] = (int)6i.e("\u00c4", (Object)k, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6i.class, 39590)), (long)l);
                                            objectArray3[3] = class_23382;
                                            objectArray3[2] = class_29192;
                                            objectArray3[1] = callSite3;
                                            objectArray3[0] = l7;
                                            6i.e("\u00d5", hashSet2, (Object)6i.e("\u00d5", (Object)this, (Object)objectArray3, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6i.class, 39591)), (long)l), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6i.class, 39592)), (long)l);
                                            if (( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6i.class, 39593)) < l) break block42;
                                            if (zArray == null) break block38;
                                        }
                                        catch (NumberFormatException numberFormatException) {
                                            throw 6i.a(numberFormatException);
                                        }
                                    }
                                    Object[] objectArray4 = new Object[6];
                                    objectArray4[5] = Float.valueOf((float)6i.e("\u00c4", (Object)k, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6i.class, 39595)), (long)l));
                                    objectArray4[4] = (int)6i.e("\u00c4", (Object)k, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6i.class, 39594)), (long)l);
                                    objectArray4[3] = class_23382;
                                    objectArray4[2] = class_29192;
                                    objectArray4[1] = l5;
                                    objectArray4[0] = callSite3;
                                    callSite7 = 6i.e("\u00d5", hashSet2, (Object)6i.e("\u00d5", (Object)this, (Object)objectArray4, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6i.class, 39596)), (long)l), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6i.class, 39597)), (long)l);
                                }
                                catch (NumberFormatException numberFormatException) {
                                    throw 6i.a(numberFormatException);
                                }
                            }
                            ++n3;
                        }
                        if (zArray == null) continue;
                    }
                    try {
                        Object object2;
                        try {
                            if (( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6i.class, 39598)) <= l) return;
                            object2 = hashSet2;
                            if (zArray != null || 6i.e("\u00d5", object2, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6i.class, 39599)), (long)l) != false) break block43;
                        }
                        catch (NumberFormatException numberFormatException) {
                            throw 6i.a(numberFormatException);
                        }
                        object2 = 6i.e("\u00d5", hashMap, (Object)k, hashSet2, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6i.class, 39600)), (long)l);
                    }
                    catch (NumberFormatException numberFormatException) {
                        throw 6i.a(numberFormatException);
                    }
                }
                if (zArray == null) continue block28;
                i = this;
            } while (( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6i.class, 39601)) < l);
        }
        object = 6i.e("\u00d5", (Object)6i.e("\u00c4", (Object)i, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6i.class, 39602)), (long)l), (Object)6i.e("O", (long)callSite2, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6i.class, 39603)), (long)l), hashMap, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6i.class, 39604)), (long)l);
    }

    private List 8(Object[] objectArray) {
        Object object;
        block4: {
            6i i;
            long l;
            long l2;
            long l3;
            block5: {
                block6: {
                    l3 = (Long)objectArray[0];
                    class_5321 class_53212 = (class_5321)objectArray[1];
                    l3 = b ^ l3;
                    0Z[] zArray = 7G.1();
                    try {
                        try {
                            object = this;
                            if (zArray != null) break block4;
                            l2 =  /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6i.class, 39605);
                            l = l3;
                            if (( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6i.class, 39606)) < l3) break block5;
                            if (6i.e("\u00d5", (Object)6i.e("\u00c4", (Object)object, (long)l2, (long)l), (Object)class_53212, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6i.class, 39607)), (long)l3) == false) break block6;
                        }
                        catch (NumberFormatException numberFormatException) {
                            throw 6i.a(numberFormatException);
                        }
                        return (List)((Object)6i.e("\u00d5", (Object)6i.e("\u00c4", (Object)this, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6i.class, 39608)), (long)l3), (Object)class_53212, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6i.class, 39609)), (long)l3));
                    }
                    catch (NumberFormatException numberFormatException) {
                        throw 6i.a(numberFormatException);
                    }
                }
                i = this;
                l2 =  /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6i.class, 39610);
                l = l3;
            }
            object = 6i.e("\u00d5", (Object)6i.e("\u00d5", (Object)6i.e("\u00d5", (Object)6i.e("\u00d5", (Object)6i.e("\u00c4", (Object)i, (long)l2, (long)l), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6i.class, 39611)), (long)l3), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6i.class, 39612)), (long)l3), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6i.class, 39613)), (long)l3), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6i.class, 39614)), (long)l3);
        }
        return (List)object;
    }

    /*
     * WARNING - void declaration
     */
    private ArrayList 1(Object[] objectArray) {
        int n = (Integer)objectArray[4];
        class_2919 class_29192 = (class_2919)objectArray[2];
        class_2338 class_23382 = (class_2338)objectArray[3];
        long l = (Long)objectArray[1];
        class_638 class_6382 = (class_638)objectArray[0];
        float f = ((Float)objectArray[5]).floatValue();
        long l2 = ((l = b ^ l) ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6i.class, 39615))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6i.class, 39616));
        reference var12_9 = 6i.e("\u00d5", (Object)class_29192, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6i.class, 39617)), (long)l) * ( /* dynamic constant */ (float)Constants.cf("c", MethodHandles.lookup(), "cf", 6i.class, 630));
        float f2 = (float)n / ( /* dynamic constant */ (float)Constants.cf("c", MethodHandles.lookup(), "cf", 6i.class, 631));
        0Z[] zArray = 7G.1();
        CallSite callSite = 6i.e("O", (float)(((float)n / ( /* dynamic constant */ (float)Constants.cf("c", MethodHandles.lookup(), "cf", 6i.class, 632)) * ( /* dynamic constant */ (float)Constants.cf("c", MethodHandles.lookup(), "cf", 6i.class, 633)) + ( /* dynamic constant */ (float)Constants.cf("c", MethodHandles.lookup(), "cf", 6i.class, 634))) / ( /* dynamic constant */ (float)Constants.cf("c", MethodHandles.lookup(), "cf", 6i.class, 635))), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6i.class, 39618)), (long)l);
        double d2 = (double)6i.e("\u00d5", (Object)class_23382, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6i.class, 39619)), (long)l) + 6i.e("O", (double)((double)var12_9), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6i.class, 39620)), (long)l) * (double)f2;
        double d3 = (double)6i.e("\u00d5", (Object)class_23382, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6i.class, 39621)), (long)l) - 6i.e("O", (double)((double)var12_9), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6i.class, 39622)), (long)l) * (double)f2;
        double d4 = (double)6i.e("\u00d5", (Object)class_23382, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6i.class, 39623)), (long)l) + 6i.e("O", (double)((double)var12_9), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6i.class, 39624)), (long)l) * (double)f2;
        double d5 = (double)6i.e("\u00d5", (Object)class_23382, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6i.class, 39625)), (long)l) - 6i.e("O", (double)((double)var12_9), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6i.class, 39626)), (long)l) * (double)f2;
        double d6 = (double)(6i.e("\u00d5", (Object)class_23382, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6i.class, 39627)), (long)l) + 6i.e("\u00d5", (Object)class_29192, (int)3, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6i.class, 39628)), (long)l) - 2);
        double d7 = (double)(6i.e("\u00d5", (Object)class_23382, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6i.class, 39629)), (long)l) + 6i.e("\u00d5", (Object)class_29192, (int)3, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6i.class, 39630)), (long)l) - 2);
        reference var27_19 = 6i.e("\u00d5", (Object)class_23382, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6i.class, 39631)), (long)l) - 6i.e("O", (float)f2, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6i.class, 39632)), (long)l) - callSite;
        reference var28_20 = 6i.e("\u00d5", (Object)class_23382, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6i.class, 39633)), (long)l) - 2 - callSite;
        reference var29_21 = 6i.e("\u00d5", (Object)class_23382, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6i.class, 39634)), (long)l) - 6i.e("O", (float)f2, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6i.class, 39635)), (long)l) - callSite;
        int n2 = 2 * (6i.e("O", (float)f2, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6i.class, 39636)), (long)l) + callSite);
        int n3 = 2 * (2 + callSite);
        reference var32_24 = var27_19;
        block2: while (true) {
            void var32_25;
            reference v0 = var32_25;
            block3: while (v0 <= var27_19 + n2) {
                reference var33_26;
                reference v1 = var33_26 = var29_21;
                while (var33_26 <= var29_21 + n2) {
                    v0 = var28_20;
                    if (zArray != null) continue block3;
                    try {
                        if (( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6i.class, 39637)) < l) continue;
                        if (v0 <= 6i.e("\u00d5", (Object)class_6382, (Object)6i.e("\u00a5", (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6i.class, 39638)), (long)l), (int)var32_25, (int)var33_26, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6i.class, 39639)), (long)l)) {
                            Object[] objectArray2 = new Object[16];
                            objectArray2[15] = Float.valueOf(f);
                            objectArray2[14] = n3;
                            objectArray2[13] = n2;
                            objectArray2[12] = (int)var29_21;
                            objectArray2[11] = (int)var28_20;
                            objectArray2[10] = (int)var27_19;
                            objectArray2[9] = d7;
                            objectArray2[8] = d6;
                            objectArray2[7] = d5;
                            objectArray2[6] = d4;
                            objectArray2[5] = d3;
                            objectArray2[4] = l2;
                            objectArray2[3] = d2;
                            objectArray2[2] = n;
                            objectArray2[1] = class_29192;
                            objectArray2[0] = class_6382;
                            return 6i.e("\u00d5", (Object)this, (Object)objectArray2, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6i.class, 39640)), (long)l);
                        }
                    }
                    catch (NumberFormatException numberFormatException) {
                        throw 6i.a(numberFormatException);
                    }
                    ++var33_26;
                    if (zArray == null) continue;
                }
                if (( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6i.class, 39641)) <= l) break block2;
                ++var32_25;
                if (zArray == null) continue block2;
            }
            break;
        }
        return new ArrayList();
    }

    /*
     * Unable to fully structure code
     * Could not resolve type clashes
     */
    private ArrayList 6(Object[] var1_1) {
        block84: {
            var6_2 = ((Float)var1_1[15]).floatValue();
            var8_3 = (Integer)var1_1[10];
            var23_4 = (Integer)var1_1[12];
            var4_5 = (Integer)var1_1[11];
            var2_6 = (class_638)var1_1[0];
            var7_7 = (Integer)var1_1[14];
            var15_8 = (Double)var1_1[6];
            var11_9 = (Long)var1_1[4];
            var24_10 = (Integer)var1_1[13];
            var5_11 = (class_2919)var1_1[1];
            var3_12 = (Integer)var1_1[2];
            v0 = var11_9 = 6i.b ^ var11_9;
            var25_13 = (v0 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6i.class, 39642))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6i.class, 39643));
            var27_14 = (v0 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6i.class, 39644))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6i.class, 39645));
            var30_15 = new BitSet(var24_10 * var7_7 * var24_10);
            var31_16 = new class_2338.class_2339();
            var32_17 = new double[var3_12 * 4];
            var29_18 = 7G.1();
            var33_19 = new ArrayList<E>();
            for (var34_20 = 0; var34_20 < var3_12; ++var34_20) {
                var43_25 = (float)var34_20 / (float)var3_12;
                var35_21 /* !! */  = 6i.e("O", (double)var43_25, (double)((Double)var1_1[3]), (double)((Double)var1_1[5]), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6i.class, 39646)), (long)var11_9);
                v1 = var43_25;
                v2 = (Double)var1_1[8];
                if (( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6i.class, 39647)) >= var11_9) {
                    var37_22 /* !! */  = 6i.e("O", (double)v1, (double)v2, (double)((Double)var1_1[9]), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6i.class, 39648)), (long)var11_9);
                    v1 = var43_25;
                    v2 = var15_8;
                    if (var29_18 == null) {
                        var39_23 /* !! */  = 6i.e("O", (double)v1, (double)v2, (double)((Double)var1_1[7]), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6i.class, 39649)), (long)var11_9);
                        var41_24 /* !! */  = 6i.e("\u00d5", (Object)var5_11, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6i.class, 39650)), (long)var11_9) * (double)var3_12 / ( /* dynamic constant */ (double)Constants.cd("c", MethodHandles.lookup(), "cd", 6i.class, 2323));
                        var44_28 = ((double)(6i.e("O", (double)(( /* dynamic constant */ (float)Constants.cf("c", MethodHandles.lookup(), "cf", 6i.class, 636)) * var43_25), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6i.class, 39651)), (long)var11_9) + ( /* dynamic constant */ (float)Constants.cf("c", MethodHandles.lookup(), "cf", 6i.class, 637))) * var41_24 /* !! */  + ( /* dynamic constant */ (double)Constants.cd("c", MethodHandles.lookup(), "cd", 6i.class, 2324))) / ( /* dynamic constant */ (double)Constants.cd("c", MethodHandles.lookup(), "cd", 6i.class, 2325));
                        var32_17[var34_20 * 4] = (double)var35_21 /* !! */ ;
                        var32_17[var34_20 * 4 + 1] = (double)var37_22 /* !! */ ;
                        var32_17[var34_20 * 4 + 2] = (double)var39_23 /* !! */ ;
                        var32_17[var34_20 * 4 + 3] = var44_28;
                        if (var29_18 == null) continue;
                    }
                }
                ** GOTO lbl57
            }
            if (( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6i.class, 39652)) <= var11_9) ** GOTO lbl139
            var34_20 = 0;
            while (var34_20 < var3_12 - 1) {
                block80: {
                    block79: {
                        try {
                            block100: {
                                v3 = var32_17;
                                v4 = var34_20;
                                if (( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6i.class, 39653)) <= var11_9) break block100;
                                if (var29_18 != null) ** GOTO lbl148
                                v4 = v4 * 4 + 3;
                            }
                            v1 = v3[v4];
                            v2 =  /* dynamic constant */ (double)Constants.cd("c", MethodHandles.lookup(), "cd", 6i.class, 2326);
                        }
                        catch (NumberFormatException v5) {
                            throw 6i.a(v5);
                        }
lbl57:
                        // 2 sources

                        try {
                            try {
                                cfr_temp_0 = v1 - v2;
                                v6 = cfr_temp_0 == 0.0 ? 0 : (cfr_temp_0 < 0.0 ? -1 : 1);
                                if (var29_18 != null) break block79;
                                if (v6 <= 0) break block80;
                            }
                            catch (NumberFormatException v7) {
                                throw 6i.a(v7);
                            }
                            v6 = var34_20 + 1;
                        }
                        catch (NumberFormatException v8) {
                            throw 6i.a(v8);
                        }
                    }
                    var43_26 = v6;
                    while (var43_26 < var3_12) {
                        block102: {
                            block103: {
                                block82: {
                                    block81: {
                                        try {
                                            try {
                                                try {
                                                    block101: {
                                                        v3 = var32_17;
                                                        v9 = var43_26;
                                                        if (var11_9 >= ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6i.class, 39654))) break block101;
                                                        v10 = (int)(v9 * 4);
                                                        v11 = 3;
                                                        if (var29_18 != null) ** GOTO lbl147
                                                        v9 = v10 + v11;
                                                    }
                                                    v12 = v3[v9];
                                                    if (var29_18 != null) break block81;
                                                }
                                                catch (NumberFormatException v13) {
                                                    throw 6i.a(v13);
                                                }
                                                if (v12 <= ( /* dynamic constant */ (double)Constants.cd("c", MethodHandles.lookup(), "cd", 6i.class, 2327))) break block82;
                                            }
                                            catch (NumberFormatException v14) {
                                                throw 6i.a(v14);
                                            }
                                            v12 = var32_17[var34_20 * 4] - var32_17[var43_26 * 4];
                                        }
                                        catch (NumberFormatException v15) {
                                            throw 6i.a(v15);
                                        }
                                    }
                                    var35_21 /* !! */  = (CallSite)v12;
                                    v16 = var29_18;
                                    if (( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6i.class, 39655)) <= var11_9) break block102;
                                    if (v16 == null) {
                                        var37_22 /* !! */  = (CallSite)(var32_17[var34_20 * 4 + 1] - var32_17[var43_26 * 4 + true]);
                                        var39_23 /* !! */  = (CallSite)(var32_17[var34_20 * 4 + 2] - var32_17[var43_26 * 4 + 2]);
                                        var41_24 /* !! */  = (reference)(var32_17[var34_20 * 4 + 3] - var32_17[var43_26 * 4 + 3]);
                                        try {
                                            block83: {
                                                try {
                                                    try {
                                                        v17 /* !! */  = var41_24 /* !! */  * var41_24 /* !! */ ;
                                                        v18 /* !! */  = var35_21 /* !! */  * var35_21 /* !! */  + var37_22 /* !! */  * var37_22 /* !! */ ;
                                                        if (( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6i.class, 39656)) > var11_9) {
                                                            if (!(v17 /* !! */  > v18 /* !! */  + var39_23 /* !! */  * var39_23 /* !! */ )) break block82;
                                                            v17 /* !! */  = var41_24 /* !! */ ;
                                                            v18 /* !! */  =  /* dynamic constant */ (reference)(reference)Constants.cd("c", MethodHandles.lookup(), "cd", 6i.class, 2328);
                                                        }
                                                        if (!(v17 /* !! */  > v18 /* !! */ )) break block83;
                                                    }
                                                    catch (NumberFormatException v19) {
                                                        throw 6i.a(v19);
                                                    }
                                                    var32_17[var43_26 * 4 + 3] =  /* dynamic constant */ (double)Constants.cd("c", MethodHandles.lookup(), "cd", 6i.class, 2329);
                                                    if (var29_18 == null) break block82;
                                                }
                                                catch (NumberFormatException v20) {
                                                    throw 6i.a(v20);
                                                }
                                            }
                                            var32_17[var34_20 * 4 + 3] =  /* dynamic constant */ (double)Constants.cd("c", MethodHandles.lookup(), "cd", 6i.class, 2330);
                                        }
                                        catch (NumberFormatException v21) {
                                            throw 6i.a(v21);
                                        }
                                    }
                                    break block103;
                                }
                                ++var43_26;
                            }
                            v16 = var29_18;
                        }
                        if (v16 == null) continue;
                    }
                }
                if (var11_9 > ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6i.class, 39657))) break block84;
                ++var34_20;
lbl139:
                // 2 sources

                if (var29_18 == null) continue;
            }
            if (( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6i.class, 39658)) >= var11_9) {
                var34_20 = 0;
            }
        }
        while (var34_20 < var3_12) {
            block85: {
                block86: {
                    v3 = var32_17;
                    v10 = var34_20 * 4;
                    v11 = 3;
lbl147:
                    // 2 sources

                    v22 = v10 + v11;
lbl148:
                    // 2 sources

                    v23 = v3[v22];
                    block58: while (true) {
                        var43_27 = v23;
                        try {
                            v24 = var29_18;
                            if (var11_9 > ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6i.class, 39659))) break block85;
                            if (v24 != null) break block86;
                            v25 = var43_27;
                        }
                        catch (NumberFormatException v26) {
                            throw 6i.a(v26);
                        }
                        block59: while (true) {
                            v27 =  /* dynamic constant */ (double)Constants.cd("c", MethodHandles.lookup(), "cd", 6i.class, 2331);
                            block60: while (!(v25 < v27)) {
                                var45_32 = var32_17[var34_20 * 4];
                                var47_33 = var32_17[var34_20 * 4 + 1];
                                var49_34 = var32_17[var34_20 * 4 + 2];
                                var51_35 = 6i.e("O", (int)6i.e("O", (double)(var45_32 - var43_27), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6i.class, 39660)), (long)var11_9), (int)var8_3, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6i.class, 39661)), (long)var11_9);
                                var52_36 = 6i.e("O", (int)6i.e("O", (double)(var47_33 - var43_27), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6i.class, 39662)), (long)var11_9), (int)var4_5, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6i.class, 39663)), (long)var11_9);
                                var53_37 = 6i.e("O", (int)6i.e("O", (double)(var49_34 - var43_27), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6i.class, 39664)), (long)var11_9), (int)var23_4, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6i.class, 39665)), (long)var11_9);
                                var54_38 = 6i.e("O", (int)6i.e("O", (double)(var45_32 + var43_27), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6i.class, 39666)), (long)var11_9), (int)var51_35, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6i.class, 39667)), (long)var11_9);
                                var55_39 = 6i.e("O", (int)6i.e("O", (double)(var47_33 + var43_27), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6i.class, 39668)), (long)var11_9), (int)var52_36, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6i.class, 39669)), (long)var11_9);
                                var56_40 = 6i.e("O", (int)6i.e("O", (double)(var49_34 + var43_27), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6i.class, 39670)), (long)var11_9), (int)var53_37, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6i.class, 39671)), (long)var11_9);
                                block61: while (true) {
                                    var57_41 = var51_35;
                                    while (var57_41 <= var54_38) {
                                        block87: {
                                            block88: {
                                                block105: {
                                                    block104: {
                                                        var58_42 = ((double)var57_41 + ( /* dynamic constant */ (double)Constants.cd("c", MethodHandles.lookup(), "cd", 6i.class, 2332)) - var45_32) / var43_27;
                                                        try {
                                                            v28 = var29_18;
                                                            if (var11_9 > ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6i.class, 39672))) break block87;
                                                            if (v28 != null) break block88;
                                                            v25 = var58_42 * var58_42;
                                                            if (var29_18 != null) continue block59;
                                                        }
                                                        catch (NumberFormatException v29) {
                                                            throw 6i.a(v29);
                                                        }
                                                        if (var11_9 > ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6i.class, 39673))) continue block58;
                                                        cfr_temp_1 = v25 - ( /* dynamic constant */ (double)Constants.cd("c", MethodHandles.lookup(), "cd", 6i.class, 2333));
                                                        v30 = cfr_temp_1 == 0.0 ? 0 : (cfr_temp_1 < 0.0 ? -1 : 1);
                                                        if (( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6i.class, 39674)) < var11_9) break block104;
                                                        if (v30 >= 0) break block105;
                                                        v30 = var60_43 = (double)var52_36;
                                                    }
                                                    while (var60_43 <= var55_39) {
                                                        block89: {
                                                            block90: {
                                                                block91: {
                                                                    v25 = (double)var60_43 + ( /* dynamic constant */ (double)Constants.cd("c", MethodHandles.lookup(), "cd", 6i.class, 2334)) - var47_33;
                                                                    v27 = var43_27;
                                                                    if (var29_18 != null) continue block60;
                                                                    var61_44 = v25 / v27;
                                                                    if (( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6i.class, 39675)) < var11_9) continue block61;
                                                                    try {
                                                                        v31 = var29_18;
                                                                        if (( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6i.class, 39676)) <= var11_9) break block89;
                                                                        if (v31 != null) break block90;
                                                                        if (!(var58_42 * var58_42 + var61_44 * var61_44 < ( /* dynamic constant */ (double)Constants.cd("c", MethodHandles.lookup(), "cd", 6i.class, 2335)))) break block91;
                                                                    }
                                                                    catch (NumberFormatException v32) {
                                                                        throw 6i.a(v32);
                                                                    }
                                                                    var63_45 = var53_37;
                                                                    while (var63_45 <= var56_40) {
                                                                        block96: {
                                                                            block92: {
                                                                                block93: {
                                                                                    block98: {
                                                                                        block97: {
                                                                                            block94: {
                                                                                                block95: {
                                                                                                    var64_29 = ((double)var63_45 + ( /* dynamic constant */ (double)Constants.cd("c", MethodHandles.lookup(), "cd", 6i.class, 2336)) - var49_34) / var43_27;
                                                                                                    try {
                                                                                                        try {
                                                                                                            v33 = var29_18;
                                                                                                            if (var11_9 <= ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6i.class, 39677))) {
                                                                                                                if (v33 != null) break block90;
                                                                                                                v33 = var29_18;
                                                                                                            }
                                                                                                            if (v33 != null) break block92;
                                                                                                        }
                                                                                                        catch (NumberFormatException v34) {
                                                                                                            throw 6i.a(v34);
                                                                                                        }
                                                                                                        if (!(var58_42 * var58_42 + var61_44 * var61_44 + var64_29 * var64_29 < ( /* dynamic constant */ (double)Constants.cd("c", MethodHandles.lookup(), "cd", 6i.class, 2337)))) break block93;
                                                                                                    }
                                                                                                    catch (NumberFormatException v35) {
                                                                                                        throw 6i.a(v35);
                                                                                                    }
                                                                                                    var66_30 = var57_41 - var8_3 + (var60_43 - var4_5) * var24_10 + (var63_45 - var23_4) * var24_10 * var7_7;
                                                                                                    try {
                                                                                                        try {
                                                                                                            try {
                                                                                                                if (var29_18 != null) break block92;
                                                                                                                if (6i.e("\u00d5", (Object)var30_15, (int)var66_30, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6i.class, 39678)), (long)var11_9) != false) break block93;
                                                                                                            }
                                                                                                            catch (NumberFormatException v36) {
                                                                                                                throw 6i.a(v36);
                                                                                                            }
                                                                                                            6i.e("\u00d5", (Object)var30_15, (int)var66_30, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6i.class, 39679)), (long)var11_9);
                                                                                                            6i.e("\u00d5", (Object)var31_16, (int)var57_41, (int)var60_43, (int)var63_45, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6i.class, 39680)), (long)var11_9);
                                                                                                            v37 /* !! */  = 6i.e("\u00d5", (Object)6i.e("\u00c4", (Object)this, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6i.class, 39681)), (long)var11_9), (long)var25_13, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6i.class, 39682)), (long)var11_9);
                                                                                                            if (var29_18 != null) break block94;
                                                                                                        }
                                                                                                        catch (NumberFormatException v38) {
                                                                                                            throw 6i.a(v38);
                                                                                                        }
                                                                                                        if (v37 /* !! */  != false) break block95;
                                                                                                    }
                                                                                                    catch (NumberFormatException v39) {
                                                                                                        throw 6i.a(v39);
                                                                                                    }
                                                                                                    v37 /* !! */  = (CallSite)true;
                                                                                                    break block94;
                                                                                                }
                                                                                                v37 /* !! */  = (CallSite)false;
                                                                                            }
                                                                                            var67_31 = v37 /* !! */ ;
                                                                                            try {
                                                                                                try {
                                                                                                    try {
                                                                                                        try {
                                                                                                            v40 = var29_18;
                                                                                                            if (var11_9 > ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6i.class, 39683))) break block96;
                                                                                                            if (v40 != null) break block92;
                                                                                                            if (var60_43 < 6i.e("\u00d5", (Object)var2_6, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6i.class, 39684)), (long)var11_9)) break block93;
                                                                                                        }
                                                                                                        catch (NumberFormatException v41) {
                                                                                                            throw 6i.a(v41);
                                                                                                        }
                                                                                                        v42 /* !! */  = var60_43;
                                                                                                        if (var11_9 > ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6i.class, 39685)) || var29_18 != null) break block97;
                                                                                                    }
                                                                                                    catch (NumberFormatException v43) {
                                                                                                        throw 6i.a(v43);
                                                                                                    }
                                                                                                    if (v42 /* !! */  >= 6i.e("\u00d5", (Object)var2_6, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6i.class, 39686)), (long)var11_9) + 6i.e("\u00d5", (Object)var2_6, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6i.class, 39687)), (long)var11_9)) break block93;
                                                                                                }
                                                                                                catch (NumberFormatException v44) {
                                                                                                    throw 6i.a(v44);
                                                                                                }
                                                                                                v42 /* !! */  = (double)var67_31;
                                                                                            }
                                                                                            catch (NumberFormatException v45) {
                                                                                                throw 6i.a(v45);
                                                                                            }
                                                                                        }
                                                                                        try {
                                                                                            block99: {
                                                                                                try {
                                                                                                    try {
                                                                                                        try {
                                                                                                            if (var29_18 != null) break block98;
                                                                                                            if (v42 /* !! */  != false) break block99;
                                                                                                        }
                                                                                                        catch (NumberFormatException v46) {
                                                                                                            throw 6i.a(v46);
                                                                                                        }
                                                                                                        v42 /* !! */  = (double)6i.e("\u00d5", (Object)6i.e("\u00d5", (Object)var2_6, (Object)var31_16, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6i.class, 39688)), (long)var11_9), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6i.class, 39689)), (long)var11_9);
                                                                                                        if (var11_9 >= ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6i.class, 39690)) || var29_18 != null) break block98;
                                                                                                    }
                                                                                                    catch (NumberFormatException v47) {
                                                                                                        throw 6i.a(v47);
                                                                                                    }
                                                                                                    if (v42 /* !! */  == false) break block93;
                                                                                                }
                                                                                                catch (NumberFormatException v48) {
                                                                                                    throw 6i.a(v48);
                                                                                                }
                                                                                            }
                                                                                            v49 = new Object[5];
                                                                                            v49[4] = var5_11;
                                                                                            v49[3] = Float.valueOf(var6_2);
                                                                                            v49[2] = var31_16;
                                                                                            v49[1] = var2_6;
                                                                                            v49[0] = var27_14;
                                                                                            v42 /* !! */  = (double)6i.e("\u00d5", (Object)this, (Object)v49, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6i.class, 39691)), (long)var11_9);
                                                                                        }
                                                                                        catch (NumberFormatException v50) {
                                                                                            throw 6i.a(v50);
                                                                                        }
                                                                                    }
                                                                                    try {
                                                                                        try {
                                                                                            if (var29_18 != null || v42 /* !! */  == false) break block93;
                                                                                        }
                                                                                        catch (NumberFormatException v51) {
                                                                                            throw 6i.a(v51);
                                                                                        }
                                                                                        v42 /* !! */  = (double)6i.e("\u00d5", var33_19, (Object)new class_243((double)var57_41, var60_43, (double)var63_45), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6i.class, 39692)), (long)var11_9);
                                                                                    }
                                                                                    catch (NumberFormatException v52) {
                                                                                        throw 6i.a(v52);
                                                                                    }
                                                                                }
                                                                                ++var63_45;
                                                                            }
                                                                            v40 = var29_18;
                                                                        }
                                                                        if (v40 == null) continue;
                                                                    }
                                                                }
                                                                if (( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6i.class, 39693)) >= var11_9) {
                                                                    ++var60_43;
                                                                }
                                                            }
                                                            v31 = var29_18;
                                                        }
                                                        if (v31 == null) continue;
                                                    }
                                                }
                                                if (var11_9 > ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6i.class, 39694))) break block58;
                                                ++var57_41;
                                            }
                                            v28 = var29_18;
                                        }
                                        if (v28 == null) continue;
                                    }
                                    break block58;
                                    break;
                                }
                            }
                            break block58;
                            break;
                        }
                        break;
                    }
                    ++var34_20;
                }
                v24 = var29_18;
            }
            if (v24 == null) continue;
        }
        return var33_19;
    }

    private boolean 8(Object[] objectArray) {
        Object object;
        block25: {
            0Z[] zArray;
            float f;
            long l;
            block22: {
                float f2;
                block19: {
                    block20: {
                        float f3;
                        float f4;
                        block21: {
                            l = (Long)objectArray[0];
                            f = ((Float)objectArray[3]).floatValue();
                            l = b ^ l;
                            zArray = 7G.1();
                            try {
                                try {
                                    try {
                                        try {
                                            float f5 = f - ( /* dynamic constant */ (float)Constants.cf("c", MethodHandles.lookup(), "cf", 6i.class, 638));
                                            f2 = f5 == 0.0f ? 0 : (f5 > 0.0f ? 1 : -1);
                                            if (zArray != null) break block19;
                                            if (f2 == false) break block20;
                                        }
                                        catch (NumberFormatException numberFormatException) {
                                            throw 6i.a(numberFormatException);
                                        }
                                        f4 = f;
                                        f3 =  /* dynamic constant */ (float)Constants.cf("c", MethodHandles.lookup(), "cf", 6i.class, 639);
                                        if (l > ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6i.class, 39695)) || zArray != null) break block21;
                                    }
                                    catch (NumberFormatException numberFormatException) {
                                        throw 6i.a(numberFormatException);
                                    }
                                    if (f4 == f3) break block22;
                                }
                                catch (NumberFormatException numberFormatException) {
                                    throw 6i.a(numberFormatException);
                                }
                                f4 = (float)6i.e("\u00d5", (Object)((class_2919)objectArray[4]), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6i.class, 39696)), (long)l);
                                f3 = f;
                            }
                            catch (NumberFormatException numberFormatException) {
                                throw 6i.a(numberFormatException);
                            }
                        }
                        try {
                            float f6 = f4 - f3;
                            f2 = f6 == 0.0f ? 0 : (f6 > 0.0f ? 1 : -1);
                            if (zArray != null) break block19;
                            if (f2 < 0) break block22;
                        }
                        catch (NumberFormatException numberFormatException) {
                            throw 6i.a(numberFormatException);
                        }
                    }
                    f2 = 1.0f;
                }
                return (boolean)f2;
            }
            CallSite callSite = 6i.e("O", (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6i.class, 39697)), (long)l);
            int n = ((CallSite)callSite).length;
            int n2 = 0;
            while (n2 < n) {
                0Z[] zArray2;
                block23: {
                    block24: {
                        block26: {
                            float f7;
                            block27: {
                                CallSite callSite2 = callSite[n2];
                                try {
                                    try {
                                        try {
                                            try {
                                                zArray2 = zArray;
                                                if (( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6i.class, 39698)) < l) break block23;
                                                if (zArray2 != null) break block24;
                                                object = 6i.e("\u00d5", (Object)6i.e("\u00d5", (Object)((class_638)objectArray[1]), (Object)6i.e("\u00d5", (Object)((class_2338)objectArray[2]), (Object)6i.e("\u00d5", (Object)callSite2, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6i.class, 39699)), (long)l), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6i.class, 39700)), (long)l), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6i.class, 39701)), (long)l), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6i.class, 39702)), (long)l);
                                                if (zArray != null) break block25;
                                            }
                                            catch (NumberFormatException numberFormatException) {
                                                throw 6i.a(numberFormatException);
                                            }
                                            if (object) break block26;
                                        }
                                        catch (NumberFormatException numberFormatException) {
                                            throw 6i.a(numberFormatException);
                                        }
                                        float f8 = f - ( /* dynamic constant */ (float)Constants.cf("c", MethodHandles.lookup(), "cf", 6i.class, 640));
                                        f7 = f8 == 0.0f ? 0 : (f8 > 0.0f ? 1 : -1);
                                        if (zArray != null) break block27;
                                    }
                                    catch (NumberFormatException numberFormatException) {
                                        throw 6i.a(numberFormatException);
                                    }
                                    if (f7 == false) break block26;
                                }
                                catch (NumberFormatException numberFormatException) {
                                    throw 6i.a(numberFormatException);
                                }
                                f7 = 0.0f;
                            }
                            return (boolean)f7;
                        }
                        ++n2;
                    }
                    zArray2 = zArray;
                }
                if (zArray2 == null) continue;
            }
            object = true;
        }
        return object;
    }

    private ArrayList 2(Object[] objectArray) {
        Object object = (Integer)objectArray[4];
        class_2919 class_29192 = (class_2919)objectArray[2];
        long l = (Long)objectArray[0];
        class_2338 class_23382 = (class_2338)objectArray[3];
        class_638 class_6382 = (class_638)objectArray[1];
        long l2 = l = b ^ l;
        long l3 = (l2 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6i.class, 39703))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6i.class, 39704));
        long l4 = (l2 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6i.class, 39705))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6i.class, 39706));
        long l5 = (l2 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6i.class, 39707))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6i.class, 39708));
        ArrayList arrayList = new ArrayList();
        Object object2 = 6i.e("\u00d5", (Object)class_29192, (int)(object + 1), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6i.class, 39709)), (long)l);
        0Z[] zArray = 7G.1();
        block14: for (int i = 0; i < object2; ++i) {
            object = 6i.e("O", (int)i, (int)6i.c("t", (int)( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 6i.class, 4801)), (long)(( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6i.class, 39710)) ^ l)), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6i.class, 39711)), (long)l);
            do {
                Object object3;
                reference var20_16;
                reference var19_15;
                reference var18_14;
                block18: {
                    Object object4;
                    block16: {
                        block17: {
                            Object[] objectArray2 = new Object[3];
                            objectArray2[2] = l4;
                            objectArray2[1] = object;
                            objectArray2[0] = class_29192;
                            var18_14 = 6i.e("\u00d5", (Object)this, (Object)objectArray2, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6i.class, 39712)), (long)l) + 6i.e("\u00d5", (Object)class_23382, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6i.class, 39713)), (long)l);
                            Object[] objectArray3 = new Object[3];
                            objectArray3[2] = l4;
                            objectArray3[1] = object;
                            objectArray3[0] = class_29192;
                            var19_15 = 6i.e("\u00d5", (Object)this, (Object)objectArray3, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6i.class, 39714)), (long)l) + 6i.e("\u00d5", (Object)class_23382, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6i.class, 39715)), (long)l);
                            Object[] objectArray4 = new Object[3];
                            objectArray4[2] = l4;
                            objectArray4[1] = object;
                            objectArray4[0] = class_29192;
                            var20_16 = 6i.e("\u00d5", (Object)this, (Object)objectArray4, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6i.class, 39716)), (long)l) + 6i.e("\u00d5", (Object)class_23382, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6i.class, 39717)), (long)l);
                            try {
                                object4 = 6i.e("\u00d5", (Object)6i.e("\u00c4", (Object)this, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6i.class, 39718)), (long)l), (long)l3, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6i.class, 39719)), (long)l);
                                if (zArray != null) break block16;
                                if (object4 != false) break block17;
                            }
                            catch (NumberFormatException numberFormatException) {
                                throw 6i.a(numberFormatException);
                            }
                            object4 = true;
                            break block16;
                        }
                        object4 = false;
                    }
                    Object object5 = object4;
                    try {
                        block19: {
                            try {
                                try {
                                    try {
                                        object3 = object5;
                                        if (zArray != null) break block18;
                                        if (object3 != false) break block19;
                                    }
                                    catch (NumberFormatException numberFormatException) {
                                        throw 6i.a(numberFormatException);
                                    }
                                    object3 = 6i.e("\u00d5", (Object)6i.e("\u00d5", (Object)class_6382, (Object)new class_2338((int)var18_14, (int)var19_15, (int)var20_16), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6i.class, 39720)), (long)l), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6i.class, 39721)), (long)l);
                                    if (( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6i.class, 39722)) < l || zArray != null) break block18;
                                }
                                catch (NumberFormatException numberFormatException) {
                                    throw 6i.a(numberFormatException);
                                }
                                if (object3 == false) continue block14;
                            }
                            catch (NumberFormatException numberFormatException) {
                                throw 6i.a(numberFormatException);
                            }
                        }
                        Object[] objectArray5 = new Object[5];
                        objectArray5[4] = class_29192;
                        objectArray5[3] = Float.valueOf( /* dynamic constant */ (float)Constants.cf("c", MethodHandles.lookup(), "cf", 6i.class, 641));
                        objectArray5[2] = new class_2338((int)var18_14, (int)var19_15, (int)var20_16);
                        objectArray5[1] = class_6382;
                        objectArray5[0] = l5;
                        object3 = 6i.e("\u00d5", (Object)this, (Object)objectArray5, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6i.class, 39723)), (long)l);
                    }
                    catch (NumberFormatException numberFormatException) {
                        throw 6i.a(numberFormatException);
                    }
                }
                try {
                    try {
                        if (zArray != null || object3 == false) continue block14;
                    }
                    catch (NumberFormatException numberFormatException) {
                        throw 6i.a(numberFormatException);
                    }
                    object3 = 6i.e("\u00d5", arrayList, (Object)new class_243((double)var18_14, (double)var19_15, (double)var20_16), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6i.class, 39724)), (long)l);
                    continue block14;
                }
                catch (NumberFormatException numberFormatException) {
                    throw 6i.a(numberFormatException);
                }
            } while (( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6i.class, 39725)) < l);
        }
        return arrayList;
    }

    private int 8(Object[] objectArray) {
        class_2919 class_29192 = (class_2919)objectArray[0];
        long l = (Long)objectArray[2];
        int n = (Integer)objectArray[1];
        l = b ^ l;
        return (int)6i.e("O", (float)((6i.e("\u00d5", (Object)class_29192, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6i.class, 39726)), (long)l) - 6i.e("\u00d5", (Object)class_29192, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6i.class, 39727)), (long)l)) * (float)n), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6i.class, 39728)), (long)l);
    }

    private Stream 3(int n, int n2, class_5321 class_53212) {
        long l = ((long)n << 32 | (long)n2 << 32 >>> 32) ^ b;
        long l2 = (l ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6i.class, 39729))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6i.class, 39730));
        Object[] objectArray = new Object[2];
        objectArray[1] = class_53212;
        objectArray[0] = l2;
        return 6i.e("\u00d5", (Object)6i.e("\u00d5", (Object)this, (Object)objectArray, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6i.class, 39731)), (long)l), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6i.class, 39732)), (long)l);
    }

    private static void 8(class_638 class_6382, long l, Set set, class_1923 class_19232) {
        CallSite callSite;
        0Z[] zArray;
        long l2;
        block3: {
            CallSite callSite2;
            block4: {
                l2 = ((l = b ^ l) ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6i.class, 39733))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6i.class, 39734));
                zArray = 7G.1();
                callSite2 = 6i.e("\u00d5", (Object)class_6382, (int)6i.e("\u00c4", (Object)class_19232, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6i.class, 39735)), (long)l), (int)6i.e("\u00c4", (Object)class_19232, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6i.class, 39736)), (long)l), (Object)6i.e("\u00a5", (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6i.class, 39737)), (long)l), (boolean)false, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6i.class, 39738)), (long)l);
                try {
                    callSite = callSite2;
                    if (zArray != null) break block3;
                    if (callSite != null) break block4;
                }
                catch (NumberFormatException numberFormatException) {
                    throw 6i.a(numberFormatException);
                }
                return;
            }
            callSite = callSite2;
        }
        for (CallSite callSite3 : 6i.e("\u00d5", (Object)callSite, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6i.class, 39739)), (long)l)) {
            6i.e("\u00d5", (Object)6i.e("\u00d5", (Object)callSite3, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6i.class, 39740)), (long)l), arg_0 -> 6i.2(l2, set, arg_0), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6i.class, 39741)), (long)l);
            if (zArray == null) continue;
        }
    }

    private static void 2(long l, Set set, class_6880 class_68802) {
        l = b ^ l;
        6i.e("\u00d5", (Object)set, (Object)((class_5321)6i.e("\u00d5", (Object)6i.e("\u00d5", (Object)class_68802, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6i.class, 39742)), (long)l), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6i.class, 39743)), (long)l)), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6i.class, 39744)), (long)l);
    }

    /*
     * Unable to fully structure code
     */
    static {
        block14: {
            block13: {
                block12: {
                    a.init(6i.class, 90);
                    6i.b = dev.krypton.d.a(-6734778738119676663L, -1129442572513152095L, MethodHandles.lookup().lookupClass()).a(135872953966272L);
                    6i.o = new Object[233];
                    6i.p = new String[233];
                    6i.b();
                    6i.e = new HashMap<K, V>(13);
                    var11 = 6i.b ^ 59511765286391L;
                    var13_1 = Cipher.getInstance("DES/CBC/PKCS5Padding");
                    v0 = SecretKeyFactory.getInstance("DES");
                    v1 = new byte[8];
                    v2 = v1;
                    v1[0] = (byte)(var11 >>> 56);
                    for (var14_2 = 1; var14_2 < 8; ++var14_2) {
                        v2 = v2;
                        v2[var14_2] = (byte)(var11 << var14_2 * 8 >>> 56);
                    }
                    var13_1.init(2, (Key)v0.generateSecret(new DESKeySpec(v2)), new IvParameterSpec(new byte[8]));
                    var20_3 = new String[3];
                    var18_4 = 0;
                    var17_5 = "8j\u00db\u00b6\u00dai0\u00c4\u00b7\u00d4\u00b1z\u00b0\u00dc\u00e37\u00fbR\u001d\u00c4\u00e8\u008e+\u00f2|4\u00abcd\u008b\u00c4\u00c2\u00acb\u000e\u00e3\u00b6\u0098\u00d2Q\u00a4(\u008d|\u00e4TG\u0002fn\u0088\u00f0X\u00c2\u00b8\u00c6\u00b3\u00c9\u0017\u00a9]\rw80C7\u00a4\u00bcb\u0014g\u00ba\u009e\u00cf\n$Q\u0001\u00a4Y\u00d6C<kO3\u0089}\u00b5\u0098\u008b\u0093\u0011\u0013\u008f\u0012\u000e\u00bc\u00cb\u00d8YT3(\u00ff\u00a4f\u00c3L]?\u009cHG\u00e0cn%\u00e1f\u009b\u00fa\u00ffBl\u008d\u00c5\u001a\u00be}P\u0081h\u00a4\u0082pi\u001cn[[Wka6\u00c8\u0018\u00c9..\u0084=Mi\u0005\u00a4\u0007\u00b0\u00df\u0087\u000e\u00c7c\u00bc\u00b9\u00027\u00f3\u0003\u009dT\u00b2=\u00c7\u0011C\u00b3\u0015\u00c6iH\u00f7\u0006_\u00a0";
                    var19_6 = "8j\u00db\u00b6\u00dai0\u00c4\u00b7\u00d4\u00b1z\u00b0\u00dc\u00e37\u00fbR\u001d\u00c4\u00e8\u008e+\u00f2|4\u00abcd\u008b\u00c4\u00c2\u00acb\u000e\u00e3\u00b6\u0098\u00d2Q\u00a4(\u008d|\u00e4TG\u0002fn\u0088\u00f0X\u00c2\u00b8\u00c6\u00b3\u00c9\u0017\u00a9]\rw80C7\u00a4\u00bcb\u0014g\u00ba\u009e\u00cf\n$Q\u0001\u00a4Y\u00d6C<kO3\u0089}\u00b5\u0098\u008b\u0093\u0011\u0013\u008f\u0012\u000e\u00bc\u00cb\u00d8YT3(\u00ff\u00a4f\u00c3L]?\u009cHG\u00e0cn%\u00e1f\u009b\u00fa\u00ffBl\u008d\u00c5\u001a\u00be}P\u0081h\u00a4\u0082pi\u001cn[[Wka6\u00c8\u0018\u00c9..\u0084=Mi\u0005\u00a4\u0007\u00b0\u00df\u0087\u000e\u00c7c\u00bc\u00b9\u00027\u00f3\u0003\u009dT\u00b2=\u00c7\u0011C\u00b3\u0015\u00c6iH\u00f7\u0006_\u00a0".length();
                    var16_7 = 64;
                    var15_8 = -1;
lbl24:
                    // 2 sources

                    while (true) {
                        continue;
                        break;
                    }
lbl26:
                    // 1 sources

                    while (true) {
                        var20_3[var18_4++] = 6i.a(var21_9).intern();
                        if ((var15_8 += var16_7) < var19_6) {
                            var16_7 = var17_5.charAt(var15_8);
                            ** continue;
                        }
                        break block12;
                        break;
                    }
                    v3 = ++var15_8;
                    var21_9 = var13_1.doFinal(var17_5.substring(v3, v3 + var16_7).getBytes("ISO-8859-1"));
                    ** while (true)
                }
                6i.c = var20_3;
                6i.d = new String[3];
                6i.k = new HashMap<K, V>(13);
                var0_10 = Cipher.getInstance("DES/CBC/NoPadding");
                v4 = SecretKeyFactory.getInstance("DES");
                v5 = new byte[8];
                v6 = v5;
                v5[0] = (byte)(var11 >>> 56);
                for (var1_11 = 1; var1_11 < 8; ++var1_11) {
                    v6 = v6;
                    v6[var1_11] = (byte)(var11 << var1_11 * 8 >>> 56);
                }
                var0_10.init(2, (Key)v4.generateSecret(new DESKeySpec(v6)), new IvParameterSpec(new byte[8]));
                var6_12 = new long[13];
                var3_13 = 0;
                var4_14 = "\u00ed\u0019\u0097P\u00b0)\u0081\u00e9G\u00cf\u0093\u00c0\u00daU\u00d1T\u00beG\u00b3\u00c7)^\u0018 \u00db\u007fhn\u00e8\u008c\bY\u00fccr\u00fd\u00d91\u00c6&\u00b9\u0096\u0013g\u008e\u00d1C\u00a1\u00be\u00f5\u00c2\u00a9\u00b8O^\u008a\u00f2\u00f9\u0090j)u\u0088J\u00b7u_Y\u00c75aSh\u00c2l\u00ca\u00fd\u00ae\u00dbi\u00f9\u00a1\u00cd\u00fa\u0082g)J";
                var5_15 = "\u00ed\u0019\u0097P\u00b0)\u0081\u00e9G\u00cf\u0093\u00c0\u00daU\u00d1T\u00beG\u00b3\u00c7)^\u0018 \u00db\u007fhn\u00e8\u008c\bY\u00fccr\u00fd\u00d91\u00c6&\u00b9\u0096\u0013g\u008e\u00d1C\u00a1\u00be\u00f5\u00c2\u00a9\u00b8O^\u008a\u00f2\u00f9\u0090j)u\u0088J\u00b7u_Y\u00c75aSh\u00c2l\u00ca\u00fd\u00ae\u00dbi\u00f9\u00a1\u00cd\u00fa\u0082g)J".length();
                var2_16 = 0;
                while (true) {
                    var7_17 = var4_14.substring(var2_16, var2_16 += 8).getBytes("ISO-8859-1");
                    v7 = var6_12;
                    v8 = var3_13++;
                    v9 = ((long)var7_17[0] & 255L) << 56 | ((long)var7_17[1] & 255L) << 48 | ((long)var7_17[2] & 255L) << 40 | ((long)var7_17[3] & 255L) << 32 | ((long)var7_17[4] & 255L) << 24 | ((long)var7_17[5] & 255L) << 16 | ((long)var7_17[6] & 255L) << 8 | (long)var7_17[7] & 255L;
                    v10 = -1;
                    break block13;
                    break;
                }
lbl62:
                // 1 sources

                while (true) {
                    v7[v8] = v11;
                    if (var2_16 < var5_15) ** continue;
                    var4_14 = "\u009f\u0094\u00f6\u00ebz7\u00faw\u00beF\u0090\\\u00d1\u0016#s";
                    var5_15 = "\u009f\u0094\u00f6\u00ebz7\u00faw\u00beF\u0090\\\u00d1\u0016#s".length();
                    var2_16 = 0;
                    while (true) {
                        var7_17 = var4_14.substring(var2_16, var2_16 += 8).getBytes("ISO-8859-1");
                        v7 = var6_12;
                        v8 = var3_13++;
                        v9 = ((long)var7_17[0] & 255L) << 56 | ((long)var7_17[1] & 255L) << 48 | ((long)var7_17[2] & 255L) << 40 | ((long)var7_17[3] & 255L) << 32 | ((long)var7_17[4] & 255L) << 24 | ((long)var7_17[5] & 255L) << 16 | ((long)var7_17[6] & 255L) << 8 | (long)var7_17[7] & 255L;
                        v10 = 0;
                        break block13;
                        break;
                    }
                    break;
                }
lbl75:
                // 1 sources

                while (true) {
                    v7[v8] = v11;
                    if (var2_16 < var5_15) ** continue;
                    break block14;
                    break;
                }
            }
            var8_18 = v9;
            var10_19 = var0_10.doFinal(new byte[]{(byte)(var8_18 >>> 56), (byte)(var8_18 >>> 48), (byte)(var8_18 >>> 40), (byte)(var8_18 >>> 32), (byte)(var8_18 >>> 24), (byte)(var8_18 >>> 16), (byte)(var8_18 >>> 8), (byte)var8_18});
            v11 = ((long)var10_19[0] & 255L) << 56 | ((long)var10_19[1] & 255L) << 48 | ((long)var10_19[2] & 255L) << 40 | ((long)var10_19[3] & 255L) << 32 | ((long)var10_19[4] & 255L) << 24 | ((long)var10_19[5] & 255L) << 16 | ((long)var10_19[6] & 255L) << 8 | (long)var10_19[7] & 255L;
            switch (v10) {
                default: {
                    ** continue;
                }
                ** case 0:
lbl88:
                // 1 sources

                ** continue;
            }
        }
        6i.i = var6_12;
        6i.j = new Integer[13];
    }

    private static NumberFormatException a(NumberFormatException numberFormatException) {
        return numberFormatException;
    }

    private static String a(byte[] byArray) {
        int n = 0;
        int n2 = byArray.length;
        char[] cArray = new char[n2];
        for (int i = 0; i < n2; ++i) {
            char c;
            int n3 = ( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 6i.class, 4802)) & byArray[i];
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
        int n2 = n ^ (int)(l & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6i.class, 39745))) ^ ( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 6i.class, 4803));
        if (d[n2] == null) {
            Object[] objectArray;
            try {
                Long l2 = Thread.currentThread().threadId();
                objectArray = (Object[])e.get(l2);
                if (objectArray == null) {
                    objectArray = new Object[]{Cipher.getInstance( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6i.class, 23438)), SecretKeyFactory.getInstance( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6i.class, 23439)), new IvParameterSpec(new byte[8])};
                    e.put(l2, objectArray);
                }
            }
            catch (Exception exception) {
                throw new RuntimeException( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6i.class, 23440), exception);
            }
            byte[] byArray = new byte[8];
            byArray[0] = (byte)(l >>> 56);
            for (int i = 1; i < 8; ++i) {
                byArray[i] = (byte)(l << i * 8 >>> 56);
            }
            DESKeySpec dESKeySpec = new DESKeySpec(byArray);
            SecretKey secretKey = ((SecretKeyFactory)objectArray[1]).generateSecret(dESKeySpec);
            ((Cipher)objectArray[0]).init(2, (Key)secretKey, (IvParameterSpec)objectArray[2]);
            byte[] byArray2 = c[n2].getBytes( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6i.class, 23441));
            6i.d[n2] = 6i.a(((Cipher)objectArray[0]).doFinal(byArray2));
        }
        return d[n2];
    }

    private static Object a(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, Object[] objectArray) {
        int n = (Integer)objectArray[0];
        long l = (Long)objectArray[1];
        String string2 = 6i.a(n, l);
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
            throw new RuntimeException(( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6i.class, 23442)) + ( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6i.class, 23443)) + string + ( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6i.class, 23444)) + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    private static int c(int n, long l) {
        int n2 = n ^ (int)(l & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6i.class, 39746))) ^ ( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 6i.class, 4804));
        if (j[n2] == null) {
            byte[] byArray;
            byte[] byArray2 = new byte[]{(byte)(l >>> 56), (byte)(l >>> 48), (byte)(l >>> 40), (byte)(l >>> 32), (byte)(l >>> 24), (byte)(l >>> 16), (byte)(l >>> 8), (byte)l};
            long l2 = i[n2];
            byte[] byArray3 = new byte[]{(byte)(l2 >>> 56), (byte)(l2 >>> 48), (byte)(l2 >>> 40), (byte)(l2 >>> 32), (byte)(l2 >>> 24), (byte)(l2 >>> 16), (byte)(l2 >>> 8), (byte)l2};
            Long l3 = Thread.currentThread().threadId();
            Object[] objectArray = (Object[])k.get(l3);
            try {
                if (objectArray == null) {
                    objectArray = new Object[]{Cipher.getInstance( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6i.class, 23445)), SecretKeyFactory.getInstance( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6i.class, 23446)), new IvParameterSpec(new byte[8])};
                    k.put(l3, objectArray);
                }
                DESKeySpec dESKeySpec = new DESKeySpec(byArray2);
                SecretKey secretKey = ((SecretKeyFactory)objectArray[1]).generateSecret(dESKeySpec);
                Cipher cipher = (Cipher)objectArray[0];
                cipher.init(2, (Key)secretKey, (IvParameterSpec)objectArray[2]);
                byArray = cipher.doFinal(byArray3);
            }
            catch (Exception exception) {
                throw new RuntimeException( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6i.class, 23447), exception);
            }
            int n3 = (byArray[4] & ( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 6i.class, 4805))) << 24 | (byArray[5] & ( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 6i.class, 4806))) << 16 | (byArray[6] & ( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 6i.class, 4807))) << 8 | byArray[7] & ( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 6i.class, 4808));
            6i.j[n2] = n3;
        }
        return j[n2];
    }

    private static int c(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, Object[] objectArray) {
        int n = (Integer)objectArray[0];
        long l = (Long)objectArray[1];
        int n2 = 6i.c(n, l);
        MethodHandle methodHandle = MethodHandles.constant(Integer.TYPE, n2);
        mutableCallSite.setTarget(MethodHandles.dropArguments(methodHandle, 0, new Class[]{Integer.TYPE, Long.TYPE}));
        return n2;
    }

    private static CallSite c(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        try {
            mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(cfr_ldc_1().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string), methodType));
        }
        catch (Exception exception) {
            throw new RuntimeException(( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6i.class, 23448)) + ( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6i.class, 23449)) + string + ( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6i.class, 23450)) + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    private static int e(long l, long l2) {
        int n;
        int n2;
        int n3 = (int)((l ^= l2 << 48 | l2) >>> 46);
        if (p[n3] != null) {
            return n3;
        }
        Object object = o[n3];
        if (!(object instanceof String)) {
            return n3;
        }
        int n4 = 0;
        n4 = switch ((int)(l >>> 42 & 0x3FL)) {
            case 0 -> 17;
            case 1 -> 53;
            case 2 -> 26;
            case 3 -> 28;
            case 4 -> 2;
            case 5 -> 8;
            case 6 -> 57;
            case 7 -> 47;
            case 8 -> 46;
            case 9 -> 51;
            case 10 -> 45;
            case 11 -> 14;
            case 12 -> 60;
            case 13 -> 21;
            case 14 -> 1;
            case 15 -> 20;
            case 16 -> 22;
            case 17 -> 25;
            case 18 -> 59;
            case 19 -> 27;
            case 20 -> 16;
            case 21 -> 63;
            case 22 -> 31;
            case 23 -> 4;
            case 24 -> 56;
            case 25 -> 30;
            case 26 -> 15;
            case 27 -> 62;
            case 28 -> 13;
            case 29 -> 23;
            case 30 -> 7;
            case 31 -> 10;
            case 32 -> 0;
            case 33 -> 54;
            case 34 -> 50;
            case 35 -> 55;
            case 36 -> 34;
            case 37 -> 48;
            case 38 -> 19;
            case 39 -> 32;
            case 40 -> 41;
            case 41 -> 44;
            case 42 -> 5;
            case 43 -> 24;
            case 44 -> 3;
            case 45 -> 52;
            case 46 -> 33;
            case 47 -> 18;
            case 48 -> 36;
            case 49 -> 35;
            case 50 -> 6;
            case 51 -> 39;
            case 52 -> 58;
            case 53 -> 49;
            case 54 -> 43;
            case 55 -> 11;
            case 56 -> 12;
            case 57 -> 38;
            case 58 -> 40;
            case 59 -> 61;
            case 60 -> 9;
            case 61 -> 37;
            case 62 -> 42;
            default -> 29;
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
        6i.p[n3] = new String(cArray);
        return n3;
    }

    private static void b() {
        Object[] objectArray = o;
        o[0] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6i.class, 23451);
        objectArray[1] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6i.class, 23452);
        objectArray[2] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6i.class, 23453);
        objectArray[3] = Void.TYPE;
        6i.p[3] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6i.class, 23454);
        objectArray[4] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6i.class, 23455);
        objectArray[5] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6i.class, 23456);
        objectArray[6] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6i.class, 23457);
        objectArray[7] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6i.class, 23458);
        objectArray[8] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6i.class, 23459);
        objectArray[9] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6i.class, 23460);
        objectArray[10] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6i.class, 23461);
        objectArray[11] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6i.class, 23462);
        objectArray[12] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6i.class, 23463);
        objectArray[13] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6i.class, 23464);
        objectArray[14] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6i.class, 23465);
        objectArray[15] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6i.class, 23466);
        objectArray[16] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6i.class, 23467);
        objectArray[17] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6i.class, 23468);
        objectArray[18] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6i.class, 23469);
        objectArray[19] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6i.class, 23470);
        objectArray[20] = Boolean.TYPE;
        6i.p[20] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6i.class, 23471);
        objectArray[21] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6i.class, 23472);
        objectArray[22] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6i.class, 23473);
        objectArray[23] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6i.class, 23474);
        objectArray[24] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6i.class, 23475);
        objectArray[25] = Integer.TYPE;
        6i.p[25] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6i.class, 23476);
        objectArray[26] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6i.class, 23477);
        objectArray[27] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6i.class, 23478);
        objectArray[28] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6i.class, 23479);
        objectArray[29] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6i.class, 23480);
        objectArray[30] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6i.class, 23481);
        objectArray[31] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6i.class, 23482);
        objectArray[32] = Double.TYPE;
        6i.p[32] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6i.class, 23483);
        objectArray[33] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6i.class, 23484);
        objectArray[34] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6i.class, 23485);
        objectArray[35] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6i.class, 23486);
        objectArray[36] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6i.class, 23487);
        objectArray[37] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6i.class, 23488);
        objectArray[38] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6i.class, 23489);
        objectArray[39] = Long.TYPE;
        6i.p[39] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6i.class, 23490);
        objectArray[40] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6i.class, 23491);
        objectArray[41] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6i.class, 23492);
        objectArray[42] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6i.class, 23493);
        objectArray[43] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6i.class, 23494);
        objectArray[44] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6i.class, 23495);
        objectArray[45] = Float.TYPE;
        6i.p[45] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6i.class, 23496);
        objectArray[46] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6i.class, 23497);
        objectArray[47] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6i.class, 23498);
        objectArray[48] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6i.class, 23499);
        objectArray[49] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6i.class, 23500);
        objectArray[50] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6i.class, 23501);
        objectArray[51] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6i.class, 23502);
        objectArray[52] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6i.class, 23503);
        objectArray[53] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6i.class, 23504);
        objectArray[54] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6i.class, 23505);
        objectArray[55] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6i.class, 23506);
        objectArray[56] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6i.class, 23507);
        objectArray[57] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6i.class, 23508);
        objectArray[58] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6i.class, 23509);
        objectArray[59] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6i.class, 23510);
        objectArray[60] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6i.class, 23511);
        objectArray[61] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6i.class, 23512);
        objectArray[62] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6i.class, 23513);
        objectArray[63] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6i.class, 23514);
        objectArray[64] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6i.class, 23515);
        objectArray[65] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6i.class, 23516);
        objectArray[66] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6i.class, 23517);
        objectArray[67] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6i.class, 23518);
        objectArray[68] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6i.class, 23519);
        objectArray[69] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6i.class, 23520);
        objectArray[70] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6i.class, 23521);
        objectArray[71] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6i.class, 23522);
        objectArray[72] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6i.class, 23523);
        objectArray[73] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6i.class, 23524);
        objectArray[74] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6i.class, 23525);
        objectArray[75] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6i.class, 23526);
        objectArray[76] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6i.class, 23527);
        objectArray[77] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6i.class, 23528);
        objectArray[78] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6i.class, 23529);
        objectArray[79] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6i.class, 23530);
        objectArray[80] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6i.class, 23531);
        objectArray[81] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6i.class, 23532);
        objectArray[82] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6i.class, 23533);
        objectArray[83] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6i.class, 23534);
        objectArray[84] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6i.class, 23535);
        objectArray[85] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6i.class, 23536);
        objectArray[86] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6i.class, 23537);
        objectArray[87] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6i.class, 23538);
        objectArray[88] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6i.class, 23539);
        objectArray[89] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6i.class, 23540);
        objectArray[90] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6i.class, 23541);
        objectArray[91] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6i.class, 23542);
        objectArray[92] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6i.class, 23543);
        objectArray[93] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6i.class, 23544);
        objectArray[94] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6i.class, 23545);
        objectArray[95] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6i.class, 23546);
        objectArray[96] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6i.class, 23547);
        objectArray[97] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6i.class, 23548);
        objectArray[98] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6i.class, 23549);
        objectArray[99] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6i.class, 23550);
        objectArray[100] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6i.class, 23551);
        objectArray[101] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6i.class, 23552);
        objectArray[102] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6i.class, 23553);
        objectArray[103] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6i.class, 23554);
        objectArray[104] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6i.class, 23555);
        objectArray[105] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6i.class, 23556);
        objectArray[106] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6i.class, 23557);
        objectArray[107] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6i.class, 23558);
        objectArray[108] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6i.class, 23559);
        objectArray[109] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6i.class, 23560);
        objectArray[110] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6i.class, 23561);
        objectArray[111] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6i.class, 23562);
        objectArray[112] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6i.class, 23563);
        objectArray[113] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6i.class, 23564);
        objectArray[114] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6i.class, 23565);
        objectArray[115] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6i.class, 23566);
        objectArray[116] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6i.class, 23567);
        objectArray[117] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6i.class, 23568);
        objectArray[118] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6i.class, 23569);
        objectArray[119] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6i.class, 23570);
        objectArray[120] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6i.class, 23571);
        objectArray[121] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6i.class, 23572);
        objectArray[122] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6i.class, 23573);
        objectArray[123] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6i.class, 23574);
        objectArray[124] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6i.class, 23575);
        objectArray[125] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6i.class, 23576);
        objectArray[126] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6i.class, 23577);
        objectArray[127] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6i.class, 23578);
        objectArray[128] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6i.class, 23579);
        objectArray[129] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6i.class, 23580);
        objectArray[130] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6i.class, 23581);
        objectArray[131] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6i.class, 23582);
        objectArray[132] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6i.class, 23583);
        objectArray[133] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6i.class, 23584);
        objectArray[134] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6i.class, 23585);
        objectArray[135] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6i.class, 23586);
        objectArray[136] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6i.class, 23587);
        objectArray[137] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6i.class, 23588);
        objectArray[138] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6i.class, 23589);
        objectArray[139] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6i.class, 23590);
        objectArray[140] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6i.class, 23591);
        objectArray[141] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6i.class, 23592);
        objectArray[142] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6i.class, 23593);
        objectArray[143] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6i.class, 23594);
        objectArray[144] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6i.class, 23595);
        objectArray[145] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6i.class, 23596);
        objectArray[146] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6i.class, 23597);
        objectArray[147] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6i.class, 23598);
        objectArray[148] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6i.class, 23599);
        objectArray[149] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6i.class, 23600);
        objectArray[150] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6i.class, 23601);
        objectArray[151] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6i.class, 23602);
        objectArray[152] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6i.class, 23603);
        objectArray[153] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6i.class, 23604);
        objectArray[154] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6i.class, 23605);
        objectArray[155] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6i.class, 23606);
        objectArray[156] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6i.class, 23607);
        objectArray[157] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6i.class, 23608);
        objectArray[158] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6i.class, 23609);
        objectArray[159] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6i.class, 23610);
        objectArray[160] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6i.class, 23611);
        objectArray[161] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6i.class, 23612);
        objectArray[162] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6i.class, 23613);
        objectArray[163] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6i.class, 23614);
        objectArray[164] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6i.class, 23615);
        objectArray[165] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6i.class, 23616);
        objectArray[166] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6i.class, 23617);
        objectArray[167] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6i.class, 23618);
        objectArray[168] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6i.class, 23619);
        objectArray[169] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6i.class, 23620);
        objectArray[170] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6i.class, 23621);
        objectArray[171] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6i.class, 23622);
        objectArray[172] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6i.class, 23623);
        objectArray[173] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6i.class, 23624);
        objectArray[174] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6i.class, 23625);
        objectArray[175] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6i.class, 23626);
        objectArray[176] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6i.class, 23627);
        objectArray[177] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6i.class, 23628);
        objectArray[178] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6i.class, 23629);
        objectArray[179] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6i.class, 23630);
        objectArray[180] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6i.class, 23631);
        objectArray[181] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6i.class, 23632);
        objectArray[182] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6i.class, 23633);
        objectArray[183] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6i.class, 23634);
        objectArray[184] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6i.class, 23635);
        objectArray[185] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6i.class, 23636);
        objectArray[186] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6i.class, 23637);
        objectArray[187] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6i.class, 23638);
        objectArray[188] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6i.class, 23639);
        objectArray[189] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6i.class, 23640);
        objectArray[190] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6i.class, 23641);
        objectArray[191] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6i.class, 23642);
        objectArray[192] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6i.class, 23643);
        objectArray[193] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6i.class, 23644);
        objectArray[194] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6i.class, 23645);
        objectArray[195] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6i.class, 23646);
        objectArray[196] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6i.class, 23647);
        objectArray[197] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6i.class, 23648);
        objectArray[198] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6i.class, 23649);
        objectArray[199] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6i.class, 23650);
        objectArray[200] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6i.class, 23651);
        objectArray[201] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6i.class, 23652);
        objectArray[202] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6i.class, 23653);
        objectArray[203] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6i.class, 23654);
        objectArray[204] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6i.class, 23655);
        objectArray[205] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6i.class, 23656);
        objectArray[206] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6i.class, 23657);
        objectArray[207] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6i.class, 23658);
        objectArray[208] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6i.class, 23659);
        objectArray[209] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6i.class, 23660);
        objectArray[210] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6i.class, 23661);
        objectArray[211] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6i.class, 23662);
        objectArray[212] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6i.class, 23663);
        objectArray[213] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6i.class, 23664);
        objectArray[214] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6i.class, 23665);
        objectArray[215] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6i.class, 23666);
        objectArray[216] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6i.class, 23667);
        objectArray[217] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6i.class, 23668);
        objectArray[218] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6i.class, 23669);
        objectArray[219] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6i.class, 23670);
        objectArray[220] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6i.class, 23671);
        objectArray[221] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6i.class, 23672);
        objectArray[222] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6i.class, 23673);
        objectArray[223] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6i.class, 23674);
        objectArray[224] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6i.class, 23675);
        objectArray[225] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6i.class, 23676);
        objectArray[226] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6i.class, 23677);
        objectArray[227] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6i.class, 23678);
        objectArray[228] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6i.class, 23679);
        objectArray[229] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6i.class, 23680);
        objectArray[230] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6i.class, 23681);
        objectArray[231] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6i.class, 23682);
        Object[] objectArray2 = objectArray;
        objectArray[232] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6i.class, 23683);
    }

    private static Class f(long l, long l2) {
        Object object;
        Class<?> clazz;
        block2: {
            clazz = null;
            int n = 6i.e(l, l2);
            object = o[n];
            try {
                if (!(object instanceof String)) break block2;
                6i.o[n] = clazz = Class.forName(p[n]);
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
        Field field = 6i.c(clazz, string, clazz2);
        if (field != null) {
            return field;
        }
        Class<?>[] classArray = clazz.getInterfaces();
        if (classArray != null) {
            for (int i = 0; i < classArray.length; ++i) {
                field = 6i.d(classArray[i], string, clazz2);
                if (field == null) continue;
                return field;
            }
        }
        return null;
    }

    private static Field g(long l, long l2) {
        int n = 6i.e(l, l2);
        Object object = o[n];
        if (object instanceof String) {
            String string = p[n];
            int n2 = string.indexOf(8);
            Class clazz = 6i.f(Long.parseLong(string.substring(0, n2), 36), 0L);
            int n3 = string.indexOf(8, ++n2);
            String string2 = string.substring(n2, n3);
            Class clazz2 = 6i.f(Long.parseLong(string.substring(++n3), 36), 0L);
            Class clazz3 = clazz;
            while (true) {
                Field field;
                if ((field = 6i.c(clazz3, string2, clazz2)) != null) {
                    6i.o[n] = field;
                    return field;
                }
                Class<?>[] classArray = clazz3.getInterfaces();
                if (classArray != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        field = 6i.d(classArray[i], string2, clazz2);
                        if (field == null) continue;
                        6i.o[n] = field;
                        return field;
                    }
                }
                if (clazz3.getName().equals( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6i.class, 23684))) break;
                if ((clazz3 = clazz3.getSuperclass()) != null) continue;
                clazz3 = 6i.f( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6i.class, 39747), 0L);
            }
            StringBuffer stringBuffer = new StringBuffer();
            stringBuffer.append( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6i.class, 23685)).append(clazz.getName()).append(' ').append(clazz2.getName()).append(' ').append(string2);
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
        Method method = 6i.c(clazz, string, clazz2, n, classArray);
        if (method != null) {
            return method;
        }
        Class<?>[] classArray2 = clazz.getInterfaces();
        if (classArray2 != null) {
            for (int i = 0; i < classArray2.length; ++i) {
                method = 6i.d(classArray2[i], string, clazz2, n, classArray);
                if (method == null) continue;
                return method;
            }
        }
        return null;
    }

    private static Method h(long l, long l2) {
        int n = 6i.e(l, l2);
        Object object = o[n];
        if (object instanceof String) {
            Class<?>[] classArray;
            Class clazz;
            Class clazz2;
            Class[] classArray2;
            int n2;
            String string;
            Class clazz3;
            block10: {
                String string2 = p[n];
                int n3 = string2.indexOf(8);
                clazz3 = 6i.f(Long.parseLong(string2.substring(0, n3), 36), 0L);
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
                    clazz2 = 6i.f(Long.parseLong(string2.substring(n6, n7), 36), 0L);
                    if (i < n2) {
                        classArray2[i] = clazz2;
                    }
                    n6 = n7 + 1;
                }
                clazz = clazz3;
                do {
                    if ((classArray = 6i.c(clazz, string, clazz2, n2, classArray2)) != null) {
                        6i.o[n] = classArray;
                        return classArray;
                    }
                    if (clazz.getName().equals( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6i.class, 23686))) break block10;
                } while ((clazz = clazz.getSuperclass()) != null);
                clazz = 6i.f( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6i.class, 39748), 0L);
            }
            clazz = clazz3;
            while (true) {
                if ((classArray = clazz.getInterfaces()) != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        Method method = 6i.d(classArray[i], string, clazz2, n2, classArray2);
                        if (method == null) continue;
                        6i.o[n] = method;
                        return method;
                    }
                }
                if (clazz.getName().equals( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6i.class, 23687))) break;
                if ((clazz = clazz.getSuperclass()) != null) continue;
                clazz = 6i.f( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6i.class, 39749), 0L);
            }
            StringBuffer stringBuffer = new StringBuffer();
            stringBuffer.append( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6i.class, 23688)).append(clazz3.getName()).append(' ').append(clazz2.getName()).append(' ').append(string).append('(');
            int n8 = 0;
            while (n8 < n2) {
                stringBuffer.append(classArray2[n8].getName());
                if (++n8 >= n2) continue;
                stringBuffer.append( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6i.class, 23689));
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
            if (c == '\u00c4' || c == 'h' || c == '\u00a5' || c == '\u00f4') {
                field = 6i.g(l, l2);
                Class<?> clazz = field.getDeclaringClass();
                String string2 = field.getName();
                Class<?> clazz2 = field.getType();
                methodHandle = c == '\u00c4' ? lookup.findGetter(clazz, string2, clazz2) : (c == 'h' ? lookup.findSetter(clazz, string2, clazz2) : (c == '\u00a5' ? lookup.findStaticGetter(clazz, string2, clazz2) : lookup.findStaticSetter(clazz, string2, clazz2)));
            } else {
                method = 6i.h(l, l2);
                Class<?> clazz = method.getDeclaringClass();
                String string3 = method.getName();
                MethodType methodType2 = MethodType.methodType(method.getReturnType(), method.getParameterTypes());
                methodHandle = c == '\u00d5' ? lookup.findVirtual(clazz, string3, methodType2) : (c == 'O' ? lookup.findStatic(clazz, string3, methodType2) : lookup.findSpecial(clazz, string3, methodType2, clazz));
            }
            return MethodHandles.dropArguments(methodHandle, methodType.parameterCount() - 2, new Class[]{Long.TYPE, Long.TYPE});
        }
        catch (Exception exception) {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append(exception.getClass().getName()).append( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6i.class, 23690)).append(field != null ? field.toString() : (method != null ? method.toString() : ( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6i.class, 23691)))).append( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6i.class, 23692)).append(exception.toString());
            throw new RuntimeException(stringBuilder.toString());
        }
    }

    private static Object b(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, MethodType methodType, Object[] objectArray) {
        int n = objectArray.length - 2;
        long l = (Long)objectArray[n];
        long l2 = (Long)objectArray[++n];
        MethodHandle methodHandle = 6i.b(lookup, mutableCallSite, string, methodType, l, l2);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(methodHandle, methodType));
        return methodHandle.asSpreader(Object[].class, objectArray.length).invoke(objectArray);
    }

    private static CallSite e(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        try {
            mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(cfr_ldc_2().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string, methodType), methodType));
        }
        catch (Exception exception) {
            throw new RuntimeException(( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6i.class, 23693)) + ( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6i.class, 23694)) + string + ( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6i.class, 23695)) + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle cfr_ldc_0() {
        try {
            return MethodHandles.lookup().findStatic(6i.class, "a", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/Object;", null));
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
            return MethodHandles.lookup().findStatic(6i.class, "c", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)I", null));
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
            return MethodHandles.lookup().findStatic(6i.class, "b", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;[Ljava/lang/Object;)Ljava/lang/Object;", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }
}

