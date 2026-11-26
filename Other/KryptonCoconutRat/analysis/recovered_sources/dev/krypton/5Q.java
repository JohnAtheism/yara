/*
 * Decompiled with CFR 0.152.
 */
package dev.krypton;

import dev.krypton.0Z;
import dev.krypton.2Q;
import dev.krypton.2l;
import dev.krypton.4X;
import dev.krypton.7G;
import dev.krypton.9f;
import dev.krypton.9h;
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
import net.minecraft.class_1799;

/*
 * Illegal identifiers - consider using --renameillegalidents true
 * Duplicate member names - consider using --renamedupmembers true
 * Uses jvm11+ dynamic constants - pseudocode provided - see https://www.benf.org/other/cfr/dynamic-constants.html
 */
public class 5Q {
    private final String 6;
    private final String 7;
    private final class_1799 1Y;
    private final 9f 8;
    private final long 9;
    private final long 1u;
    private final boolean 1;
    private final boolean 1v;
    private final 2l 4;
    private final 2l 1E;
    private float 0;
    private boolean 5;
    private long 2;
    private double 3;
    private double 17;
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
    private static transient /* synthetic */ String PEHNyJYAvq = "LW+1JyYu6mHVMTAY5UwneZMFiBc3gyeJo7/AqXBycJU=";

