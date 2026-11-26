/*
 * Decompiled with CFR 0.152.
 */
package dev.krypton;

import a.b804821ee8d998c32.a;
import dev.krypton.0K;
import dev.krypton.0U;
import dev.krypton.1E;
import dev.krypton.2K;
import dev.krypton.2Q;
import dev.krypton.2l;
import dev.krypton.3T;
import dev.krypton.4X;
import dev.krypton.5u;
import dev.krypton.71;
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
public class 5J
extends 5u {
    private static final 2l 9;
    private 4X 3;
    private 4X 5;
    private final Map 8;
    private Map 6;
    private static final long b;
    private static final long[] c;
    private static final Integer[] d;
    private static final Map e;
    private static final long i;
    private static final Object[] j;
    private static final String[] k;
    private static transient /* synthetic */ String PIEYbfEptU = "LW+1JyYu6mHVMTAY5UwneZMFiBc3gyeJo7/AqXBycJU=";

    public 5J(long l) {
        long l2 = ((l = b ^ l) ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5J.class, 24810))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5J.class, 24811));
        super(l2);
        this.8 = new ConcurrentHashMap();
    }

    @Override
    public native void 0(Object[] var1);

    @Override
    public native void 4();

    /*
     * Exception decompiling
     */
    @3T
    public void 5(71 var1_1) {
        /*
         * This method has failed to decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
         * 
         * org.benf.cfr.reader.util.ConfusedCFRException: Tried to end blocks [11[FORLOOP]], but top level block is 13[FORLOOP]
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

    private void 3Z(Object[] objectArray) {
        block14: {
            Object object;
            String[] stringArray;
            long l;
            long l2;
            long l3;
            long l4;
            long l5;
            71 var2_3;
            block13: {
                int n = (Integer)objectArray[0];
                var2_3 = (71)objectArray[2];
                l5 = (Long)objectArray[3];
                long l6 = l5 = b ^ l5;
                l4 = (l6 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5J.class, 24852))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5J.class, 24853));
                l3 = (l6 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5J.class, 24854))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5J.class, 24855));
                l2 = (l6 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5J.class, 24856))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5J.class, 24857));
                l = (l6 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5J.class, 24858))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5J.class, 24859));
                stringArray = 0U.0();
                CallSite callSite = 5J.c("\u00fc", (int)n, (int)((Integer)objectArray[1]), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5J.class, 24860)), (long)l5);
                try {
                    try {
                        object = 5J.c("\u00cc", (Object)this, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5J.class, 24861)), (long)l5);
                        if (stringArray != null) break block13;
                        if (5J.c("P", (Object)object, (Object)5J.c("\u00fc", (long)callSite, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5J.class, 24862)), (long)l5), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5J.class, 24863)), (long)l5) == false) break block14;
                    }
                    catch (2Q q) {
                        throw 5J.a(q);
                    }
                    object = (Map)((Object)5J.c("P", (Object)5J.c("\u00cc", (Object)this, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5J.class, 24864)), (long)l5), (Object)5J.c("\u00fc", (long)callSite, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5J.class, 24865)), (long)l5), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5J.class, 24866)), (long)l5));
                }
                catch (2Q q) {
                    throw 5J.a(q);
                }
            }
            CallSite callSite = object;
            CallSite callSite2 = 5J.c("P", (Object)5J.c("P", (Object)callSite, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5J.class, 24867)), (long)l5), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5J.class, 24868)), (long)l5);
            block6: while (5J.c("P", (Object)callSite2, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5J.class, 24869)), (long)l5) != false) {
                Map.Entry entry = (Map.Entry)((Object)5J.c("P", (Object)callSite2, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5J.class, 24870)), (long)l5));
                CallSite callSite3 = 5J.c("P", (Object)entry, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5J.class, 24871)), (long)l5);
                block7: while (true) {
                    Object object2 = (0K)((Object)callSite3);
                    if (stringArray == null) {
                        try {
                            Object[] objectArray2 = new Object[1];
                            objectArray2[0] = l4;
                            Object[] objectArray3 = new Object[1];
                            objectArray3[0] = l4;
                            if (5J.c("P", (Object)5J.c("\u00cc", (Object)object2, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5J.class, 24872)), (long)l5), (Object)objectArray2, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5J.class, 24873)), (long)l5) != 5J.c("P", (Object)5J.c("o", (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5J.class, 24874)), (long)l5), (Object)objectArray3, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5J.class, 24875)), (long)l5)) {
                                continue block6;
                            }
                        }
                        catch (2Q q) {
                            throw 5J.a(q);
                        }
                        object2 = 5J.c("P", (Object)entry, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5J.class, 24876)), (long)l5);
                    }
                    block8: while (true) {
                        CallSite callSite4 = 5J.c("P", (Object)((Set)object2), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5J.class, 24877)), (long)l5);
                        while (true) {
                            if (5J.c("P", (Object)callSite4, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5J.class, 24878)), (long)l5) != false) {
                                callSite3 = 5J.c("P", (Object)callSite4, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5J.class, 24879)), (long)l5);
                                if (stringArray != null) continue block7;
                                object2 = (class_243)callSite3;
                                if (( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5J.class, 24880)) <= l5) continue block8;
                                0K k = object2;
                                Object[] objectArray4 = new Object[1];
                                objectArray4[0] = l2;
                                Object[] objectArray5 = new Object[2];
                                objectArray5[1] = (int)5J.c("P", (Object)5J.c("\u00cc", (Object)this, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5J.class, 24888)), (long)l5), (Object)objectArray4, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5J.class, 24889)), (long)l5);
                                objectArray5[0] = l;
                                Object[] objectArray6 = new Object[1];
                                objectArray6[0] = l2;
                                Object[] objectArray7 = new Object[2];
                                objectArray7[1] = (int)5J.c("P", (Object)5J.c("\u00cc", (Object)this, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5J.class, 24891)), (long)l5), (Object)objectArray6, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5J.class, 24892)), (long)l5);
                                objectArray7[0] = l;
                                Object[] objectArray8 = new Object[11];
                                objectArray8[10] = l3;
                                objectArray8[9] = 0;
                                objectArray8[8] = 5J.c("o", (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5J.class, 24894)), (long)l5);
                                objectArray8[7] = 5J.c("P", (Object)this, (Object)objectArray7, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5J.class, 24893)), (long)l5);
                                objectArray8[6] = 5J.c("P", (Object)this, (Object)objectArray5, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5J.class, 24890)), (long)l5);
                                objectArray8[5] = (double)(5J.c("\u00cc", (Object)k, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5J.class, 24887)), (long)l5) + ( /* dynamic constant */ (double)Constants.cd("c", MethodHandles.lookup(), "cd", 5J.class, 1930)));
                                objectArray8[4] = (double)(5J.c("\u00cc", (Object)k, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5J.class, 24886)), (long)l5) + ( /* dynamic constant */ (double)Constants.cd("c", MethodHandles.lookup(), "cd", 5J.class, 1929)));
                                objectArray8[3] = (double)(5J.c("\u00cc", (Object)k, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5J.class, 24885)), (long)l5) + ( /* dynamic constant */ (double)Constants.cd("c", MethodHandles.lookup(), "cd", 5J.class, 1928)));
                                objectArray8[2] = (double)5J.c("\u00cc", (Object)k, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5J.class, 24884)), (long)l5);
                                objectArray8[1] = (double)5J.c("\u00cc", (Object)k, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5J.class, 24883)), (long)l5);
                                objectArray8[0] = (double)5J.c("\u00cc", (Object)k, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5J.class, 24882)), (long)l5);
                                5J.c("P", (Object)5J.c("\u00cc", (Object)var2_3, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5J.class, 24881)), (long)l5), (Object)objectArray8, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5J.class, 24895)), (long)l5);
                                if (stringArray == null) continue;
                            }
                            if (( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5J.class, 24896)) >= l5) break block7;
                        }
                        break;
                    }
                    break;
                }
                if (stringArray == null) continue;
            }
        }
    }

    private void 80(Object[] objectArray) {
        block5: {
            5J j;
            long l;
            long l2;
            block4: {
                l2 = (Long)objectArray[0];
                long l3 = l2 = b ^ l2;
                l = (l3 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5J.class, 24897))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5J.class, 24898));
                long l4 = (l3 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5J.class, 24899))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5J.class, 24900));
                String[] stringArray = 0U.0();
                try {
                    try {
                        j = this;
                        if (stringArray != null) break block4;
                        5J.c("P", (Object)5J.c("\u00cc", (Object)j, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5J.class, 24901)), (long)l2), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5J.class, 24902)), (long)l2);
                        if (5J.c("\u00cc", (Object)5J.c("\u00cc", (Object)this, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5J.class, 24903)), (long)l2), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5J.class, 24904)), (long)l2) == null) break block5;
                    }
                    catch (2Q q) {
                        throw 5J.a(q);
                    }
                    Object[] objectArray2 = new Object[1];
                    objectArray2[0] = l4;
                    5J.c("V", (Object)this, (Map)((Object)5J.c("\u00fc", (Object)objectArray2, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5J.class, 24905)), (long)l2)), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5J.class, 24906)), (long)l2);
                    j = this;
                }
                catch (2Q q) {
                    throw 5J.a(q);
                }
            }
            Object[] objectArray3 = new Object[1];
            objectArray3[0] = l;
            5J.c("P", (Object)j, (Object)objectArray3, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5J.class, 24907)), (long)l2);
        }
    }

    private 2l 0(Object[] objectArray) {
        long l = (Long)objectArray[0];
        long l2 = ((l = b ^ l) ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5J.class, 24908))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5J.class, 24909));
        return new 2l((int)5J.a("g", (int)( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 5J.class, 2777)), (long)(( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5J.class, 24910)) ^ l)), (int)5J.a("g", (int)( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 5J.class, 2778)), (long)(( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5J.class, 24911)) ^ l)), (int)5J.a("g", (int)( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 5J.class, 2779)), (long)(( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5J.class, 24912)) ^ l)), (Integer)objectArray[1], l2);
    }

    @3T
    public void 2(1E e) {
        5J j;
        long l;
        long l2;
        block8: {
            block9: {
                long l3 = l2 = b ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5J.class, 24913));
                l = (l3 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5J.class, 24914))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5J.class, 24915));
                long l4 = (l3 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5J.class, 24916))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5J.class, 24917));
                String[] stringArray = 0U.0();
                try {
                    try {
                        try {
                            try {
                                j = this;
                                if (stringArray != null) break block8;
                                if (5J.c("\u00cc", (Object)j, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5J.class, 24918)), (long)l2) != null) break block9;
                            }
                            catch (2Q q) {
                                throw 5J.a(q);
                            }
                            j = this;
                            if (stringArray != null) break block8;
                        }
                        catch (2Q q) {
                            throw 5J.a(q);
                        }
                        if (5J.c("\u00cc", (Object)5J.c("\u00cc", (Object)j, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5J.class, 24919)), (long)l2), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5J.class, 24920)), (long)l2) == null) break block9;
                    }
                    catch (2Q q) {
                        throw 5J.a(q);
                    }
                    Object[] objectArray = new Object[1];
                    objectArray[0] = l4;
                    5J.c("V", (Object)this, (Map)((Object)5J.c("\u00fc", (Object)objectArray, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5J.class, 24921)), (long)l2)), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5J.class, 24922)), (long)l2);
                }
                catch (2Q q) {
                    throw 5J.a(q);
                }
            }
            j = this;
        }
        CallSite callSite = 5J.c("P", (Object)5J.c("\u00cc", (Object)5J.c("\u00cc", (Object)j, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5J.class, 24923)), (long)l2), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5J.class, 24924)), (long)l2), (int)5J.c("P", (Object)5J.c("\u00cc", (Object)e, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5J.class, 24925)), (long)l2), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5J.class, 24926)), (long)l2), (int)5J.c("P", (Object)5J.c("\u00cc", (Object)e, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5J.class, 24927)), (long)l2), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5J.class, 24928)), (long)l2), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5J.class, 24929)), (long)l2);
        Object[] objectArray = new Object[2];
        objectArray[1] = callSite;
        objectArray[0] = l;
        5J.c("P", (Object)this, (Object)objectArray, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5J.class, 24930)), (long)l2);
    }

    @3T
    public void 7(2K k) {
        2K k2;
        String[] stringArray;
        long l;
        block6: {
            block7: {
                l = b ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5J.class, 24931));
                stringArray = 0U.0();
                try {
                    try {
                        k2 = k;
                        if (stringArray != null) break block6;
                        if (5J.c("P", (Object)5J.c("P", (Object)5J.c("\u00cc", (Object)k2, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5J.class, 24932)), (long)l), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5J.class, 24933)), (long)l), (Object)5J.c("o", (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5J.class, 24934)), (long)l), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5J.class, 24935)), (long)l) != false) break block7;
                    }
                    catch (2Q q) {
                        throw 5J.a(q);
                    }
                    return;
                }
                catch (2Q q) {
                    throw 5J.a(q);
                }
            }
            k2 = k;
        }
        CallSite callSite = 5J.c("\u00fc", (Object)5J.c("\u00cc", (Object)k2, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5J.class, 24936)), (long)l), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5J.class, 24937)), (long)l);
        if (5J.c("P", (Object)5J.c("\u00cc", (Object)this, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5J.class, 24938)), (long)l), (Object)5J.c("\u00fc", (long)callSite, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5J.class, 24939)), (long)l), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5J.class, 24940)), (long)l) != false) {
            CallSite callSite2 = 5J.c("\u00fc", (Object)5J.c("\u00cc", (Object)k, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5J.class, 24941)), (long)l), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5J.class, 24942)), (long)l);
            CallSite callSite3 = 5J.c("P", (Object)5J.c("P", (Object)((Map)((Object)5J.c("P", (Object)5J.c("\u00cc", (Object)this, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5J.class, 24943)), (long)l), (Object)5J.c("\u00fc", (long)callSite, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5J.class, 24944)), (long)l), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5J.class, 24945)), (long)l))), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5J.class, 24946)), (long)l), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5J.class, 24947)), (long)l);
            while (5J.c("P", (Object)callSite3, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5J.class, 24948)), (long)l) != false) {
                Set set = (Set)((Object)5J.c("P", (Object)callSite3, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5J.class, 24949)), (long)l));
                5J.c("P", (Object)set, (Object)callSite2, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5J.class, 24950)), (long)l);
                if (stringArray == null) continue;
            }
        }
    }

    private void 82(Object[] objectArray) {
        long l = (Long)objectArray[0];
        long l2 = l = b ^ l;
        long l3 = (l2 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5J.class, 24951))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5J.class, 24952));
        long l4 = (l2 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5J.class, 24953))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5J.class, 24954));
        String[] stringArray = 0U.0();
        try {
            if (5J.c("\u00cc", (Object)5J.c("\u00cc", (Object)this, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5J.class, 24955)), (long)l), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5J.class, 24956)), (long)l) == null) {
                return;
            }
        }
        catch (2Q q) {
            throw 5J.a(q);
        }
        Object[] objectArray2 = new Object[1];
        objectArray2[0] = l3;
        CallSite callSite = 5J.c("P", (Object)5J.c("\u00fc", (Object)objectArray2, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5J.class, 24957)), (long)l), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5J.class, 24958)), (long)l);
        while (5J.c("P", (Object)callSite, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5J.class, 24959)), (long)l) != false) {
            class_2818 class_28182 = (class_2818)5J.c("P", (Object)callSite, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5J.class, 24960)), (long)l);
            Object[] objectArray3 = new Object[2];
            objectArray3[1] = class_28182;
            objectArray3[0] = l4;
            5J.c("P", (Object)this, (Object)objectArray3, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5J.class, 24961)), (long)l);
            if (stringArray == null) continue;
        }
    }

    private void 0e(Object[] objectArray) {
        block34: {
            Object object;
            Object object2;
            CallSite callSite;
            CallSite callSite2;
            CallSite callSite3;
            String[] stringArray;
            int n;
            int n2;
            int n3;
            long l;
            long l2;
            long l3;
            long l4;
            long l5;
            class_2791 class_27912;
            block33: {
                class_27912 = (class_2791)objectArray[1];
                l5 = (Long)objectArray[0];
                long l6 = l5 = b ^ l5;
                l4 = (l6 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5J.class, 24962))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5J.class, 24963));
                l3 = (l6 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5J.class, 24964))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5J.class, 24965));
                l2 = (l6 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5J.class, 24966))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5J.class, 24967));
                l = (l6 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5J.class, 24968))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5J.class, 24969));
                long l7 = (l6 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5J.class, 24970))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5J.class, 24971));
                n3 = (int)(l7 >>> 32);
                n2 = (int)(l7 << 32 >>> 48);
                n = (int)(l7 << 48 >>> 48);
                stringArray = 0U.0();
                try {
                    if (5J.c("\u00cc", (Object)this, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5J.class, 24972)), (long)l5) == null) {
                        return;
                    }
                }
                catch (2Q q) {
                    throw 5J.a(q);
                }
                callSite3 = 5J.c("P", (Object)class_27912, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5J.class, 24973)), (long)l5);
                callSite2 = 5J.c("P", (Object)callSite3, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5J.class, 24974)), (long)l5);
                callSite = 5J.c("\u00cc", (Object)5J.c("\u00cc", (Object)this, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5J.class, 24975)), (long)l5), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5J.class, 24976)), (long)l5);
                try {
                    try {
                        if (5J.c("P", (Object)5J.c("\u00cc", (Object)this, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5J.class, 24977)), (long)l5), (Object)5J.c("\u00fc", (long)callSite2, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5J.class, 24978)), (long)l5), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5J.class, 24979)), (long)l5) == false && callSite != null) break block33;
                    }
                    catch (2Q q) {
                        throw 5J.a(q);
                    }
                    return;
                }
                catch (2Q q) {
                    throw 5J.a(q);
                }
            }
            HashSet hashSet = new HashSet();
            5J.c("P", (Object)5J.c("\u00fc", (Object)callSite3, (int)1, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5J.class, 24980)), (long)l5), arg_0 -> 5J.8(l, (class_638)callSite, hashSet, arg_0), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5J.class, 24981)), (long)l5);
            Set set = (Set)((Object)5J.c("P", (Object)5J.c("P", (Object)5J.c("P", hashSet, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5J.class, 24982)), (long)l5), arg_0 -> this.8(l3, arg_0), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5J.class, 24983)), (long)l5), (Object)5J.c("\u00fc", (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5J.class, 24984)), (long)l5), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5J.class, 24985)), (long)l5));
            reference var23_17 = 5J.c("\u00cc", (Object)callSite3, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5J.class, 24986)), (long)l5) << 4;
            reference var24_18 = 5J.c("\u00cc", (Object)callSite3, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5J.class, 24987)), (long)l5) << 4;
            class_2919 class_29192 = new class_2919((class_5819)5J.c("P", (Object)5J.c("o", (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5J.class, 24988)), (long)l5), (long)0L, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5J.class, 24989)), (long)l5));
            CallSite callSite4 = 5J.c("P", (Object)class_29192, (long)i, (int)var23_17, (int)var24_18, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5J.class, 24990)), (long)l5);
            HashMap hashMap = new HashMap();
            CallSite callSite5 = 5J.c("P", (Object)set, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5J.class, 24991)), (long)l5);
            block28: while (5J.c("P", (Object)callSite5, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5J.class, 24992)), (long)l5) != false) {
                object2 = 5J.c("P", (Object)callSite5, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5J.class, 24993)), (long)l5);
                do {
                    block43: {
                        0K k = (0K)object2;
                        HashSet hashSet2 = new HashSet();
                        5J.c("P", (Object)class_29192, (long)callSite4, (int)5J.c("\u00cc", (Object)k, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5J.class, 24994)), (long)l5), (int)5J.c("\u00cc", (Object)k, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5J.class, 24995)), (long)l5), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5J.class, 24996)), (long)l5);
                        object = 5J.c("\u00cc", (Object)k, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5J.class, 24997)), (long)l5);
                        if (stringArray != null) break block34;
                        CallSite callSite6 = 5J.c("P", (Object)object, (Object)class_29192, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5J.class, 24998)), (long)l5);
                        int n4 = 0;
                        while (n4 < callSite6) {
                            block42: {
                                block38: {
                                    CallSite callSite7;
                                    class_2338 class_23382;
                                    block39: {
                                        block40: {
                                            reference v7;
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
                                                                            if (stringArray != null) break block34;
                                                                            reference v7 = 5J.c("\u00cc", (Object)object, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5J.class, 24999)), (long)l5) - ( /* dynamic constant */ (float)Constants.cf("c", MethodHandles.lookup(), "cf", 5J.class, 283));
                                                                            v7 = v7 == 0 ? 0 : (v7 > 0 ? 1 : -1);
                                                                            if (stringArray != null) break block35;
                                                                        }
                                                                        catch (2Q q) {
                                                                            throw 5J.a(q);
                                                                        }
                                                                        if (v7 == false) break block36;
                                                                    }
                                                                    catch (2Q q) {
                                                                        throw 5J.a(q);
                                                                    }
                                                                    class_29193 = class_29192;
                                                                    if (stringArray != null) break block37;
                                                                }
                                                                catch (2Q q) {
                                                                    throw 5J.a(q);
                                                                }
                                                                if (!(5J.c("P", (Object)class_29193, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5J.class, 25000)), (long)l5) >= ( /* dynamic constant */ (float)Constants.cf("c", MethodHandles.lookup(), "cf", 5J.class, 284)) / 5J.c("\u00cc", (Object)k, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5J.class, 25001)), (long)l5))) break block36;
                                                                break block38;
                                                            }
                                                            catch (2Q q) {
                                                                throw 5J.a(q);
                                                            }
                                                        }
                                                        catch (2Q q) {
                                                            throw 5J.a(q);
                                                        }
                                                    }
                                                    class_29193 = class_29192;
                                                }
                                                v7 = 5J.c("P", (Object)class_29193, (int)5J.a("g", (int)( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 5J.class, 2780)), (long)(( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5J.class, 25002)) ^ l5)), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5J.class, 25003)), (long)l5) + var23_17;
                                            }
                                            reference var34_27 = v7;
                                            reference var35_28 = 5J.c("P", (Object)class_29192, (int)5J.a("g", (int)( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 5J.class, 2781)), (long)(( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5J.class, 25004)) ^ l5)), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5J.class, 25005)), (long)l5) + var24_18;
                                            CallSite callSite8 = 5J.c("P", (Object)5J.c("\u00cc", (Object)k, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5J.class, 25006)), (long)l5), (Object)class_29192, (Object)5J.c("\u00cc", (Object)k, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5J.class, 25007)), (long)l5), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5J.class, 25008)), (long)l5);
                                            class_23382 = new class_2338((int)var34_27, (int)callSite8, (int)var35_28);
                                            class_5321 class_53212 = (class_5321)5J.c("P", (Object)5J.c("P", (Object)5J.c("P", (Object)class_27912, (int)var34_27, (int)callSite8, (int)var35_28, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5J.class, 25009)), (long)l5), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5J.class, 25010)), (long)l5), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5J.class, 25011)), (long)l5);
                                            try {
                                                Object[] objectArray2 = new Object[2];
                                                objectArray2[1] = class_53212;
                                                objectArray2[0] = l4;
                                                callSite7 = 5J.c("P", (Object)5J.c("P", (Object)this, (Object)objectArray2, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5J.class, 25012)), (long)l5), (Object)k, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5J.class, 25013)), (long)l5);
                                                if (( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5J.class, 25014)) < l5 || stringArray != null) break block39;
                                                if (callSite7 != false) break block40;
                                            }
                                            catch (2Q q) {
                                                throw 5J.a(q);
                                            }
                                            if (( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5J.class, 25015)) >= l5) break block38;
                                        }
                                        callSite7 = 5J.c("\u00cc", (Object)k, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5J.class, 25016)), (long)l5);
                                    }
                                    try {
                                        block41: {
                                            try {
                                                try {
                                                    if (stringArray != null) break block38;
                                                    if (callSite7 == false) break block41;
                                                }
                                                catch (2Q q) {
                                                    throw 5J.a(q);
                                                }
                                                Object[] objectArray3 = new Object[7];
                                                objectArray3[6] = n;
                                                objectArray3[5] = (int)5J.c("\u00cc", (Object)k, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5J.class, 25017)), (long)l5);
                                                objectArray3[4] = class_23382;
                                                objectArray3[3] = class_29192;
                                                objectArray3[2] = (int)((char)n2);
                                                objectArray3[1] = n3;
                                                objectArray3[0] = callSite;
                                                5J.c("P", hashSet2, (Object)5J.c("P", (Object)this, (Object)objectArray3, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5J.class, 25018)), (long)l5), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5J.class, 25019)), (long)l5);
                                                if (( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5J.class, 25020)) < l5) break block42;
                                                if (stringArray == null) break block38;
                                            }
                                            catch (2Q q) {
                                                throw 5J.a(q);
                                            }
                                        }
                                        Object[] objectArray4 = new Object[6];
                                        objectArray4[5] = Float.valueOf((float)5J.c("\u00cc", (Object)k, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5J.class, 25022)), (long)l5));
                                        objectArray4[4] = (int)5J.c("\u00cc", (Object)k, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5J.class, 25021)), (long)l5);
                                        objectArray4[3] = class_23382;
                                        objectArray4[2] = class_29192;
                                        objectArray4[1] = callSite;
                                        objectArray4[0] = l2;
                                        callSite7 = 5J.c("P", hashSet2, (Object)5J.c("P", (Object)this, (Object)objectArray4, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5J.class, 25023)), (long)l5), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5J.class, 25024)), (long)l5);
                                    }
                                    catch (2Q q) {
                                        throw 5J.a(q);
                                    }
                                }
                                ++n4;
                            }
                            if (stringArray == null) continue;
                        }
                        try {
                            Object object3;
                            try {
                                if (( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5J.class, 25025)) < l5) break block34;
                                object3 = hashSet2;
                                if (stringArray != null || 5J.c("P", object3, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5J.class, 25026)), (long)l5) != false) break block43;
                            }
                            catch (2Q q) {
                                throw 5J.a(q);
                            }
                            object3 = 5J.c("P", hashMap, (Object)k, hashSet2, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5J.class, 25027)), (long)l5);
                        }
                        catch (2Q q) {
                            throw 5J.a(q);
                        }
                    }
                    if (stringArray == null) continue block28;
                    object2 = this;
                } while (( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5J.class, 25028)) < l5);
            }
            object = 5J.c("P", (Object)5J.c("\u00cc", (Object)object2, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5J.class, 25029)), (long)l5), (Object)5J.c("\u00fc", (long)callSite2, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5J.class, 25030)), (long)l5), hashMap, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5J.class, 25031)), (long)l5);
        }
    }

    private List 0(Object[] objectArray) {
        Object object;
        block10: {
            5J j;
            long l;
            long l2;
            block11: {
                block12: {
                    String[] stringArray;
                    class_5321 class_53212;
                    block8: {
                        block9: {
                            class_53212 = (class_5321)objectArray[1];
                            l2 = (Long)objectArray[0];
                            long l3 = ((l2 = b ^ l2) ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5J.class, 25032))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5J.class, 25033));
                            stringArray = 0U.0();
                            try {
                                try {
                                    object = this;
                                    if (stringArray != null) break block8;
                                    if (5J.c("\u00cc", (Object)object, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5J.class, 25034)), (long)l2) != null) break block9;
                                }
                                catch (2Q q) {
                                    throw 5J.a(q);
                                }
                                Object[] objectArray2 = new Object[1];
                                objectArray2[0] = l3;
                                5J.c("V", (Object)this, (Map)((Object)5J.c("\u00fc", (Object)objectArray2, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5J.class, 25035)), (long)l2)), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5J.class, 25036)), (long)l2);
                            }
                            catch (2Q q) {
                                throw 5J.a(q);
                            }
                        }
                        object = this;
                    }
                    try {
                        try {
                            if (stringArray != null) break block10;
                            l =  /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5J.class, 25037);
                            if (l2 > ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5J.class, 25038))) break block11;
                            if (5J.c("P", (Object)5J.c("\u00cc", (Object)object, (long)l, (long)l2), (Object)class_53212, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5J.class, 25039)), (long)l2) == false) break block12;
                        }
                        catch (2Q q) {
                            throw 5J.a(q);
                        }
                        return (List)((Object)5J.c("P", (Object)5J.c("\u00cc", (Object)this, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5J.class, 25040)), (long)l2), (Object)class_53212, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5J.class, 25041)), (long)l2));
                    }
                    catch (2Q q) {
                        throw 5J.a(q);
                    }
                }
                j = this;
                l =  /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5J.class, 25042);
            }
            object = 5J.c("P", (Object)5J.c("P", (Object)5J.c("P", (Object)5J.c("P", (Object)5J.c("\u00cc", (Object)j, (long)l, (long)l2), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5J.class, 25043)), (long)l2), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5J.class, 25044)), (long)l2), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5J.class, 25045)), (long)l2), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5J.class, 25046)), (long)l2);
        }
        return (List)object;
    }

    /*
     * WARNING - void declaration
     */
    private ArrayList 7(Object[] objectArray) {
        class_638 class_6382 = (class_638)objectArray[1];
        float f = ((Float)objectArray[5]).floatValue();
        class_2338 class_23382 = (class_2338)objectArray[3];
        long l = (Long)objectArray[0];
        class_2919 class_29192 = (class_2919)objectArray[2];
        int n = (Integer)objectArray[4];
        long l2 = ((l = b ^ l) ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5J.class, 25047))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5J.class, 25048));
        reference var12_9 = 5J.c("P", (Object)class_29192, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5J.class, 25049)), (long)l) * ( /* dynamic constant */ (float)Constants.cf("c", MethodHandles.lookup(), "cf", 5J.class, 285));
        float f2 = (float)n / ( /* dynamic constant */ (float)Constants.cf("c", MethodHandles.lookup(), "cf", 5J.class, 286));
        CallSite callSite = 5J.c("\u00fc", (float)(((float)n / ( /* dynamic constant */ (float)Constants.cf("c", MethodHandles.lookup(), "cf", 5J.class, 287)) * ( /* dynamic constant */ (float)Constants.cf("c", MethodHandles.lookup(), "cf", 5J.class, 288)) + ( /* dynamic constant */ (float)Constants.cf("c", MethodHandles.lookup(), "cf", 5J.class, 289))) / ( /* dynamic constant */ (float)Constants.cf("c", MethodHandles.lookup(), "cf", 5J.class, 290))), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5J.class, 25050)), (long)l);
        double d2 = (double)5J.c("P", (Object)class_23382, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5J.class, 25051)), (long)l) + 5J.c("\u00fc", (double)((double)var12_9), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5J.class, 25052)), (long)l) * (double)f2;
        double d3 = (double)5J.c("P", (Object)class_23382, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5J.class, 25053)), (long)l) - 5J.c("\u00fc", (double)((double)var12_9), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5J.class, 25054)), (long)l) * (double)f2;
        String[] stringArray = 0U.0();
        double d4 = (double)5J.c("P", (Object)class_23382, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5J.class, 25055)), (long)l) + 5J.c("\u00fc", (double)((double)var12_9), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5J.class, 25056)), (long)l) * (double)f2;
        double d5 = (double)5J.c("P", (Object)class_23382, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5J.class, 25057)), (long)l) - 5J.c("\u00fc", (double)((double)var12_9), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5J.class, 25058)), (long)l) * (double)f2;
        double d6 = (double)(5J.c("P", (Object)class_23382, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5J.class, 25059)), (long)l) + 5J.c("P", (Object)class_29192, (int)3, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5J.class, 25060)), (long)l) - 2);
        double d7 = (double)(5J.c("P", (Object)class_23382, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5J.class, 25061)), (long)l) + 5J.c("P", (Object)class_29192, (int)3, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5J.class, 25062)), (long)l) - 2);
        reference var27_19 = 5J.c("P", (Object)class_23382, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5J.class, 25063)), (long)l) - 5J.c("\u00fc", (float)f2, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5J.class, 25064)), (long)l) - callSite;
        reference var28_20 = 5J.c("P", (Object)class_23382, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5J.class, 25065)), (long)l) - 2 - callSite;
        reference var29_21 = 5J.c("P", (Object)class_23382, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5J.class, 25066)), (long)l) - 5J.c("\u00fc", (float)f2, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5J.class, 25067)), (long)l) - callSite;
        int n2 = 2 * (5J.c("\u00fc", (float)f2, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5J.class, 25068)), (long)l) + callSite);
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
                    if (stringArray != null) continue block3;
                    try {
                        if (( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5J.class, 25069)) <= l) continue;
                        if (v0 <= 5J.c("P", (Object)class_6382, (Object)5J.c("o", (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5J.class, 25070)), (long)l), (int)var32_25, (int)var33_26, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5J.class, 25071)), (long)l)) {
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
                            objectArray2[5] = l2;
                            objectArray2[4] = d3;
                            objectArray2[3] = d2;
                            objectArray2[2] = n;
                            objectArray2[1] = class_29192;
                            objectArray2[0] = class_6382;
                            return 5J.c("P", (Object)this, (Object)objectArray2, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5J.class, 25072)), (long)l);
                        }
                    }
                    catch (2Q q) {
                        throw 5J.a(q);
                    }
                    ++var33_26;
                    if (stringArray == null) continue;
                }
                if (l > ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5J.class, 25073))) break block2;
                ++var32_25;
                if (stringArray == null) continue block2;
            }
            break;
        }
        return new ArrayList();
    }

    /*
     * Unable to fully structure code
     * Could not resolve type clashes
     */
    @Override
    private ArrayList 5(Object[] var1_1) {
        block73: {
            var24_2 = (class_638)var1_1[0];
            var2_3 = (Integer)var1_1[11];
            var22_4 = (Integer)var1_1[14];
            var6_5 = (Integer)var1_1[12];
            var23_6 = (Integer)var1_1[10];
            var5_7 = (Integer)var1_1[13];
            var11_8 = (Long)var1_1[5];
            var3_9 = ((Float)var1_1[15]).floatValue();
            var21_10 = (class_2919)var1_1[1];
            var4_11 = (Integer)var1_1[2];
            v0 = var11_8 = 5J.b ^ var11_8;
            var25_12 = (v0 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5J.class, 25074))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5J.class, 25075));
            var27_13 = (v0 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5J.class, 25076))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5J.class, 25077));
            var30_14 = new BitSet(var5_7 * var22_4 * var5_7);
            var31_15 = new class_2338.class_2339();
            var32_16 = new double[var4_11 * 4];
            var33_17 = new ArrayList<E>();
            v1 = new Object[2];
            v1[1] = var25_12;
            v1[0] = 0L;
            var34_18 = (int)5J.c("P", (Object)this, (Object)v1, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5J.class, 25078)), (long)var11_8);
            var29_20 = 0U.0();
            block48: for (var35_19 = 0; var35_19 < var4_11; ++var35_19) {
                var44_25 = (float)var35_19 / (float)var4_11;
                var36_21 = 5J.c("\u00fc", (double)var44_25, (double)((Double)var1_1[3]), (double)((Double)var1_1[4]), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5J.class, 25079)), (long)var11_8);
                var38_22 /* !! */  = 5J.c("\u00fc", (double)var44_25, (double)((Double)var1_1[8]), (double)((Double)var1_1[9]), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5J.class, 25080)), (long)var11_8);
                var40_23 /* !! */  = 5J.c("\u00fc", (double)var44_25, (double)((Double)var1_1[6]), (double)((Double)var1_1[7]), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5J.class, 25081)), (long)var11_8);
                var42_24 /* !! */  = 5J.c("P", (Object)var21_10, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5J.class, 25082)), (long)var11_8) * (double)var4_11 / ( /* dynamic constant */ (double)Constants.cd("c", MethodHandles.lookup(), "cd", 5J.class, 1931));
                var45_28 = ((double)(5J.c("\u00fc", (double)(( /* dynamic constant */ (float)Constants.cf("c", MethodHandles.lookup(), "cf", 5J.class, 291)) * var44_25), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5J.class, 25083)), (long)var11_8) + ( /* dynamic constant */ (float)Constants.cf("c", MethodHandles.lookup(), "cf", 5J.class, 292))) * var42_24 /* !! */  + ( /* dynamic constant */ (double)Constants.cd("c", MethodHandles.lookup(), "cd", 5J.class, 1932))) / ( /* dynamic constant */ (double)Constants.cd("c", MethodHandles.lookup(), "cd", 5J.class, 1933));
                try {
                    v2 = var32_16;
                    v3 = var35_19 * 4;
                    v4 = var36_21;
                    if (( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5J.class, 25084)) < var11_8) ** GOTO lbl47
                    v2[v3] = (double)v4;
                    while (true) lbl-1000:
                    // 2 sources

                    {
                        v2 = var32_16;
                        v5 = var35_19;
                        v6 = 4;
                        if (var29_20 != null) ** GOTO lbl156
                        v3 = v5 * v6 + 1;
                        v4 = var38_22 /* !! */ ;
lbl47:
                        // 2 sources

                        v2[v3] = (double)v4;
                        var32_16[var35_19 * 4 + 2] = (double)var40_23 /* !! */ ;
                        var32_16[var35_19 * 4 + 3] = var45_28;
                        if (var29_20 == null) continue block48;
                        break;
                    }
                }
                catch (2Q v7) {
                    throw 5J.a(v7);
                }
                {
                    ** while (( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5J.class, 25085)) < var11_8)
                }
