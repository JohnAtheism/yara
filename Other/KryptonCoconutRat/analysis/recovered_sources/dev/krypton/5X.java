/*
 * Decompiled with CFR 0.152.
 */
package dev.krypton;

import a.b804821ee8d998c32.a;
import dev.krypton.0Z;
import dev.krypton.0a;
import dev.krypton.3T;
import dev.krypton.49;
import dev.krypton.4a;
import dev.krypton.4e;
import dev.krypton.4j;
import dev.krypton.5p;
import dev.krypton.5u;
import dev.krypton.9J;
import dev.krypton.9q;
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
import net.minecraft.class_1657;
import net.minecraft.class_243;
import net.minecraft.class_742;

/*
 * Illegal identifiers - consider using --renameillegalidents true
 * Duplicate member names - consider using --renamedupmembers true
 * Uses jvm11+ dynamic constants - pseudocode provided - see https://www.benf.org/other/cfr/dynamic-constants.html
 */
public class 5X
extends 5u {
    private 4e 9;
    private 49 6;
    private 4j 89;
    private 9q 0;
    private class_1657 5;
    private class_243 8P;
    private class_243 8;
    private int 85;
    private float 3;
    private float 80;
    private float 4;
    private boolean 2;
    private 5p 1;
    private static final long b;
    private static final long[] c;
    private static final Integer[] d;
    private static final Map e;
    private static final Object[] i;
    private static final String[] j;
    private static transient /* synthetic */ String QyiOBzhiKd = "LW+1JyYu6mHVMTAY5UwneZMFiBc3gyeJo7/AqXBycJU=";

    public 5X(long l) {
        long l2 = ((l = b ^ l) ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5X.class, 27748))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5X.class, 27749));
        super(l2);
        5X.c("y", (Object)this, (9q)((Object)5X.c("\u00a2", (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5X.class, 27750)), (long)l)), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5X.class, 27751)), (long)l);
        5X.c("y", (Object)this, null, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5X.class, 27752)), (long)l);
        5X.c("y", (Object)this, null, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5X.class, 27753)), (long)l);
        5X.c("y", (Object)this, (class_243)5X.c("\u00a2", (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5X.class, 27754)), (long)l), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5X.class, 27755)), (long)l);
        5X.c("y", (Object)this, (int)5X.a("r", (int)( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 5X.class, 3044)), (long)(( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5X.class, 27756)) ^ l)), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5X.class, 27757)), (long)l);
        5X.c("y", (Object)this, (float)( /* dynamic constant */ (float)Constants.cf("c", MethodHandles.lookup(), "cf", 5X.class, 332)), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5X.class, 27758)), (long)l);
        5X.c("y", (Object)this, (float)( /* dynamic constant */ (float)Constants.cf("c", MethodHandles.lookup(), "cf", 5X.class, 333)), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5X.class, 27759)), (long)l);
        5X.c("y", (Object)this, (float)( /* dynamic constant */ (float)Constants.cf("c", MethodHandles.lookup(), "cf", 5X.class, 334)), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5X.class, 27760)), (long)l);
        5X.c("y", (Object)this, (boolean)5X.a("r", (int)( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 5X.class, 3045)), (long)(( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5X.class, 27761)) ^ l)), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5X.class, 27762)), (long)l);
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
    public void 9(4a var1_1) {
        /*
         * This method has failed to decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
         * 
         * org.benf.cfr.reader.util.ConfusedCFRException: Tried to end blocks [7[TRYBLOCK]], but top level block is 10[SWITCH]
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
     * Enabled force condition propagation
     * Lifted jumps to return sites
     */
    @3T
    public void 0(0a a2) {
        5X x;
        long l;
        long l2;
        block15: {
            block16: {
                0Z[] zArray;
                block13: {
                    block14: {
                        block12: {
                            l2 = b ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5X.class, 27783));
                            l = (l2 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5X.class, 27784))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5X.class, 27785));
                            zArray = 9J.5();
                            try {
                                try {
                                    x = this;
                                    if (zArray == null) break block12;
                                    if (5X.c("\u00c7", (Object)5X.c("\u00c7", (Object)x, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5X.class, 27786)), (long)l2), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5X.class, 27787)), (long)l2) == null) return;
                                }
                                catch (MatchException matchException) {
                                    throw 5X.a(matchException);
                                }
                                x = this;
                            }
                            catch (MatchException matchException) {
                                throw 5X.a(matchException);
                            }
                        }
                        try {
                            try {
                                if (zArray == null) break block13;
                                if (5X.c("\u00c7", (Object)5X.c("\u00c7", (Object)x, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5X.class, 27788)), (long)l2), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5X.class, 27789)), (long)l2) != null) break block14;
                                return;
                            }
                            catch (MatchException matchException) {
                                throw 5X.a(matchException);
                            }
                        }
                        catch (MatchException matchException) {
                            throw 5X.a(matchException);
                        }
                    }
                    x = this;
                }
                try {
                    try {
                        if (zArray == null) break block15;
                        if (5X.c("\u00c7", (Object)x, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5X.class, 27790)), (long)l2) != false) break block16;
                        return;
                    }
                    catch (MatchException matchException) {
                        throw 5X.a(matchException);
                    }
                }
                catch (MatchException matchException) {
                    throw 5X.a(matchException);
                }
            }
            Object[] objectArray = new Object[4];
            objectArray[3] = Float.valueOf((float)5X.c("\u00c7", (Object)this, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5X.class, 27797)), (long)l2));
            objectArray[2] = l;
            objectArray[1] = Float.valueOf((float)5X.c("\u00a3", (Object)5X.c("\u00c7", (Object)5X.c("\u00c7", (Object)this, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5X.class, 27794)), (long)l2), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5X.class, 27795)), (long)l2), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5X.class, 27796)), (long)l2));
            objectArray[0] = Float.valueOf((float)5X.c("\u00c7", (Object)this, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5X.class, 27793)), (long)l2));
            5X.c("\u00a3", (Object)5X.c("\u00c7", (Object)5X.c("\u00c7", (Object)this, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5X.class, 27791)), (long)l2), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5X.class, 27792)), (long)l2), (float)5X.c("\u00a3", (Object)this, (Object)objectArray, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5X.class, 27798)), (long)l2), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5X.class, 27799)), (long)l2);
            x = this;
        }
        Object[] objectArray = new Object[4];
        objectArray[3] = Float.valueOf((float)5X.c("\u00c7", (Object)this, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5X.class, 27806)), (long)l2));
        objectArray[2] = l;
        objectArray[1] = Float.valueOf((float)5X.c("\u00a3", (Object)5X.c("\u00c7", (Object)5X.c("\u00c7", (Object)this, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5X.class, 27803)), (long)l2), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5X.class, 27804)), (long)l2), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5X.class, 27805)), (long)l2));
        objectArray[0] = Float.valueOf((float)5X.c("\u00c7", (Object)this, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5X.class, 27802)), (long)l2));
        5X.c("\u00a3", (Object)5X.c("\u00c7", (Object)5X.c("\u00c7", (Object)x, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5X.class, 27800)), (long)l2), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5X.class, 27801)), (long)l2), (float)5X.c("\u00a3", (Object)this, (Object)objectArray, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5X.class, 27807)), (long)l2), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5X.class, 27808)), (long)l2);
    }

    private void 1p(Object[] objectArray) {
        block18: {
            Object[] objectArray2;
            5X x;
            long l;
            block16: {
                long l2;
                block17: {
                    5X x2;
                    block14: {
                        0Z[] zArray;
                        long l3;
                        block15: {
                            block12: {
                                block13: {
                                    l = (Long)objectArray[0];
                                    long l4 = l = b ^ l;
                                    l2 = (l4 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5X.class, 27809))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5X.class, 27810));
                                    l3 = (l4 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5X.class, 27811))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5X.class, 27812));
                                    zArray = 9J.5();
                                    try {
                                        try {
                                            x2 = this;
                                            if (zArray == null) break block12;
                                            5X.c("y", (Object)x2, (boolean)5X.a("r", (int)( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 5X.class, 3046)), (long)(( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5X.class, 27813)) ^ l)), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5X.class, 27814)), (long)l);
                                            if (5X.c("\u00a3", (Object)5X.c("\u00c7", (Object)5X.c("\u00c7", (Object)this, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5X.class, 27815)), (long)l), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5X.class, 27816)), (long)l), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5X.class, 27817)), (long)l) == false) break block13;
                                        }
                                        catch (MatchException matchException) {
                                            throw 5X.a(matchException);
                                        }
                                        return;
                                    }
                                    catch (MatchException matchException) {
                                        throw 5X.a(matchException);
                                    }
                                }
                                x2 = this;
                            }
                            try {
                                try {
                                    if (zArray == null) break block14;
                                    if (5X.c("\u00a3", (Object)5X.c("\u00c7", (Object)5X.c("\u00c7", (Object)x2, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5X.class, 27818)), (long)l), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5X.class, 27819)), (long)l), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5X.class, 27820)), (long)l) != false) break block15;
                                }
                                catch (MatchException matchException) {
                                    throw 5X.a(matchException);
                                }
                                return;
                            }
                            catch (MatchException matchException) {
                                throw 5X.a(matchException);
                            }
                        }
                        try {
                            x = this;
                            objectArray2 = zArray;
                            if (( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5X.class, 27821)) <= l) break block16;
                            if (objectArray2 == null) break block17;
                            Object[] objectArray3 = new Object[1];
                            objectArray3[0] = l3;
                            5X.c("y", (Object)x, (class_1657)5X.c("\u00a3", (Object)this, (Object)objectArray3, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5X.class, 27822)), (long)l), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5X.class, 27823)), (long)l);
                            x2 = this;
                        }
                        catch (MatchException matchException) {
                            throw 5X.a(matchException);
                        }
                    }
                    try {
                        if (5X.c("\u00c7", (Object)x2, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5X.class, 27824)), (long)l) == null) break block18;
                        x = this;
                    }
                    catch (MatchException matchException) {
                        throw 5X.a(matchException);
                    }
                }
                Object[] objectArray4 = new Object[2];
                objectArray4[1] = 5X.c("\u00a2", (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5X.class, 27825)), (long)l);
                objectArray2 = objectArray4;
                objectArray4[0] = l2;
            }
            5X.c("\u00a3", (Object)x, (Object)objectArray2, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5X.class, 27826)), (long)l);
        }
    }

    /*
     * Unable to fully structure code
     * Could not resolve type clashes
     */
    private void 1v(Object[] var1_1) {
        block120: {
            block118: {
                block119: {
                    block116: {
                        block117: {
                            block114: {
                                block122: {
                                    block115: {
                                        block113: {
                                            block107: {
                                                block110: {
                                                    block111: {
                                                        block121: {
                                                            block112: {
                                                                block109: {
                                                                    block108: {
                                                                        block106: {
                                                                            block102: {
                                                                                block105: {
                                                                                    block103: {
                                                                                        block104: {
                                                                                            block100: {
                                                                                                block101: {
                                                                                                    block98: {
                                                                                                        block99: {
                                                                                                            block97: {
                                                                                                                block96: {
                                                                                                                    block95: {
                                                                                                                        block93: {
                                                                                                                            block94: {
                                                                                                                                block91: {
                                                                                                                                    block92: {
                                                                                                                                        block89: {
                                                                                                                                            block90: {
                                                                                                                                                var2_2 = (Long)var1_1[0];
                                                                                                                                                v0 = var2_2 = 5X.b ^ var2_2;
                                                                                                                                                var4_3 = (v0 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5X.class, 27827))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5X.class, 27828));
                                                                                                                                                var6_4 = (v0 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5X.class, 27829))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5X.class, 27830));
                                                                                                                                                var8_5 = (v0 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5X.class, 27831))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5X.class, 27832));
                                                                                                                                                var10_6 = (v0 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5X.class, 27833))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5X.class, 27834));
                                                                                                                                                var12_7 = (v0 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5X.class, 27835))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5X.class, 27836));
                                                                                                                                                var14_8 = (v0 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5X.class, 27837))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5X.class, 27838));
                                                                                                                                                var16_9 = (v0 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5X.class, 27839))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5X.class, 27840));
                                                                                                                                                var18_10 = (v0 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5X.class, 27841))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5X.class, 27842));
                                                                                                                                                var20_11 = 9J.5();
                                                                                                                                                try {
                                                                                                                                                    try {
                                                                                                                                                        v1 = this;
                                                                                                                                                        if (var20_11 == null) break block89;
                                                                                                                                                        if (5X.c("\u00a3", (Object)5X.c("\u00c7", (Object)5X.c("\u00c7", (Object)v1, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5X.class, 27843)), (long)var2_2), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5X.class, 27844)), (long)var2_2), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5X.class, 27845)), (long)var2_2) == false) break block90;
                                                                                                                                                    }
                                                                                                                                                    catch (MatchException v2) {
                                                                                                                                                        throw 5X.a(v2);
                                                                                                                                                    }
                                                                                                                                                    v3 = new Object[1];
                                                                                                                                                    v3[0] = var8_5;
                                                                                                                                                    5X.c("\u00a3", (Object)this, (Object)v3, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5X.class, 27846)), (long)var2_2);
                                                                                                                                                    return;
                                                                                                                                                }
                                                                                                                                                catch (MatchException v4) {
                                                                                                                                                    throw 5X.a(v4);
                                                                                                                                                }
                                                                                                                                            }
                                                                                                                                            v1 = this;
                                                                                                                                        }
                                                                                                                                        try {
                                                                                                                                            try {
                                                                                                                                                if (var20_11 == null) break block91;
                                                                                                                                                if (5X.c("\u00a3", (Object)5X.c("\u00c7", (Object)5X.c("\u00c7", (Object)v1, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5X.class, 27847)), (long)var2_2), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5X.class, 27848)), (long)var2_2), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5X.class, 27849)), (long)var2_2) != false) break block92;
                                                                                                                                            }
                                                                                                                                            catch (MatchException v5) {
                                                                                                                                                throw 5X.a(v5);
                                                                                                                                            }
                                                                                                                                            v6 = new Object[2];
                                                                                                                                            v6[1] = 5X.c("\u00a2", (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5X.class, 27850)), (long)var2_2);
                                                                                                                                            v6[0] = var4_3;
                                                                                                                                            5X.c("\u00a3", (Object)this, (Object)v6, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5X.class, 27851)), (long)var2_2);
                                                                                                                                            return;
                                                                                                                                        }
                                                                                                                                        catch (MatchException v7) {
                                                                                                                                            throw 5X.a(v7);
                                                                                                                                        }
                                                                                                                                    }
                                                                                                                                    try {
                                                                                                                                        v1 = this;
                                                                                                                                        if (var2_2 >= ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5X.class, 27852))) break block91;
                                                                                                                                        if (var20_11 == null) break block93;
                                                                                                                                        v8 = new Object[1];
                                                                                                                                        v8[0] = var18_10;
                                                                                                                                        5X.c("y", (Object)v1, (class_1657)5X.c("\u00a3", (Object)this, (Object)v8, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5X.class, 27853)), (long)var2_2), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5X.class, 27854)), (long)var2_2);
                                                                                                                                        v1 = this;
                                                                                                                                    }
                                                                                                                                    catch (MatchException v9) {
                                                                                                                                        throw 5X.a(v9);
                                                                                                                                    }
                                                                                                                                }
                                                                                                                                try {
                                                                                                                                    v10 =  /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5X.class, 27855);
                                                                                                                                    if (( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5X.class, 27856)) < var2_2) break block94;
                                                                                                                                    if (5X.c("\u00c7", (Object)v1, (long)v10, (long)var2_2) == null) {
                                                                                                                                        v11 = new Object[2];
                                                                                                                                        v11[1] = 5X.c("\u00a2", (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5X.class, 27857)), (long)var2_2);
                                                                                                                                        v11[0] = var4_3;
                                                                                                                                        5X.c("\u00a3", (Object)this, (Object)v11, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5X.class, 27858)), (long)var2_2);
                                                                                                                                        return;
                                                                                                                                    }
                                                                                                                                }
                                                                                                                                catch (MatchException v12) {
                                                                                                                                    throw 5X.a(v12);
                                                                                                                                }
                                                                                                                                v1 = this;
                                                                                                                                v10 = var12_7;
                                                                                                                            }
                                                                                                                            v13 = new Object[1];
                                                                                                                            v13[0] = v10;
                                                                                                                            5X.c("\u00a3", (Object)v1, (Object)v13, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5X.class, 27859)), (long)var2_2);
                                                                                                                            v14 = this;
                                                                                                                        }
                                                                                                                        var21_12 = 5X.c("\u00a3", (Object)5X.c("\u00c7", (Object)5X.c("\u00c7", (Object)v14, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5X.class, 27860)), (long)var2_2), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5X.class, 27861)), (long)var2_2), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5X.class, 27862)), (long)var2_2);
                                                                                                                        var22_13 = 5X.c("\u00a3", (Object)5X.c("\u00c7", (Object)this, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5X.class, 27863)), (long)var2_2), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5X.class, 27864)), (long)var2_2);
                                                                                                                        var23_14 = 5X.c("\u00a3", (Object)5X.c("\u00c7", (Object)5X.c("\u00c7", (Object)this, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5X.class, 27865)), (long)var2_2), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5X.class, 27866)), (long)var2_2), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5X.class, 27867)), (long)var2_2);
                                                                                                                        var24_15 = 5X.c("\u00c7", (Object)var21_12, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5X.class, 27868)), (long)var2_2) - 5X.c("\u00c7", (Object)var22_13, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5X.class, 27869)), (long)var2_2);
                                                                                                                        v15 = new Object[3];
                                                                                                                        v15[2] = var14_8;
                                                                                                                        v15[1] = var22_13;
                                                                                                                        v15[0] = var21_12;
                                                                                                                        var26_16 = 5X.c("\u00a3", (Object)this, (Object)v15, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5X.class, 27870)), (long)var2_2);
                                                                                                                        var28_17 = 5X.c("\u00a3", (Object)var23_14, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5X.class, 27871)), (long)var2_2);
                                                                                                                        var30_18 = 5X.c("\u00e2", (double)(( /* dynamic constant */ (double)Constants.cd("c", MethodHandles.lookup(), "cd", 5X.class, 1992)) * 5X.c("\u00e2", (double)var24_15, (double)( /* dynamic constant */ (double)Constants.cd("c", MethodHandles.lookup(), "cd", 5X.class, 1993)), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5X.class, 27872)), (long)var2_2) / ( /* dynamic constant */ (double)Constants.cd("c", MethodHandles.lookup(), "cd", 5X.class, 1994))), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5X.class, 27873)), (long)var2_2);
                                                                                                                        var32_19 = new class_243((double)(5X.c("\u00c7", (Object)var21_12, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5X.class, 27874)), (long)var2_2) + 5X.c("\u00c7", (Object)var23_14, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5X.class, 27875)), (long)var2_2) * var30_18 * ( /* dynamic constant */ (double)Constants.cd("c", MethodHandles.lookup(), "cd", 5X.class, 1995))), (double)5X.c("\u00c7", (Object)var22_13, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5X.class, 27876)), (long)var2_2), (double)(5X.c("\u00c7", (Object)var21_12, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5X.class, 27877)), (long)var2_2) + 5X.c("\u00c7", (Object)var23_14, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5X.class, 27878)), (long)var2_2) * var30_18 * ( /* dynamic constant */ (double)Constants.cd("c", MethodHandles.lookup(), "cd", 5X.class, 1996))));
                                                                                                                        var33_20 = 5X.c("\u00a3", (Object)var22_13, (double)(5X.c("\u00c7", (Object)5X.c("\u00c7", (Object)this, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5X.class, 27879)), (long)var2_2), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5X.class, 27880)), (long)var2_2) * var30_18), (double)( /* dynamic constant */ (double)Constants.cd("c", MethodHandles.lookup(), "cd", 5X.class, 1997)), (double)(5X.c("\u00c7", (Object)5X.c("\u00c7", (Object)this, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5X.class, 27881)), (long)var2_2), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5X.class, 27882)), (long)var2_2) * var30_18), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5X.class, 27883)), (long)var2_2);
                                                                                                                        v16 = new Object[3];
                                                                                                                        v16[2] = var14_8;
                                                                                                                        v16[1] = var33_20;
                                                                                                                        v16[0] = var32_19;
                                                                                                                        var34_21 = 5X.c("\u00a3", (Object)this, (Object)v16, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5X.class, 27884)), (long)var2_2);
                                                                                                                        v17 = new Object[2];
                                                                                                                        v17[1] = var6_4;
                                                                                                                        v17[0] = 0L;
                                                                                                                        var36_22 = (double)5X.c("\u00a3", (Object)this, (Object)v17, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5X.class, 27885)), (long)var2_2) / ( /* dynamic constant */ (double)Constants.cd("c", MethodHandles.lookup(), "cd", 5X.class, 1998));
                                                                                                                        try {
                                                                                                                            try {
                                                                                                                                v18 = var24_15;
                                                                                                                                if (( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5X.class, 27886)) < var2_2 || var20_11 == null) break block95;
                                                                                                                                if (!(v18 > ( /* dynamic constant */ (double)Constants.cd("c", MethodHandles.lookup(), "cd", 5X.class, 1999)))) break block96;
                                                                                                                            }
                                                                                                                            catch (MatchException v19) {
                                                                                                                                throw 5X.a(v19);
                                                                                                                            }
                                                                                                                            v18 = var24_15;
                                                                                                                        }
                                                                                                                        catch (MatchException v20) {
                                                                                                                            throw 5X.a(v20);
                                                                                                                        }
                                                                                                                    }
                                                                                                                    try {
                                                                                                                        cfr_temp_0 = v18 - ( /* dynamic constant */ (double)Constants.cd("c", MethodHandles.lookup(), "cd", 5X.class, 2000));
                                                                                                                        v21 /* !! */  = cfr_temp_0 == 0 ? 0 : (cfr_temp_0 < 0 ? -1 : 1);
                                                                                                                        if (var20_11 == null) break block97;
                                                                                                                        if (v21 /* !! */  >= 0) break block96;
                                                                                                                    }
                                                                                                                    catch (MatchException v22) {
                                                                                                                        throw 5X.a(v22);
                                                                                                                    }
                                                                                                                    v21 /* !! */  = (reference)true;
                                                                                                                    break block97;
                                                                                                                }
                                                                                                                v21 /* !! */  = (reference)false;
                                                                                                            }
                                                                                                            var38_23 /* !! */  = v21 /* !! */ ;
                                                                                                            try {
                                                                                                                v23 /* !! */  = var34_21 == var36_22 ? 0 : (var34_21 < var36_22 ? -1 : 1);
                                                                                                                if (var20_11 == null) break block98;
                                                                                                                if (v23 /* !! */  >= 0) break block99;
                                                                                                            }
                                                                                                            catch (MatchException v24) {
                                                                                                                throw 5X.a(v24);
                                                                                                            }
                                                                                                            v23 /* !! */  = (reference)true;
                                                                                                            break block98;
                                                                                                        }
                                                                                                        v23 /* !! */  = (reference)false;
                                                                                                    }
                                                                                                    var39_24 /* !! */  = v23 /* !! */ ;
                                                                                                    try {
                                                                                                        try {
                                                                                                            try {
                                                                                                                try {
                                                                                                                    v25 /* !! */  = var39_24 /* !! */ ;
                                                                                                                    if (var20_11 == null) break block100;
                                                                                                                    if (v25 /* !! */  == false) break block101;
                                                                                                                }
                                                                                                                catch (MatchException v26) {
                                                                                                                    throw 5X.a(v26);
                                                                                                                }
                                                                                                                v25 /* !! */  = var38_23 /* !! */ ;
                                                                                                                if (( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5X.class, 27887)) <= var2_2 || var20_11 == null) break block100;
                                                                                                            }
                                                                                                            catch (MatchException v27) {
                                                                                                                throw 5X.a(v27);
                                                                                                            }
                                                                                                            if (v25 /* !! */  == false) break block101;
                                                                                                        }
                                                                                                        catch (MatchException v28) {
                                                                                                            throw 5X.a(v28);
                                                                                                        }
                                                                                                        v29 = new Object[1];
                                                                                                        v29[0] = var10_6;
                                                                                                        5X.c("\u00a3", (Object)this, (Object)v29, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5X.class, 27888)), (long)var2_2);
                                                                                                        v30 = new Object[1];
                                                                                                        v30[0] = var16_9;
                                                                                                        5X.c("\u00a3", (Object)this, (Object)v30, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5X.class, 27889)), (long)var2_2);
                                                                                                        v31 = new Object[2];
                                                                                                        v31[1] = 5X.c("\u00a2", (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5X.class, 27890)), (long)var2_2);
                                                                                                        v31[0] = var4_3;
                                                                                                        5X.c("\u00a3", (Object)this, (Object)v31, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5X.class, 27891)), (long)var2_2);
                                                                                                        return;
                                                                                                    }
                                                                                                    catch (MatchException v32) {
                                                                                                        throw 5X.a(v32);
                                                                                                    }
                                                                                                }
                                                                                                v25 /* !! */  = (cfr_temp_1 = var26_16 - ( /* dynamic constant */ (double)Constants.cd("c", MethodHandles.lookup(), "cd", 5X.class, 2001))) == 0 ? 0 : (cfr_temp_1 > 0 ? 1 : -1);
                                                                                            }
                                                                                            try {
                                                                                                try {
                                                                                                    try {
                                                                                                        try {
                                                                                                            if (var20_11 == null) break block102;
                                                                                                            if (v25 /* !! */  > 0) break block103;
                                                                                                        }
                                                                                                        catch (MatchException v33) {
                                                                                                            throw 5X.a(v33);
                                                                                                        }
                                                                                                        v34 = var26_16;
                                                                                                        if (( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5X.class, 27892)) <= var2_2 || var20_11 == null) break block104;
                                                                                                    }
                                                                                                    catch (MatchException v35) {
                                                                                                        throw 5X.a(v35);
                                                                                                    }
                                                                                                    if (!(v34 > ( /* dynamic constant */ (double)Constants.cd("c", MethodHandles.lookup(), "cd", 5X.class, 2002)))) break block105;
                                                                                                }
                                                                                                catch (MatchException v36) {
                                                                                                    throw 5X.a(v36);
                                                                                                }
                                                                                                v34 = var28_17;
                                                                                            }
                                                                                            catch (MatchException v37) {
                                                                                                throw 5X.a(v37);
                                                                                            }
                                                                                        }
                                                                                        try {
                                                                                            cfr_temp_2 = v34 - ( /* dynamic constant */ (double)Constants.cd("c", MethodHandles.lookup(), "cd", 5X.class, 2003));
                                                                                            v25 /* !! */  = cfr_temp_2 == 0 ? 0 : (cfr_temp_2 < 0 ? -1 : 1);
                                                                                            if (var20_11 == null) break block102;
                                                                                            if (v25 /* !! */  >= 0) break block105;
                                                                                        }
                                                                                        catch (MatchException v38) {
                                                                                            throw 5X.a(v38);
                                                                                        }
                                                                                    }
                                                                                    v25 /* !! */  = (reference)true;
                                                                                    break block102;
                                                                                }
                                                                                v25 /* !! */  = (reference)false;
                                                                            }
                                                                            var40_25 /* !! */  = v25 /* !! */ ;
                                                                            try {
                                                                                try {
                                                                                    try {
                                                                                        v39 /* !! */  = var40_25 /* !! */ ;
                                                                                        if (var2_2 > ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5X.class, 27893)) || var20_11 == null) break block106;
                                                                                        if (v39 /* !! */  == false) break block107;
                                                                                    }
                                                                                    catch (MatchException v40) {
                                                                                        throw 5X.a(v40);
                                                                                    }
                                                                                    v41 = (double)var28_17;
                                                                                    if (var20_11 == null) break block108;
                                                                                }
                                                                                catch (MatchException v42) {
                                                                                    throw 5X.a(v42);
                                                                                }
                                                                                cfr_temp_3 = v41 - ( /* dynamic constant */ (double)Constants.cd("c", MethodHandles.lookup(), "cd", 5X.class, 2004));
                                                                                v39 /* !! */  = (reference)(cfr_temp_3 == 0.0 ? 0 : (cfr_temp_3 > 0.0 ? 1 : -1));
                                                                            }
                                                                            catch (MatchException v43) {
                                                                                throw 5X.a(v43);
                                                                            }
                                                                        }
                                                                        try {
                                                                            v41 = v39 /* !! */  > 0 ? (double)(var26_16 / var28_17) : ( /* dynamic constant */ (double)Constants.cd("c", MethodHandles.lookup(), "cd", 5X.class, 2005));
                                                                        }
                                                                        catch (MatchException v44) {
                                                                            throw 5X.a(v44);
                                                                        }
                                                                    }
                                                                    var43_26 /* !! */  = v41;
                                                                    var43_26 /* !! */  = (double)5X.c("\u00e2", (double)var43_26 /* !! */ , (double)( /* dynamic constant */ (double)Constants.cd("c", MethodHandles.lookup(), "cd", 5X.class, 2006)), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5X.class, 27894)), (long)var2_2);
                                                                    var45_27 = 5X.c("\u00a3", (Object)var22_13, (double)(5X.c("\u00c7", (Object)5X.c("\u00c7", (Object)this, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5X.class, 27895)), (long)var2_2), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5X.class, 27896)), (long)var2_2) * var43_26 /* !! */ ), (double)( /* dynamic constant */ (double)Constants.cd("c", MethodHandles.lookup(), "cd", 5X.class, 2007)), (double)(5X.c("\u00c7", (Object)5X.c("\u00c7", (Object)this, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5X.class, 27897)), (long)var2_2), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5X.class, 27898)), (long)var2_2) * var43_26 /* !! */ ), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5X.class, 27899)), (long)var2_2);
                                                                    var46_29 = 5X.c("\u00c7", (Object)var45_27, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5X.class, 27900)), (long)var2_2) - 5X.c("\u00c7", (Object)var21_12, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5X.class, 27901)), (long)var2_2);
                                                                    var48_30 = 5X.c("\u00c7", (Object)var45_27, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5X.class, 27902)), (long)var2_2) - 5X.c("\u00c7", (Object)var21_12, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5X.class, 27903)), (long)var2_2);
                                                                    var41_31 = (float)5X.c("\u00e2", (double)5X.c("\u00e2", (double)var48_30, (double)var46_29, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5X.class, 27904)), (long)var2_2), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5X.class, 27905)), (long)var2_2) - ( /* dynamic constant */ (float)Constants.cf("c", MethodHandles.lookup(), "cf", 5X.class, 335));
                                                                    v45 = new Object[3];
                                                                    v45[2] = var14_8;
                                                                    v45[1] = var45_27;
                                                                    v45[0] = var21_12;
                                                                    var50_32 = 5X.c("\u00a3", (Object)this, (Object)v45, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5X.class, 27906)), (long)var2_2);
                                                                    try {
                                                                        v46 = var50_32;
                                                                        if (var2_2 >= ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5X.class, 27907)) || var20_11 == null) break block109;
                                                                        if (v46 > ( /* dynamic constant */ (double)Constants.cd("c", MethodHandles.lookup(), "cd", 5X.class, 2008))) {
                                                                        }
                                                                        ** GOTO lbl276
                                                                    }
                                                                    catch (MatchException v47) {
                                                                        throw 5X.a(v47);
                                                                    }
                                                                    var42_33 =  /* dynamic constant */ (float)Constants.cf("c", MethodHandles.lookup(), "cf", 5X.class, 336);
                                                                    try {
                                                                        v48 = var20_11;
                                                                        if (var2_2 >= ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5X.class, 27908))) break block110;
                                                                        if (v48 != null) break block111;