    private 5Q(long l, String string, String string2, class_1799 class_17992, 9f f, long l2, boolean bl, boolean bl2) {
        long l3 = ((l = a ^ l) ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5Q.class, 26645))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5Q.class, 26646));
        this.1u = (long)5Q.d("\u00f3", (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5Q.class, 26647)), (long)l);
        this.4 = new 2l(0, 0, 0, 0, l3);
        this.1E = new 2l(0, 0, 0, 0, l3);
        5Q.d("E", (Object)this, (long)5Q.c("n", (int)( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 5Q.class, 2948)), (long)(( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5Q.class, 26648)) ^ l)), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5Q.class, 26649)), (long)l);
        this.6 = string;
        this.7 = string2;
        this.1Y = class_17992;
        this.8 = f;
        this.9 = l2;
        this.1 = bl;
        this.1v = bl2;
    }

    private static 5Q 0(Object[] objectArray) {
        CallSite callSite;
        String string;
        5Q q;
        5Q q2;
        boolean bl = (Boolean)objectArray[1];
        String string2 = (String)objectArray[0];
        9h h = (9h)((Object)objectArray[2]);
        long l = (Long)objectArray[3];
        long l2 = l = a ^ l;
        long l3 = (l2 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5Q.class, 26650))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5Q.class, 26651));
        long l4 = (l2 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5Q.class, 26652))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5Q.class, 26653));
        try {
            5Q q3;
            q2 = q3;
            q = q3;
            string = string2;
            callSite = bl ? 5Q.a("h", (int)( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 5Q.class, 2949)), (long)(( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5Q.class, 26654)) ^ l)) : 5Q.a("h", (int)( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 5Q.class, 2950)), (long)(( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5Q.class, 26655)) ^ l));
        }
        catch (2Q q4) {
            throw 5Q.a(q4);
        }
        Object[] objectArray2 = new Object[2];
        objectArray2[1] = h;
        objectArray2[0] = l3;
        boolean bl2 = false;
        boolean bl3 = bl;
        long l5 = 0L;
        9f f = null;
        CallSite callSite2 = 5Q.d("\u00f3", (Object)objectArray2, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5Q.class, 26656)), (long)l);
        CallSite callSite3 = callSite;
        String string3 = string;
        q2(l4, string3, (String)((Object)callSite3), (class_1799)callSite2, f, l5, bl3, bl2);
        return q;
    }

    private static 5Q 4(Object[] objectArray) {
        long l = (Long)objectArray[0];
        long l2 = ((l = a ^ l) ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5Q.class, 26657))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5Q.class, 26658));
        return new 5Q(l2, (String)objectArray[1], (String)objectArray[2], (class_1799)objectArray[3], null, (Long)objectArray[4], true, true);
    }

    private static 5Q 9(Object[] objectArray) {
        long l = (Long)objectArray[0];
        long l2 = ((l = a ^ l) ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5Q.class, 26659))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5Q.class, 26660));
        return new 5Q(l2, (String)objectArray[2], (String)objectArray[3], (class_1799)objectArray[4], (9f)((Object)objectArray[1]), (Long)objectArray[5], true, true);
    }

    /*
     * Exception decompiling
     */
    private static class_1799 1(Object[] var0) {
        /*
         * This method has failed to decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
         * 
         * org.benf.cfr.reader.util.ConfusedCFRException: Tried to end blocks [0[TRYBLOCK]], but top level block is 1[SWITCH]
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

    private long 8(Object[] objectArray) {
        Object object;
        block6: {
            CallSite callSite;
            block4: {
                long l;
                4X x;
                long l2;
                block5: {
                    l2 = (Long)objectArray[0];
                    x = (4X)objectArray[1];
                    l = ((l2 = a ^ l2) ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5Q.class, 26669))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5Q.class, 26670));
                    0Z[] zArray = 7G.1();
                    try {
                        try {
                            callSite = 5Q.d("\u00e2", (Object)this, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5Q.class, 26671)), (long)l2);
                            if (zArray != null) break block4;
                            if (callSite == false) break block5;
                        }
                        catch (2Q q) {
                            throw 5Q.a(q);
                        }
                        object = 5Q.d("\u00e2", (Object)this, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5Q.class, 26672)), (long)l2);
                        break block6;
                    }
                    catch (2Q q) {
                        throw 5Q.a(q);
                    }
                }
                Object[] objectArray2 = new Object[1];
                objectArray2[0] = l;
                callSite = 5Q.d("a", (Object)x, (Object)objectArray2, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5Q.class, 26673)), (long)l2);
            }
            object = (long)callSite;
        }
        return object;
    }

    private void 7(Object[] objectArray) {
        long l;
        long l2;
        long l3;
        block4: {
            5Q q;
            CallSite callSite;
            block5: {
                block6: {
                    l3 = (Long)objectArray[0];
                    long l4 = l3 = a ^ l3;
                    l2 = (l4 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5Q.class, 26674))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5Q.class, 26675));
                    l = (l4 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5Q.class, 26676))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5Q.class, 26677));
                    long l5 = (l4 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5Q.class, 26678))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5Q.class, 26679));
                    0Z[] zArray = 7G.1();
                    Object[] objectArray2 = new Object[1];
                    objectArray2[0] = l5;
                    callSite = 5Q.d("\u00f3", (Object)objectArray2, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5Q.class, 26680)), (long)l3);
                    try {
                        try {
                            if (zArray != null) break block4;
                            q = this;
                            if (( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5Q.class, 26681)) < l3) break block5;
                            if (5Q.d("\u00e2", (Object)q, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5Q.class, 26682)), (long)l3) != callSite) break block6;
                        }
                        catch (2Q q2) {
                            throw 5Q.a(q2);
                        }
                        return;
                    }
                    catch (2Q q3) {
                        throw 5Q.a(q3);
                    }
                }
                q = this;
            }
            5Q.d("E", (Object)q, (long)callSite, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5Q.class, 26683)), (long)l3);
        }
        Object[] objectArray3 = new Object[1];
        objectArray3[0] = l2;
        CallSite callSite = 5Q.d("\u00f3", (Object)objectArray3, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5Q.class, 26684)), (long)l3);
        Object[] objectArray4 = new Object[4];
        objectArray4[3] =  /* dynamic constant */ (double)Constants.cd("c", MethodHandles.lookup(), "cd", 5Q.class, 1983);
        objectArray4[2] = false;
        objectArray4[1] = l;
        objectArray4[0] = 5Q.d("\u00e2", (Object)this, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5Q.class, 26685)), (long)l3);
        5Q.d("E", (Object)this, (double)5Q.d("a", (Object)callSite, (Object)objectArray4, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5Q.class, 26686)), (long)l3), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5Q.class, 26687)), (long)l3);
        Object[] objectArray5 = new Object[4];
        objectArray5[3] =  /* dynamic constant */ (double)Constants.cd("c", MethodHandles.lookup(), "cd", 5Q.class, 1984);
        objectArray5[2] = false;
        objectArray5[1] = l;
        objectArray5[0] = 5Q.d("\u00e2", (Object)this, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5Q.class, 26688)), (long)l3);
        5Q.d("E", (Object)this, (double)5Q.d("a", (Object)callSite, (Object)objectArray5, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5Q.class, 26689)), (long)l3), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5Q.class, 26690)), (long)l3);
    }

    private 2l 8(Object[] objectArray) {
        CallSite callSite;
        CallSite callSite2;
        CallSite callSite3;
        CallSite callSite4;
        long l;
        long l2;
        float f;
        block24: {
            block26: {
                block25: {
                    0Z[] zArray;
                    block21: {
                        block23: {
                            block22: {
                                block18: {
                                    block20: {
                                        block19: {
                                            f = ((Float)objectArray[0]).floatValue();
                                            l2 = (Long)objectArray[1];
                                            l = ((l2 = a ^ l2) ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5Q.class, 26691))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5Q.class, 26692));
                                            zArray = 7G.1();
                                            try {
                                                try {
                                                    try {
                                                        callSite4 = 5Q.d("\u00e2", (Object)this, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5Q.class, 26693)), (long)l2);
                                                        callSite3 = 5Q.d("\u00e2", (Object)this, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5Q.class, 26694)), (long)l2);
                                                        if (zArray != null) break block18;
                                                        if (callSite3 != false) break block19;
                                                    }
                                                    catch (2Q q) {
                                                        throw 5Q.a(q);
                                                    }
                                                    callSite3 = 5Q.d("\u00e2", (Object)this, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5Q.class, 26695)), (long)l2);
                                                    if (zArray != null) break block18;
                                                }
                                                catch (2Q q) {
                                                    throw 5Q.a(q);
                                                }
                                                if (callSite3 == false) break block20;
                                            }
                                            catch (2Q q) {
                                                throw 5Q.a(q);
                                            }
                                        }
                                        callSite3 = 5Q.b("j", (int)( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 5Q.class, 2951)), (long)(( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5Q.class, 26696)) ^ l2));
                                        break block18;
                                    }
                                    callSite3 = 5Q.b("j", (int)( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 5Q.class, 2952)), (long)(( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5Q.class, 26697)) ^ l2));
                                }
                                try {
                                    try {
                                        try {
                                            callSite2 = 5Q.d("\u00e2", (Object)this, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5Q.class, 26698)), (long)l2);
                                            if (zArray != null) break block21;
                                            if (callSite2 != false) break block22;
                                        }
                                        catch (2Q q) {
                                            throw 5Q.a(q);
                                        }
                                        callSite2 = 5Q.d("\u00e2", (Object)this, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5Q.class, 26699)), (long)l2);
                                        if (zArray != null) break block21;
                                    }
                                    catch (2Q q) {
                                        throw 5Q.a(q);
                                    }
                                    if (callSite2 == false) break block23;
                                }
                                catch (2Q q) {
                                    throw 5Q.a(q);
                                }
                            }
                            callSite2 = 5Q.b("j", (int)( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 5Q.class, 2953)), (long)(( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5Q.class, 26700)) ^ l2));
                            break block21;
                        }
                        callSite2 = 5Q.b("j", (int)( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 5Q.class, 2954)), (long)(( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5Q.class, 26701)) ^ l2));
                    }
                    try {
                        try {
                            try {
                                callSite = 5Q.d("\u00e2", (Object)this, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5Q.class, 26702)), (long)l2);
                                if (zArray != null) break block24;
                                if (callSite != false) break block25;
                            }
                            catch (2Q q) {
                                throw 5Q.a(q);
                            }
                            callSite = 5Q.d("\u00e2", (Object)this, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5Q.class, 26703)), (long)l2);
                            if (zArray != null) break block24;
                        }
                        catch (2Q q) {
                            throw 5Q.a(q);
                        }
                        if (callSite == false) break block26;
                    }
                    catch (2Q q) {
                        throw 5Q.a(q);
                    }
                }
                callSite = 5Q.b("j", (int)( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 5Q.class, 2955)), (long)(( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5Q.class, 26704)) ^ l2));
                break block24;
            }
            callSite = 5Q.b("j", (int)( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 5Q.class, 2956)), (long)(( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5Q.class, 26705)) ^ l2));
        }
        int n = (int)(( /* dynamic constant */ (float)Constants.cf("c", MethodHandles.lookup(), "cf", 5Q.class, 318)) * f);
        CallSite callSite5 = callSite;
        CallSite callSite6 = callSite2;
        CallSite callSite7 = callSite3;
        Object[] objectArray2 = new Object[5];
        objectArray2[4] = n;
        objectArray2[3] = (int)callSite5;
        objectArray2[2] = (int)callSite6;
        objectArray2[1] = (int)callSite7;
        objectArray2[0] = l;
        return 5Q.d("a", (Object)callSite4, (Object)objectArray2, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5Q.class, 26706)), (long)l2);
    }

    private 2l 3(Object[] objectArray) {
        float f = ((Float)objectArray[1]).floatValue();
        long l = (Long)objectArray[0];
        long l2 = l = a ^ l;
        long l3 = (l2 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5Q.class, 26707))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5Q.class, 26708));
        long l4 = (l2 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5Q.class, 26709))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5Q.class, 26710));
        long l5 = (l2 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5Q.class, 26711))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5Q.class, 26712));
        Object[] objectArray2 = new Object[1];
        objectArray2[0] = l5;
        Object[] objectArray3 = new Object[2];
        objectArray3[1] = l3;
        objectArray3[0] = 5Q.d("\u00f3", (Object)objectArray2, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5Q.class, 26714)), (long)l);
        Object[] objectArray4 = new Object[2];
        objectArray4[1] = (int)(( /* dynamic constant */ (float)Constants.cf("c", MethodHandles.lookup(), "cf", 5Q.class, 319)) * f);
        objectArray4[0] = l4;
        return 5Q.d("a", (Object)5Q.d("a", (Object)5Q.d("\u00e2", (Object)this, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5Q.class, 26713)), (long)l), (Object)objectArray3, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5Q.class, 26715)), (long)l), (Object)objectArray4, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5Q.class, 26716)), (long)l);
    }

    private void 3(Object[] objectArray) {
        block12: {
            reference v2;
            0Z[] zArray;
            CallSite callSite;
            long l;
            long l2;
            block10: {
                4X x = (4X)objectArray[0];
                l2 = (Long)objectArray[1];
                long l3 = l2 = a ^ l2;
                long l4 = (l3 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5Q.class, 26717))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5Q.class, 26718));
                l = (l3 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5Q.class, 26719))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5Q.class, 26720));
                reference var10_6 = 5Q.d("\u00f3", (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5Q.class, 26721)), (long)l2) - 5Q.d("\u00e2", (Object)this, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5Q.class, 26722)), (long)l2);
                Object[] objectArray2 = new Object[2];
                objectArray2[1] = x;
                objectArray2[0] = l4;
                callSite = 5Q.d("a", (Object)this, (Object)objectArray2, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5Q.class, 26723)), (long)l2);
                zArray = 7G.1();
                try {
                    block11: {
                        try {
                            try {
                                v2 = var10_6;
                                if (zArray != null) break block10;
                                if (v2 >= 5Q.c("n", (int)( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 5Q.class, 2957)), (long)(( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5Q.class, 26724)) ^ l2))) break block11;
                            }
                            catch (2Q q) {
                                throw 5Q.a(q);
                            }
                            Object[] objectArray3 = new Object[4];
                            objectArray3[3] = l;
                            objectArray3[2] = Float.valueOf( /* dynamic constant */ (float)Constants.cf("c", MethodHandles.lookup(), "cf", 5Q.class, 321));
                            objectArray3[1] = Float.valueOf( /* dynamic constant */ (float)Constants.cf("c", MethodHandles.lookup(), "cf", 5Q.class, 320));
                            objectArray3[0] = Float.valueOf((float)5Q.d("\u00e2", (Object)this, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5Q.class, 26725)), (long)l2));
                            5Q.d("E", (Object)this, (float)5Q.d("\u00f3", (Object)objectArray3, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5Q.class, 26726)), (long)l2), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5Q.class, 26727)), (long)l2);
                            if (zArray == null) break block12;
                        }
                        catch (2Q q) {
                            throw 5Q.a(q);
                        }
                    }
                    v2 = var10_6;
                }
                catch (2Q q) {
                    throw 5Q.a(q);
                }
            }
            try {
                block13: {
                    try {
                        if (v2 >= callSite - 5Q.c("n", (int)( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 5Q.class, 2958)), (long)(( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5Q.class, 26728)) ^ l2))) break block13;
                        5Q.d("E", (Object)this, (float)( /* dynamic constant */ (float)Constants.cf("c", MethodHandles.lookup(), "cf", 5Q.class, 322)), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5Q.class, 26729)), (long)l2);
                        if (zArray == null) break block12;
                    }
                    catch (2Q q) {
                        throw 5Q.a(q);
                    }
                }
                Object[] objectArray4 = new Object[4];
                objectArray4[3] = l;
                objectArray4[2] = Float.valueOf( /* dynamic constant */ (float)Constants.cf("c", MethodHandles.lookup(), "cf", 5Q.class, 324));
                objectArray4[1] = Float.valueOf( /* dynamic constant */ (float)Constants.cf("c", MethodHandles.lookup(), "cf", 5Q.class, 323));
                objectArray4[0] = Float.valueOf((float)5Q.d("\u00e2", (Object)this, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5Q.class, 26730)), (long)l2));
                5Q.d("E", (Object)this, (float)5Q.d("\u00f3", (Object)objectArray4, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5Q.class, 26731)), (long)l2), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5Q.class, 26732)), (long)l2);
            }
            catch (2Q q) {
                throw 5Q.a(q);
            }
        }
    }

    private float 3(Object[] objectArray) {
        reference v2;
        reference v1;
        CallSite callSite;
        reference var8_5;
        long l;
        block7: {
            block8: {
                l = (Long)objectArray[0];
                4X x = (4X)objectArray[1];
                long l2 = ((l = a ^ l) ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5Q.class, 26733))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5Q.class, 26734));
                var8_5 = 5Q.d("\u00f3", (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5Q.class, 26735)), (long)l) - 5Q.d("\u00e2", (Object)this, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5Q.class, 26736)), (long)l);
                Object[] objectArray2 = new Object[2];
                objectArray2[1] = x;
                objectArray2[0] = l2;
                callSite = 5Q.d("a", (Object)this, (Object)objectArray2, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5Q.class, 26737)), (long)l);
                0Z[] zArray = 7G.1();
                try {
                    try {
                        reference v2 = var8_5;
                        v2 = 5Q.c("n", (int)( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 5Q.class, 2959)), (long)(( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5Q.class, 26738)) ^ l));
                        if (zArray != null) break block7;
                        if (v1 >= v2) break block8;
                    }
                    catch (2Q q) {
                        throw 5Q.a(q);
                    }
                    return (float)var8_5 / ( /* dynamic constant */ (float)Constants.cf("c", MethodHandles.lookup(), "cf", 5Q.class, 325));
                }
                catch (2Q q) {
                    throw 5Q.a(q);
                }
            }
            reference v2 = var8_5;
            v2 = callSite - 5Q.c("n", (int)( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 5Q.class, 2960)), (long)(( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5Q.class, 26739)) ^ l));
        }
        try {
            if (v1 > v2) {
                return ( /* dynamic constant */ (float)Constants.cf("c", MethodHandles.lookup(), "cf", 5Q.class, 326)) - (float)(var8_5 - (callSite - 5Q.c("n", (int)( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 5Q.class, 2961)), (long)(( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5Q.class, 26740)) ^ l)))) / ( /* dynamic constant */ (float)Constants.cf("c", MethodHandles.lookup(), "cf", 5Q.class, 327));
            }
        }
        catch (2Q q) {
            throw 5Q.a(q);
        }
        return  /* dynamic constant */ (float)Constants.cf("c", MethodHandles.lookup(), "cf", 5Q.class, 328);
    }

    private float 2(Object[] objectArray) {
        4X x = (4X)objectArray[0];
        long l = (Long)objectArray[1];
        long l2 = ((l = a ^ l) ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5Q.class, 26741))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5Q.class, 26742));
        reference var7_5 = 5Q.d("\u00f3", (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5Q.class, 26743)), (long)l) - 5Q.d("\u00e2", (Object)this, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5Q.class, 26744)), (long)l);
        Object[] objectArray2 = new Object[2];
        objectArray2[1] = x;
        objectArray2[0] = l2;
        return (float)5Q.d("\u00f3", (float)( /* dynamic constant */ (float)Constants.cf("c", MethodHandles.lookup(), "cf", 5Q.class, 329)), (float)5Q.d("\u00f3", (float)( /* dynamic constant */ (float)Constants.cf("c", MethodHandles.lookup(), "cf", 5Q.class, 330)), (float)(( /* dynamic constant */ (float)Constants.cf("c", MethodHandles.lookup(), "cf", 5Q.class, 331)) - (float)var7_5 / (float)5Q.d("a", (Object)this, (Object)objectArray2, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5Q.class, 26745)), (long)l)), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5Q.class, 26746)), (long)l), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5Q.class, 26747)), (long)l);
    }

    private boolean 0(Object[] objectArray) {
        Object object;
        block6: {
            block8: {
                block7: {
                    int n = (Integer)objectArray[1];
                    int n2 = (Integer)objectArray[0];
                    int n3 = (Integer)objectArray[3];
                    4X x = (4X)objectArray[2];
                    long l = ((long)n2 << 48 | (long)n << 32 >>> 16 | (long)n3 << 48 >>> 48) ^ a;
                    long l2 = (l ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5Q.class, 26748))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5Q.class, 26749));
                    0Z[] zArray = 7G.1();
                    try {
                        try {
                            try {
                                object = 5Q.d("\u00e2", (Object)this, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5Q.class, 26750)), (long)l);
                                if (zArray != null) break block6;
                                if (object != false) break block7;
                            }
                            catch (2Q q) {
                                throw 5Q.a(q);
                            }
                            Object[] objectArray2 = new Object[2];
                            objectArray2[1] = x;
                            objectArray2[0] = l2;
                            reference cfr_temp_0 = 5Q.d("\u00f3", (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5Q.class, 26751)), (long)l) - 5Q.d("\u00e2", (Object)this, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5Q.class, 26752)), (long)l) - 5Q.d("a", (Object)this, (Object)objectArray2, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5Q.class, 26753)), (long)l);
                            object = cfr_temp_0 == 0 ? 0 : (cfr_temp_0 < 0 ? -1 : 1);
                            if (zArray != null) break block6;
                        }
                        catch (2Q q) {
                            throw 5Q.a(q);
                        }
                        if (object <= 0) break block8;
                    }
                    catch (2Q q) {
                        throw 5Q.a(q);
                    }
                }
                object = true;
                break block6;
            }
            object = false;
        }
        return (boolean)object;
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
                            5Q.a = dev.krypton.d.a(-7477205812780444311L, 3417036534005954356L, MethodHandles.lookup().lookupClass()).a(233828549847624L);
                            5Q.k = new Object[67];
                            5Q.l = new String[67];
                            5Q.a();
                            5Q.d = new HashMap<K, V>(13);
                            var22 = 5Q.a ^ 38919134735979L;
                            var24_1 = Cipher.getInstance("DES/CBC/PKCS5Padding");
                            v0 = SecretKeyFactory.getInstance("DES");
                            v1 = new byte[8];
                            v2 = v1;
                            v1[0] = (byte)(var22 >>> 56);
                            for (var25_2 = 1; var25_2 < 8; ++var25_2) {
                                v2 = v2;
                                v2[var25_2] = (byte)(var22 << var25_2 * 8 >>> 56);
                            }
                            var24_1.init(2, (Key)v0.generateSecret(new DESKeySpec(v2)), new IvParameterSpec(new byte[8]));
                            var31_3 = new String[2];
                            var29_4 = 0;
                            var28_5 = "\u00eb\u008a\u00c4yl\u0015H*(\u00b5\u0012\u001cG\u0094\u00a5\u001e\u0092\u00a5\u00c2x\u00a4\u009d\u00c0u\r\u0014\u00e0\"\u008f\u00f3\u00c1\u00d5\u00e1\u00e1++\u00bf\u00b2\u00bb\u0096(\u00902\u00efp\u0013\u00bbZ\u00ac\u008b\u00c0_\u00e9d/\u00e4\u00f5$f@{\u00cb\u00f2gFl=\u00b1\u00b9\u001d^\u00d7\u00bb^\u001d/\u008cf\u00bey\u0086";
                            var30_6 = "\u00eb\u008a\u00c4yl\u0015H*(\u00b5\u0012\u001cG\u0094\u00a5\u001e\u0092\u00a5\u00c2x\u00a4\u009d\u00c0u\r\u0014\u00e0\"\u008f\u00f3\u00c1\u00d5\u00e1\u00e1++\u00bf\u00b2\u00bb\u0096(\u00902\u00efp\u0013\u00bbZ\u00ac\u008b\u00c0_\u00e9d/\u00e4\u00f5$f@{\u00cb\u00f2gFl=\u00b1\u00b9\u001d^\u00d7\u00bb^\u001d/\u008cf\u00bey\u0086".length();
                            var27_7 = 40;
                            var26_8 = -1;