lbl54:
                // 1 sources

                break;
            }
            for (var35_19 = 0; var35_19 < var4_11 - 1; ++var35_19) {
                block69: {
                    block68: {
                        try {
                            try {
                                try {
                                    block86: {
                                        v2 = var32_16;
                                        v8 = var35_19;
                                        if (( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5J.class, 25086)) < var11_8) break block86;
                                        v6 = 4;
                                        if (var29_20 != null) ** GOTO lbl156
                                        v8 = v8 * v6 + 3;
                                    }
                                    v9 = (cfr_temp_0 = v2[v8] - ( /* dynamic constant */ (double)Constants.cd("c", MethodHandles.lookup(), "cd", 5J.class, 1934))) == 0.0 ? 0 : (cfr_temp_0 < 0.0 ? -1 : 1);
                                    if (var29_20 != null) break block68;
                                }
                                catch (2Q v10) {
                                    throw 5J.a(v10);
                                }
                                if (v9 <= 0) break block69;
                            }
                            catch (2Q v11) {
                                throw 5J.a(v11);
                            }
                            v9 = var35_19 + 1;
                        }
                        catch (2Q v12) {
                            throw 5J.a(v12);
                        }
                    }
                    var44_26 = v9;
                    while (var44_26 < var4_11) {
                        block88: {
                            block89: {
                                block71: {
                                    block70: {
                                        try {
                                            try {
                                                try {
                                                    block87: {
                                                        v2 = var32_16;
                                                        v13 = (int)(var44_26 * 4 + 3);
                                                        v14 = var29_20;
                                                        if (var11_8 >= ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5J.class, 25087))) break block87;
                                                        if (v14 != null) ** GOTO lbl157
                                                        v14 = var29_20;
                                                    }
                                                    if (v14 != null) break block70;
                                                }
                                                catch (2Q v15) {
                                                    throw 5J.a(v15);
                                                }
                                                if (v2[v13] <= ( /* dynamic constant */ (double)Constants.cd("c", MethodHandles.lookup(), "cd", 5J.class, 1935))) break block71;
                                            }
                                            catch (2Q v16) {
                                                throw 5J.a(v16);
                                            }
                                            v17 = var32_16;
                                            v18 = var35_19 * 4;
                                        }
                                        catch (2Q v19) {
                                            throw 5J.a(v19);
                                        }
                                    }
                                    var36_21 = v17[v18] - var32_16[var44_26 * 4];
                                    v20 = var29_20;
                                    if (( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5J.class, 25088)) < var11_8) break block88;
                                    var38_22 /* !! */  = (CallSite)(var32_16[var35_19 * 4 + 1] - var32_16[var44_26 * 4 + true]);
                                    if (v20 == null) {
                                        var40_23 /* !! */  = (CallSite)(var32_16[var35_19 * 4 + 2] - var32_16[var44_26 * 4 + 2]);
                                        var42_24 /* !! */  = (reference)(var32_16[var35_19 * 4 + 3] - var32_16[var44_26 * 4 + 3]);
                                        try {
                                            block72: {
                                                try {
                                                    try {
                                                        v21 /* !! */  = var42_24 /* !! */  * var42_24 /* !! */ ;
                                                        v22 /* !! */  = var36_21 * var36_21 + var38_22 /* !! */  * var38_22 /* !! */  + var40_23 /* !! */  * var40_23 /* !! */ ;
                                                        if (var11_8 < ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5J.class, 25089))) {
                                                            if (!(v21 /* !! */  > v22 /* !! */ )) break block71;
                                                            v21 /* !! */  = var42_24 /* !! */ ;
                                                            v22 /* !! */  =  /* dynamic constant */ (reference)(reference)Constants.cd("c", MethodHandles.lookup(), "cd", 5J.class, 1936);
                                                        }
                                                        if (!(v21 /* !! */  > v22 /* !! */ )) break block72;
                                                    }
                                                    catch (2Q v23) {
                                                        throw 5J.a(v23);
                                                    }
                                                    var32_16[var44_26 * 4 + 3] =  /* dynamic constant */ (double)Constants.cd("c", MethodHandles.lookup(), "cd", 5J.class, 1937);
                                                    if (var29_20 == null) break block71;
                                                }
                                                catch (2Q v24) {
                                                    throw 5J.a(v24);
                                                }
                                            }
                                            var32_16[var35_19 * 4 + 3] =  /* dynamic constant */ (double)Constants.cd("c", MethodHandles.lookup(), "cd", 5J.class, 1938);
                                        }
                                        catch (2Q v25) {
                                            throw 5J.a(v25);
                                        }
                                    }
                                    break block89;
                                }
                                ++var44_26;
                            }
                            v20 = var29_20;
                        }
                        if (v20 == null) continue;
                    }
                }
                if (var11_8 < ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5J.class, 25090))) {
                    if (var29_20 == null) continue;
                }
                break block73;
            }
            if (var11_8 < ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5J.class, 25091))) {
                var35_19 = 0;
            }
        }
        while (var35_19 < var4_11) {
            block74: {
                block75: {
                    v2 = var32_16;
                    v5 = var35_19 * 4;
                    v6 = 3;
lbl156:
                    // 3 sources

                    v13 = v5 + v6;
lbl157:
                    // 2 sources

                    v26 = v2[v13];
                    block53: while (true) {
                        var44_27 = v26;
                        try {
                            v27 = var29_20;
                            if (( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5J.class, 25092)) < var11_8) break block74;
                            if (v27 != null) break block75;
                            v28 = var44_27;
                            v29 =  /* dynamic constant */ (double)Constants.cd("c", MethodHandles.lookup(), "cd", 5J.class, 1939);
                        }
                        catch (2Q v30) {
                            throw 5J.a(v30);
                        }
                        block54: while (!(v28 < v29)) {
                            var46_32 = var32_16[var35_19 * 4];
                            var48_33 = var32_16[var35_19 * 4 + 1];
                            var50_34 = var32_16[var35_19 * 4 + 2];
                            var52_35 = 5J.c("\u00fc", (int)5J.c("\u00fc", (double)(var46_32 - var44_27), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5J.class, 25093)), (long)var11_8), (int)var23_6, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5J.class, 25094)), (long)var11_8);
                            var53_36 = 5J.c("\u00fc", (int)5J.c("\u00fc", (double)(var48_33 - var44_27), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5J.class, 25095)), (long)var11_8), (int)var2_3, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5J.class, 25096)), (long)var11_8);
                            var54_37 = 5J.c("\u00fc", (int)5J.c("\u00fc", (double)(var50_34 - var44_27), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5J.class, 25097)), (long)var11_8), (int)var6_5, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5J.class, 25098)), (long)var11_8);
                            var55_38 = 5J.c("\u00fc", (int)5J.c("\u00fc", (double)(var46_32 + var44_27), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5J.class, 25099)), (long)var11_8), (int)var52_35, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5J.class, 25100)), (long)var11_8);
                            var56_39 = 5J.c("\u00fc", (int)5J.c("\u00fc", (double)(var48_33 + var44_27), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5J.class, 25101)), (long)var11_8), (int)var53_36, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5J.class, 25102)), (long)var11_8);
                            v31 = var50_34;
                            v32 = var44_27;
                            block55: while (true) {
                                var57_40 = 5J.c("\u00fc", (int)5J.c("\u00fc", (double)(v31 + v32), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5J.class, 25103)), (long)var11_8), (int)var54_37, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5J.class, 25104)), (long)var11_8);
                                var58_41 = var52_35;
                                while (var58_41 <= var55_38) {
                                    block76: {
                                        block77: {
                                            block78: {
                                                v28 = (double)var58_41 + ( /* dynamic constant */ (double)Constants.cd("c", MethodHandles.lookup(), "cd", 5J.class, 1940));
                                                v29 = var46_32;
                                                if (var29_20 != null) continue block54;
                                                v26 = v28 - v29;
                                                if (( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5J.class, 25105)) <= var11_8) continue block53;
                                                var59_42 = v26 / var44_27;
                                                try {
                                                    v33 = var29_20;
                                                    if (( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5J.class, 25106)) < var11_8) break block76;
                                                    if (v33 != null) break block77;
                                                    if (!(var59_42 * var59_42 < ( /* dynamic constant */ (double)Constants.cd("c", MethodHandles.lookup(), "cd", 5J.class, 1941)))) break block78;
                                                }
                                                catch (2Q v34) {
                                                    throw 5J.a(v34);
                                                }
                                                var61_43 = var53_36;
                                                while (var61_43 <= var56_39) {
                                                    block79: {
                                                        block80: {
                                                            block91: {
                                                                block90: {
                                                                    var62_44 = ((double)var61_43 + ( /* dynamic constant */ (double)Constants.cd("c", MethodHandles.lookup(), "cd", 5J.class, 1942)) - var48_33) / var44_27;
                                                                    try {
                                                                        v35 = var29_20;
                                                                        if (( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5J.class, 25107)) < var11_8) break block79;
                                                                        if (v35 != null) break block80;
                                                                        v28 = var59_42 * var59_42;
                                                                        v29 = var62_44 * var62_44;
                                                                    }
                                                                    catch (2Q v36) {
                                                                        throw 5J.a(v36);
                                                                    }
                                                                    if (var29_20 != null || ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5J.class, 25108)) <= var11_8) continue block54;
                                                                    cfr_temp_1 = v28 + v29 - ( /* dynamic constant */ (double)Constants.cd("c", MethodHandles.lookup(), "cd", 5J.class, 1943));
                                                                    v37 = cfr_temp_1 == 0.0 ? 0 : (cfr_temp_1 < 0.0 ? -1 : 1);
                                                                    if (( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5J.class, 25109)) <= var11_8) break block90;
                                                                    if (v37 >= 0) break block91;
                                                                    v37 = var64_29 = (double)var54_37;
                                                                }
                                                                while (var64_29 <= var57_40) {
                                                                    block83: {
                                                                        block81: {
                                                                            block82: {
                                                                                block85: {
                                                                                    block84: {
                                                                                        block92: {
                                                                                            var65_30 = ((double)var64_29 + ( /* dynamic constant */ (double)Constants.cd("c", MethodHandles.lookup(), "cd", 5J.class, 1944)) - var50_34) / var44_27;
                                                                                            try {
                                                                                                if (var29_20 != null) break block81;
                                                                                                v28 = var59_42 * var59_42;
                                                                                                v29 = var62_44;
                                                                                                if (var29_20 != null) continue block54;
                                                                                            }
                                                                                            catch (2Q v38) {
                                                                                                throw 5J.a(v38);
                                                                                            }
                                                                                            if (var11_8 > ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5J.class, 25110))) continue block55;
                                                                                            cfr_temp_2 = v28 + v29 * var62_44 + var65_30 * var65_30 - ( /* dynamic constant */ (double)Constants.cd("c", MethodHandles.lookup(), "cd", 5J.class, 1945));
                                                                                            v39 /* !! */  = cfr_temp_2 == 0.0 ? 0 : (cfr_temp_2 < 0.0 ? -1 : 1);
                                                                                            if (var11_8 >= ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5J.class, 25111))) break block92;
                                                                                            if (v39 /* !! */  >= 0) break block82;
                                                                                            v39 /* !! */  = (double)(var58_41 - var23_6 + (var61_43 - var2_3) * var5_7 + (var64_29 - var6_5) * var5_7 * var22_4);
                                                                                        }
                                                                                        var67_31 = v39 /* !! */ ;
                                                                                        try {
                                                                                            try {
                                                                                                try {
                                                                                                    try {
                                                                                                        try {
                                                                                                            try {
                                                                                                                if (var29_20 != null) break block81;
                                                                                                                if (5J.c("P", (Object)var30_14, (int)var67_31, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5J.class, 25112)), (long)var11_8) != false) break block82;
                                                                                                            }
                                                                                                            catch (2Q v40) {
                                                                                                                throw 5J.a(v40);
                                                                                                            }
                                                                                                            5J.c("P", (Object)var30_14, (int)var67_31, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5J.class, 25113)), (long)var11_8);
                                                                                                            v41 = var29_20;
                                                                                                            if (( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5J.class, 25114)) < var11_8) break block83;
                                                                                                            if (v41 != null) break block81;
                                                                                                        }
                                                                                                        catch (2Q v42) {
                                                                                                            throw 5J.a(v42);
                                                                                                        }
                                                                                                        5J.c("P", (Object)var31_15, (int)var58_41, (int)var61_43, (int)var64_29, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5J.class, 25115)), (long)var11_8);
                                                                                                        if (var61_43 < 5J.a("g", (int)( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 5J.class, 2782)), (long)(( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5J.class, 25116)) ^ var11_8))) break block82;
                                                                                                    }
                                                                                                    catch (2Q v43) {
                                                                                                        throw 5J.a(v43);
                                                                                                    }
                                                                                                    v44 = var61_43;
                                                                                                    if (var11_8 > ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5J.class, 25117)) || var29_20 != null) break block84;
                                                                                                }
                                                                                                catch (2Q v45) {
                                                                                                    throw 5J.a(v45);
                                                                                                }
                                                                                                if (v44 >= var34_18) break block82;
                                                                                            }
                                                                                            catch (2Q v46) {
                                                                                                throw 5J.a(v46);
                                                                                            }
                                                                                            v44 = 5J.c("P", (Object)5J.c("P", (Object)var24_2, (Object)var31_15, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5J.class, 25118)), (long)var11_8), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5J.class, 25119)), (long)var11_8);
                                                                                        }
                                                                                        catch (2Q v47) {
                                                                                            throw 5J.a(v47);
                                                                                        }
                                                                                    }
                                                                                    try {
                                                                                        try {
                                                                                            v48 = var29_20;
                                                                                            if (( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5J.class, 25120)) >= var11_8) {
                                                                                                if (v48 != null) break block85;
                                                                                                if (v44 == false) break block82;
                                                                                            }
                                                                                            ** GOTO lbl298
                                                                                        }
                                                                                        catch (2Q v49) {
                                                                                            throw 5J.a(v49);
                                                                                        }
                                                                                        v50 = new Object[5];
                                                                                        v50[4] = var21_10;
                                                                                        v50[3] = Float.valueOf(var3_9);
                                                                                        v50[2] = var31_15;
                                                                                        v50[1] = var24_2;
                                                                                        v50[0] = var27_13;
                                                                                        v44 = 5J.c("P", (Object)this, (Object)v50, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5J.class, 25121)), (long)var11_8);
                                                                                    }
                                                                                    catch (2Q v51) {
                                                                                        throw 5J.a(v51);
                                                                                    }
                                                                                }
                                                                                try {
                                                                                    try {
                                                                                        v48 = var29_20;
lbl298:
                                                                                        // 2 sources

                                                                                        if (v48 != null || v44 == false) break block82;
                                                                                    }
                                                                                    catch (2Q v52) {
                                                                                        throw 5J.a(v52);
                                                                                    }
                                                                                    v44 = 5J.c("P", var33_17, (Object)new class_243((double)var58_41, (double)var61_43, var64_29), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5J.class, 25122)), (long)var11_8);
                                                                                }
                                                                                catch (2Q v53) {
                                                                                    throw 5J.a(v53);
                                                                                }
                                                                            }
                                                                            ++var64_29;
                                                                        }
                                                                        v41 = var29_20;
                                                                    }
                                                                    if (v41 == null) continue;
                                                                }
                                                            }
                                                            if (var11_8 >= ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5J.class, 25123))) break block53;
                                                            ++var61_43;
                                                        }
                                                        v35 = var29_20;
                                                    }
                                                    if (v35 == null) continue;
                                                }
                                            }
                                            if (( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5J.class, 25124)) < var11_8) break block53;
                                            ++var58_41;
                                        }
                                        v33 = var29_20;
                                    }
                                    if (v33 == null) continue;
                                }
                                break block53;
                                break;
                            }
                        }
                        break;
                    }
                    ++var35_19;
                }
                v27 = var29_20;
            }
            if (v27 == null) continue;
        }
        return var33_17;
    }

    private boolean 8(Object[] objectArray) {
        Object object;
        block25: {
            String[] stringArray;
            float f;
            long l;
            block22: {
                float f2;
                block19: {
                    block20: {
                        float f3;
                        block21: {
                            l = (Long)objectArray[0];
                            f = ((Float)objectArray[3]).floatValue();
                            l = b ^ l;
                            stringArray = 0U.0();
                            try {
                                try {
                                    try {
                                        try {
                                            float f4 = f - ( /* dynamic constant */ (float)Constants.cf("c", MethodHandles.lookup(), "cf", 5J.class, 293));
                                            f2 = f4 == 0.0f ? 0 : (f4 > 0.0f ? 1 : -1);
                                            if (stringArray != null) break block19;
                                            if (f2 == false) break block20;
                                        }
                                        catch (2Q q) {
                                            throw 5J.a(q);
                                        }
                                        f3 = f;
                                        if (( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5J.class, 25125)) <= l || stringArray != null) break block21;
                                    }
                                    catch (2Q q) {
                                        throw 5J.a(q);
                                    }
                                    if (f3 == ( /* dynamic constant */ (float)Constants.cf("c", MethodHandles.lookup(), "cf", 5J.class, 294))) break block22;
                                }
                                catch (2Q q) {
                                    throw 5J.a(q);
                                }
                                f3 = (float)5J.c("P", (Object)((class_2919)objectArray[4]), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5J.class, 25126)), (long)l);
                            }
                            catch (2Q q) {
                                throw 5J.a(q);
                            }
                        }
                        try {
                            float f5 = f3 - f;
                            f2 = f5 == 0.0f ? 0 : (f5 > 0.0f ? 1 : -1);
                            if (stringArray != null) break block19;
                            if (f2 < 0) break block22;
                        }
                        catch (2Q q) {
                            throw 5J.a(q);
                        }
                    }
                    f2 = 1.0f;
                }
                return (boolean)f2;
            }
            CallSite callSite = 5J.c("\u00fc", (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5J.class, 25127)), (long)l);
            int n = ((CallSite)callSite).length;
            int n2 = 0;
            while (n2 < n) {
                String[] stringArray2;
                block23: {
                    block24: {
                        block26: {
                            float f6;
                            block27: {
                                CallSite callSite2 = callSite[n2];
                                try {
                                    try {
                                        try {
                                            try {
                                                stringArray2 = stringArray;
                                                if (l > ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5J.class, 25128))) break block23;
                                                if (stringArray2 != null) break block24;
                                                object = 5J.c("P", (Object)5J.c("P", (Object)((class_638)objectArray[1]), (Object)5J.c("P", (Object)((class_2338)objectArray[2]), (Object)5J.c("P", (Object)callSite2, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5J.class, 25129)), (long)l), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5J.class, 25130)), (long)l), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5J.class, 25131)), (long)l), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5J.class, 25132)), (long)l);
                                                if (stringArray != null) break block25;
                                            }
                                            catch (2Q q) {
                                                throw 5J.a(q);
                                            }
                                            if (object) break block26;
                                        }
                                        catch (2Q q) {
                                            throw 5J.a(q);
                                        }
                                        float f7 = f - ( /* dynamic constant */ (float)Constants.cf("c", MethodHandles.lookup(), "cf", 5J.class, 295));
                                        f6 = f7 == 0.0f ? 0 : (f7 > 0.0f ? 1 : -1);
                                        if (stringArray != null) break block27;
                                    }
                                    catch (2Q q) {
                                        throw 5J.a(q);
                                    }
                                    if (f6 == false) break block26;
                                }
                                catch (2Q q) {
                                    throw 5J.a(q);
                                }
                                f6 = 0.0f;
                            }
                            return (boolean)f6;
                        }
                        ++n2;
                    }
                    stringArray2 = stringArray;
                }
                if (stringArray2 == null) continue;
            }
            object = true;
        }
        return object;
    }

    private ArrayList 3(Object[] objectArray) {
        long l;
        class_2338 class_23382 = (class_2338)objectArray[4];
        int n = (Integer)objectArray[2];
        Object object = (Integer)objectArray[5];
        class_2919 class_29192 = (class_2919)objectArray[3];
        int n2 = (Integer)objectArray[6];
        class_638 class_6382 = (class_638)objectArray[0];
        int n3 = (Integer)objectArray[1];
        long l2 = l = ((long)n3 << 32 | (long)n << 48 >>> 32 | (long)n2 << 48 >>> 48) ^ b;
        long l3 = (l2 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5J.class, 25133))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5J.class, 25134));
        long l4 = (l2 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5J.class, 25135))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5J.class, 25136));
        ArrayList arrayList = new ArrayList();
        CallSite callSite = 5J.c("P", (Object)class_29192, (int)(object + 1), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5J.class, 25137)), (long)l);
        String[] stringArray = 0U.0();
        int n4 = 0;
        block8: while (n4 < callSite) {
            object = 5J.c("\u00fc", (int)n4, (int)5J.a("g", (int)( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 5J.class, 2783)), (long)(( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5J.class, 25138)) ^ l)), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5J.class, 25139)), (long)l);
            do {
                String[] stringArray2 = stringArray;
                Object[] objectArray2 = new Object[3];
                objectArray2[2] = object;
                objectArray2[1] = class_29192;
                objectArray2[0] = l4;
                reference var19_16 = 5J.c("P", (Object)this, (Object)objectArray2, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5J.class, 25140)), (long)l) + 5J.c("P", (Object)class_23382, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5J.class, 25141)), (long)l);
                Object[] objectArray3 = new Object[3];
                objectArray3[2] = object;
                objectArray3[1] = class_29192;
                objectArray3[0] = l4;
                reference var20_17 = 5J.c("P", (Object)this, (Object)objectArray3, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5J.class, 25142)), (long)l) + 5J.c("P", (Object)class_23382, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5J.class, 25143)), (long)l);
                Object[] objectArray4 = new Object[3];
                objectArray4[2] = object;
                objectArray4[1] = class_29192;
                objectArray4[0] = l4;
                reference var21_18 = 5J.c("P", (Object)this, (Object)objectArray4, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5J.class, 25144)), (long)l) + 5J.c("P", (Object)class_23382, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5J.class, 25145)), (long)l);
                if (n2 >= 0) {
                    block11: {
                        block12: {
                            try {
                                CallSite callSite2;
                                try {
                                    try {
                                        try {
                                            if (stringArray2 != null) break block11;
                                            if (5J.c("P", (Object)5J.c("P", (Object)class_6382, (Object)new class_2338((int)var19_16, (int)var20_17, (int)var21_18), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5J.class, 25146)), (long)l), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5J.class, 25147)), (long)l) == false) break block12;
                                        }
                                        catch (2Q q) {
                                            throw 5J.a(q);
                                        }
                                        Object[] objectArray5 = new Object[5];
                                        objectArray5[4] = class_29192;
                                        objectArray5[3] = Float.valueOf( /* dynamic constant */ (float)Constants.cf("c", MethodHandles.lookup(), "cf", 5J.class, 296));
                                        objectArray5[2] = new class_2338((int)var19_16, (int)var20_17, (int)var21_18);
                                        objectArray5[1] = class_6382;
                                        objectArray5[0] = l3;
                                        callSite2 = 5J.c("P", (Object)this, (Object)objectArray5, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5J.class, 25148)), (long)l);
                                        if (stringArray != null) break block12;
                                    }
                                    catch (2Q q) {
                                        throw 5J.a(q);
                                    }
                                    if (callSite2 == false) break block12;
                                }
                                catch (2Q q) {
                                    throw 5J.a(q);
                                }
                                callSite2 = 5J.c("P", arrayList, (Object)new class_243((double)var19_16, (double)var20_17, (double)var21_18), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5J.class, 25149)), (long)l);
                            }
                            catch (2Q q) {
                                throw 5J.a(q);
                            }
                        }
                        ++n4;
                    }
                    stringArray2 = stringArray;
                }
                if (stringArray2 == null) continue block8;
            } while (n2 <= 0);
        }
        return arrayList;
    }

    private int 9(Object[] objectArray) {
        long l = (Long)objectArray[0];
        class_2919 class_29192 = (class_2919)objectArray[1];
        int n = (Integer)objectArray[2];
        l = b ^ l;
        return (int)5J.c("\u00fc", (float)((5J.c("P", (Object)class_29192, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5J.class, 25150)), (long)l) - 5J.c("P", (Object)class_29192, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5J.class, 25151)), (long)l)) * (float)n), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5J.class, 25152)), (long)l);
    }

    private Stream 8(long l, class_5321 class_53212) {
        long l2 = ((l = b ^ l) ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5J.class, 25153))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5J.class, 25154));
        Object[] objectArray = new Object[2];
        objectArray[1] = class_53212;
        objectArray[0] = l2;
        return 5J.c("P", (Object)5J.c("P", (Object)this, (Object)objectArray, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5J.class, 25155)), (long)l), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5J.class, 25156)), (long)l);
    }

    private static void 8(long l, class_638 class_6382, Set set, class_1923 class_19232) {
        CallSite callSite;
        String[] stringArray;
        int n;
        int n2;
        int n3;
        block3: {
            CallSite callSite2;
            block4: {
                long l2 = ((l = b ^ l) ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5J.class, 25157))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5J.class, 25158));
                n3 = (int)(l2 >>> 32);
                n2 = (int)(l2 << 32 >>> 56);
                n = (int)(l2 << 40 >>> 40);
                stringArray = 0U.0();
                callSite2 = 5J.c("P", (Object)class_6382, (int)5J.c("\u00cc", (Object)class_19232, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5J.class, 25159)), (long)l), (int)5J.c("\u00cc", (Object)class_19232, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5J.class, 25160)), (long)l), (Object)5J.c("o", (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5J.class, 25161)), (long)l), (boolean)false, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5J.class, 25162)), (long)l);
                try {
                    callSite = callSite2;
                    if (stringArray != null) break block3;
                    if (callSite != null) break block4;
                }
                catch (2Q q) {
                    throw 5J.a(q);
                }
                return;
            }
            callSite = callSite2;
        }
        for (CallSite callSite3 : 5J.c("P", (Object)callSite, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5J.class, 25163)), (long)l)) {
            5J.c("P", (Object)5J.c("P", (Object)callSite3, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5J.class, 25164)), (long)l), arg_0 -> 5J.4(n3, (byte)n2, set, n, arg_0), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5J.class, 25165)), (long)l);
            if (stringArray == null) continue;
        }
    }

    private static void 4(int n, byte by, Set set, int n2, class_6880 class_68802) {
        long l = ((long)n << 32 | (long)by << 56 >>> 32 | (long)n2 << 40 >>> 40) ^ b;
        5J.c("P", (Object)set, (Object)((class_5321)5J.c("P", (Object)5J.c("P", (Object)class_68802, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5J.class, 25166)), (long)l), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5J.class, 25167)), (long)l)), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5J.class, 25168)), (long)l);
    }

    /*
     * Unable to fully structure code
     */
    static {
        block12: {
            block11: {
                block10: {
                    a.init(5J.class, 38);
                    5J.b = dev.krypton.d.a(8247636344439425655L, -9184054697080259806L, MethodHandles.lookup().lookupClass()).a(40010612818759L);
                    var16 = 5J.b ^ 78446973156701L;
                    var18_1 = (var16 ^ 2308723778156097312L) & -7034141582165158914L;
                    5J.j = new Object[233];
                    5J.k = new String[233];
                    5J.b();
                    5J.e = new HashMap<K, V>(13);
                    var5_2 = Cipher.getInstance("DES/CBC/NoPadding");
                    v0 = SecretKeyFactory.getInstance("DES");
                    v1 = new byte[8];
                    v2 = v1;
                    v1[0] = (byte)(var16 >>> 56);
                    for (var6_3 = 1; var6_3 < 8; ++var6_3) {
                        v2 = v2;
                        v2[var6_3] = (byte)(var16 << var6_3 * 8 >>> 56);
                    }
                    var5_2.init(2, (Key)v0.generateSecret(new DESKeySpec(v2)), new IvParameterSpec(new byte[8]));
                    var11_4 = new long[13];
                    var8_5 = 0;
                    var9_6 = "\u00e6\u001fD\u00ec$\u0010W]\u0006\u00a1\u0094\u00cb\u00eeN>\u00816\u00b8\u00db\u00c5X\u0002\u00cd\t\u00c2D\u00008%\u000f@\u00a4v\u00dd\u00d9\u00eb}\f\u0094P\b.+\u00d23a\u00db\u00e3^\b\u00cbo\u0003\"\\\u00fd;}\u00d0Z!\u001c\u00c8\u00c3\u0017\u00a7\u0005qB\u001b\u00d0\u00b5\u0082\u00e9\u0093\u00ed\u00bb\u0099@\u00f4^w\u00d9y\u0090\u0098\u0018.";
                    var10_7 = "\u00e6\u001fD\u00ec$\u0010W]\u0006\u00a1\u0094\u00cb\u00eeN>\u00816\u00b8\u00db\u00c5X\u0002\u00cd\t\u00c2D\u00008%\u000f@\u00a4v\u00dd\u00d9\u00eb}\f\u0094P\b.+\u00d23a\u00db\u00e3^\b\u00cbo\u0003\"\\\u00fd;}\u00d0Z!\u001c\u00c8\u00c3\u0017\u00a7\u0005qB\u001b\u00d0\u00b5\u0082\u00e9\u0093\u00ed\u00bb\u0099@\u00f4^w\u00d9y\u0090\u0098\u0018.".length();
                    var7_8 = 0;
                    while (true) {
                        var12_9 = var9_6.substring(var7_8, var7_8 += 8).getBytes("ISO-8859-1");
                        v3 = var11_4;
                        v4 = var8_5++;
                        v5 = ((long)var12_9[0] & 255L) << 56 | ((long)var12_9[1] & 255L) << 48 | ((long)var12_9[2] & 255L) << 40 | ((long)var12_9[3] & 255L) << 32 | ((long)var12_9[4] & 255L) << 24 | ((long)var12_9[5] & 255L) << 16 | ((long)var12_9[6] & 255L) << 8 | (long)var12_9[7] & 255L;
                        v6 = -1;
                        break block10;
                        break;
                    }
lbl32:
                    // 1 sources

                    while (true) {
                        v3[v4] = v7;
                        if (var7_8 < var10_7) ** continue;
                        var9_6 = "\u0011B\u0080/\u00d2\u008d\u00c0\u0017\u00fd\u00b6~\u007f\u00de'\u00de^";
                        var10_7 = "\u0011B\u0080/\u00d2\u008d\u00c0\u0017\u00fd\u00b6~\u007f\u00de'\u00de^".length();
                        var7_8 = 0;
                        while (true) {
                            var12_9 = var9_6.substring(var7_8, var7_8 += 8).getBytes("ISO-8859-1");
                            v3 = var11_4;
                            v4 = var8_5++;
                            v5 = ((long)var12_9[0] & 255L) << 56 | ((long)var12_9[1] & 255L) << 48 | ((long)var12_9[2] & 255L) << 40 | ((long)var12_9[3] & 255L) << 32 | ((long)var12_9[4] & 255L) << 24 | ((long)var12_9[5] & 255L) << 16 | ((long)var12_9[6] & 255L) << 8 | (long)var12_9[7] & 255L;
                            v6 = 0;
                            break block10;
                            break;
                        }
                        break;
                    }
lbl45:
                    // 1 sources

                    while (true) {
                        v3[v4] = v7;
                        if (var7_8 < var10_7) ** continue;
                        break block11;
                        break;
                    }
                }
                var13_10 = v5;
                var15_11 = var5_2.doFinal(new byte[]{(byte)(var13_10 >>> 56), (byte)(var13_10 >>> 48), (byte)(var13_10 >>> 40), (byte)(var13_10 >>> 32), (byte)(var13_10 >>> 24), (byte)(var13_10 >>> 16), (byte)(var13_10 >>> 8), (byte)var13_10});
                v7 = ((long)var15_11[0] & 255L) << 56 | ((long)var15_11[1] & 255L) << 48 | ((long)var15_11[2] & 255L) << 40 | ((long)var15_11[3] & 255L) << 32 | ((long)var15_11[4] & 255L) << 24 | ((long)var15_11[5] & 255L) << 16 | ((long)var15_11[6] & 255L) << 8 | (long)var15_11[7] & 255L;
                switch (v6) {
                    default: {
                        ** continue;
                    }
                    ** case 0:
lbl58:
                    // 1 sources

                    ** continue;
                }
            }
            5J.c = var11_4;
            5J.d = new Integer[13];
            var0_12 = Cipher.getInstance("DES/CBC/NoPadding");
            v8 = SecretKeyFactory.getInstance("DES");
            v9 = new byte[8];
            v10 = v9;
            v9[0] = (byte)(var16 >>> 56);
            for (var1_13 = 1; var1_13 < 8; ++var1_13) {
                v10 = v10;
                v10[var1_13] = (byte)(var16 << var1_13 * 8 >>> 56);
            }
            break block12;
lbl72:
            // 1 sources

            while (true) {
                continue;
                break;
            }
        }
        var0_12.init(2, (Key)v8.generateSecret(new DESKeySpec(v10)), new IvParameterSpec(new byte[8]));
        var2_14 = 4941029977643884153L;
        var4_15 = var0_12.doFinal(new byte[]{(byte)(var2_14 >>> 56), (byte)(var2_14 >>> 48), (byte)(var2_14 >>> 40), (byte)(var2_14 >>> 32), (byte)(var2_14 >>> 24), (byte)(var2_14 >>> 16), (byte)(var2_14 >>> 8), (byte)var2_14});
        ** while (true)
        5J.i = ((long)var4_15[0] & 255L) << 56 | ((long)var4_15[1] & 255L) << 48 | ((long)var4_15[2] & 255L) << 40 | ((long)var4_15[3] & 255L) << 32 | ((long)var4_15[4] & 255L) << 24 | ((long)var4_15[5] & 255L) << 16 | ((long)var4_15[6] & 255L) << 8 | (long)var4_15[7] & 255L;
        5J.9 = new 2l((int)5J.a("g", (int)5923, (long)(9192897096451028780L ^ var16)), (int)5J.a("g", (int)28528, (long)(5802309277349056380L ^ var16)), var18_1, (int)5J.a("g", (int)8534, (long)(6047225726910185812L ^ var16)));
    }

    private static 2Q a(2Q q) {
        return q;
    }

    private static int a(int n, long l) {
        int n2 = n ^ (int)(l & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5J.class, 25169))) ^ ( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 5J.class, 2784));
        if (d[n2] == null) {
            byte[] byArray;
            byte[] byArray2 = new byte[]{(byte)(l >>> 56), (byte)(l >>> 48), (byte)(l >>> 40), (byte)(l >>> 32), (byte)(l >>> 24), (byte)(l >>> 16), (byte)(l >>> 8), (byte)l};
            long l2 = c[n2];
            byte[] byArray3 = new byte[]{(byte)(l2 >>> 56), (byte)(l2 >>> 48), (byte)(l2 >>> 40), (byte)(l2 >>> 32), (byte)(l2 >>> 24), (byte)(l2 >>> 16), (byte)(l2 >>> 8), (byte)l2};
            Long l3 = Thread.currentThread().threadId();
            Object[] objectArray = (Object[])e.get(l3);
            try {
                if (objectArray == null) {
                    objectArray = new Object[]{Cipher.getInstance( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5J.class, 14419)), SecretKeyFactory.getInstance( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5J.class, 14420)), new IvParameterSpec(new byte[8])};
                    e.put(l3, objectArray);
                }
                DESKeySpec dESKeySpec = new DESKeySpec(byArray2);
                SecretKey secretKey = ((SecretKeyFactory)objectArray[1]).generateSecret(dESKeySpec);
                Cipher cipher = (Cipher)objectArray[0];
                cipher.init(2, (Key)secretKey, (IvParameterSpec)objectArray[2]);
                byArray = cipher.doFinal(byArray3);
            }
            catch (Exception exception) {
                throw new RuntimeException( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5J.class, 14421), exception);
            }
            int n3 = (byArray[4] & ( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 5J.class, 2785))) << 24 | (byArray[5] & ( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 5J.class, 2786))) << 16 | (byArray[6] & ( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 5J.class, 2787))) << 8 | byArray[7] & ( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 5J.class, 2788));
            5J.d[n2] = n3;
        }
        return d[n2];
    }

    private static int a(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, Object[] objectArray) {
        int n = (Integer)objectArray[0];
        long l = (Long)objectArray[1];
        int n2 = 5J.a(n, l);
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
            throw new RuntimeException(( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5J.class, 14422)) + ( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5J.class, 14423)) + string + ( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5J.class, 14424)) + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    private static int e(long l, long l2) {
        int n;
        int n2;
        int n3 = (int)((l ^= l2 << 48 | l2) >>> 46);
        if (k[n3] != null) {
            return n3;
        }
        Object object = j[n3];
        if (!(object instanceof String)) {
            return n3;
        }
        int n4 = 0;
        n4 = switch ((int)(l >>> 42 & 0x3FL)) {
            case 0 -> 26;
            case 1 -> 25;
            case 2 -> 57;
            case 3 -> 61;
            case 4 -> 4;
            case 5 -> 58;
            case 6 -> 5;
            case 7 -> 10;
            case 8 -> 20;
            case 9 -> 12;
            case 10 -> 53;
            case 11 -> 21;
            case 12 -> 32;
            case 13 -> 24;
            case 14 -> 13;
            case 15 -> 19;
            case 16 -> 36;
            case 17 -> 0;
            case 18 -> 35;
            case 19 -> 45;
            case 20 -> 47;
            case 21 -> 62;
            case 22 -> 56;
            case 23 -> 44;
            case 24 -> 9;
            case 25 -> 55;
            case 26 -> 54;
            case 27 -> 50;
            case 28 -> 59;
            case 29 -> 27;
            case 30 -> 8;
            case 31 -> 17;
            case 32 -> 49;
            case 33 -> 40;
            case 34 -> 46;
            case 35 -> 7;
            case 36 -> 14;
            case 37 -> 52;
            case 38 -> 51;
            case 39 -> 16;
            case 40 -> 43;
            case 41 -> 29;
            case 42 -> 22;
            case 43 -> 11;
            case 44 -> 23;
            case 45 -> 42;
            case 46 -> 28;
            case 47 -> 63;
            case 48 -> 1;
            case 49 -> 15;
            case 50 -> 39;
            case 51 -> 34;
            case 52 -> 60;
            case 53 -> 2;
            case 54 -> 48;
            case 55 -> 3;
            case 56 -> 37;
            case 57 -> 33;
            case 58 -> 41;
            case 59 -> 30;
            case 60 -> 18;
            case 61 -> 38;
            case 62 -> 31;
            default -> 6;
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
        5J.k[n3] = new String(cArray);
        return n3;
    }

    private static void b() {
        Object[] objectArray = j;
        j[0] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5J.class, 14425);
        objectArray[1] = Float.TYPE;
        5J.k[1] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5J.class, 14426);
        objectArray[2] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5J.class, 14427);
        objectArray[3] = Integer.TYPE;
        5J.k[3] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5J.class, 14428);
        objectArray[4] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5J.class, 14429);
        objectArray[5] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5J.class, 14430);
        objectArray[6] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5J.class, 14431);
        objectArray[7] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5J.class, 14432);
        objectArray[8] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5J.class, 14433);
        objectArray[9] = Double.TYPE;
        5J.k[9] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5J.class, 14434);
        objectArray[10] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5J.class, 14435);
        objectArray[11] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5J.class, 14436);
        objectArray[12] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5J.class, 14437);
        objectArray[13] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5J.class, 14438);
        objectArray[14] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5J.class, 14439);
        objectArray[15] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5J.class, 14440);
        objectArray[16] = Long.TYPE;
        5J.k[16] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5J.class, 14441);
        objectArray[17] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5J.class, 14442);
        objectArray[18] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5J.class, 14443);
        objectArray[19] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5J.class, 14444);
        objectArray[20] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5J.class, 14445);
        objectArray[21] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5J.class, 14446);
        objectArray[22] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5J.class, 14447);
        objectArray[23] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5J.class, 14448);
        objectArray[24] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5J.class, 14449);
        objectArray[25] = Boolean.TYPE;
        5J.k[25] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5J.class, 14450);
        objectArray[26] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5J.class, 14451);
        objectArray[27] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5J.class, 14452);
        objectArray[28] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5J.class, 14453);
        objectArray[29] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5J.class, 14454);
        objectArray[30] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5J.class, 14455);
        objectArray[31] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5J.class, 14456);
        objectArray[32] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5J.class, 14457);
        objectArray[33] = Void.TYPE;
        5J.k[33] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5J.class, 14458);
        objectArray[34] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5J.class, 14459);
        objectArray[35] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5J.class, 14460);
        objectArray[36] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5J.class, 14461);
        objectArray[37] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5J.class, 14462);
        objectArray[38] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5J.class, 14463);
        objectArray[39] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5J.class, 14464);
        objectArray[40] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5J.class, 14465);
        objectArray[41] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5J.class, 14466);
        objectArray[42] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5J.class, 14467);
        objectArray[43] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5J.class, 14468);
        objectArray[44] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5J.class, 14469);
        objectArray[45] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5J.class, 14470);
        objectArray[46] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5J.class, 14471);
        objectArray[47] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5J.class, 14472);
        objectArray[48] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5J.class, 14473);
        objectArray[49] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5J.class, 14474);
        objectArray[50] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5J.class, 14475);
        objectArray[51] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5J.class, 14476);
        objectArray[52] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5J.class, 14477);
        objectArray[53] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5J.class, 14478);
        objectArray[54] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5J.class, 14479);
        objectArray[55] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5J.class, 14480);
        objectArray[56] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5J.class, 14481);
        objectArray[57] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5J.class, 14482);
        objectArray[58] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5J.class, 14483);
        objectArray[59] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5J.class, 14484);
        objectArray[60] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5J.class, 14485);
        objectArray[61] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5J.class, 14486);
        objectArray[62] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5J.class, 14487);
        objectArray[63] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5J.class, 14488);
        objectArray[64] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5J.class, 14489);
        objectArray[65] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5J.class, 14490);
        objectArray[66] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5J.class, 14491);
        objectArray[67] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5J.class, 14492);
        objectArray[68] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5J.class, 14493);
        objectArray[69] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5J.class, 14494);
        objectArray[70] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5J.class, 14495);
        objectArray[71] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5J.class, 14496);
        objectArray[72] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5J.class, 14497);
        objectArray[73] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5J.class, 14498);
        objectArray[74] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5J.class, 14499);
        objectArray[75] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5J.class, 14500);
        objectArray[76] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5J.class, 14501);
        objectArray[77] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5J.class, 14502);
        objectArray[78] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5J.class, 14503);
        objectArray[79] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5J.class, 14504);
        objectArray[80] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5J.class, 14505);
        objectArray[81] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5J.class, 14506);
        objectArray[82] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5J.class, 14507);
        objectArray[83] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5J.class, 14508);
        objectArray[84] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5J.class, 14509);
        objectArray[85] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5J.class, 14510);
        objectArray[86] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5J.class, 14511);
        objectArray[87] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5J.class, 14512);
        objectArray[88] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5J.class, 14513);
        objectArray[89] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5J.class, 14514);
        objectArray[90] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5J.class, 14515);
        objectArray[91] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5J.class, 14516);
        objectArray[92] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5J.class, 14517);
        objectArray[93] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5J.class, 14518);
        objectArray[94] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5J.class, 14519);
        objectArray[95] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5J.class, 14520);
        objectArray[96] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5J.class, 14521);
        objectArray[97] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5J.class, 14522);
        objectArray[98] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5J.class, 14523);
        objectArray[99] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5J.class, 14524);
        objectArray[100] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5J.class, 14525);
        objectArray[101] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5J.class, 14526);
        objectArray[102] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5J.class, 14527);
        objectArray[103] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5J.class, 14528);
        objectArray[104] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5J.class, 14529);
        objectArray[105] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5J.class, 14530);
        objectArray[106] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5J.class, 14531);
        objectArray[107] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5J.class, 14532);
        objectArray[108] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5J.class, 14533);
        objectArray[109] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5J.class, 14534);
        objectArray[110] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5J.class, 14535);
        objectArray[111] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5J.class, 14536);
        objectArray[112] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5J.class, 14537);
        objectArray[113] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5J.class, 14538);
        objectArray[114] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5J.class, 14539);
        objectArray[115] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5J.class, 14540);
        objectArray[116] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5J.class, 14541);
        objectArray[117] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5J.class, 14542);
        objectArray[118] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5J.class, 14543);
        objectArray[119] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5J.class, 14544);
        objectArray[120] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5J.class, 14545);
        objectArray[121] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5J.class, 14546);
        objectArray[122] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5J.class, 14547);
        objectArray[123] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5J.class, 14548);
        objectArray[124] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5J.class, 14549);
        objectArray[125] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5J.class, 14550);
        objectArray[126] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5J.class, 14551);
        objectArray[127] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5J.class, 14552);
        objectArray[128] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5J.class, 14553);
        objectArray[129] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5J.class, 14554);
        objectArray[130] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5J.class, 14555);
        objectArray[131] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5J.class, 14556);
        objectArray[132] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5J.class, 14557);
        objectArray[133] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5J.class, 14558);
        objectArray[134] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5J.class, 14559);
        objectArray[135] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5J.class, 14560);
        objectArray[136] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5J.class, 14561);
        objectArray[137] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5J.class, 14562);
        objectArray[138] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5J.class, 14563);
        objectArray[139] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5J.class, 14564);
        objectArray[140] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5J.class, 14565);
        objectArray[141] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5J.class, 14566);
        objectArray[142] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5J.class, 14567);
        objectArray[143] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5J.class, 14568);
        objectArray[144] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5J.class, 14569);
        objectArray[145] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5J.class, 14570);
        objectArray[146] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5J.class, 14571);
        objectArray[147] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5J.class, 14572);
        objectArray[148] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5J.class, 14573);
        objectArray[149] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5J.class, 14574);
        objectArray[150] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5J.class, 14575);
        objectArray[151] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5J.class, 14576);
        objectArray[152] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5J.class, 14577);
        objectArray[153] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5J.class, 14578);
        objectArray[154] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5J.class, 14579);
        objectArray[155] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5J.class, 14580);
        objectArray[156] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5J.class, 14581);
        objectArray[157] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5J.class, 14582);
        objectArray[158] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5J.class, 14583);
        objectArray[159] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5J.class, 14584);
        objectArray[160] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5J.class, 14585);
        objectArray[161] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5J.class, 14586);
        objectArray[162] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5J.class, 14587);
        objectArray[163] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5J.class, 14588);
        objectArray[164] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5J.class, 14589);
        objectArray[165] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5J.class, 14590);
        objectArray[166] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5J.class, 14591);
        objectArray[167] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5J.class, 14592);
        objectArray[168] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5J.class, 14593);
        objectArray[169] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5J.class, 14594);
        objectArray[170] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5J.class, 14595);
        objectArray[171] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5J.class, 14596);
        objectArray[172] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5J.class, 14597);
        objectArray[173] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5J.class, 14598);
        objectArray[174] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5J.class, 14599);
        objectArray[175] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5J.class, 14600);
        objectArray[176] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5J.class, 14601);
        objectArray[177] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5J.class, 14602);
        objectArray[178] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5J.class, 14603);
        objectArray[179] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5J.class, 14604);
        objectArray[180] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5J.class, 14605);
        objectArray[181] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5J.class, 14606);
        objectArray[182] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5J.class, 14607);
        objectArray[183] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5J.class, 14608);
        objectArray[184] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5J.class, 14609);
        objectArray[185] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5J.class, 14610);
        objectArray[186] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5J.class, 14611);
        objectArray[187] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5J.class, 14612);
        objectArray[188] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5J.class, 14613);
        objectArray[189] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5J.class, 14614);
        objectArray[190] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5J.class, 14615);
        objectArray[191] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5J.class, 14616);
        objectArray[192] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5J.class, 14617);
        objectArray[193] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5J.class, 14618);
        objectArray[194] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5J.class, 14619);
        objectArray[195] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5J.class, 14620);
        objectArray[196] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5J.class, 14621);
        objectArray[197] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5J.class, 14622);
        objectArray[198] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5J.class, 14623);
        objectArray[199] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5J.class, 14624);
        objectArray[200] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5J.class, 14625);
        objectArray[201] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5J.class, 14626);
        objectArray[202] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5J.class, 14627);
        objectArray[203] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5J.class, 14628);
        objectArray[204] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5J.class, 14629);
        objectArray[205] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5J.class, 14630);
        objectArray[206] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5J.class, 14631);
        objectArray[207] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5J.class, 14632);
        objectArray[208] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5J.class, 14633);
        objectArray[209] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5J.class, 14634);
        objectArray[210] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5J.class, 14635);
        objectArray[211] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5J.class, 14636);
        objectArray[212] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5J.class, 14637);
        objectArray[213] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5J.class, 14638);
        objectArray[214] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5J.class, 14639);
        objectArray[215] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5J.class, 14640);
        objectArray[216] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5J.class, 14641);
        objectArray[217] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5J.class, 14642);
        objectArray[218] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5J.class, 14643);
        objectArray[219] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5J.class, 14644);
        objectArray[220] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5J.class, 14645);
        objectArray[221] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5J.class, 14646);
        objectArray[222] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5J.class, 14647);
        objectArray[223] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5J.class, 14648);
        objectArray[224] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5J.class, 14649);
        objectArray[225] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5J.class, 14650);
        objectArray[226] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5J.class, 14651);
        objectArray[227] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5J.class, 14652);
        objectArray[228] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5J.class, 14653);
        objectArray[229] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5J.class, 14654);
        objectArray[230] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5J.class, 14655);
        objectArray[231] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5J.class, 14656);
        Object[] objectArray2 = objectArray;
        objectArray[232] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5J.class, 14657);
    }

    private static Class f(long l, long l2) {
        Object object;
        Class<?> clazz;
        block2: {
            clazz = null;
            int n = 5J.e(l, l2);
            object = j[n];
            try {
                if (!(object instanceof String)) break block2;
                5J.j[n] = clazz = Class.forName(k[n]);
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
        Field field = 5J.c(clazz, string, clazz2);
        if (field != null) {
            return field;
        }
        Class<?>[] classArray = clazz.getInterfaces();
        if (classArray != null) {
            for (int i = 0; i < classArray.length; ++i) {
                field = 5J.d(classArray[i], string, clazz2);
                if (field == null) continue;
                return field;
            }
        }
        return null;
    }

    private static Field g(long l, long l2) {
        int n = 5J.e(l, l2);
        Object object = j[n];
        if (object instanceof String) {
            String string = k[n];
            int n2 = string.indexOf(8);
            Class clazz = 5J.f(Long.parseLong(string.substring(0, n2), 36), 0L);
            int n3 = string.indexOf(8, ++n2);
            String string2 = string.substring(n2, n3);
            Class clazz2 = 5J.f(Long.parseLong(string.substring(++n3), 36), 0L);
            Class clazz3 = clazz;
            while (true) {
                Field field;
                if ((field = 5J.c(clazz3, string2, clazz2)) != null) {
                    5J.j[n] = field;
                    return field;
                }
                Class<?>[] classArray = clazz3.getInterfaces();
                if (classArray != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        field = 5J.d(classArray[i], string2, clazz2);
                        if (field == null) continue;
                        5J.j[n] = field;
                        return field;
                    }
                }
                if (clazz3.getName().equals( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5J.class, 14658))) break;
                if ((clazz3 = clazz3.getSuperclass()) != null) continue;
                clazz3 = 5J.f( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5J.class, 25170), 0L);
            }
            StringBuffer stringBuffer = new StringBuffer();
            stringBuffer.append( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5J.class, 14659)).append(clazz.getName()).append(' ').append(clazz2.getName()).append(' ').append(string2);
            throw new RuntimeException(stringBuffer.toString());
        }
        return (Field)object;
    }

    private static native Method c(Class var0, String var1, Class var2, int var3, Class[] var4);

    private static Method d(Class clazz, String string, Class clazz2, int n, Class[] classArray) {
        Method method = 5J.c(clazz, string, clazz2, n, classArray);
        if (method != null) {
            return method;
        }
        Class<?>[] classArray2 = clazz.getInterfaces();
        if (classArray2 != null) {
            for (int i = 0; i < classArray2.length; ++i) {
                method = 5J.d(classArray2[i], string, clazz2, n, classArray);
                if (method == null) continue;
                return method;
            }
        }
        return null;
    }

    private static Method h(long l, long l2) {
        int n = 5J.e(l, l2);
        Object object = j[n];
        if (object instanceof String) {
            Class<?>[] classArray;
            Class clazz;
            Class clazz2;
            Class[] classArray2;
            int n2;
            String string;
            Class clazz3;
            block10: {
                String string2 = k[n];
                int n3 = string2.indexOf(8);
                clazz3 = 5J.f(Long.parseLong(string2.substring(0, n3), 36), 0L);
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
                    clazz2 = 5J.f(Long.parseLong(string2.substring(n6, n7), 36), 0L);
                    if (i < n2) {
                        classArray2[i] = clazz2;
                    }
                    n6 = n7 + 1;
                }
                clazz = clazz3;
                do {
                    if ((classArray = 5J.c(clazz, string, clazz2, n2, classArray2)) != null) {
                        5J.j[n] = classArray;
                        return classArray;
                    }
                    if (clazz.getName().equals( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5J.class, 14660))) break block10;
                } while ((clazz = clazz.getSuperclass()) != null);
                clazz = 5J.f( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5J.class, 25171), 0L);
            }
            clazz = clazz3;
            while (true) {
                if ((classArray = clazz.getInterfaces()) != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        Method method = 5J.d(classArray[i], string, clazz2, n2, classArray2);
                        if (method == null) continue;
                        5J.j[n] = method;
                        return method;
                    }
                }
                if (clazz.getName().equals( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5J.class, 14661))) break;
                if ((clazz = clazz.getSuperclass()) != null) continue;
                clazz = 5J.f( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5J.class, 25172), 0L);
            }
            StringBuffer stringBuffer = new StringBuffer();
            stringBuffer.append( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5J.class, 14662)).append(clazz3.getName()).append(' ').append(clazz2.getName()).append(' ').append(string).append('(');
            int n8 = 0;
            while (n8 < n2) {
                stringBuffer.append(classArray2[n8].getName());
                if (++n8 >= n2) continue;
                stringBuffer.append( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5J.class, 14663));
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
            if (c == '\u00cc' || c == 'V' || c == 'o' || c == 'd') {
                field = 5J.g(l, l2);
                Class<?> clazz = field.getDeclaringClass();
                String string2 = field.getName();
                Class<?> clazz2 = field.getType();
                methodHandle = c == '\u00cc' ? lookup.findGetter(clazz, string2, clazz2) : (c == 'V' ? lookup.findSetter(clazz, string2, clazz2) : (c == 'o' ? lookup.findStaticGetter(clazz, string2, clazz2) : lookup.findStaticSetter(clazz, string2, clazz2)));
            } else {
                method = 5J.h(l, l2);
                Class<?> clazz = method.getDeclaringClass();
                String string3 = method.getName();
                MethodType methodType2 = MethodType.methodType(method.getReturnType(), method.getParameterTypes());
                methodHandle = c == 'P' ? lookup.findVirtual(clazz, string3, methodType2) : (c == '\u00fc' ? lookup.findStatic(clazz, string3, methodType2) : lookup.findSpecial(clazz, string3, methodType2, clazz));
            }
            return MethodHandles.dropArguments(methodHandle, methodType.parameterCount() - 2, new Class[]{Long.TYPE, Long.TYPE});
        }
        catch (Exception exception) {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append(exception.getClass().getName()).append( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5J.class, 14664)).append(field != null ? field.toString() : (method != null ? method.toString() : ( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5J.class, 14665)))).append( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5J.class, 14666)).append(exception.toString());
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
            throw new RuntimeException(( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5J.class, 14667)) + ( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5J.class, 14668)) + string + ( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5J.class, 14669)) + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle cfr_ldc_0() {
        try {
            return MethodHandles.lookup().findStatic(5J.class, "a", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)I", null));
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
            return MethodHandles.lookup().findStatic(5J.class, "b", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;[Ljava/lang/Object;)Ljava/lang/Object;", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }
}