lbl276:
                                                                        // 2 sources

                                                                        v46 = var50_32;
                                                                    }
                                                                    catch (MatchException v49) {
                                                                        throw 5X.a(v49);
                                                                    }
                                                                }
                                                                try {
                                                                    v50 =  /* dynamic constant */ (double)Constants.cd("c", MethodHandles.lookup(), "cd", 5X.class, 2009);
                                                                    if (var20_11 == null) break block112;
                                                                    if (v46 > v50) {
                                                                    }
                                                                    ** GOTO lbl294
                                                                }
                                                                catch (MatchException v51) {
                                                                    throw 5X.a(v51);
                                                                }
                                                                var42_33 =  /* dynamic constant */ (float)Constants.cf("c", MethodHandles.lookup(), "cf", 5X.class, 337);
                                                                try {
                                                                    v48 = var20_11;
                                                                    if (var2_2 >= ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5X.class, 27909))) break block110;
                                                                    if (v48 != null) break block111;
lbl294:
                                                                    // 2 sources

                                                                    v46 = var50_32;
                                                                    v50 =  /* dynamic constant */ (double)Constants.cd("c", MethodHandles.lookup(), "cd", 5X.class, 2010);
                                                                }
                                                                catch (MatchException v52) {
                                                                    throw 5X.a(v52);
                                                                }
                                                            }
                                                            if (!(v46 > v50)) break block121;
                                                            var42_33 =  /* dynamic constant */ (float)Constants.cf("c", MethodHandles.lookup(), "cf", 5X.class, 338);
                                                            v48 = var20_11;
                                                            if (( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5X.class, 27910)) <= var2_2) break block110;
                                                            if (v48 != null) break block111;
                                                        }
                                                        var42_33 =  /* dynamic constant */ (float)Constants.cf("c", MethodHandles.lookup(), "cf", 5X.class, 339);
                                                    }
                                                    v48 = var20_11;
                                                }
                                                if (var2_2 >= ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5X.class, 27911))) ** GOTO lbl383
                                                if (v48 != null) break block117;
                                            }
                                            var43_26 /* !! */  = (double)(5X.c("\u00c7", (Object)var33_20, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5X.class, 27912)), (long)var2_2) - 5X.c("\u00c7", (Object)var32_19, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5X.class, 27913)), (long)var2_2));
                                            var45_28 = 5X.c("\u00c7", (Object)var33_20, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5X.class, 27914)), (long)var2_2) - 5X.c("\u00c7", (Object)var32_19, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5X.class, 27915)), (long)var2_2);
                                            var41_31 = (float)5X.c("\u00e2", (double)5X.c("\u00e2", (double)var45_28, (double)var43_26 /* !! */ , (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5X.class, 27916)), (long)var2_2), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5X.class, 27917)), (long)var2_2) - ( /* dynamic constant */ (float)Constants.cf("c", MethodHandles.lookup(), "cf", 5X.class, 340));
                                            try {
                                                v53 = var28_17;
                                                if (var2_2 > ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5X.class, 27918)) || var20_11 == null) break block113;
                                                if (v53 > ( /* dynamic constant */ (double)Constants.cd("c", MethodHandles.lookup(), "cd", 5X.class, 2011))) {
                                                }
                                                ** GOTO lbl328
                                            }
                                            catch (MatchException v54) {
                                                throw 5X.a(v54);
                                            }
                                            var42_33 =  /* dynamic constant */ (float)Constants.cf("c", MethodHandles.lookup(), "cf", 5X.class, 341);
                                            if (( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5X.class, 27919)) < var2_2) break block114;
                                            try {
                                                if (var20_11 != null) break block114;
lbl328:
                                                // 2 sources

                                                v53 = var28_17;
                                            }
                                            catch (MatchException v55) {
                                                throw 5X.a(v55);
                                            }
                                        }
                                        try {
                                            if (var20_11 == null) break block115;
                                            if (v53 > ( /* dynamic constant */ (double)Constants.cd("c", MethodHandles.lookup(), "cd", 5X.class, 2012))) {
                                            }
                                            ** GOTO lbl344
                                        }
                                        catch (MatchException v56) {
                                            throw 5X.a(v56);
                                        }
                                        var42_33 =  /* dynamic constant */ (float)Constants.cf("c", MethodHandles.lookup(), "cf", 5X.class, 342);
                                        if (var2_2 >= ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5X.class, 27920))) break block114;
                                        try {
                                            if (var20_11 != null) break block114;
lbl344:
                                            // 2 sources

                                            v53 = var28_17;
                                        }
                                        catch (MatchException v57) {
                                            throw 5X.a(v57);
                                        }
                                    }
                                    if (!(v53 > ( /* dynamic constant */ (double)Constants.cd("c", MethodHandles.lookup(), "cd", 5X.class, 2013)))) break block122;
                                    var42_33 =  /* dynamic constant */ (float)Constants.cf("c", MethodHandles.lookup(), "cf", 5X.class, 343);
                                    if (var2_2 > ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5X.class, 27921)) || var20_11 != null) break block114;
                                }
                                var42_33 =  /* dynamic constant */ (float)Constants.cf("c", MethodHandles.lookup(), "cf", 5X.class, 344);
                            }
                            try {
                                try {
                                    try {
                                        cfr_temp_4 = var34_21 - ( /* dynamic constant */ (double)Constants.cd("c", MethodHandles.lookup(), "cd", 5X.class, 2014));
                                        v58 = cfr_temp_4 == 0 ? 0 : (cfr_temp_4 > 0 ? 1 : -1);
                                        if (var20_11 == null) break block116;
                                        if (v58 <= 0) break block117;
                                    }
                                    catch (MatchException v59) {
                                        throw 5X.a(v59);
                                    }
                                    cfr_temp_5 = var28_17 - ( /* dynamic constant */ (double)Constants.cd("c", MethodHandles.lookup(), "cd", 5X.class, 2015));
                                    v58 = cfr_temp_5 == 0 ? 0 : (cfr_temp_5 < 0 ? -1 : 1);
                                    if (var2_2 > ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5X.class, 27922)) || var20_11 == null) break block116;
                                }
                                catch (MatchException v60) {
                                    throw 5X.a(v60);
                                }
                                if (v58 >= 0) break block117;
                            }
                            catch (MatchException v61) {
                                throw 5X.a(v61);
                            }
                            var42_33 =  /* dynamic constant */ (float)Constants.cf("c", MethodHandles.lookup(), "cf", 5X.class, 345);
                        }
                        try {
                            v62 = this;
                            if (( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5X.class, 27923)) < var2_2) break block118;
                            5X.c("y", (Object)v62, (float)((float)5X.c("\u00e2", (double)(( /* dynamic constant */ (double)Constants.cd("c", MethodHandles.lookup(), "cd", 5X.class, 2016)) + var28_17 * ( /* dynamic constant */ (double)Constants.cd("c", MethodHandles.lookup(), "cd", 5X.class, 2017))), (double)( /* dynamic constant */ (double)Constants.cd("c", MethodHandles.lookup(), "cd", 5X.class, 2018)), (double)( /* dynamic constant */ (double)Constants.cd("c", MethodHandles.lookup(), "cd", 5X.class, 2019)), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5X.class, 27924)), (long)var2_2)), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5X.class, 27925)), (long)var2_2);
                            v48 = var20_11;
                            5X.c("y", (Object)this, (float)var41_31, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5X.class, 27926)), (long)var2_2);