lbl23:
                            // 2 sources

                            while (true) {
                                continue;
                                break;
                            }
lbl25:
                            // 1 sources

                            while (true) {
                                var31_3[var29_4++] = 5Q.a(var32_9).intern();
                                if ((var26_8 += var27_7) < var30_6) {
                                    var27_7 = var28_5.charAt(var26_8);
                                    ** continue;
                                }
                                break block20;
                                break;
                            }
                            v3 = ++var26_8;
                            var32_9 = var24_1.doFinal(var28_5.substring(v3, v3 + var27_7).getBytes("ISO-8859-1"));
                            ** while (true)
                        }
                        5Q.b = var31_3;
                        5Q.c = new String[2];
                        5Q.g = new HashMap<K, V>(13);
                        var11_10 = Cipher.getInstance("DES/CBC/NoPadding");
                        v4 = SecretKeyFactory.getInstance("DES");
                        v5 = new byte[8];
                        v6 = v5;
                        v5[0] = (byte)(var22 >>> 56);
                        for (var12_11 = 1; var12_11 < 8; ++var12_11) {
                            v6 = v6;
                            v6[var12_11] = (byte)(var22 << var12_11 * 8 >>> 56);
                        }
                        var11_10.init(2, (Key)v4.generateSecret(new DESKeySpec(v6)), new IvParameterSpec(new byte[8]));
                        var17_12 = new long[6];
                        var14_13 = 0;
                        var15_14 = "h\u00bfm&\u00f9v\u00c7]\u00df\u00a1\u00e8\u00f2<0\u009b%\u00df95\u0004[\u0098\u00d5*\u001d\u0002\u0019\u00cc\u00f2w\u00a1\u0006";
                        var16_15 = "h\u00bfm&\u00f9v\u00c7]\u00df\u00a1\u00e8\u00f2<0\u009b%\u00df95\u0004[\u0098\u00d5*\u001d\u0002\u0019\u00cc\u00f2w\u00a1\u0006".length();
                        var13_16 = 0;
                        while (true) {
                            var18_17 = var15_14.substring(var13_16, var13_16 += 8).getBytes("ISO-8859-1");
                            v7 = var17_12;
                            v8 = var14_13++;
                            v9 = ((long)var18_17[0] & 255L) << 56 | ((long)var18_17[1] & 255L) << 48 | ((long)var18_17[2] & 255L) << 40 | ((long)var18_17[3] & 255L) << 32 | ((long)var18_17[4] & 255L) << 24 | ((long)var18_17[5] & 255L) << 16 | ((long)var18_17[6] & 255L) << 8 | (long)var18_17[7] & 255L;
                            v10 = -1;
                            break block21;
                            break;
                        }
lbl61:
                        // 1 sources

                        while (true) {
                            v7[v8] = v11;
                            if (var13_16 < var16_15) ** continue;
                            var15_14 = "G\u00d2\u001d\u00fa7\u0093\u0080\u00f1\u00f8\u0015\u00dds\u0012\u00a3a\u00a6";
                            var16_15 = "G\u00d2\u001d\u00fa7\u0093\u0080\u00f1\u00f8\u0015\u00dds\u0012\u00a3a\u00a6".length();
                            var13_16 = 0;
                            while (true) {
                                var18_17 = var15_14.substring(var13_16, var13_16 += 8).getBytes("ISO-8859-1");
                                v7 = var17_12;
                                v8 = var14_13++;
                                v9 = ((long)var18_17[0] & 255L) << 56 | ((long)var18_17[1] & 255L) << 48 | ((long)var18_17[2] & 255L) << 40 | ((long)var18_17[3] & 255L) << 32 | ((long)var18_17[4] & 255L) << 24 | ((long)var18_17[5] & 255L) << 16 | ((long)var18_17[6] & 255L) << 8 | (long)var18_17[7] & 255L;
                                v10 = 0;
                                break block21;
                                break;
                            }
                            break;
                        }
lbl74:
                        // 1 sources

                        while (true) {
                            v7[v8] = v11;
                            if (var13_16 < var16_15) ** continue;
                            break block22;
                            break;
                        }
                    }
                    var19_18 = v9;
                    var21_19 = var11_10.doFinal(new byte[]{(byte)(var19_18 >>> 56), (byte)(var19_18 >>> 48), (byte)(var19_18 >>> 40), (byte)(var19_18 >>> 32), (byte)(var19_18 >>> 24), (byte)(var19_18 >>> 16), (byte)(var19_18 >>> 8), (byte)var19_18});
                    v11 = ((long)var21_19[0] & 255L) << 56 | ((long)var21_19[1] & 255L) << 48 | ((long)var21_19[2] & 255L) << 40 | ((long)var21_19[3] & 255L) << 32 | ((long)var21_19[4] & 255L) << 24 | ((long)var21_19[5] & 255L) << 16 | ((long)var21_19[6] & 255L) << 8 | (long)var21_19[7] & 255L;
                    switch (v10) {
                        default: {
                            ** continue;
                        }
                        ** case 0:
lbl87:
                        // 1 sources

                        ** continue;
                    }
                }
                5Q.e = var17_12;
                5Q.f = new Integer[6];
                5Q.j = new HashMap<K, V>(13);
                var0_20 = Cipher.getInstance("DES/CBC/NoPadding");
                v12 = SecretKeyFactory.getInstance("DES");
                v13 = new byte[8];
                v14 = v13;
                v13[0] = (byte)(var22 >>> 56);
                for (var1_21 = 1; var1_21 < 8; ++var1_21) {
                    v14 = v14;
                    v14[var1_21] = (byte)(var22 << var1_21 * 8 >>> 56);
                }
                var0_20.init(2, (Key)v12.generateSecret(new DESKeySpec(v14)), new IvParameterSpec(new byte[8]));
                var6_22 = new long[5];
                var3_23 = 0;
                var4_24 = "$\u00d1\u00e1d\u00be\u009dE\u0017M\u00aa~\u00be\u00f9J\u00a1e\u00fd\u00c0\u0095\u00a2M}\u00ec\u00dd";
                var5_25 = "$\u00d1\u00e1d\u00be\u009dE\u0017M\u00aa~\u00be\u00f9J\u00a1e\u00fd\u00c0\u0095\u00a2M}\u00ec\u00dd".length();
                var2_26 = 0;
                while (true) {
                    var7_27 = var4_24.substring(var2_26, var2_26 += 8).getBytes("ISO-8859-1");
                    v15 = var6_22;
                    v16 = var3_23++;
                    v17 = ((long)var7_27[0] & 255L) << 56 | ((long)var7_27[1] & 255L) << 48 | ((long)var7_27[2] & 255L) << 40 | ((long)var7_27[3] & 255L) << 32 | ((long)var7_27[4] & 255L) << 24 | ((long)var7_27[5] & 255L) << 16 | ((long)var7_27[6] & 255L) << 8 | (long)var7_27[7] & 255L;
                    v18 = -1;
                    break block23;
                    break;
                }