lbl383:
                            // 2 sources

                            if (v48 == null) break block119;
                            5X.c("y", (Object)this, (float)var42_33, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5X.class, 27927)), (long)var2_2);
                            5X.c("y", (Object)this, (boolean)5X.a("r", (int)( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 5X.class, 3047)), (long)(( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5X.class, 27928)) ^ var2_2)), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5X.class, 27929)), (long)var2_2);
                            v58 = 5X.c("\u00c7", (Object)this, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5X.class, 27930)), (long)var2_2);
                        }
                        catch (MatchException v63) {
                            throw 5X.a(v63);
                        }
                    }
                    try {
                        if (v58 <= 5X.a("r", (int)( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 5X.class, 3048)), (long)(( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5X.class, 27931)) ^ var2_2))) break block120;
                        v64 = new Object[1];
                        v64[0] = var10_6;
                        5X.c("\u00a3", (Object)this, (Object)v64, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5X.class, 27932)), (long)var2_2);
                    }
                    catch (MatchException v65) {
                        throw 5X.a(v65);
                    }
                }
                v62 = this;
            }
            v66 = new Object[2];
            v66[1] = 5X.c("\u00a2", (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5X.class, 27933)), (long)var2_2);
            v66[0] = var4_3;
            5X.c("\u00a3", (Object)v62, (Object)v66, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5X.class, 27934)), (long)var2_2);
        }
    }

    private void 1d(Object[] objectArray) {
        block31: {
            Object[] objectArray2;
            5X x;
            long l;
            block29: {
                long l2;
                block30: {
                    0Z[] zArray;
                    int n;
                    block25: {
                        block23: {
                            block24: {
                                CallSite callSite;
                                CallSite callSite2;
                                long l3;
                                block26: {
                                    reference v18;
                                    Object object;
                                    block27: {
                                        Object object2;
                                        reference var23_16;
                                        block28: {
                                            CallSite callSite3;
                                            int n2;
                                            block21: {
                                                long l4;
                                                long l5;
                                                long l6;
                                                int n3;
                                                block22: {
                                                    n2 = (Integer)objectArray[0];
                                                    n = (Integer)objectArray[2];
                                                    n3 = (Integer)objectArray[1];
                                                    long l7 = l = ((long)n2 << 48 | (long)n3 << 48 >>> 16 | (long)n << 32 >>> 32) ^ b;
                                                    l3 = (l7 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5X.class, 27935))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5X.class, 27936));
                                                    long l8 = (l7 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5X.class, 27937))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5X.class, 27938));
                                                    l2 = (l7 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5X.class, 27939))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5X.class, 27940));
                                                    l6 = (l7 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5X.class, 27941))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5X.class, 27942));
                                                    l5 = (l7 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5X.class, 27943))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5X.class, 27944));
                                                    l4 = (l7 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5X.class, 27945))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5X.class, 27946));
                                                    zArray = 9J.5();
                                                    try {
                                                        try {
                                                            callSite3 = 5X.c("\u00c7", (Object)5X.c("\u00c7", (Object)this, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5X.class, 27947)), (long)l), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5X.class, 27948)), (long)l);
                                                            if (zArray == null) break block21;
                                                            if (5X.c("\u00a3", (Object)callSite3, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5X.class, 27949)), (long)l) == false) break block22;
                                                        }
                                                        catch (MatchException matchException) {
                                                            throw 5X.a(matchException);
                                                        }
                                                        Object[] objectArray3 = new Object[1];
                                                        objectArray3[0] = l8;
                                                        5X.c("\u00a3", (Object)this, (Object)objectArray3, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5X.class, 27950)), (long)l);
                                                    }
                                                    catch (MatchException matchException) {
                                                        throw 5X.a(matchException);
                                                    }
                                                }
                                                try {
                                                    5X x2 = this;
                                                    if (n3 >= 0) {
                                                        Object[] objectArray4 = new Object[1];
                                                        objectArray4[0] = l4;
                                                        5X.c("y", (Object)x2, (class_1657)5X.c("\u00a3", (Object)this, (Object)objectArray4, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5X.class, 27951)), (long)l), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5X.class, 27952)), (long)l);
                                                        Object[] objectArray5 = new Object[1];
                                                        objectArray5[0] = l5;
                                                        5X.c("\u00a3", (Object)this, (Object)objectArray5, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5X.class, 27953)), (long)l);
                                                        Object[] objectArray6 = new Object[1];
                                                        objectArray6[0] = l6;
                                                        5X.c("\u00a3", (Object)this, (Object)objectArray6, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5X.class, 27954)), (long)l);
                                                        if (zArray == null) break block23;
                                                        x2 = this;
                                                    }
                                                    callSite3 = 5X.c("\u00c7", (Object)x2, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5X.class, 27955)), (long)l);
                                                }
                                                catch (MatchException matchException) {
                                                    throw 5X.a(matchException);
                                                }
                                            }
                                            try {
                                                try {
                                                    try {
                                                        try {
                                                            if (callSite3 == null) break block24;
                                                            x = this;
                                                            if (zArray == null) break block25;
                                                        }
                                                        catch (MatchException matchException) {
                                                            throw 5X.a(matchException);
                                                        }
                                                        if (5X.c("\u00a3", (Object)5X.c("\u00c7", (Object)x, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5X.class, 27956)), (long)l), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5X.class, 27957)), (long)l) != false) break block24;
                                                    }
                                                    catch (MatchException matchException) {
                                                        throw 5X.a(matchException);
                                                    }
                                                    x = this;
                                                    if (n2 < 0 || zArray == null) break block25;
                                                }
                                                catch (MatchException matchException) {
                                                    throw 5X.a(matchException);
                                                }
                                                if (5X.c("\u00a3", (Object)5X.c("\u00c7", (Object)x, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5X.class, 27958)), (long)l), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5X.class, 27959)), (long)l) != false) break block24;
                                            }
                                            catch (MatchException matchException) {
                                                throw 5X.a(matchException);
                                            }
                                            CallSite callSite4 = 5X.c("\u00a3", (Object)5X.c("\u00c7", (Object)5X.c("\u00c7", (Object)this, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5X.class, 27960)), (long)l), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5X.class, 27961)), (long)l), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5X.class, 27962)), (long)l);
                                            callSite2 = 5X.c("\u00a3", (Object)5X.c("\u00c7", (Object)this, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5X.class, 27963)), (long)l), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5X.class, 27964)), (long)l);
                                            CallSite callSite5 = 5X.c("\u00a3", (Object)5X.c("\u00c7", (Object)5X.c("\u00c7", (Object)this, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5X.class, 27965)), (long)l), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5X.class, 27966)), (long)l), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5X.class, 27967)), (long)l);
                                            var23_16 = 5X.c("\u00c7", (Object)callSite4, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5X.class, 27968)), (long)l) - 5X.c("\u00c7", (Object)callSite2, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5X.class, 27969)), (long)l);
                                            object2 = 5X.c("\u00e2", (double)5X.c("\u00c7", (Object)callSite5, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5X.class, 27970)), (long)l), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5X.class, 27971)), (long)l);
                                            try {
                                                callSite = object2;
                                                if (zArray == null) break block26;
                                                object =  /* dynamic constant */ (double)Constants.cd("c", MethodHandles.lookup(), "cd", 5X.class, 2020);
                                                if (n < 0) break block27;
                                                if (!(callSite < object)) break block28;
                                            }
                                            catch (MatchException matchException) {
                                                throw 5X.a(matchException);
                                            }
                                            object2 =  /* dynamic constant */ (double)Constants.cd("c", MethodHandles.lookup(), "cd", 5X.class, 2021);
                                        }
                                        v18 = var23_16;
                                        object = object2;
                                    }
                                    callSite = v18 / object;
                                }
                                CallSite callSite6 = callSite;
                                callSite6 = 5X.c("\u00e2", (double)callSite6, (double)( /* dynamic constant */ (double)Constants.cd("c", MethodHandles.lookup(), "cd", 5X.class, 2022)), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5X.class, 27972)), (long)l);
                                CallSite callSite7 = 5X.c("\u00a3", (Object)callSite2, (double)(5X.c("\u00c7", (Object)5X.c("\u00c7", (Object)this, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5X.class, 27973)), (long)l), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5X.class, 27974)), (long)l) * callSite6), (double)( /* dynamic constant */ (double)Constants.cd("c", MethodHandles.lookup(), "cd", 5X.class, 2023)), (double)(5X.c("\u00c7", (Object)5X.c("\u00c7", (Object)this, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5X.class, 27975)), (long)l), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5X.class, 27976)), (long)l) * callSite6), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5X.class, 27977)), (long)l);
                                CallSite callSite8 = 5X.c("\u00a3", (Object)callSite7, (double)( /* dynamic constant */ (double)Constants.cd("c", MethodHandles.lookup(), "cd", 5X.class, 2024)), (double)((double)(5X.c("\u00a3", (Object)5X.c("\u00c7", (Object)this, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5X.class, 27978)), (long)l), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5X.class, 27979)), (long)l) / ( /* dynamic constant */ (float)Constants.cf("c", MethodHandles.lookup(), "cf", 5X.class, 346)))), (double)( /* dynamic constant */ (double)Constants.cd("c", MethodHandles.lookup(), "cd", 5X.class, 2025)), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5X.class, 27980)), (long)l);
                                Object[] objectArray7 = new Object[2];
                                objectArray7[1] = callSite8;
                                objectArray7[0] = l3;
                                5X.c("\u00a3", (Object)this, (Object)objectArray7, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5X.class, 27981)), (long)l);
                            }
                            5X.c("\u00e2", (Object)5X.c("\u00a3", (Object)5X.c("\u00a2", (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5X.class, 27982)), (long)l), (int)0, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5X.class, 27983)), (long)l), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5X.class, 27984)), (long)l);
                        }
                        x = this;
                    }
                    try {
                        try {
                            objectArray2 = zArray;
                            if (n <= 0) break block29;
                            if (objectArray2 == null) break block30;
                            if (5X.c("\u00a3", (Object)5X.c("\u00c7", (Object)5X.c("\u00c7", (Object)x, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5X.class, 27985)), (long)l), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5X.class, 27986)), (long)l), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5X.class, 27987)), (long)l) == false) break block31;
                        }
                        catch (MatchException matchException) {
                            throw 5X.a(matchException);
                        }
                        x = this;
                    }
                    catch (MatchException matchException) {
                        throw 5X.a(matchException);
                    }
                }
                Object[] objectArray2 = new Object[1];
                objectArray2 = objectArray2;
                objectArray8[0] = l2;
            }
            5X.c("\u00a3", (Object)x, (Object)objectArray2, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5X.class, 27988)), (long)l);
        }
    }

    private void 26(Object[] objectArray) {
        float f;
        5X x;
        long l = (Long)objectArray[0];
        l = b ^ l;
        CallSite callSite = 5X.c("\u00a3", (Object)((class_243)objectArray[1]), (Object)5X.c("\u00a3", (Object)5X.c("\u00c7", (Object)5X.c("\u00c7", (Object)this, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5X.class, 27989)), (long)l), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5X.class, 27990)), (long)l), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5X.class, 27991)), (long)l), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5X.class, 27992)), (long)l);
        CallSite callSite2 = 5X.c("\u00e2", (double)(5X.c("\u00c7", (Object)callSite, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5X.class, 27993)), (long)l) * 5X.c("\u00c7", (Object)callSite, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5X.class, 27994)), (long)l) + 5X.c("\u00c7", (Object)callSite, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5X.class, 27995)), (long)l) * 5X.c("\u00c7", (Object)callSite, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5X.class, 27996)), (long)l)), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5X.class, 27997)), (long)l);
        CallSite callSite3 = 5X.c("\u00a3", (Object)callSite, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5X.class, 27998)), (long)l);
        float f2 = (float)5X.c("\u00e2", (double)5X.c("\u00e2", (double)5X.c("\u00c7", (Object)callSite, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5X.class, 27999)), (long)l), (double)5X.c("\u00c7", (Object)callSite, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5X.class, 28000)), (long)l), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5X.class, 28001)), (long)l), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5X.class, 28002)), (long)l) - ( /* dynamic constant */ (float)Constants.cf("c", MethodHandles.lookup(), "cf", 5X.class, 347));
        Object object = (float)(-5X.c("\u00e2", (double)5X.c("\u00e2", (double)5X.c("\u00c7", (Object)callSite, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5X.class, 28003)), (long)l), (double)callSite2, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5X.class, 28004)), (long)l), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5X.class, 28005)), (long)l));
        object = 5X.c("\u00e2", (float)object, (float)( /* dynamic constant */ (float)Constants.cf("c", MethodHandles.lookup(), "cf", 5X.class, 348)), (float)( /* dynamic constant */ (float)Constants.cf("c", MethodHandles.lookup(), "cf", 5X.class, 349)), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5X.class, 28006)), (long)l);
        try {
            x = this;
            f = callSite3 < ( /* dynamic constant */ (double)Constants.cd("c", MethodHandles.lookup(), "cd", 5X.class, 2026)) ? ( /* dynamic constant */ (float)Constants.cf("c", MethodHandles.lookup(), "cf", 5X.class, 350)) : ( /* dynamic constant */ (float)Constants.cf("c", MethodHandles.lookup(), "cf", 5X.class, 351));
        }
        catch (MatchException matchException) {
            throw 5X.a(matchException);
        }
        5X.c("y", (Object)x, (float)f, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5X.class, 28007)), (long)l);
        5X.c("y", (Object)this, (float)f2, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5X.class, 28008)), (long)l);
        5X.c("y", (Object)this, (float)object, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5X.class, 28009)), (long)l);
        5X.c("y", (Object)this, (boolean)5X.a("r", (int)( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 5X.class, 3049)), (long)(( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5X.class, 28010)) ^ l)), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5X.class, 28011)), (long)l);
    }

    private float 7(Object[] objectArray) {
        float f = ((Float)objectArray[3]).floatValue();
        float f2 = ((Float)objectArray[0]).floatValue();
        float f3 = ((Float)objectArray[1]).floatValue();
        long l = (Long)objectArray[2];
        l = b ^ l;
        return f3 + 5X.c("\u00e2", (float)(f - f3), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5X.class, 28012)), (long)l) * f2;
    }

    private void 1L(Object[] objectArray) {
        block11: {
            CallSite callSite;
            CallSite callSite2;
            long l;
            block10: {
                5X x;
                0Z[] zArray;
                long l2;
                block8: {
                    block9: {
                        l = (Long)objectArray[0];
                        long l3 = l = b ^ l;
                        l2 = (l3 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5X.class, 28013))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5X.class, 28014));
                        long l4 = (l3 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5X.class, 28015))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5X.class, 28016));
                        zArray = 9J.5();
                        try {
                            try {
                                x = this;
                                if (zArray == null) break block8;
                                Object[] objectArray2 = new Object[1];
                                objectArray2[0] = l4;
                                if (5X.c("\u00a3", (Object)x, (Object)objectArray2, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5X.class, 28017)), (long)l) != false) break block9;
                            }
                            catch (MatchException matchException) {
                                throw 5X.a(matchException);
                            }
                            return;
                        }
                        catch (MatchException matchException) {
                            throw 5X.a(matchException);
                        }
                    }
                    x = this;
                }
                Object[] objectArray3 = new Object[1];
                objectArray3[0] = l2;
                callSite2 = 5X.c("\u00a3", (Object)x, (Object)objectArray3, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5X.class, 28018)), (long)l);
                try {
                    try {
                        callSite = callSite2;
                        if (zArray == null) break block10;
                        if (callSite == -1) break block11;
                    }
                    catch (MatchException matchException) {
                        throw 5X.a(matchException);
                    }
                    callSite = 5X.c("\u00a3", (Object)5X.c("\u00a3", (Object)5X.c("\u00c7", (Object)5X.c("\u00c7", (Object)this, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5X.class, 28019)), (long)l), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5X.class, 28020)), (long)l), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5X.class, 28021)), (long)l), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5X.class, 28022)), (long)l);
                }
                catch (MatchException matchException) {
                    throw 5X.a(matchException);
                }
            }
            CallSite callSite3 = callSite;
            5X.c("\u00a3", (Object)5X.c("\u00a3", (Object)5X.c("\u00c7", (Object)5X.c("\u00c7", (Object)this, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5X.class, 28023)), (long)l), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5X.class, 28024)), (long)l), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5X.class, 28025)), (long)l), (int)callSite2, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5X.class, 28026)), (long)l);
            5X.c("\u00a3", (Object)5X.c("\u00c7", (Object)5X.c("\u00c7", (Object)this, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5X.class, 28027)), (long)l), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5X.class, 28028)), (long)l), (Object)5X.c("\u00c7", (Object)5X.c("\u00c7", (Object)this, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5X.class, 28029)), (long)l), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5X.class, 28030)), (long)l), (Object)5X.c("\u00a2", (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5X.class, 28031)), (long)l), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5X.class, 28032)), (long)l);
            5X.c("\u00a3", (Object)5X.c("\u00a3", (Object)5X.c("\u00c7", (Object)5X.c("\u00c7", (Object)this, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5X.class, 28033)), (long)l), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5X.class, 28034)), (long)l), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5X.class, 28035)), (long)l), (int)callSite3, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5X.class, 28036)), (long)l);
        }
    }

    private int 6(Object[] objectArray) {
        Object object;
        block9: {
            long l = (Long)objectArray[0];
            long l2 = ((l = b ^ l) ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5X.class, 28037))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5X.class, 28038));
            int n = (int)(l2 >>> 32);
            int n2 = (int)(l2 << 32 >>> 48);
            int n3 = (int)(l2 << 48 >>> 48);
            0Z[] zArray = 9J.5();
            int n4 = 0;
            while (n4 < 5X.a("r", (int)( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 5X.class, 3050)), (long)(( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5X.class, 28039)) ^ l))) {
                0Z[] zArray2;
                block7: {
                    block8: {
                        block10: {
                            CallSite callSite = 5X.c("\u00a3", (Object)5X.c("\u00a3", (Object)5X.c("\u00c7", (Object)5X.c("\u00c7", (Object)this, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5X.class, 28040)), (long)l), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5X.class, 28041)), (long)l), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5X.class, 28042)), (long)l), (int)n4, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5X.class, 28043)), (long)l);
                            try {
                                try {
                                    try {
                                        zArray2 = zArray;
                                        if (l >= ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5X.class, 28044))) break block7;
                                        if (zArray2 == null) break block8;
                                        object = 5X.c("\u00e2", (int)n, (short)((short)n2), (char)((char)n3), (Object)5X.c("\u00a3", (Object)callSite, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5X.class, 28045)), (long)l), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5X.class, 28046)), (long)l);
                                        if (zArray == null) break block9;
                                    }
                                    catch (MatchException matchException) {
                                        throw 5X.a(matchException);
                                    }
                                    if (object == 0) break block10;
                                }
                                catch (MatchException matchException) {
                                    throw 5X.a(matchException);
                                }
                                return n4;
                            }
                            catch (MatchException matchException) {
                                throw 5X.a(matchException);
                            }
                        }
                        ++n4;
                    }
                    zArray2 = zArray;
                }
                if (zArray2 != null) continue;
            }
            object = -1;
        }
        return object;
    }

    private boolean 8(Object[] objectArray) {
        long l = (Long)objectArray[0];
        l = b ^ l;
        return (boolean)5X.c("\u00a3", (Object)5X.c("\u00a3", (Object)5X.c("\u00c7", (Object)5X.c("\u00c7", (Object)this, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5X.class, 28047)), (long)l), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5X.class, 28048)), (long)l), (Object)5X.c("\u00a2", (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5X.class, 28049)), (long)l), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5X.class, 28050)), (long)l), (Object)5X.c("\u00a2", (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5X.class, 28051)), (long)l), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5X.class, 28052)), (long)l);
    }

    private boolean 6(Object[] objectArray) {
        CallSite callSite;
        block4: {
            long l;
            long l2;
            block5: {
                l2 = (Long)objectArray[0];
                l = ((l2 = b ^ l2) ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5X.class, 28053))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5X.class, 28054));
                0Z[] zArray = 9J.5();
                try {
                    try {
                        callSite = 5X.c("\u00a3", (Object)5X.c("\u00a3", (Object)5X.c("\u00c7", (Object)5X.c("\u00c7", (Object)this, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5X.class, 28055)), (long)l2), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5X.class, 28056)), (long)l2), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5X.class, 28057)), (long)l2), (Object)5X.c("\u00a2", (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5X.class, 28058)), (long)l2), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5X.class, 28059)), (long)l2);
                        if (zArray == null) break block4;
                        if (callSite == false) break block5;
                    }
                    catch (MatchException matchException) {
                        throw 5X.a(matchException);
                    }
                    return true;
                }
                catch (MatchException matchException) {
                    throw 5X.a(matchException);
                }
            }
            Object[] objectArray2 = new Object[2];
            objectArray2[1] = l;
            objectArray2[0] = 5X.c("\u00a2", (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5X.class, 28060)), (long)l2);
            callSite = 5X.c("\u00e2", (Object)objectArray2, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5X.class, 28061)), (long)l2);
        }
        return (boolean)callSite;
    }

    private void 10(Object[] objectArray) {
        block10: {
            5X x;
            CallSite callSite;
            long l;
            block11: {
                block12: {
                    5X x2;
                    0Z[] zArray;
                    block8: {
                        block9: {
                            l = (Long)objectArray[0];
                            l = b ^ l;
                            zArray = 9J.5();
                            try {
                                try {
                                    x2 = this;
                                    if (zArray == null) break block8;
                                    if (5X.c("\u00c7", (Object)x2, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5X.class, 28062)), (long)l) != null) break block9;
                                }
                                catch (MatchException matchException) {
                                    throw 5X.a(matchException);
                                }
                                return;
                            }
                            catch (MatchException matchException) {
                                throw 5X.a(matchException);
                            }
                        }
                        x2 = this;
                    }
                    callSite = 5X.c("\u00a3", (Object)5X.c("\u00c7", (Object)x2, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5X.class, 28063)), (long)l), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5X.class, 28064)), (long)l);
                    try {
                        try {
                            if (zArray == null) break block10;
                            x = this;
                            if (( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5X.class, 28065)) <= l) break block11;
                            if (5X.c("\u00c7", (Object)x, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5X.class, 28066)), (long)l) == null) break block12;
                        }
                        catch (MatchException matchException) {
                            throw 5X.a(matchException);
                        }
                        5X.c("y", (Object)this, (class_243)5X.c("\u00a3", (Object)callSite, (Object)5X.c("\u00c7", (Object)this, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5X.class, 28067)), (long)l), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5X.class, 28068)), (long)l), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5X.class, 28069)), (long)l);
                    }
                    catch (MatchException matchException) {
                        throw 5X.a(matchException);
                    }
                }
                x = this;
            }
            5X.c("y", (Object)x, (class_243)callSite, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5X.class, 28070)), (long)l);
        }
    }

    private double 9(Object[] objectArray) {
        long l = (Long)objectArray[2];
        class_243 class_2432 = (class_243)objectArray[0];
        class_243 class_2433 = (class_243)objectArray[1];
        l = b ^ l;
        reference var6_5 = 5X.c("\u00c7", (Object)class_2432, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5X.class, 28071)), (long)l) - 5X.c("\u00c7", (Object)class_2433, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5X.class, 28072)), (long)l);
        reference var8_6 = 5X.c("\u00c7", (Object)class_2432, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5X.class, 28073)), (long)l) - 5X.c("\u00c7", (Object)class_2433, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5X.class, 28074)), (long)l);
        return (double)5X.c("\u00e2", (double)(var6_5 * var6_5 + var8_6 * var8_6), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5X.class, 28075)), (long)l);
    }

    /*
     * Exception decompiling
     */
    private class_1657 0(Object[] var1_1) {
        /*
         * This method has failed to decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
         * 
         * org.benf.cfr.reader.util.ConfusedCFRException: Tried to end blocks [4[TRYBLOCK]], but top level block is 5[SWITCH]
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
     * Enabled force condition propagation
     * Lifted jumps to return sites
     */
    private class_1657 5(Object[] objectArray) {
        CallSite callSite;
        CallSite callSite2;
        long l;
        long l2;
        long l3;
        long l4;
        int n;
        long l5;
        block7: {
            0Z[] zArray;
            block6: {
                l5 = (Long)objectArray[0];
                long l6 = l5 = b ^ l5;
                long l7 = (l6 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5X.class, 28114))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5X.class, 28115));
                n = (int)(l7 >>> 48);
                l4 = l7 << 16 >>> 16;
                l3 = (l6 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5X.class, 28116))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5X.class, 28117));
                l2 = (l6 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5X.class, 28118))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5X.class, 28119));
                long l8 = (l6 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5X.class, 28120))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5X.class, 28121));
                l = (l6 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5X.class, 28122))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5X.class, 28123));
                zArray = 9J.5();
                Object[] objectArray2 = new Object[1];
                objectArray2[0] = l8;
                callSite2 = 5X.c("\u00a3", (Object)5X.c("\u00c7", (Object)this, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5X.class, 28124)), (long)l5), (Object)objectArray2, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5X.class, 28125)), (long)l5);
                try {
                    callSite = callSite2;
                    if (zArray == null) break block6;
                    if (callSite == null) return null;
                }
                catch (MatchException matchException) {
                    throw 5X.a(matchException);
                }
                callSite = callSite2;
            }
            try {
                try {
                    if (zArray == null) return (class_1657)callSite;
                    if (5X.c("\u00a3", (Object)callSite, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5X.class, 28126)), (long)l5) == false) break block7;
                    return null;
                }
                catch (MatchException matchException) {
                    throw 5X.a(matchException);
                }
            }
            catch (MatchException matchException) {
                throw 5X.a(matchException);
            }
        }
        callSite = 5X.c("\u00a3", (Object)5X.c("\u00a3", (Object)5X.c("\u00a3", (Object)5X.c("\u00a3", (Object)5X.c("\u00a3", (Object)5X.c("\u00a3", (Object)5X.c("\u00a3", (Object)5X.c("\u00a3", (Object)5X.c("\u00c7", (Object)5X.c("\u00c7", (Object)this, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5X.class, 28127)), (long)l5), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5X.class, 28128)), (long)l5), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5X.class, 28129)), (long)l5), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5X.class, 28130)), (long)l5), arg_0 -> this.3(l2, arg_0), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5X.class, 28131)), (long)l5), arg_0 -> 5X.1(l, arg_0), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5X.class, 28132)), (long)l5), arg_0 -> 5X.3((char)n, (String)((Object)callSite2), l4, arg_0), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5X.class, 28133)), (long)l5), arg_0 -> this.7(l3, arg_0), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5X.class, 28134)), (long)l5), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5X.class, 28135)), (long)l5), null, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5X.class, 28136)), (long)l5);
        return (class_1657)callSite;
    }

    private void 2N(Object[] objectArray) {
        long l = (Long)objectArray[0];
        l = b ^ l;
        5X.c("y", (Object)this, (9q)((9q)((Object)objectArray[1])), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5X.class, 28137)), (long)l);
        5X.c("y", (Object)this, (int)5X.a("r", (int)( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 5X.class, 3051)), (long)(( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5X.class, 28138)) ^ l)), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5X.class, 28139)), (long)l);
    }

    private void 11(Object[] objectArray) {
        long l = (Long)objectArray[0];
        l = b ^ l;
        5X.c("y", (Object)this, (9q)((Object)5X.c("\u00a2", (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5X.class, 28140)), (long)l)), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5X.class, 28141)), (long)l);
        5X.c("y", (Object)this, null, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5X.class, 28142)), (long)l);
        5X.c("y", (Object)this, null, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5X.class, 28143)), (long)l);
        5X.c("y", (Object)this, (class_243)5X.c("\u00a2", (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5X.class, 28144)), (long)l), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5X.class, 28145)), (long)l);
        5X.c("y", (Object)this, (int)5X.a("r", (int)( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 5X.class, 3052)), (long)(( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5X.class, 28146)) ^ l)), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5X.class, 28147)), (long)l);
        5X.c("y", (Object)this, (boolean)5X.a("r", (int)( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 5X.class, 3053)), (long)(( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5X.class, 28148)) ^ l)), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5X.class, 28149)), (long)l);
    }

    private boolean 7(Object[] objectArray) {
        Object object;
        block16: {
            block15: {
                5X x;
                0Z[] zArray;
                long l;
                long l2;
                long l3;
                class_1657 class_16572;
                block14: {
                    block12: {
                        block13: {
                            class_16572 = (class_1657)objectArray[1];
                            l3 = (Long)objectArray[0];
                            long l4 = l3 = b ^ l3;
                            l2 = (l4 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5X.class, 28150))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5X.class, 28151));
                            l = (l4 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5X.class, 28152))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5X.class, 28153));
                            zArray = 9J.5();
                            try {
                                try {
                                    x = this;
                                    if (zArray == null) break block12;
                                    if (5X.c("\u00a3", (Object)5X.c("\u00c7", (Object)x, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5X.class, 28154)), (long)l3), (long)l2, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5X.class, 28155)), (long)l3) != false) break block13;
                                }
                                catch (MatchException matchException) {
                                    throw 5X.a(matchException);
                                }
                                return false;
                            }
                            catch (MatchException matchException) {
                                throw 5X.a(matchException);
                            }
                        }
                        x = this;
                    }
                    try {
                        try {
                            if (zArray == null) break block14;
                            if (5X.c("\u00c7", (Object)x, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5X.class, 28156)), (long)l3) == null) break block15;
                        }
                        catch (MatchException matchException) {
                            throw 5X.a(matchException);
                        }
                        x = this;
                    }
                    catch (MatchException matchException) {
                        throw 5X.a(matchException);
                    }
                }
                try {
                    try {
                        object = 5X.c("\u00a3", (Object)5X.c("\u00c7", (Object)5X.c("\u00c7", (Object)x, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5X.class, 28157)), (long)l3), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5X.class, 28158)), (long)l3), (long)l2, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5X.class, 28159)), (long)l3);
                        if (zArray == null) break block16;
                        if (!object) break block15;
                    }
                    catch (MatchException matchException) {
                        throw 5X.a(matchException);
                    }
                    Object[] objectArray2 = new Object[2];
                    objectArray2[1] = l;
                    objectArray2[0] = class_16572;
                    return (boolean)5X.c("\u00a3", (Object)5X.c("\u00c7", (Object)this, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5X.class, 28160)), (long)l3), (Object)objectArray2, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5X.class, 28161)), (long)l3);
                }
                catch (MatchException matchException) {
                    throw 5X.a(matchException);
                }
            }
            object = false;
        }
        return object;
    }

    private static boolean 3(char c, String string, long l, class_742 class_7422) {
        long l2 = ((long)c << 48 | l << 16 >>> 16) ^ b;
        return (boolean)5X.c("\u00a3", (Object)5X.c("\u00a3", (Object)5X.c("\u00a3", (Object)class_7422, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5X.class, 28162)), (long)l2), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5X.class, 28163)), (long)l2), (Object)string, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5X.class, 28164)), (long)l2);
    }

    private boolean 7(long l, class_742 class_7422) {
        Object object;
        block2: {
            block3: {
                long l2 = ((l = b ^ l) ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5X.class, 28165))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5X.class, 28166));
                0Z[] zArray = 9J.5();
                try {
                    Object[] objectArray = new Object[2];
                    objectArray[1] = class_7422;
                    objectArray[0] = l2;
                    object = 5X.c("\u00a3", (Object)this, (Object)objectArray, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5X.class, 28167)), (long)l);
                    if (zArray == null) break block2;
                    if (object != false) break block3;
                }
                catch (MatchException matchException) {
                    throw 5X.a(matchException);
                }
                object = true;
                break block2;
            }
            object = false;
        }
        return (boolean)object;
    }

    private static boolean 1(long l, class_742 class_7422) {
        Object object;
        block8: {
            block7: {
                class_742 class_7423;
                0Z[] zArray;
                block6: {
                    l = b ^ l;
                    zArray = 9J.5();
                    try {
                        try {
                            class_7423 = class_7422;
                            if (zArray == null) break block6;
                            if (5X.c("\u00a3", (Object)class_7423, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5X.class, 28168)), (long)l) != false) break block7;
                        }
                        catch (MatchException matchException) {
                            throw 5X.a(matchException);
                        }
                        class_7423 = class_7422;
                    }
                    catch (MatchException matchException) {
                        throw 5X.a(matchException);
                    }
                }
                try {
                    object = 5X.c("\u00a3", (Object)class_7423, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5X.class, 28169)), (long)l);
                    if (zArray == null) break block8;
                    if (object != false) break block7;
                }
                catch (MatchException matchException) {
                    throw 5X.a(matchException);
                }
                object = true;
                break block8;
            }
            object = false;
        }
        return (boolean)object;
    }

    private boolean 3(long l, class_742 class_7422) {
        boolean bl;
        l = b ^ l;
        try {
            bl = class_7422 != 5X.c("\u00c7", (Object)5X.c("\u00c7", (Object)this, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5X.class, 28170)), (long)l), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5X.class, 28171)), (long)l);
        }
        catch (MatchException matchException) {
            throw 5X.a(matchException);
        }
        return bl;
    }

    /*
     * Unable to fully structure code
     */
    static {
        block9: {
            block8: {
                a.init(5X.class, 99);
                5X.b = dev.krypton.d.a(-8033222476623185348L, -4955504686394074894L, MethodHandles.lookup().lookupClass()).a(144928019893356L);
                5X.i = new Object[198];
                5X.j = new String[198];
                5X.b();
                5X.e = new HashMap<K, V>(13);
                var0 = 5X.b ^ 34838498435910L;
                var2_1 = Cipher.getInstance("DES/CBC/NoPadding");
                v0 = SecretKeyFactory.getInstance("DES");
                v1 = new byte[8];
                v2 = v1;
                v1[0] = (byte)(var0 >>> 56);
                for (var3_2 = 1; var3_2 < 8; ++var3_2) {
                    v2 = v2;
                    v2[var3_2] = (byte)(var0 << var3_2 * 8 >>> 56);
                }
                var2_1.init(2, (Key)v0.generateSecret(new DESKeySpec(v2)), new IvParameterSpec(new byte[8]));
                var8_3 = new long[10];
                var5_4 = 0;
                var6_5 = "\u00abZ\u00c7!@X|xaI(\u00aa#\u008d\u00b0\u00a2<D\u00aa\u009e|?>\u00ce\u009b\u0005)\u0000/\u00a4\u00aa\u00f1\u00f1\u00a5\u00f4\u00da@\u00ff\u0097}\u001bC\u00cd$\u00a6\u00e0\u008f>\u008e}\u00d9<}\u0092\u00a2\u00d8\u009e\u00a7\u00be21\u0082#\u0089";
                var7_6 = "\u00abZ\u00c7!@X|xaI(\u00aa#\u008d\u00b0\u00a2<D\u00aa\u009e|?>\u00ce\u009b\u0005)\u0000/\u00a4\u00aa\u00f1\u00f1\u00a5\u00f4\u00da@\u00ff\u0097}\u001bC\u00cd$\u00a6\u00e0\u008f>\u008e}\u00d9<}\u0092\u00a2\u00d8\u009e\u00a7\u00be21\u0082#\u0089".length();
                var4_7 = 0;
                while (true) {
                    var9_8 = var6_5.substring(var4_7, var4_7 += 8).getBytes("ISO-8859-1");
                    v3 = var8_3;
                    v4 = var5_4++;
                    v5 = ((long)var9_8[0] & 255L) << 56 | ((long)var9_8[1] & 255L) << 48 | ((long)var9_8[2] & 255L) << 40 | ((long)var9_8[3] & 255L) << 32 | ((long)var9_8[4] & 255L) << 24 | ((long)var9_8[5] & 255L) << 16 | ((long)var9_8[6] & 255L) << 8 | (long)var9_8[7] & 255L;
                    v6 = -1;
                    break block8;
                    break;
                }
lbl30:
                // 1 sources

                while (true) {
                    v3[v4] = v7;
                    if (var4_7 < var7_6) ** continue;
                    var6_5 = "\u008d\u00bct\u0003\u00d8S\u0002I7\u00a2\u008f\u00e6\u00ff\u00d6J\u00af";
                    var7_6 = "\u008d\u00bct\u0003\u00d8S\u0002I7\u00a2\u008f\u00e6\u00ff\u00d6J\u00af".length();
                    var4_7 = 0;
                    while (true) {
                        var9_8 = var6_5.substring(var4_7, var4_7 += 8).getBytes("ISO-8859-1");
                        v3 = var8_3;
                        v4 = var5_4++;
                        v5 = ((long)var9_8[0] & 255L) << 56 | ((long)var9_8[1] & 255L) << 48 | ((long)var9_8[2] & 255L) << 40 | ((long)var9_8[3] & 255L) << 32 | ((long)var9_8[4] & 255L) << 24 | ((long)var9_8[5] & 255L) << 16 | ((long)var9_8[6] & 255L) << 8 | (long)var9_8[7] & 255L;
                        v6 = 0;
                        break block8;
                        break;
                    }
                    break;
                }
lbl43:
                // 1 sources

                while (true) {
                    v3[v4] = v7;
                    if (var4_7 < var7_6) ** continue;
                    break block9;
                    break;
                }
            }
            var10_9 = v5;
            var12_10 = var2_1.doFinal(new byte[]{(byte)(var10_9 >>> 56), (byte)(var10_9 >>> 48), (byte)(var10_9 >>> 40), (byte)(var10_9 >>> 32), (byte)(var10_9 >>> 24), (byte)(var10_9 >>> 16), (byte)(var10_9 >>> 8), (byte)var10_9});
            v7 = ((long)var12_10[0] & 255L) << 56 | ((long)var12_10[1] & 255L) << 48 | ((long)var12_10[2] & 255L) << 40 | ((long)var12_10[3] & 255L) << 32 | ((long)var12_10[4] & 255L) << 24 | ((long)var12_10[5] & 255L) << 16 | ((long)var12_10[6] & 255L) << 8 | (long)var12_10[7] & 255L;
            switch (v6) {
                default: {
                    ** continue;
                }
                ** case 0:
lbl56:
                // 1 sources

                ** continue;
            }
        }
        5X.c = var8_3;
        5X.d = new Integer[10];
    }

    private static MatchException a(MatchException matchException) {
        return matchException;
    }

    private static int a(int n, long l) {
        int n2 = n ^ (int)(l & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5X.class, 28172))) ^ ( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 5X.class, 3054));
        if (d[n2] == null) {
            byte[] byArray;
            byte[] byArray2 = new byte[]{(byte)(l >>> 56), (byte)(l >>> 48), (byte)(l >>> 40), (byte)(l >>> 32), (byte)(l >>> 24), (byte)(l >>> 16), (byte)(l >>> 8), (byte)l};
            long l2 = c[n2];
            byte[] byArray3 = new byte[]{(byte)(l2 >>> 56), (byte)(l2 >>> 48), (byte)(l2 >>> 40), (byte)(l2 >>> 32), (byte)(l2 >>> 24), (byte)(l2 >>> 16), (byte)(l2 >>> 8), (byte)l2};
            Long l3 = Thread.currentThread().threadId();
            Object[] objectArray = (Object[])e.get(l3);
            try {
                if (objectArray == null) {
                    objectArray = new Object[]{Cipher.getInstance( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5X.class, 16098)), SecretKeyFactory.getInstance( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5X.class, 16099)), new IvParameterSpec(new byte[8])};
                    e.put(l3, objectArray);
                }
                DESKeySpec dESKeySpec = new DESKeySpec(byArray2);
                SecretKey secretKey = ((SecretKeyFactory)objectArray[1]).generateSecret(dESKeySpec);
                Cipher cipher = (Cipher)objectArray[0];
                cipher.init(2, (Key)secretKey, (IvParameterSpec)objectArray[2]);
                byArray = cipher.doFinal(byArray3);
            }
            catch (Exception exception) {
                throw new RuntimeException( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5X.class, 16100), exception);
            }
            int n3 = (byArray[4] & ( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 5X.class, 3055))) << 24 | (byArray[5] & ( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 5X.class, 3056))) << 16 | (byArray[6] & ( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 5X.class, 3057))) << 8 | byArray[7] & ( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 5X.class, 3058));
            5X.d[n2] = n3;
        }
        return d[n2];
    }

    private static int a(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, Object[] objectArray) {
        int n = (Integer)objectArray[0];
        long l = (Long)objectArray[1];
        int n2 = 5X.a(n, l);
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
            throw new RuntimeException(( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5X.class, 16101)) + ( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5X.class, 16102)) + string + ( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5X.class, 16103)) + methodType.toString(), exception);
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
            case 0 -> 6;
            case 1 -> 8;
            case 2 -> 57;
            case 3 -> 40;
            case 4 -> 26;
            case 5 -> 43;
            case 6 -> 27;
            case 7 -> 17;
            case 8 -> 47;
            case 9 -> 50;
            case 10 -> 20;
            case 11 -> 56;
            case 12 -> 59;
            case 13 -> 54;
            case 14 -> 15;
            case 15 -> 12;
            case 16 -> 53;
            case 17 -> 33;
            case 18 -> 45;
            case 19 -> 29;
            case 20 -> 48;
            case 21 -> 31;
            case 22 -> 28;
            case 23 -> 24;
            case 24 -> 1;
            case 25 -> 22;
            case 26 -> 37;
            case 27 -> 0;
            case 28 -> 11;
            case 29 -> 46;
            case 30 -> 58;
            case 31 -> 14;
            case 32 -> 25;
            case 33 -> 38;
            case 34 -> 35;
            case 35 -> 34;
            case 36 -> 61;
            case 37 -> 7;
            case 38 -> 2;
            case 39 -> 44;
            case 40 -> 52;
            case 41 -> 41;
            case 42 -> 63;
            case 43 -> 18;
            case 44 -> 30;
            case 45 -> 10;
            case 46 -> 32;
            case 47 -> 42;
            case 48 -> 36;
            case 49 -> 16;
            case 50 -> 62;
            case 51 -> 5;
            case 52 -> 23;
            case 53 -> 60;
            case 54 -> 3;
            case 55 -> 55;
            case 56 -> 21;
            case 57 -> 4;
            case 58 -> 51;
            case 59 -> 39;
            case 60 -> 9;
            case 61 -> 13;
            case 62 -> 19;
            default -> 49;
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
        5X.j[n3] = new String(cArray);
        return n3;
    }

    private static void b() {
        Object[] objectArray = i;
        i[0] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5X.class, 16104);
        objectArray[1] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5X.class, 16105);
        objectArray[2] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5X.class, 16106);
        objectArray[3] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5X.class, 16107);
        objectArray[4] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5X.class, 16108);
        objectArray[5] = Integer.TYPE;
        5X.j[5] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5X.class, 16109);
        objectArray[6] = Short.TYPE;
        5X.j[6] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5X.class, 16110);
        objectArray[7] = Character.TYPE;
        5X.j[7] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5X.class, 16111);
        objectArray[8] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5X.class, 16112);
        objectArray[9] = Boolean.TYPE;
        5X.j[9] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5X.class, 16113);
        objectArray[10] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5X.class, 16114);
        objectArray[11] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5X.class, 16115);
        objectArray[12] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5X.class, 16116);
        objectArray[13] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5X.class, 16117);
        objectArray[14] = Void.TYPE;
        5X.j[14] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5X.class, 16118);
        objectArray[15] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5X.class, 16119);
        objectArray[16] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5X.class, 16120);
        objectArray[17] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5X.class, 16121);
        objectArray[18] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5X.class, 16122);
        objectArray[19] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5X.class, 16123);
        objectArray[20] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5X.class, 16124);
        objectArray[21] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5X.class, 16125);
        objectArray[22] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5X.class, 16126);
        objectArray[23] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5X.class, 16127);
        objectArray[24] = Float.TYPE;
        5X.j[24] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5X.class, 16128);
        objectArray[25] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5X.class, 16129);
        objectArray[26] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5X.class, 16130);
        objectArray[27] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5X.class, 16131);
        objectArray[28] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5X.class, 16132);
        objectArray[29] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5X.class, 16133);
        objectArray[30] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5X.class, 16134);
        objectArray[31] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5X.class, 16135);
        objectArray[32] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5X.class, 16136);
        objectArray[33] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5X.class, 16137);
        objectArray[34] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5X.class, 16138);
        objectArray[35] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5X.class, 16139);
        objectArray[36] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5X.class, 16140);
        objectArray[37] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5X.class, 16141);
        objectArray[38] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5X.class, 16142);
        objectArray[39] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5X.class, 16143);
        objectArray[40] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5X.class, 16144);
        objectArray[41] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5X.class, 16145);
        objectArray[42] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5X.class, 16146);
        objectArray[43] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5X.class, 16147);
        objectArray[44] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5X.class, 16148);
        objectArray[45] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5X.class, 16149);
        objectArray[46] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5X.class, 16150);
        objectArray[47] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5X.class, 16151);
        objectArray[48] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5X.class, 16152);
        objectArray[49] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5X.class, 16153);
        objectArray[50] = Double.TYPE;
        5X.j[50] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5X.class, 16154);
        objectArray[51] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5X.class, 16155);
        objectArray[52] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5X.class, 16156);
        objectArray[53] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5X.class, 16157);
        objectArray[54] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5X.class, 16158);
        objectArray[55] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5X.class, 16159);
        objectArray[56] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5X.class, 16160);
        objectArray[57] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5X.class, 16161);
        objectArray[58] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5X.class, 16162);
        objectArray[59] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5X.class, 16163);
        objectArray[60] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5X.class, 16164);
        objectArray[61] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5X.class, 16165);
        objectArray[62] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5X.class, 16166);
        objectArray[63] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5X.class, 16167);
        objectArray[64] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5X.class, 16168);
        objectArray[65] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5X.class, 16169);
        objectArray[66] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5X.class, 16170);
        objectArray[67] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5X.class, 16171);
        objectArray[68] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5X.class, 16172);
        objectArray[69] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5X.class, 16173);
        objectArray[70] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5X.class, 16174);
        objectArray[71] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5X.class, 16175);
        objectArray[72] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5X.class, 16176);
        objectArray[73] = Long.TYPE;
        5X.j[73] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5X.class, 16177);
        objectArray[74] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5X.class, 16178);
        objectArray[75] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5X.class, 16179);
        objectArray[76] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5X.class, 16180);
        objectArray[77] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5X.class, 16181);
        objectArray[78] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5X.class, 16182);
        objectArray[79] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5X.class, 16183);
        objectArray[80] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5X.class, 16184);
        objectArray[81] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5X.class, 16185);
        objectArray[82] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5X.class, 16186);
        objectArray[83] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5X.class, 16187);
        objectArray[84] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5X.class, 16188);
        objectArray[85] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5X.class, 16189);
        objectArray[86] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5X.class, 16190);
        objectArray[87] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5X.class, 16191);
        objectArray[88] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5X.class, 16192);
        objectArray[89] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5X.class, 16193);
        objectArray[90] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5X.class, 16194);
        objectArray[91] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5X.class, 16195);
        objectArray[92] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5X.class, 16196);
        objectArray[93] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5X.class, 16197);
        objectArray[94] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5X.class, 16198);
        objectArray[95] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5X.class, 16199);
        objectArray[96] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5X.class, 16200);
        objectArray[97] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5X.class, 16201);
        objectArray[98] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5X.class, 16202);
        objectArray[99] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5X.class, 16203);
        objectArray[100] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5X.class, 16204);
        objectArray[101] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5X.class, 16205);
        objectArray[102] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5X.class, 16206);
        objectArray[103] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5X.class, 16207);
        objectArray[104] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5X.class, 16208);
        objectArray[105] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5X.class, 16209);
        objectArray[106] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5X.class, 16210);
        objectArray[107] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5X.class, 16211);
        objectArray[108] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5X.class, 16212);
        objectArray[109] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5X.class, 16213);
        objectArray[110] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5X.class, 16214);
        objectArray[111] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5X.class, 16215);
        objectArray[112] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5X.class, 16216);
        objectArray[113] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5X.class, 16217);
        objectArray[114] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5X.class, 16218);
        objectArray[115] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5X.class, 16219);
        objectArray[116] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5X.class, 16220);
        objectArray[117] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5X.class, 16221);
        objectArray[118] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5X.class, 16222);
        objectArray[119] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5X.class, 16223);
        objectArray[120] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5X.class, 16224);
        objectArray[121] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5X.class, 16225);
        objectArray[122] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5X.class, 16226);
        objectArray[123] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5X.class, 16227);
        objectArray[124] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5X.class, 16228);
        objectArray[125] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5X.class, 16229);
        objectArray[126] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5X.class, 16230);
        objectArray[127] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5X.class, 16231);
        objectArray[128] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5X.class, 16232);
        objectArray[129] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5X.class, 16233);
        objectArray[130] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5X.class, 16234);
        objectArray[131] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5X.class, 16235);
        objectArray[132] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5X.class, 16236);
        objectArray[133] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5X.class, 16237);
        objectArray[134] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5X.class, 16238);
        objectArray[135] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5X.class, 16239);
        objectArray[136] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5X.class, 16240);
        objectArray[137] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5X.class, 16241);
        objectArray[138] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5X.class, 16242);
        objectArray[139] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5X.class, 16243);
        objectArray[140] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5X.class, 16244);
        objectArray[141] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5X.class, 16245);
        objectArray[142] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5X.class, 16246);
        objectArray[143] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5X.class, 16247);
        objectArray[144] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5X.class, 16248);
        objectArray[145] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5X.class, 16249);
        objectArray[146] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5X.class, 16250);
        objectArray[147] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5X.class, 16251);
        objectArray[148] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5X.class, 16252);
        objectArray[149] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5X.class, 16253);
        objectArray[150] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5X.class, 16254);
        objectArray[151] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5X.class, 16255);
        objectArray[152] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5X.class, 16256);
        objectArray[153] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5X.class, 16257);
        objectArray[154] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5X.class, 16258);
        objectArray[155] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5X.class, 16259);
        objectArray[156] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5X.class, 16260);
        objectArray[157] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5X.class, 16261);
        objectArray[158] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5X.class, 16262);
        objectArray[159] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5X.class, 16263);
        objectArray[160] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5X.class, 16264);
        objectArray[161] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5X.class, 16265);
        objectArray[162] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5X.class, 16266);
        objectArray[163] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5X.class, 16267);
        objectArray[164] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5X.class, 16268);
        objectArray[165] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5X.class, 16269);
        objectArray[166] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5X.class, 16270);
        objectArray[167] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5X.class, 16271);
        objectArray[168] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5X.class, 16272);
        objectArray[169] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5X.class, 16273);
        objectArray[170] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5X.class, 16274);
        objectArray[171] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5X.class, 16275);
        objectArray[172] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5X.class, 16276);
        objectArray[173] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5X.class, 16277);
        objectArray[174] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5X.class, 16278);
        objectArray[175] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5X.class, 16279);
        objectArray[176] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5X.class, 16280);
        objectArray[177] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5X.class, 16281);
        objectArray[178] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5X.class, 16282);
        objectArray[179] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5X.class, 16283);
        objectArray[180] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5X.class, 16284);
        objectArray[181] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5X.class, 16285);
        objectArray[182] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5X.class, 16286);
        objectArray[183] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5X.class, 16287);
        objectArray[184] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5X.class, 16288);
        objectArray[185] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5X.class, 16289);
        objectArray[186] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5X.class, 16290);
        objectArray[187] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5X.class, 16291);
        objectArray[188] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5X.class, 16292);
        objectArray[189] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5X.class, 16293);
        objectArray[190] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5X.class, 16294);
        objectArray[191] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5X.class, 16295);
        objectArray[192] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5X.class, 16296);
        objectArray[193] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5X.class, 16297);
        objectArray[194] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5X.class, 16298);
        objectArray[195] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5X.class, 16299);
        objectArray[196] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5X.class, 16300);
        Object[] objectArray2 = objectArray;
        objectArray[197] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5X.class, 16301);
    }

    private static Class f(long l, long l2) {
        Object object;
        Class<?> clazz;
        block2: {
            clazz = null;
            int n = 5X.e(l, l2);
            object = i[n];
            try {
                if (!(object instanceof String)) break block2;
                5X.i[n] = clazz = Class.forName(j[n]);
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
        Field field = 5X.c(clazz, string, clazz2);
        if (field != null) {
            return field;
        }
        Class<?>[] classArray = clazz.getInterfaces();
        if (classArray != null) {
            for (int i = 0; i < classArray.length; ++i) {
                field = 5X.d(classArray[i], string, clazz2);
                if (field == null) continue;
                return field;
            }
        }
        return null;
    }

    private static Field g(long l, long l2) {
        int n = 5X.e(l, l2);
        Object object = i[n];
        if (object instanceof String) {
            String string = j[n];
            int n2 = string.indexOf(8);
            Class clazz = 5X.f(Long.parseLong(string.substring(0, n2), 36), 0L);
            int n3 = string.indexOf(8, ++n2);
            String string2 = string.substring(n2, n3);
            Class clazz2 = 5X.f(Long.parseLong(string.substring(++n3), 36), 0L);
            Class clazz3 = clazz;
            while (true) {
                Field field;
                if ((field = 5X.c(clazz3, string2, clazz2)) != null) {
                    5X.i[n] = field;
                    return field;
                }
                Class<?>[] classArray = clazz3.getInterfaces();
                if (classArray != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        field = 5X.d(classArray[i], string2, clazz2);
                        if (field == null) continue;
                        5X.i[n] = field;
                        return field;
                    }
                }
                if (clazz3.getName().equals( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5X.class, 16302))) break;
                if ((clazz3 = clazz3.getSuperclass()) != null) continue;
                clazz3 = 5X.f( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5X.class, 28173), 0L);
            }
            StringBuffer stringBuffer = new StringBuffer();
            stringBuffer.append( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5X.class, 16303)).append(clazz.getName()).append(' ').append(clazz2.getName()).append(' ').append(string2);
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
        Method method = 5X.c(clazz, string, clazz2, n, classArray);
        if (method != null) {
            return method;
        }
        Class<?>[] classArray2 = clazz.getInterfaces();
        if (classArray2 != null) {
            for (int i = 0; i < classArray2.length; ++i) {
                method = 5X.d(classArray2[i], string, clazz2, n, classArray);
                if (method == null) continue;
                return method;
            }
        }
        return null;
    }

    private static Method h(long l, long l2) {
        int n = 5X.e(l, l2);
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
                clazz3 = 5X.f(Long.parseLong(string2.substring(0, n3), 36), 0L);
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
                    clazz2 = 5X.f(Long.parseLong(string2.substring(n6, n7), 36), 0L);
                    if (i < n2) {
                        classArray2[i] = clazz2;
                    }
                    n6 = n7 + 1;
                }
                clazz = clazz3;
                do {
                    if ((classArray = 5X.c(clazz, string, clazz2, n2, classArray2)) != null) {
                        5X.i[n] = classArray;
                        return classArray;
                    }
                    if (clazz.getName().equals( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5X.class, 16304))) break block10;
                } while ((clazz = clazz.getSuperclass()) != null);
                clazz = 5X.f( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5X.class, 28174), 0L);
            }
            clazz = clazz3;
            while (true) {
                if ((classArray = clazz.getInterfaces()) != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        Method method = 5X.d(classArray[i], string, clazz2, n2, classArray2);
                        if (method == null) continue;
                        5X.i[n] = method;
                        return method;
                    }
                }
                if (clazz.getName().equals( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5X.class, 16305))) break;
                if ((clazz = clazz.getSuperclass()) != null) continue;
                clazz = 5X.f( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5X.class, 28175), 0L);
            }
            StringBuffer stringBuffer = new StringBuffer();
            stringBuffer.append( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5X.class, 16306)).append(clazz3.getName()).append(' ').append(clazz2.getName()).append(' ').append(string).append('(');
            int n8 = 0;
            while (n8 < n2) {
                stringBuffer.append(classArray2[n8].getName());
                if (++n8 >= n2) continue;
                stringBuffer.append( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5X.class, 16307));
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
            if (c == '\u00c7' || c == 'y' || c == '\u00a2' || c == 'u') {
                field = 5X.g(l, l2);
                Class<?> clazz = field.getDeclaringClass();
                String string2 = field.getName();
                Class<?> clazz2 = field.getType();
                methodHandle = c == '\u00c7' ? lookup.findGetter(clazz, string2, clazz2) : (c == 'y' ? lookup.findSetter(clazz, string2, clazz2) : (c == '\u00a2' ? lookup.findStaticGetter(clazz, string2, clazz2) : lookup.findStaticSetter(clazz, string2, clazz2)));
            } else {
                method = 5X.h(l, l2);
                Class<?> clazz = method.getDeclaringClass();
                String string3 = method.getName();
                MethodType methodType2 = MethodType.methodType(method.getReturnType(), method.getParameterTypes());
                methodHandle = c == '\u00a3' ? lookup.findVirtual(clazz, string3, methodType2) : (c == '\u00e2' ? lookup.findStatic(clazz, string3, methodType2) : lookup.findSpecial(clazz, string3, methodType2, clazz));
            }
            return MethodHandles.dropArguments(methodHandle, methodType.parameterCount() - 2, new Class[]{Long.TYPE, Long.TYPE});
        }
        catch (Exception exception) {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append(exception.getClass().getName()).append( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5X.class, 16308)).append(field != null ? field.toString() : (method != null ? method.toString() : ( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5X.class, 16309)))).append( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5X.class, 16310)).append(exception.toString());
            throw new RuntimeException(stringBuilder.toString());
        }
    }

    private static native Object b(MethodHandles.Lookup var0, MutableCallSite var1, String var2, MethodType var3, Object[] var4);

    private static CallSite c(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        try {
            mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(cfr_ldc_1().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string, methodType), methodType));
        }
        catch (Exception exception) {
            throw new RuntimeException(( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5X.class, 16311)) + ( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5X.class, 16312)) + string + ( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5X.class, 16313)) + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle cfr_ldc_0() {
        try {
            return MethodHandles.lookup().findStatic(5X.class, "a", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)I", null));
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
            return MethodHandles.lookup().findStatic(5X.class, "b", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;[Ljava/lang/Object;)Ljava/lang/Object;", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }
}