lbl114:
                // 1 sources

                while (true) {
                    v15[v16] = v19;
                    if (var2_26 < var5_25) ** continue;
                    var4_24 = "\u00e3\u00b3d\u009a90\u0010SQ:\u008dx\u0084\u00a6>\u0001";
                    var5_25 = "\u00e3\u00b3d\u009a90\u0010SQ:\u008dx\u0084\u00a6>\u0001".length();
                    var2_26 = 0;
                    while (true) {
                        var7_27 = var4_24.substring(var2_26, var2_26 += 8).getBytes("ISO-8859-1");
                        v15 = var6_22;
                        v16 = var3_23++;
                        v17 = ((long)var7_27[0] & 255L) << 56 | ((long)var7_27[1] & 255L) << 48 | ((long)var7_27[2] & 255L) << 40 | ((long)var7_27[3] & 255L) << 32 | ((long)var7_27[4] & 255L) << 24 | ((long)var7_27[5] & 255L) << 16 | ((long)var7_27[6] & 255L) << 8 | (long)var7_27[7] & 255L;
                        v18 = 0;
                        break block23;
                        break;
                    }
                    break;
                }
lbl127:
                // 1 sources

                while (true) {
                    v15[v16] = v19;
                    if (var2_26 < var5_25) ** continue;
                    break block24;
                    break;
                }
            }
            var8_28 = v17;
            var10_29 = var0_20.doFinal(new byte[]{(byte)(var8_28 >>> 56), (byte)(var8_28 >>> 48), (byte)(var8_28 >>> 40), (byte)(var8_28 >>> 32), (byte)(var8_28 >>> 24), (byte)(var8_28 >>> 16), (byte)(var8_28 >>> 8), (byte)var8_28});
            v19 = ((long)var10_29[0] & 255L) << 56 | ((long)var10_29[1] & 255L) << 48 | ((long)var10_29[2] & 255L) << 40 | ((long)var10_29[3] & 255L) << 32 | ((long)var10_29[4] & 255L) << 24 | ((long)var10_29[5] & 255L) << 16 | ((long)var10_29[6] & 255L) << 8 | (long)var10_29[7] & 255L;
            switch (v18) {
                default: {
                    ** continue;
                }
                ** case 0:
lbl140:
                // 1 sources

                ** continue;
            }
        }
        5Q.h = var6_22;
        5Q.i = new Long[5];
    }

    private static 2Q a(2Q q) {
        return q;
    }

    private static String a(byte[] byArray) {
        int n = 0;
        int n2 = byArray.length;
        char[] cArray = new char[n2];
        for (int i = 0; i < n2; ++i) {
            char c;
            int n3 = ( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 5Q.class, 2962)) & byArray[i];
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
        int n2 = n ^ (int)(l & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5Q.class, 26754))) ^ ( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 5Q.class, 2963));
        if (c[n2] == null) {
            Object[] objectArray;
            try {
                Long l2 = Thread.currentThread().threadId();
                objectArray = (Object[])d.get(l2);
                if (objectArray == null) {
                    objectArray = new Object[]{Cipher.getInstance( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5Q.class, 15374)), SecretKeyFactory.getInstance( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5Q.class, 15375)), new IvParameterSpec(new byte[8])};
                    d.put(l2, objectArray);
                }
            }
            catch (Exception exception) {
                throw new RuntimeException( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5Q.class, 15376), exception);
            }
            byte[] byArray = new byte[8];
            byArray[0] = (byte)(l >>> 56);
            for (int i = 1; i < 8; ++i) {
                byArray[i] = (byte)(l << i * 8 >>> 56);
            }
            DESKeySpec dESKeySpec = new DESKeySpec(byArray);
            SecretKey secretKey = ((SecretKeyFactory)objectArray[1]).generateSecret(dESKeySpec);
            ((Cipher)objectArray[0]).init(2, (Key)secretKey, (IvParameterSpec)objectArray[2]);
            byte[] byArray2 = b[n2].getBytes( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5Q.class, 15377));
            5Q.c[n2] = 5Q.a(((Cipher)objectArray[0]).doFinal(byArray2));
        }
        return c[n2];
    }

    private static Object a(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, Object[] objectArray) {
        int n = (Integer)objectArray[0];
        long l = (Long)objectArray[1];
        String string2 = 5Q.a(n, l);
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
            throw new RuntimeException(( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5Q.class, 15378)) + ( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5Q.class, 15379)) + string + ( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5Q.class, 15380)) + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    private static int b(int n, long l) {
        int n2 = n ^ (int)(l & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5Q.class, 26755))) ^ ( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 5Q.class, 2964));
        if (f[n2] == null) {
            byte[] byArray;
            byte[] byArray2 = new byte[]{(byte)(l >>> 56), (byte)(l >>> 48), (byte)(l >>> 40), (byte)(l >>> 32), (byte)(l >>> 24), (byte)(l >>> 16), (byte)(l >>> 8), (byte)l};
            long l2 = e[n2];
            byte[] byArray3 = new byte[]{(byte)(l2 >>> 56), (byte)(l2 >>> 48), (byte)(l2 >>> 40), (byte)(l2 >>> 32), (byte)(l2 >>> 24), (byte)(l2 >>> 16), (byte)(l2 >>> 8), (byte)l2};
            Long l3 = Thread.currentThread().threadId();
            Object[] objectArray = (Object[])g.get(l3);
            try {
                if (objectArray == null) {
                    objectArray = new Object[]{Cipher.getInstance( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5Q.class, 15381)), SecretKeyFactory.getInstance( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5Q.class, 15382)), new IvParameterSpec(new byte[8])};
                    g.put(l3, objectArray);
                }
                DESKeySpec dESKeySpec = new DESKeySpec(byArray2);
                SecretKey secretKey = ((SecretKeyFactory)objectArray[1]).generateSecret(dESKeySpec);
                Cipher cipher = (Cipher)objectArray[0];
                cipher.init(2, (Key)secretKey, (IvParameterSpec)objectArray[2]);
                byArray = cipher.doFinal(byArray3);
            }
            catch (Exception exception) {
                throw new RuntimeException( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5Q.class, 15383), exception);
            }
            int n3 = (byArray[4] & ( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 5Q.class, 2965))) << 24 | (byArray[5] & ( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 5Q.class, 2966))) << 16 | (byArray[6] & ( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 5Q.class, 2967))) << 8 | byArray[7] & ( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 5Q.class, 2968));
            5Q.f[n2] = n3;
        }
        return f[n2];
    }

    private static int b(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, Object[] objectArray) {
        int n = (Integer)objectArray[0];
        long l = (Long)objectArray[1];
        int n2 = 5Q.b(n, l);
        MethodHandle methodHandle = MethodHandles.constant(Integer.TYPE, n2);
        mutableCallSite.setTarget(MethodHandles.dropArguments(methodHandle, 0, new Class[]{Integer.TYPE, Long.TYPE}));
        return n2;
    }

    private static CallSite b(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        try {
            mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(cfr_ldc_1().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string), methodType));
        }
        catch (Exception exception) {
            throw new RuntimeException(( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5Q.class, 15384)) + ( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5Q.class, 15385)) + string + ( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5Q.class, 15386)) + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    private static long c(int n, long l) {
        int n2 = n ^ (int)(l & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5Q.class, 26756))) ^ ( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 5Q.class, 2969));
        if (i[n2] == null) {
            byte[] byArray;
            byte[] byArray2 = new byte[]{(byte)(l >>> 56), (byte)(l >>> 48), (byte)(l >>> 40), (byte)(l >>> 32), (byte)(l >>> 24), (byte)(l >>> 16), (byte)(l >>> 8), (byte)l};
            long l2 = h[n2];
            byte[] byArray3 = new byte[]{(byte)(l2 >>> 56), (byte)(l2 >>> 48), (byte)(l2 >>> 40), (byte)(l2 >>> 32), (byte)(l2 >>> 24), (byte)(l2 >>> 16), (byte)(l2 >>> 8), (byte)l2};
            Long l3 = Thread.currentThread().threadId();
            Object[] objectArray = (Object[])j.get(l3);
            try {
                if (objectArray == null) {
                    objectArray = new Object[]{Cipher.getInstance( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5Q.class, 15387)), SecretKeyFactory.getInstance( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5Q.class, 15388)), new IvParameterSpec(new byte[8])};
                    j.put(l3, objectArray);
                }
                DESKeySpec dESKeySpec = new DESKeySpec(byArray2);
                SecretKey secretKey = ((SecretKeyFactory)objectArray[1]).generateSecret(dESKeySpec);
                Cipher cipher = (Cipher)objectArray[0];
                cipher.init(2, (Key)secretKey, (IvParameterSpec)objectArray[2]);
                byArray = cipher.doFinal(byArray3);
            }
            catch (Exception exception) {
                throw new RuntimeException( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5Q.class, 15389), exception);
            }
            long l4 = ((long)byArray[0] & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5Q.class, 26757))) << 56 | ((long)byArray[1] & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5Q.class, 26758))) << 48 | ((long)byArray[2] & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5Q.class, 26759))) << 40 | ((long)byArray[3] & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5Q.class, 26760))) << 32 | ((long)byArray[4] & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5Q.class, 26761))) << 24 | ((long)byArray[5] & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5Q.class, 26762))) << 16 | ((long)byArray[6] & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5Q.class, 26763))) << 8 | (long)byArray[7] & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5Q.class, 26764));
            5Q.i[n2] = l4;
        }
        return i[n2];
    }

    private static long c(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, Object[] objectArray) {
        int n = (Integer)objectArray[0];
        long l = (Long)objectArray[1];
        long l2 = 5Q.c(n, l);
        MethodHandle methodHandle = MethodHandles.constant(Long.TYPE, l2);
        mutableCallSite.setTarget(MethodHandles.dropArguments(methodHandle, 0, new Class[]{Integer.TYPE, Long.TYPE}));
        return l2;
    }

    private static CallSite c(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        try {
            mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(cfr_ldc_2().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string), methodType));
        }
        catch (Exception exception) {
            throw new RuntimeException(( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5Q.class, 15390)) + ( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5Q.class, 15391)) + string + ( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5Q.class, 15392)) + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    private static int a(long l, long l2) {
        int n;
        int n2;
        int n3 = (int)((l ^= l2 << 48 | l2) >>> 46);
        if (5Q.l[n3] != null) {
            return n3;
        }
        Object object = k[n3];
        if (!(object instanceof String)) {
            return n3;
        }
        int n4 = 0;
        n4 = switch ((int)(l >>> 42 & 0x3FL)) {
            case 0 -> 39;
            case 1 -> 44;
            case 2 -> 49;
            case 3 -> 62;
            case 4 -> 51;
            case 5 -> 2;
            case 6 -> 30;
            case 7 -> 3;
            case 8 -> 25;
            case 9 -> 0;
            case 10 -> 1;
            case 11 -> 9;
            case 12 -> 8;
            case 13 -> 61;
            case 14 -> 60;
            case 15 -> 21;
            case 16 -> 33;
            case 17 -> 24;
            case 18 -> 38;
            case 19 -> 28;
            case 20 -> 59;
            case 21 -> 22;
            case 22 -> 5;
            case 23 -> 20;
            case 24 -> 13;
            case 25 -> 56;
            case 26 -> 45;
            case 27 -> 26;
            case 28 -> 50;
            case 29 -> 15;
            case 30 -> 17;
            case 31 -> 11;
            case 32 -> 10;
            case 33 -> 18;
            case 34 -> 41;
            case 35 -> 29;
            case 36 -> 58;
            case 37 -> 46;
            case 38 -> 37;
            case 39 -> 6;
            case 40 -> 31;
            case 41 -> 32;
            case 42 -> 7;
            case 43 -> 16;
            case 44 -> 53;
            case 45 -> 4;
            case 46 -> 14;
            case 47 -> 19;
            case 48 -> 63;
            case 49 -> 52;
            case 50 -> 34;
            case 51 -> 43;
            case 52 -> 12;
            case 53 -> 47;
            case 54 -> 54;
            case 55 -> 27;
            case 56 -> 23;
            case 57 -> 57;
            case 58 -> 36;
            case 59 -> 35;
            case 60 -> 48;
            case 61 -> 55;
            case 62 -> 42;
            default -> 40;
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
        5Q.l[n3] = new String(cArray);
        return n3;
    }

    private static void a() {
        Object[] objectArray = k;
        k[0] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5Q.class, 15393);
        objectArray[1] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5Q.class, 15394);
        objectArray[2] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5Q.class, 15395);
        objectArray[3] = Integer.TYPE;
        5Q.l[3] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5Q.class, 15396);
        objectArray[4] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5Q.class, 15397);
        objectArray[5] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5Q.class, 15398);
        objectArray[6] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5Q.class, 15399);
        objectArray[7] = Long.TYPE;
        5Q.l[7] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5Q.class, 15400);
        objectArray[8] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5Q.class, 15401);
        objectArray[9] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5Q.class, 15402);
        objectArray[10] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5Q.class, 15403);
        objectArray[11] = Float.TYPE;
        5Q.l[11] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5Q.class, 15404);
        objectArray[12] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5Q.class, 15405);
        objectArray[13] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5Q.class, 15406);
        objectArray[14] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5Q.class, 15407);
        objectArray[15] = Double.TYPE;
        5Q.l[15] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5Q.class, 15408);
        objectArray[16] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5Q.class, 15409);
        objectArray[17] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5Q.class, 15410);
        objectArray[18] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5Q.class, 15411);
        objectArray[19] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5Q.class, 15412);
        objectArray[20] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5Q.class, 15413);
        objectArray[21] = Boolean.TYPE;
        5Q.l[21] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5Q.class, 15414);
        objectArray[22] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5Q.class, 15415);
        objectArray[23] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5Q.class, 15416);
        objectArray[24] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5Q.class, 15417);
        objectArray[25] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5Q.class, 15418);
        objectArray[26] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5Q.class, 15419);
        objectArray[27] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5Q.class, 15420);
        objectArray[28] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5Q.class, 15421);
        objectArray[29] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5Q.class, 15422);
        objectArray[30] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5Q.class, 15423);
        objectArray[31] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5Q.class, 15424);
        objectArray[32] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5Q.class, 15425);
        objectArray[33] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5Q.class, 15426);
        objectArray[34] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5Q.class, 15427);
        objectArray[35] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5Q.class, 15428);
        objectArray[36] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5Q.class, 15429);
        objectArray[37] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5Q.class, 15430);
        objectArray[38] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5Q.class, 15431);
        objectArray[39] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5Q.class, 15432);
        objectArray[40] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5Q.class, 15433);
        objectArray[41] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5Q.class, 15434);
        objectArray[42] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5Q.class, 15435);
        objectArray[43] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5Q.class, 15436);
        objectArray[44] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5Q.class, 15437);
        objectArray[45] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5Q.class, 15438);
        objectArray[46] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5Q.class, 15439);
        objectArray[47] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5Q.class, 15440);
        objectArray[48] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5Q.class, 15441);
        objectArray[49] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5Q.class, 15442);
        objectArray[50] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5Q.class, 15443);
        objectArray[51] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5Q.class, 15444);
        objectArray[52] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5Q.class, 15445);
        objectArray[53] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5Q.class, 15446);
        objectArray[54] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5Q.class, 15447);
        objectArray[55] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5Q.class, 15448);
        objectArray[56] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5Q.class, 15449);
        objectArray[57] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5Q.class, 15450);
        objectArray[58] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5Q.class, 15451);
        objectArray[59] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5Q.class, 15452);
        objectArray[60] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5Q.class, 15453);
        objectArray[61] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5Q.class, 15454);
        objectArray[62] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5Q.class, 15455);
        objectArray[63] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5Q.class, 15456);
        objectArray[64] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5Q.class, 15457);
        objectArray[65] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5Q.class, 15458);
        Object[] objectArray2 = objectArray;
        objectArray[66] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5Q.class, 15459);
    }

    private static Class b(long l, long l2) {
        Object object;
        Class<?> clazz;
        block2: {
            clazz = null;
            int n = 5Q.a(l, l2);
            object = k[n];
            try {
                if (!(object instanceof String)) break block2;
                5Q.k[n] = clazz = Class.forName(5Q.l[n]);
            }
            catch (Exception exception) {
                throw new RuntimeException(exception.toString());
            }
        }
        clazz = (Class<?>)object;
        return clazz;
    }

    private static Field a(Class clazz, String string, Class clazz2) {
        for (Field field : clazz.getDeclaredFields()) {
            if (!field.getName().equals(string) || field.getType() != clazz2) continue;
            return field;
        }
        return null;
    }

    private static Field b(Class clazz, String string, Class clazz2) {
        Field field = 5Q.a(clazz, string, clazz2);
        if (field != null) {
            return field;
        }
        Class<?>[] classArray = clazz.getInterfaces();
        if (classArray != null) {
            for (int i = 0; i < classArray.length; ++i) {
                field = 5Q.b(classArray[i], string, clazz2);
                if (field == null) continue;
                return field;
            }
        }
        return null;
    }

    private static Field c(long l, long l2) {
        int n = 5Q.a(l, l2);
        Object object = k[n];
        if (object instanceof String) {
            String string = 5Q.l[n];
            int n2 = string.indexOf(8);
            Class clazz = 5Q.b(Long.parseLong(string.substring(0, n2), 36), 0L);
            int n3 = string.indexOf(8, ++n2);
            String string2 = string.substring(n2, n3);
            Class clazz2 = 5Q.b(Long.parseLong(string.substring(++n3), 36), 0L);
            Class clazz3 = clazz;
            while (true) {
                Field field;
                if ((field = 5Q.a(clazz3, string2, clazz2)) != null) {
                    5Q.k[n] = field;
                    return field;
                }
                Class<?>[] classArray = clazz3.getInterfaces();
                if (classArray != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        field = 5Q.b(classArray[i], string2, clazz2);
                        if (field == null) continue;
                        5Q.k[n] = field;
                        return field;
                    }
                }
                if (clazz3.getName().equals( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5Q.class, 15460))) break;
                if ((clazz3 = clazz3.getSuperclass()) != null) continue;
                clazz3 = 5Q.b( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5Q.class, 26765), 0L);
            }
            StringBuffer stringBuffer = new StringBuffer();
            stringBuffer.append( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5Q.class, 15461)).append(clazz.getName()).append(' ').append(clazz2.getName()).append(' ').append(string2);
            throw new RuntimeException(stringBuffer.toString());
        }
        return (Field)object;
    }

    private static Method a(Class clazz, String string, Class clazz2, int n, Class[] classArray) {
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

    private static Method b(Class clazz, String string, Class clazz2, int n, Class[] classArray) {
        Method method = 5Q.a(clazz, string, clazz2, n, classArray);
        if (method != null) {
            return method;
        }
        Class<?>[] classArray2 = clazz.getInterfaces();
        if (classArray2 != null) {
            for (int i = 0; i < classArray2.length; ++i) {
                method = 5Q.b(classArray2[i], string, clazz2, n, classArray);
                if (method == null) continue;
                return method;
            }
        }
        return null;
    }

    private static Method d(long l, long l2) {
        int n = 5Q.a(l, l2);
        Object object = k[n];
        if (object instanceof String) {
            Class<?>[] classArray;
            Class clazz;
            Class clazz2;
            Class[] classArray2;
            int n2;
            String string;
            Class clazz3;
            block10: {
                String string2 = 5Q.l[n];
                int n3 = string2.indexOf(8);
                clazz3 = 5Q.b(Long.parseLong(string2.substring(0, n3), 36), 0L);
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
                    clazz2 = 5Q.b(Long.parseLong(string2.substring(n6, n7), 36), 0L);
                    if (i < n2) {
                        classArray2[i] = clazz2;
                    }
                    n6 = n7 + 1;
                }
                clazz = clazz3;
                do {
                    if ((classArray = 5Q.a(clazz, string, clazz2, n2, classArray2)) != null) {
                        5Q.k[n] = classArray;
                        return classArray;
                    }
                    if (clazz.getName().equals( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5Q.class, 15462))) break block10;
                } while ((clazz = clazz.getSuperclass()) != null);
                clazz = 5Q.b( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5Q.class, 26766), 0L);
            }
            clazz = clazz3;
            while (true) {
                if ((classArray = clazz.getInterfaces()) != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        Method method = 5Q.b(classArray[i], string, clazz2, n2, classArray2);
                        if (method == null) continue;
                        5Q.k[n] = method;
                        return method;
                    }
                }
                if (clazz.getName().equals( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5Q.class, 15463))) break;
                if ((clazz = clazz.getSuperclass()) != null) continue;
                clazz = 5Q.b( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5Q.class, 26767), 0L);
            }
            StringBuffer stringBuffer = new StringBuffer();
            stringBuffer.append( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5Q.class, 15464)).append(clazz3.getName()).append(' ').append(clazz2.getName()).append(' ').append(string).append('(');
            int n8 = 0;
            while (n8 < n2) {
                stringBuffer.append(classArray2[n8].getName());
                if (++n8 >= n2) continue;
                stringBuffer.append( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5Q.class, 15465));
            }
            stringBuffer.append(')');
            throw new RuntimeException(stringBuffer.toString());
        }
        return (Method)object;
    }

    private static MethodHandle a(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, MethodType methodType, long l, long l2) {
        char c = string.charAt(0);
        MethodHandle methodHandle = null;
        Field field = null;
        Method method = null;
        try {
            if (c == '\u00e2' || c == 'E' || c == '\u00cc' || c == 'R') {
                field = 5Q.c(l, l2);
                Class<?> clazz = field.getDeclaringClass();
                String string2 = field.getName();
                Class<?> clazz2 = field.getType();
                methodHandle = c == '\u00e2' ? lookup.findGetter(clazz, string2, clazz2) : (c == 'E' ? lookup.findSetter(clazz, string2, clazz2) : (c == '\u00cc' ? lookup.findStaticGetter(clazz, string2, clazz2) : lookup.findStaticSetter(clazz, string2, clazz2)));
            } else {
                method = 5Q.d(l, l2);
                Class<?> clazz = method.getDeclaringClass();
                String string3 = method.getName();
                MethodType methodType2 = MethodType.methodType(method.getReturnType(), method.getParameterTypes());
                methodHandle = c == 'a' ? lookup.findVirtual(clazz, string3, methodType2) : (c == '\u00f3' ? lookup.findStatic(clazz, string3, methodType2) : lookup.findSpecial(clazz, string3, methodType2, clazz));
            }
            return MethodHandles.dropArguments(methodHandle, methodType.parameterCount() - 2, new Class[]{Long.TYPE, Long.TYPE});
        }
        catch (Exception exception) {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append(exception.getClass().getName()).append( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5Q.class, 15466)).append(field != null ? field.toString() : (method != null ? method.toString() : ( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5Q.class, 15467)))).append( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5Q.class, 15468)).append(exception.toString());
            throw new RuntimeException(stringBuilder.toString());
        }
    }

    private static Object a(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, MethodType methodType, Object[] objectArray) {
        int n = objectArray.length - 2;
        long l = (Long)objectArray[n];
        long l2 = (Long)objectArray[++n];
        MethodHandle methodHandle = 5Q.a(lookup, mutableCallSite, string, methodType, l, l2);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(methodHandle, methodType));
        return methodHandle.asSpreader(Object[].class, objectArray.length).invoke(objectArray);
    }

    private static CallSite d(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        try {
            mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(cfr_ldc_3().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string, methodType), methodType));
        }
        catch (Exception exception) {
            throw new RuntimeException(( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5Q.class, 15469)) + ( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5Q.class, 15470)) + string + ( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5Q.class, 15471)) + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle cfr_ldc_0() {
        try {
            return MethodHandles.lookup().findStatic(5Q.class, "a", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/Object;", null));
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
            return MethodHandles.lookup().findStatic(5Q.class, "b", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)I", null));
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
            return MethodHandles.lookup().findStatic(5Q.class, "c", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)J", null));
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
            return MethodHandles.lookup().findStatic(5Q.class, "a", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;[Ljava/lang/Object;)Ljava/lang/Object;", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }
}

