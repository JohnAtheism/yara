/*
 * Decompiled with CFR 0.152.
 */
package dev.krypton;

import a.b804821ee8d998c32.a;
import dev.krypton.2Q;
import dev.krypton.2f;
import dev.krypton.2l;
import dev.krypton.3T;
import dev.krypton.4j;
import dev.krypton.5u;
import dev.krypton.71;
import dev.krypton.7e;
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
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import javax.crypto.Cipher;
import javax.crypto.SecretKey;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;
import net.minecraft.class_2338;
import net.minecraft.class_2622;
import net.minecraft.class_2672;

/*
 * Illegal identifiers - consider using --renameillegalidents true
 * Uses jvm11+ dynamic constants - pseudocode provided - see https://www.benf.org/other/cfr/dynamic-constants.html
 */
public class 5N
extends 5u {
    private 4j 6;
    private 4j 1;
    private 4j 8;
    private final Map 2;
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
    private static transient /* synthetic */ String jYpsdzQRJD = "LW+1JyYu6mHVMTAY5UwneZMFiBc3gyeJo7/AqXBycJU=";

    public 5N(long l) {
        long l2 = ((l = b ^ l) ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5N.class, 25879))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5N.class, 25880));
        super(l2);
        this.2 = new ConcurrentHashMap();
    }

    @Override
    public native void 0(Object[] var1);

    /*
     * Exception decompiling
     */
    private static 2l 5(Object[] var0) {
        /*
         * This method has failed to decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
         * 
         * org.benf.cfr.reader.util.ConfusedCFRException: Tried to end blocks [1[TRYBLOCK]], but top level block is 20[SWITCH]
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
     * Could not resolve type clashes
     */
    private static List 1(Object[] var0) {
        var2_1 = (Long)var0[1];
        var1_2 = (Class)var0[0];
        var2_1 = 5N.b ^ var2_1;
        var5_3 = new ArrayList<E>();
        var6_4 = var1_2;
        var4_5 = 7e.3();
        while (var6_4 != null) {
            block18: {
                try {
                    try {
                        v0 = var6_4;
                        if (var4_5 != null) break block18;
                        if (v0 == Object.class) break;
                    }
                    catch (2Q v1) {
                        throw 5N.a(v1);
                    }
lbl17:
                    // 2 sources

                    while (true) {
                        v0 = var6_4;
                        break;
                    }
                }
                catch (2Q v2) {
                    throw 5N.a(v2);
                }
            }
            var7_6 = 5N.g("\u00d0", (Object)v0, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5N.class, 25939)), (long)var2_1);
            var8_7 = ((CallSite)var7_6).length;
            v3 /* !! */  = 0;
            block14: while (true) {
                var9_8 = v3 /* !! */ ;
                block15: while (true) {
                    v4 = var9_8;
                    while (v4 < var8_7) {
                        block19: {
                            block20: {
                                block21: {
                                    var10_9 = var7_6[var9_8];
                                    try {
                                        v5 = var4_5;
                                        if (var2_1 >= ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5N.class, 25940))) break block19;
                                        if (v5 != null) break block20;
                                        v3 /* !! */  = (int)5N.g("\u00d0", (Object)var10_9, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5N.class, 25941)), (long)var2_1);
                                        if (var4_5 != null) continue block14;
                                    }
                                    catch (2Q v6) {
                                        throw 5N.a(v6);
                                    }
                                    if (( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5N.class, 25942)) <= var2_1) continue;
                                    try {
                                        try {
                                            try {
                                                v7 = 5N.g("\u00f4", (int)v3 /* !! */ , (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5N.class, 25943)), (long)var2_1);
                                                if (( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5N.class, 25944)) >= var2_1) {
                                                    if (v7 != false) break block21;
                                                    v7 = 5N.g("\u00d0", (Object)var10_9, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5N.class, 25945)), (long)var2_1);
                                                }
                                                if (var4_5 != null) break block21;
                                            }
                                            catch (2Q v8) {
                                                throw 5N.a(v8);
                                            }
                                            if (v7 != false) break block21;
                                        }
                                        catch (2Q v9) {
                                            throw 5N.a(v9);
                                        }
                                        v7 = 5N.g("\u00d0", var5_3, (Object)var10_9, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5N.class, 25946)), (long)var2_1);
                                    }
                                    catch (2Q v10) {
                                        throw 5N.a(v10);
                                    }
                                }
                                ++var9_8;
                            }
                            v5 = var4_5;
                        }
                        if (v5 == null) continue block15;
                    }
                    if (( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5N.class, 25947)) >= var2_1) break block14;
                }
                break;
            }
            var6_4 = 5N.g("\u00d0", (Object)var6_4, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5N.class, 25948)), (long)var2_1);
            if (var4_5 == null) continue;
        }
        ** while (( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5N.class, 25949)) <= var2_1)
lbl72:
        // 1 sources

        return var5_3;
    }

    @Override
    public native void 3();

    /*
     * Enabled force condition propagation
     * Lifted jumps to return sites
     */
    @3T
    public void 6(71 var1_1) {
        5N n;
        String[] stringArray;
        long l;
        long l2;
        long l3;
        long l4;
        long l5;
        block20: {
            block21: {
                block19: {
                    long l6 = l5 = b ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5N.class, 25950));
                    l4 = (l6 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5N.class, 25951))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5N.class, 25952));
                    l3 = (l6 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5N.class, 25953))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5N.class, 25954));
                    l2 = (l6 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5N.class, 25955))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5N.class, 25956));
                    l = (l6 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5N.class, 25957))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5N.class, 25958));
                    stringArray = 7e.3();
                    try {
                        try {
                            n = this;
                            if (stringArray != null) break block19;
                            if (5N.g("C", (Object)5N.g("C", (Object)n, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5N.class, 25959)), (long)l5), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5N.class, 25960)), (long)l5) == null) return;
                        }
                        catch (2Q q) {
                            throw 5N.a(q);
                        }
                        n = this;
                    }
                    catch (2Q q) {
                        throw 5N.a(q);
                    }
                }
                try {
                    try {
                        if (stringArray != null) break block20;
                        if (5N.g("\u00d0", (Object)5N.g("C", (Object)n, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5N.class, 25961)), (long)l5), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5N.class, 25962)), (long)l5) == false) break block21;
                        return;
                    }
                    catch (2Q q) {
                        throw 5N.a(q);
                    }
                }
                catch (2Q q) {
                    throw 5N.a(q);
                }
            }
            n = this;
        }
        CallSite callSite = 5N.g("\u00d0", (Object)5N.g("C", (Object)5N.g("C", (Object)n, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5N.class, 25963)), (long)l5), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5N.class, 25964)), (long)l5), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5N.class, 25965)), (long)l5);
        reference var14_9 = 5N.g("\u00d0", (Object)5N.g("C", (Object)5N.g("C", (Object)this, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5N.class, 25966)), (long)l5), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5N.class, 25967)), (long)l5), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5N.class, 25968)), (long)l5) >> 4;
        reference var15_10 = 5N.g("\u00d0", (Object)5N.g("C", (Object)5N.g("C", (Object)this, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5N.class, 25969)), (long)l5), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5N.class, 25970)), (long)l5), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5N.class, 25971)), (long)l5) >> 4;
        CallSite callSite2 = 5N.g("\u00d0", (Object)5N.g("\u00d0", (Object)5N.g("C", (Object)this, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5N.class, 25972)), (long)l5), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5N.class, 25973)), (long)l5), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5N.class, 25974)), (long)l5);
        while (5N.g("\u00d0", (Object)callSite2, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5N.class, 25975)), (long)l5) != false) {
            block23: {
                CallSite callSite3;
                class_2338 class_23382;
                Map.Entry entry;
                block22: {
                    entry = (Map.Entry)((Object)5N.g("\u00d0", (Object)callSite2, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5N.class, 25976)), (long)l5));
                    class_23382 = (class_2338)5N.g("\u00d0", (Object)entry, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5N.class, 25977)), (long)l5);
                    reference var19_14 = 5N.g("\u00d0", (Object)class_23382, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5N.class, 25978)), (long)l5) >> 4;
                    reference var20_15 = 5N.g("\u00d0", (Object)class_23382, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5N.class, 25979)), (long)l5) >> 4;
                    try {
                        callSite3 = var19_14 - var14_9;
                        if (stringArray != null) break block22;
                        if (5N.g("\u00f4", (int)callSite3, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5N.class, 25980)), (long)l5) > callSite) continue;
                    }
                    catch (2Q q) {
                        throw 5N.a(q);
                    }
                    callSite3 = 5N.g("\u00f4", (int)(var20_15 - var15_10), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5N.class, 25981)), (long)l5);
                }
                try {
                    if (callSite3 > callSite) {
                        continue;
                    }
                }
                catch (2Q q) {
                    throw 5N.a(q);
                }
                Object[] objectArray = new Object[3];
                objectArray[2] = (int)5N.c("n", (int)( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 5N.class, 2869)), (long)(( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5N.class, 25983)) ^ l5));
                objectArray[1] = l4;
                objectArray[0] = (String)((Object)5N.g("\u00d0", (Object)entry, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5N.class, 25982)), (long)l5));
                CallSite callSite4 = 5N.g("\u00f4", (Object)objectArray, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5N.class, 25984)), (long)l5);
                Object[] objectArray2 = new Object[3];
                objectArray2[2] = (int)5N.c("n", (int)( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 5N.class, 2870)), (long)(( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5N.class, 25986)) ^ l5));
                objectArray2[1] = l4;
                objectArray2[0] = (String)((Object)5N.g("\u00d0", (Object)entry, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5N.class, 25985)), (long)l5));
                CallSite callSite5 = 5N.g("\u00f4", (Object)objectArray2, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5N.class, 25987)), (long)l5);
                try {
                    try {
                        Object[] objectArray3 = new Object[11];
                        objectArray3[10] = l;
                        objectArray3[9] = 0;
                        objectArray3[8] = 5N.g("\u00cd", (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5N.class, 25995)), (long)l5);
                        objectArray3[7] = callSite4;
                        objectArray3[6] = callSite4;
                        objectArray3[5] = (double)(5N.g("\u00d0", (Object)class_23382, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5N.class, 25994)), (long)l5) + true);
                        objectArray3[4] = (double)(5N.g("\u00d0", (Object)class_23382, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5N.class, 25993)), (long)l5) + true);
                        objectArray3[3] = (double)(5N.g("\u00d0", (Object)class_23382, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5N.class, 25992)), (long)l5) + true);
                        objectArray3[2] = (double)5N.g("\u00d0", (Object)class_23382, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5N.class, 25991)), (long)l5);
                        objectArray3[1] = (double)5N.g("\u00d0", (Object)class_23382, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5N.class, 25990)), (long)l5);
                        objectArray3[0] = (double)5N.g("\u00d0", (Object)class_23382, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5N.class, 25989)), (long)l5);
                        5N.g("\u00d0", (Object)5N.g("C", (Object)var1_1, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5N.class, 25988)), (long)l5), (Object)objectArray3, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5N.class, 25996)), (long)l5);
                        if (5N.g("\u00d0", (Object)5N.g("C", (Object)this, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5N.class, 25997)), (long)l5), (long)l2, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5N.class, 25998)), (long)l5) != false && 5N.g("\u00cd", (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5N.class, 25999)), (long)l5) != null) {
                        }
                        break block23;
                    }
                    catch (2Q q) {
                        throw 5N.a(q);
                    }
                    Object[] objectArray4 = new Object[8];
                    objectArray4[7] = callSite5;
                    objectArray4[6] = (double)5N.g("\u00d0", (Object)class_23382, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5N.class, 26009)), (long)l5) + ( /* dynamic constant */ (double)Constants.cd("c", MethodHandles.lookup(), "cd", 5N.class, 1982));
                    objectArray4[5] = (double)5N.g("\u00d0", (Object)class_23382, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5N.class, 26008)), (long)l5) + ( /* dynamic constant */ (double)Constants.cd("c", MethodHandles.lookup(), "cd", 5N.class, 1981));
                    objectArray4[4] = (double)5N.g("\u00d0", (Object)class_23382, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5N.class, 26007)), (long)l5) + ( /* dynamic constant */ (double)Constants.cd("c", MethodHandles.lookup(), "cd", 5N.class, 1980));
                    objectArray4[3] = (double)5N.g("C", (Object)5N.g("\u00cd", (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5N.class, 26005)), (long)l5), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5N.class, 26006)), (long)l5);
                    objectArray4[2] = (double)5N.g("C", (Object)5N.g("\u00cd", (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5N.class, 26003)), (long)l5), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5N.class, 26004)), (long)l5);
                    objectArray4[1] = l3;
                    objectArray4[0] = (double)5N.g("C", (Object)5N.g("\u00cd", (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5N.class, 26001)), (long)l5), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5N.class, 26002)), (long)l5);
                    5N.g("\u00d0", (Object)5N.g("C", (Object)var1_1, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5N.class, 26000)), (long)l5), (Object)objectArray4, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5N.class, 26010)), (long)l5);
                }
                catch (2Q q) {
                    throw 5N.a(q);
                }
            }
            if (stringArray == null) continue;
        }
    }

    /*
     * Unable to fully structure code
     */
    @3T
    public void 4(2f var1_1) {
        block8: {
            block9: {
                block7: {
                    v0 = var2_2 = 5N.b ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5N.class, 26011));
                    var4_3 = (v0 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5N.class, 26012))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5N.class, 26013));
                    var6_4 = (v0 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5N.class, 26014))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5N.class, 26015));
                    var8_5 = 7e.3();
                    var11_6 = 5N.g("C", (Object)var1_1, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5N.class, 26016)), (long)var2_2);
                    try {
                        if (var8_5 != null) break block7;
                        if (var11_6 instanceof class_2622) {
                        }
                        ** GOTO lbl22
                    }
                    catch (2Q v1) {
                        throw 5N.a(v1);
                    }
                    var9_7 = (class_2622)var11_6;
                    try {
                        v2 = new Object[2];
                        v2[1] = var6_4;
                        v2[0] = var9_7;
                        5N.g("\u00d0", (Object)this, (Object)v2, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5N.class, 26017)), (long)var2_2);
                        if (var8_5 == null) break block8;
lbl22:
                        // 2 sources

                        v3 = 5N.g("C", (Object)var1_1, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5N.class, 26018)), (long)var2_2);
                        if (var8_5 != null) break block9;
                    }
                    catch (2Q v4) {
                        throw 5N.a(v4);
                    }
                    var11_6 = v3;
                }
                try {
                    if (!(var11_6 instanceof class_2672)) break block8;
                    v3 = var11_6;
                }
                catch (2Q v5) {
                    throw 5N.a(v5);
                }
            }
            var10_8 = (class_2672)v3;
            v6 = new Object[4];
            v6[3] = (int)5N.g("\u00d0", (Object)var10_8, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5N.class, 26020)), (long)var2_2);
            v6[2] = var4_3;
            v6[1] = (int)5N.g("\u00d0", (Object)var10_8, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5N.class, 26019)), (long)var2_2);
            v6[0] = var10_8;
            5N.g("\u00d0", (Object)this, (Object)v6, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5N.class, 26021)), (long)var2_2);
        }
    }

    private void 8r(Object[] objectArray) {
        CallSite callSite;
        long l;
        long l2;
        block22: {
            CallSite callSite2;
            CallSite callSite3;
            long l3;
            class_2622 class_26222;
            block19: {
                5N n;
                long l4;
                Object object;
                block20: {
                    block21: {
                        CallSite callSite4;
                        String[] stringArray;
                        block23: {
                            block18: {
                                CallSite callSite5;
                                block17: {
                                    class_26222 = (class_2622)objectArray[0];
                                    l2 = (Long)objectArray[1];
                                    long l5 = l2 = b ^ l2;
                                    long l6 = (l5 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5N.class, 26022))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5N.class, 26023));
                                    l3 = (l5 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5N.class, 26024))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5N.class, 26025));
                                    l = (l5 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5N.class, 26026))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5N.class, 26027));
                                    Object[] objectArray2 = new Object[2];
                                    objectArray2[1] = l6;
                                    objectArray2[0] = (long)5N.e("b", (int)( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 5N.class, 2871)), (long)(( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5N.class, 26028)) ^ l2));
                                    int n2 = (int)5N.g("\u00d0", (Object)this, (Object)objectArray2, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5N.class, 26029)), (long)l2);
                                    callSite3 = 5N.g("\u00d0", (Object)class_26222, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5N.class, 26030)), (long)l2);
                                    stringArray = 7e.3();
                                    try {
                                        if (5N.g("\u00d0", (Object)callSite3, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5N.class, 26031)), (long)l2) >= n2) {
                                            return;
                                        }
                                    }
                                    catch (2Q q) {
                                        throw 5N.a(q);
                                    }
                                    CallSite callSite6 = 5N.g("\u00d0", (Object)class_26222, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5N.class, 26032)), (long)l2);
                                    CallSite callSite7 = 5N.g("\u00d0", (Object)5N.g("\u00cd", (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5N.class, 26033)), (long)l2), (Object)callSite6, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5N.class, 26034)), (long)l2);
                                    try {
                                        callSite5 = callSite7;
                                        if (stringArray != null) break block17;
                                        if (callSite5 == null) break block18;
                                    }
                                    catch (2Q q) {
                                        throw 5N.a(q);
                                    }
                                    callSite5 = callSite7;
                                }
                                callSite4 = 5N.g("\u00d0", (Object)callSite5, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5N.class, 26035)), (long)l2);
                                break block23;
                            }
                            callSite4 = 5N.a("x", (int)( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 5N.class, 2872)), (long)(( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5N.class, 26036)) ^ l2));
                        }
                        callSite2 = callSite4;
                        try {
                            try {
                                try {
                                    try {
                                        object = this;
                                        if (stringArray != null) break block19;
                                        l4 =  /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5N.class, 26037);
                                        if (( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5N.class, 26038)) <= l2) break block20;
                                        if (5N.g("\u00d0", (Object)5N.g("C", (Object)object, (long)l4, (long)l2), (long)l3, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5N.class, 26039)), (long)l2) == false) break block21;
                                    }
                                    catch (2Q q) {
                                        throw 5N.a(q);
                                    }
                                    object = this;
                                    if (stringArray != null) break block19;
                                }
                                catch (2Q q) {
                                    throw 5N.a(q);
                                }
                                l4 =  /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5N.class, 26040);
                                if (l2 >= ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5N.class, 26041))) break block20;
                                if (5N.g("\u00d0", (Object)5N.g("C", (Object)object, (long)l4, (long)l2), (Object)callSite3, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5N.class, 26042)), (long)l2) == false) break block21;
                            }
                            catch (2Q q) {
                                throw 5N.a(q);
                            }
                            return;
                        }
                        catch (2Q q) {
                            throw 5N.a(q);
                        }
                    }
                    n = this;
                    l4 =  /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5N.class, 26043);
                }
                object = 5N.g("\u00d0", (Object)5N.g("C", (Object)n, (long)l4, (long)l2), (Object)callSite3, (Object)callSite2, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5N.class, 26044)), (long)l2);
            }
            callSite = 5N.g("\u00d0", (Object)5N.g("\u00d0", (Object)5N.g("\u00d0", (Object)5N.g("\u00d0", (Object)5N.g("\u00d0", (Object)5N.g("\u00d0", (Object)5N.g("\u00d0", (Object)5N.g("\u00d0", (Object)new StringBuilder((String)((Object)5N.a("x", (int)( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 5N.class, 2873)), (long)(( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5N.class, 26045)) ^ l2)))), (Object)callSite2, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5N.class, 26046)), (long)l2), (Object)5N.a("x", (int)( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 5N.class, 2874)), (long)(( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5N.class, 26047)) ^ l2)), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5N.class, 26048)), (long)l2), (int)5N.g("\u00d0", (Object)callSite3, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5N.class, 26049)), (long)l2), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5N.class, 26050)), (long)l2), (Object)5N.a("x", (int)( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 5N.class, 2875)), (long)(( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5N.class, 26051)) ^ l2)), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5N.class, 26052)), (long)l2), (int)5N.g("\u00d0", (Object)callSite3, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5N.class, 26053)), (long)l2), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5N.class, 26054)), (long)l2), (Object)5N.a("x", (int)( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 5N.class, 2876)), (long)(( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5N.class, 26055)) ^ l2)), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5N.class, 26056)), (long)l2), (int)5N.g("\u00d0", (Object)callSite3, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5N.class, 26057)), (long)l2), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5N.class, 26058)), (long)l2), (Object)( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5N.class, 14996)), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5N.class, 26059)), (long)l2);
            try {
                try {
                    if (5N.g("\u00d0", (Object)5N.g("C", (Object)this, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5N.class, 26060)), (long)l2), (long)l3, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5N.class, 26061)), (long)l2) == false || 5N.g("\u00d0", (Object)class_26222, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5N.class, 26062)), (long)l2) == null) break block22;
                }
                catch (2Q q) {
                    throw 5N.a(q);
                }
                5N.g("\u00d0", (Object)5N.g("\u00d0", (Object)callSite, (Object)5N.a("x", (int)( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 5N.class, 2877)), (long)(( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5N.class, 26063)) ^ l2)), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5N.class, 26064)), (long)l2), (Object)5N.g("\u00d0", (Object)class_26222, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5N.class, 26065)), (long)l2), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5N.class, 26066)), (long)l2);
            }
            catch (2Q q) {
                throw 5N.a(q);
            }
        }
        CallSite callSite8 = 5N.g("\u00d0", (Object)callSite, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5N.class, 26067)), (long)l2);
        5N.g("\u00d0", (Object)5N.g("C", (Object)this, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5N.class, 26068)), (long)l2), () -> this.9(l, (String)((Object)callSite8)), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5N.class, 26069)), (long)l2);
    }

    /*
     * Exception decompiling
     */
    private void 2h(Object[] var1_1) {
        /*
         * This method has failed to decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
         * 
         * org.benf.cfr.reader.util.ConfusedCFRException: Started 2 blocks at once
         *     at org.benf.cfr.reader.bytecode.analysis.opgraph.Op04StructuredStatement.getStartingBlocks(Op04StructuredStatement.java:412)
         *     at org.benf.cfr.reader.bytecode.analysis.opgraph.Op04StructuredStatement.buildNestedBlocks(Op04StructuredStatement.java:487)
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
     * Exception decompiling
     */
    private void 1O(Object[] var1_1) {
        /*
         * This method has failed to decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
         * 
         * org.benf.cfr.reader.util.ConfusedCFRException: Tried to end blocks [43[DOLOOP], 42[WHILELOOP]], but top level block is 10[TRYBLOCK]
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

    private void 8(String string, long l) {
        block5: {
            5N n;
            block4: {
                l = b ^ l;
                String[] stringArray = 7e.3();
                try {
                    try {
                        n = this;
                        if (stringArray != null) break block4;
                        if (5N.g("C", (Object)5N.g("C", (Object)n, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5N.class, 26182)), (long)l), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5N.class, 26183)), (long)l) == null) break block5;
                    }
                    catch (2Q q) {
                        throw 5N.a(q);
                    }
                    n = this;
                }
                catch (2Q q) {
                    throw 5N.a(q);
                }
            }
            5N.g("\u00d0", (Object)5N.g("C", (Object)5N.g("C", (Object)n, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5N.class, 26184)), (long)l), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5N.class, 26185)), (long)l), (Object)5N.g("\u00f4", string, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5N.class, 26186)), (long)l), (boolean)false, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5N.class, 26187)), (long)l);
        }
    }

    private void 9(long l, String string) {
        block5: {
            5N n;
            block4: {
                l = b ^ l;
                String[] stringArray = 7e.3();
                try {
                    try {
                        n = this;
                        if (stringArray != null) break block4;
                        if (5N.g("C", (Object)5N.g("C", (Object)n, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5N.class, 26188)), (long)l), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5N.class, 26189)), (long)l) == null) break block5;
                    }
                    catch (2Q q) {
                        throw 5N.a(q);
                    }
                    n = this;
                }
                catch (2Q q) {
                    throw 5N.a(q);
                }
            }
            5N.g("\u00d0", (Object)5N.g("C", (Object)5N.g("C", (Object)n, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5N.class, 26190)), (long)l), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5N.class, 26191)), (long)l), (Object)5N.g("\u00f4", string, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5N.class, 26192)), (long)l), (boolean)false, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5N.class, 26193)), (long)l);
        }
    }

    /*
     * Unable to fully structure code
     */
    static {
        block26: {
            block25: {
                block24: {
                    block23: {
                        block22: {
                            block21: {
                                a.init(5N.class, 209);
                                5N.b = dev.krypton.d.a(-8228286691959175123L, -4091243062199663291L, MethodHandles.lookup().lookupClass()).a(155791933611962L);
                                5N.t = new Object[134];
                                5N.u = new String[134];
                                5N.b();
                                5N.e = new HashMap<K, V>(13);
                                var22 = 5N.b ^ 124073562945360L;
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
                                var31_3 = new String[19];
                                var29_4 = 0;
                                var28_5 = "\u0013\u0085\u00e6^I\u00de\u00dd\u00cea\u00eb\u00ab\u00f6\u00f5d3a\ne\u00dfX\u00f4.,#\u0087MQ\u00c7Z\u00c8\u00b7\u00fb\u0088s\u00a5\u00bd\u00a0\u00d3\u00c1;\u0010P\u00c1\u0004\u0013\u00cf\u0002-\u00ee\u001e\u00be#2l=\u00f3\u00b6\u0010\u00d1\u00c6\u0096@CTLn\u0010Z\u00c67o\u00a0\u0015\u00fd\u0010\u00ff~\u00c2!z\u00c3&\u009f\u000f\u00cf;\u0081\f\u001c\u00f9\u00cb\u0010\u000b/\r\u00c3\u0091\u0004>\u008cn`M\u00df\u00ad\u0091]j(!X\u00e6\u00b49\u00e8d\u0099?\u00d9N\u00d1\u00ff\u00ad\u0001\u0085\u00a0\u00c4\n\u0019]\u008c\u00d7E\u0087T6e\u00fa\u0095\u008eG\u00dbbH\u000ex\u00ec9e(v\u00b8\u00b5\u00cd9$)\u00d4\u00baI\u009c\u009f\u00a2\"\u00cfD\u0017R\u000f\u00aaW\u00f1\u00f3dzDc\u00a2!\u009c\u00ea[\u009d+\u00ddW\u00d0\t\u008c\u0088\u0010\u00b6\u0088\u00c2\u00cb\u0016\u009d\u001e/-\u00cc\u009b\u0089\r\\\u00ab\u00918*\u00d97\u00a1?\u0088|\u0080\u0002\u008d\u0082\u00eb\u0005\u00c5@\u00a2\u00f6,)oM\u0011`\u00f9\u00ff1\u008c\u00bb.\u0096\u00e8j(\u00den!\u000fPo\tp\rQ\u0014\u0014p\u0013\u00c7E\u0017\u0012\u00c9\u00c4S\u00e9\u00e3\u0010\u0080\u007f@\u0007\u0006\u00f4\f\u0093\u0092\u00c6\u00f9\u00a4O\u00ae\u0005\u00de \u00c4\u00ab\u0089\u0003\u00cb\u00bc&\u0081-\u008e\u0087\u00eb\u00f9\u00dbW\u0002\u00da\u0098T\u00f3\u00b5\u0091\u00d6\"#'\u008c\u0083\u00fb8\u00fa\u001c(\u0086\u00bd\u00f9-*\u00fa}*w\u009b:?\u00be\u0014C1\u00c8\u0093R<#e\u009c\u00a7r\u0016\u00ef\u00baccb\u0091\u0012\u00f77\u00b8\u00ea\u00d4\u00c1\u00b9\u0010\b\u0096\u0000\u00aaB\u00b9xB\u00db\u00c0\u0003\u0095)\u00df.y\u0010N7\u00bc\u009bs\u00c3*9-\u00b3\u0098\u00f4\u00ca\u00f7xJ(\u001d\u000f\u00d4\rG\u00b9\u00ba\u0016g\u00ec$Z1x\u00a3\u008b\u00e1\u0083\u0089\u00d8\u00d8\u00a3\u0097\u00f2\u008a7\u00f7\u00a5\u00f1\u00aa\u00cc,\u00b9-\u00eb\u00b3\u00e1#\u00f2( A\u0002\u00dafUh\u0090\u00c0\n\u00bc\u009e\u009b\u00e7\u0018\tF\u00d5&\u00a0rm\u00af\u00d0\u00e1#\u007fz[\u009c\u009c\u00de\u0091 \u00de\u001a\u00d0\u00c1\u009f4A\u00ea\u00deq\u00de\u0083E*\u009aH\u0010\u00d5\u0094\u00f1\u00f7\u00a5\u009a\u00a1\u00c8w\u00e6\u00d7\u00b1\u00a7p<";
                                var30_6 = "\u0013\u0085\u00e6^I\u00de\u00dd\u00cea\u00eb\u00ab\u00f6\u00f5d3a\ne\u00dfX\u00f4.,#\u0087MQ\u00c7Z\u00c8\u00b7\u00fb\u0088s\u00a5\u00bd\u00a0\u00d3\u00c1;\u0010P\u00c1\u0004\u0013\u00cf\u0002-\u00ee\u001e\u00be#2l=\u00f3\u00b6\u0010\u00d1\u00c6\u0096@CTLn\u0010Z\u00c67o\u00a0\u0015\u00fd\u0010\u00ff~\u00c2!z\u00c3&\u009f\u000f\u00cf;\u0081\f\u001c\u00f9\u00cb\u0010\u000b/\r\u00c3\u0091\u0004>\u008cn`M\u00df\u00ad\u0091]j(!X\u00e6\u00b49\u00e8d\u0099?\u00d9N\u00d1\u00ff\u00ad\u0001\u0085\u00a0\u00c4\n\u0019]\u008c\u00d7E\u0087T6e\u00fa\u0095\u008eG\u00dbbH\u000ex\u00ec9e(v\u00b8\u00b5\u00cd9$)\u00d4\u00baI\u009c\u009f\u00a2\"\u00cfD\u0017R\u000f\u00aaW\u00f1\u00f3dzDc\u00a2!\u009c\u00ea[\u009d+\u00ddW\u00d0\t\u008c\u0088\u0010\u00b6\u0088\u00c2\u00cb\u0016\u009d\u001e/-\u00cc\u009b\u0089\r\\\u00ab\u00918*\u00d97\u00a1?\u0088|\u0080\u0002\u008d\u0082\u00eb\u0005\u00c5@\u00a2\u00f6,)oM\u0011`\u00f9\u00ff1\u008c\u00bb.\u0096\u00e8j(\u00den!\u000fPo\tp\rQ\u0014\u0014p\u0013\u00c7E\u0017\u0012\u00c9\u00c4S\u00e9\u00e3\u0010\u0080\u007f@\u0007\u0006\u00f4\f\u0093\u0092\u00c6\u00f9\u00a4O\u00ae\u0005\u00de \u00c4\u00ab\u0089\u0003\u00cb\u00bc&\u0081-\u008e\u0087\u00eb\u00f9\u00dbW\u0002\u00da\u0098T\u00f3\u00b5\u0091\u00d6\"#'\u008c\u0083\u00fb8\u00fa\u001c(\u0086\u00bd\u00f9-*\u00fa}*w\u009b:?\u00be\u0014C1\u00c8\u0093R<#e\u009c\u00a7r\u0016\u00ef\u00baccb\u0091\u0012\u00f77\u00b8\u00ea\u00d4\u00c1\u00b9\u0010\b\u0096\u0000\u00aaB\u00b9xB\u00db\u00c0\u0003\u0095)\u00df.y\u0010N7\u00bc\u009bs\u00c3*9-\u00b3\u0098\u00f4\u00ca\u00f7xJ(\u001d\u000f\u00d4\rG\u00b9\u00ba\u0016g\u00ec$Z1x\u00a3\u008b\u00e1\u0083\u0089\u00d8\u00d8\u00a3\u0097\u00f2\u008a7\u00f7\u00a5\u00f1\u00aa\u00cc,\u00b9-\u00eb\u00b3\u00e1#\u00f2( A\u0002\u00dafUh\u0090\u00c0\n\u00bc\u009e\u009b\u00e7\u0018\tF\u00d5&\u00a0rm\u00af\u00d0\u00e1#\u007fz[\u009c\u009c\u00de\u0091 \u00de\u001a\u00d0\u00c1\u009f4A\u00ea\u00deq\u00de\u0083E*\u009aH\u0010\u00d5\u0094\u00f1\u00f7\u00a5\u009a\u00a1\u00c8w\u00e6\u00d7\u00b1\u00a7p<".length();
                                var27_7 = 40;
                                var26_8 = -1;
lbl24:
                                // 2 sources

                                while (true) {
                                    v3 = ++var26_8;
                                    v4 = var28_5.substring(v3, v3 + var27_7);
                                    v5 = -1;
                                    break block21;
                                    break;
                                }
lbl29:
                                // 1 sources

                                while (true) {
                                    var31_3[var29_4++] = 5N.a(var32_9).intern();
                                    if ((var26_8 += var27_7) < var30_6) {
                                        var27_7 = var28_5.charAt(var26_8);
                                        ** continue;
                                    }
                                    var28_5 = "?\u0012\u008f:\u00fb \u00c75\u000e\u00a98\u00ee\u00c3\u0090\u00ca\u0095\u0018\u00eb\u0006\u0088`\u00d1m\u0001(\u00ed5sh~h\u00b5\u0080\n#\u00bf\u00fa\u00c1\u0006\u00a6\u00ba\u00db\u0086\u00be\u00f5\u00ec\u00a9\r^8\u00d5U\u0097P\u0014+\u00ff\u001eF}8\u001f\u0007Hr";
                                    var30_6 = "?\u0012\u008f:\u00fb \u00c75\u000e\u00a98\u00ee\u00c3\u0090\u00ca\u0095\u0018\u00eb\u0006\u0088`\u00d1m\u0001(\u00ed5sh~h\u00b5\u0080\n#\u00bf\u00fa\u00c1\u0006\u00a6\u00ba\u00db\u0086\u00be\u00f5\u00ec\u00a9\r^8\u00d5U\u0097P\u0014+\u00ff\u001eF}8\u001f\u0007Hr".length();
                                    var27_7 = 24;
                                    var26_8 = -1;
lbl38:
                                    // 2 sources

                                    while (true) {
                                        v6 = ++var26_8;
                                        v4 = var28_5.substring(v6, v6 + var27_7);
                                        v5 = 0;
                                        break block21;
                                        break;
                                    }
                                    break;
                                }
lbl43:
                                // 1 sources

                                while (true) {
                                    var31_3[var29_4++] = 5N.a(var32_9).intern();
                                    if ((var26_8 += var27_7) < var30_6) {
                                        var27_7 = var28_5.charAt(var26_8);
                                        ** continue;
                                    }
                                    break block22;
                                    break;
                                }
                            }
                            var32_9 = var24_1.doFinal(v4.getBytes("ISO-8859-1"));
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
                        5N.c = var31_3;
                        5N.d = new String[19];
                        5N.k = new HashMap<K, V>(13);
                        var11_10 = Cipher.getInstance("DES/CBC/NoPadding");
                        v7 = SecretKeyFactory.getInstance("DES");
                        v8 = new byte[8];
                        v9 = v8;
                        v8[0] = (byte)(var22 >>> 56);
                        for (var12_11 = 1; var12_11 < 8; ++var12_11) {
                            v9 = v9;
                            v9[var12_11] = (byte)(var22 << var12_11 * 8 >>> 56);
                        }
                        var11_10.init(2, (Key)v7.generateSecret(new DESKeySpec(v9)), new IvParameterSpec(new byte[8]));
                        var17_12 = new long[30];
                        var14_13 = 0;
                        var15_14 = "@\u0099\u009b+\u009e6\u0099\u00d5\u00ba\u00c5\u0091\u0013\u0099m\"\u00bf'0\f4\u00b9I\u0094\u008b\rc\u00b0;iY\u008d\u00d9\u00ce\u0012\u00e0[Z\u00ebj\u0010\"N\u00b80oA\u009c\u0081\u00ae\u00ec\u009a\u000e;!qh\u00d4\u00b8\u00aa\u008c\u0093\u00d2\u008aT\u001fv\u0098H\u00fd\u00bc9\u00ab\u00f1\u00fcs\u009e2\u0086\u00afE9\u00e0\u0095<C\u00bb\u008er\u00924\u00c1ARB,\u00ac\\\u00e9\u00f1\u00f1\u0082z\u00f0E0\u0086u\u00a6\u000b\u00adr\u00ef\u0006\u0005/\u008d\u00eds\u00bf$\u0016\u008b\r7\u00f6\u00be\u0081\u0007\u00c1\u00ec\u00a3\u008b\u00fc$\u00de\u00f1\u00df\u009f\u0012\u00fa\u00b0.\u00eb1g\u00c0\u00a7\u00c0N\u00b5N\u00c6\u00e4\u0001P\u0015\u00e0?\u0089\u00bb\u00ee*\t\\1\u00d825A\u00f8K\u00df&{\u00a1F<\u00ee\u00af\u008e\u0001\u00e9\u00cd\u00b8\u00b4\u00d7\u008fb&*\u00b1\u0003\u0001j\u0082\u0090H\u0000\u00d3\u00c9,w\u00e5t\u00df\u0013\u00ff\u000f\u00e0\u008cpq\u0091\u00d1\u00be\u00ff\u00cc\u0010^R\u00ca\u0083\u0095g";
                        var16_15 = "@\u0099\u009b+\u009e6\u0099\u00d5\u00ba\u00c5\u0091\u0013\u0099m\"\u00bf'0\f4\u00b9I\u0094\u008b\rc\u00b0;iY\u008d\u00d9\u00ce\u0012\u00e0[Z\u00ebj\u0010\"N\u00b80oA\u009c\u0081\u00ae\u00ec\u009a\u000e;!qh\u00d4\u00b8\u00aa\u008c\u0093\u00d2\u008aT\u001fv\u0098H\u00fd\u00bc9\u00ab\u00f1\u00fcs\u009e2\u0086\u00afE9\u00e0\u0095<C\u00bb\u008er\u00924\u00c1ARB,\u00ac\\\u00e9\u00f1\u00f1\u0082z\u00f0E0\u0086u\u00a6\u000b\u00adr\u00ef\u0006\u0005/\u008d\u00eds\u00bf$\u0016\u008b\r7\u00f6\u00be\u0081\u0007\u00c1\u00ec\u00a3\u008b\u00fc$\u00de\u00f1\u00df\u009f\u0012\u00fa\u00b0.\u00eb1g\u00c0\u00a7\u00c0N\u00b5N\u00c6\u00e4\u0001P\u0015\u00e0?\u0089\u00bb\u00ee*\t\\1\u00d825A\u00f8K\u00df&{\u00a1F<\u00ee\u00af\u008e\u0001\u00e9\u00cd\u00b8\u00b4\u00d7\u008fb&*\u00b1\u0003\u0001j\u0082\u0090H\u0000\u00d3\u00c9,w\u00e5t\u00df\u0013\u00ff\u000f\u00e0\u008cpq\u0091\u00d1\u00be\u00ff\u00cc\u0010^R\u00ca\u0083\u0095g".length();
                        var13_16 = 0;
                        while (true) {
                            var18_17 = var15_14.substring(var13_16, var13_16 += 8).getBytes("ISO-8859-1");
                            v10 = var17_12;
                            v11 = var14_13++;
                            v12 = ((long)var18_17[0] & 255L) << 56 | ((long)var18_17[1] & 255L) << 48 | ((long)var18_17[2] & 255L) << 40 | ((long)var18_17[3] & 255L) << 32 | ((long)var18_17[4] & 255L) << 24 | ((long)var18_17[5] & 255L) << 16 | ((long)var18_17[6] & 255L) << 8 | (long)var18_17[7] & 255L;
                            v13 = -1;
                            break block23;
                            break;
                        }
lbl82:
                        // 1 sources

                        while (true) {
                            v10[v11] = v14;
                            if (var13_16 < var16_15) ** continue;
                            var15_14 = "(d.\u00e1\u00c7\u001b.Fhz\u00d71)\u00e5#X";
                            var16_15 = "(d.\u00e1\u00c7\u001b.Fhz\u00d71)\u00e5#X".length();
                            var13_16 = 0;
                            while (true) {
                                var18_17 = var15_14.substring(var13_16, var13_16 += 8).getBytes("ISO-8859-1");
                                v10 = var17_12;
                                v11 = var14_13++;
                                v12 = ((long)var18_17[0] & 255L) << 56 | ((long)var18_17[1] & 255L) << 48 | ((long)var18_17[2] & 255L) << 40 | ((long)var18_17[3] & 255L) << 32 | ((long)var18_17[4] & 255L) << 24 | ((long)var18_17[5] & 255L) << 16 | ((long)var18_17[6] & 255L) << 8 | (long)var18_17[7] & 255L;
                                v13 = 0;
                                break block23;
                                break;
                            }
                            break;
                        }
lbl95:
                        // 1 sources

                        while (true) {
                            v10[v11] = v14;
                            if (var13_16 < var16_15) ** continue;
                            break block24;
                            break;
                        }
                    }
                    var19_18 = v12;
                    var21_19 = var11_10.doFinal(new byte[]{(byte)(var19_18 >>> 56), (byte)(var19_18 >>> 48), (byte)(var19_18 >>> 40), (byte)(var19_18 >>> 32), (byte)(var19_18 >>> 24), (byte)(var19_18 >>> 16), (byte)(var19_18 >>> 8), (byte)var19_18});
                    v14 = ((long)var21_19[0] & 255L) << 56 | ((long)var21_19[1] & 255L) << 48 | ((long)var21_19[2] & 255L) << 40 | ((long)var21_19[3] & 255L) << 32 | ((long)var21_19[4] & 255L) << 24 | ((long)var21_19[5] & 255L) << 16 | ((long)var21_19[6] & 255L) << 8 | (long)var21_19[7] & 255L;
                    switch (v13) {
                        default: {
                            ** continue;
                        }
                        ** case 0:
lbl108:
                        // 1 sources

                        ** continue;
                    }
                }
                5N.i = var17_12;
                5N.j = new Integer[30];
                5N.q = new HashMap<K, V>(13);
                var0_20 = Cipher.getInstance("DES/CBC/NoPadding");
                v15 = SecretKeyFactory.getInstance("DES");
                v16 = new byte[8];
                v17 = v16;
                v16[0] = (byte)(var22 >>> 56);
                for (var1_21 = 1; var1_21 < 8; ++var1_21) {
                    v17 = v17;
                    v17[var1_21] = (byte)(var22 << var1_21 * 8 >>> 56);
                }
                var0_20.init(2, (Key)v15.generateSecret(new DESKeySpec(v17)), new IvParameterSpec(new byte[8]));
                var6_22 = new long[2];
                var3_23 = 0;
                var4_24 = "h\u0003\u00e6<6\u0089`\u00985uN\u00fdi\u0005\u009du";
                var5_25 = "h\u0003\u00e6<6\u0089`\u00985uN\u00fdi\u0005\u009du".length();
                var2_26 = 0;
                while (true) {
                    break block25;
                    break;
                }
lbl130:
                // 1 sources

                while (true) {
                    var6_22[v18] = ((long)var10_29[0] & 255L) << 56 | ((long)var10_29[1] & 255L) << 48 | ((long)var10_29[2] & 255L) << 40 | ((long)var10_29[3] & 255L) << 32 | ((long)var10_29[4] & 255L) << 24 | ((long)var10_29[5] & 255L) << 16 | ((long)var10_29[6] & 255L) << 8 | (long)var10_29[7] & 255L;
                    if (var2_26 < var5_25) ** continue;
                    break block26;
                    break;
                }
            }
            var7_27 = var4_24.substring(var2_26, var2_26 += 8).getBytes("ISO-8859-1");
            v18 = var3_23++;
            var8_28 = ((long)var7_27[0] & 255L) << 56 | ((long)var7_27[1] & 255L) << 48 | ((long)var7_27[2] & 255L) << 40 | ((long)var7_27[3] & 255L) << 32 | ((long)var7_27[4] & 255L) << 24 | ((long)var7_27[5] & 255L) << 16 | ((long)var7_27[6] & 255L) << 8 | (long)var7_27[7] & 255L;
            var10_29 = var0_20.doFinal(new byte[]{(byte)(var8_28 >>> 56), (byte)(var8_28 >>> 48), (byte)(var8_28 >>> 40), (byte)(var8_28 >>> 32), (byte)(var8_28 >>> 24), (byte)(var8_28 >>> 16), (byte)(var8_28 >>> 8), (byte)var8_28});
            ** while (true)
        }
        5N.o = var6_22;
        5N.p = new Long[2];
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
            int n3 = ( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 5N.class, 2889)) & byArray[i];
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
        int n2 = n ^ (int)(l & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5N.class, 26194))) ^ ( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 5N.class, 2890));
        if (d[n2] == null) {
            Object[] objectArray;
            try {
                Long l2 = Thread.currentThread().threadId();
                objectArray = (Object[])e.get(l2);
                if (objectArray == null) {
                    objectArray = new Object[]{Cipher.getInstance( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5N.class, 14998)), SecretKeyFactory.getInstance( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5N.class, 14999)), new IvParameterSpec(new byte[8])};
                    e.put(l2, objectArray);
                }
            }
            catch (Exception exception) {
                throw new RuntimeException( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5N.class, 15000), exception);
            }
            byte[] byArray = new byte[8];
            byArray[0] = (byte)(l >>> 56);
            for (int i = 1; i < 8; ++i) {
                byArray[i] = (byte)(l << i * 8 >>> 56);
            }
            DESKeySpec dESKeySpec = new DESKeySpec(byArray);
            SecretKey secretKey = ((SecretKeyFactory)objectArray[1]).generateSecret(dESKeySpec);
            ((Cipher)objectArray[0]).init(2, (Key)secretKey, (IvParameterSpec)objectArray[2]);
            byte[] byArray2 = c[n2].getBytes( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5N.class, 15001));
            5N.d[n2] = 5N.a(((Cipher)objectArray[0]).doFinal(byArray2));
        }
        return d[n2];
    }

    private static native Object a(MethodHandles.Lookup var0, MutableCallSite var1, String var2, Object[] var3);

    private static CallSite a(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        try {
            mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(cfr_ldc_0().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string), methodType));
        }
        catch (Exception exception) {
            throw new RuntimeException(( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5N.class, 15002)) + ( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5N.class, 15003)) + string + ( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5N.class, 15004)) + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    private static int c(int n, long l) {
        int n2 = n ^ (int)(l & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5N.class, 26195))) ^ ( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 5N.class, 2891));
        if (j[n2] == null) {
            byte[] byArray;
            byte[] byArray2 = new byte[]{(byte)(l >>> 56), (byte)(l >>> 48), (byte)(l >>> 40), (byte)(l >>> 32), (byte)(l >>> 24), (byte)(l >>> 16), (byte)(l >>> 8), (byte)l};
            long l2 = i[n2];
            byte[] byArray3 = new byte[]{(byte)(l2 >>> 56), (byte)(l2 >>> 48), (byte)(l2 >>> 40), (byte)(l2 >>> 32), (byte)(l2 >>> 24), (byte)(l2 >>> 16), (byte)(l2 >>> 8), (byte)l2};
            Long l3 = Thread.currentThread().threadId();
            Object[] objectArray = (Object[])k.get(l3);
            try {
                if (objectArray == null) {
                    objectArray = new Object[]{Cipher.getInstance( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5N.class, 15005)), SecretKeyFactory.getInstance( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5N.class, 15006)), new IvParameterSpec(new byte[8])};
                    k.put(l3, objectArray);
                }
                DESKeySpec dESKeySpec = new DESKeySpec(byArray2);
                SecretKey secretKey = ((SecretKeyFactory)objectArray[1]).generateSecret(dESKeySpec);
                Cipher cipher = (Cipher)objectArray[0];
                cipher.init(2, (Key)secretKey, (IvParameterSpec)objectArray[2]);
                byArray = cipher.doFinal(byArray3);
            }
            catch (Exception exception) {
                throw new RuntimeException( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5N.class, 15007), exception);
            }
            int n3 = (byArray[4] & ( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 5N.class, 2892))) << 24 | (byArray[5] & ( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 5N.class, 2893))) << 16 | (byArray[6] & ( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 5N.class, 2894))) << 8 | byArray[7] & ( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 5N.class, 2895));
            5N.j[n2] = n3;
        }
        return j[n2];
    }

    private static int c(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, Object[] objectArray) {
        int n = (Integer)objectArray[0];
        long l = (Long)objectArray[1];
        int n2 = 5N.c(n, l);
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
            throw new RuntimeException(( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5N.class, 15008)) + ( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5N.class, 15009)) + string + ( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5N.class, 15010)) + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    private static long e(int n, long l) {
        int n2 = n ^ (int)(l & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5N.class, 26196))) ^ ( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 5N.class, 2896));
        if (p[n2] == null) {
            byte[] byArray;
            byte[] byArray2 = new byte[]{(byte)(l >>> 56), (byte)(l >>> 48), (byte)(l >>> 40), (byte)(l >>> 32), (byte)(l >>> 24), (byte)(l >>> 16), (byte)(l >>> 8), (byte)l};
            long l2 = o[n2];
            byte[] byArray3 = new byte[]{(byte)(l2 >>> 56), (byte)(l2 >>> 48), (byte)(l2 >>> 40), (byte)(l2 >>> 32), (byte)(l2 >>> 24), (byte)(l2 >>> 16), (byte)(l2 >>> 8), (byte)l2};
            Long l3 = Thread.currentThread().threadId();
            Object[] objectArray = (Object[])q.get(l3);
            try {
                if (objectArray == null) {
                    objectArray = new Object[]{Cipher.getInstance( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5N.class, 15011)), SecretKeyFactory.getInstance( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5N.class, 15012)), new IvParameterSpec(new byte[8])};
                    q.put(l3, objectArray);
                }
                DESKeySpec dESKeySpec = new DESKeySpec(byArray2);
                SecretKey secretKey = ((SecretKeyFactory)objectArray[1]).generateSecret(dESKeySpec);
                Cipher cipher = (Cipher)objectArray[0];
                cipher.init(2, (Key)secretKey, (IvParameterSpec)objectArray[2]);
                byArray = cipher.doFinal(byArray3);
            }
            catch (Exception exception) {
                throw new RuntimeException( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5N.class, 15013), exception);
            }
            long l4 = ((long)byArray[0] & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5N.class, 26197))) << 56 | ((long)byArray[1] & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5N.class, 26198))) << 48 | ((long)byArray[2] & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5N.class, 26199))) << 40 | ((long)byArray[3] & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5N.class, 26200))) << 32 | ((long)byArray[4] & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5N.class, 26201))) << 24 | ((long)byArray[5] & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5N.class, 26202))) << 16 | ((long)byArray[6] & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5N.class, 26203))) << 8 | (long)byArray[7] & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5N.class, 26204));
            5N.p[n2] = l4;
        }
        return p[n2];
    }

    private static long e(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, Object[] objectArray) {
        int n = (Integer)objectArray[0];
        long l = (Long)objectArray[1];
        long l2 = 5N.e(n, l);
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
            throw new RuntimeException(( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5N.class, 15014)) + ( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5N.class, 15015)) + string + ( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5N.class, 15016)) + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    private static native int e(long var0, long var2);

    private static void b() {
        Object[] objectArray = t;
        t[0] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5N.class, 15017);
        objectArray[1] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5N.class, 15018);
        objectArray[2] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5N.class, 15019);
        objectArray[3] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5N.class, 15020);
        objectArray[4] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5N.class, 15021);
        objectArray[5] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5N.class, 15022);
        objectArray[6] = Boolean.TYPE;
        5N.u[6] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5N.class, 15023);
        objectArray[7] = Void.TYPE;
        5N.u[7] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5N.class, 15024);
        objectArray[8] = Integer.TYPE;
        5N.u[8] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5N.class, 15025);
        objectArray[9] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5N.class, 15026);
        objectArray[10] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5N.class, 15027);
        objectArray[11] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5N.class, 15028);
        objectArray[12] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5N.class, 15029);
        objectArray[13] = Double.TYPE;
        5N.u[13] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5N.class, 15030);
        objectArray[14] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5N.class, 15031);
        objectArray[15] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5N.class, 15032);
        objectArray[16] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5N.class, 15033);
        objectArray[17] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5N.class, 15034);
        objectArray[18] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5N.class, 15035);
        objectArray[19] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5N.class, 15036);
        objectArray[20] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5N.class, 15037);
        objectArray[21] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5N.class, 15038);
        objectArray[22] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5N.class, 15039);
        objectArray[23] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5N.class, 15040);
        objectArray[24] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5N.class, 15041);
        objectArray[25] = Long.TYPE;
        5N.u[25] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5N.class, 15042);
        objectArray[26] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5N.class, 15043);
        objectArray[27] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5N.class, 15044);
        objectArray[28] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5N.class, 15045);
        objectArray[29] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5N.class, 15046);
        objectArray[30] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5N.class, 15047);
        objectArray[31] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5N.class, 15048);
        objectArray[32] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5N.class, 15049);
        objectArray[33] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5N.class, 15050);
        objectArray[34] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5N.class, 15051);
        objectArray[35] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5N.class, 15052);
        objectArray[36] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5N.class, 15053);
        objectArray[37] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5N.class, 15054);
        objectArray[38] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5N.class, 15055);
        objectArray[39] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5N.class, 15056);
        objectArray[40] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5N.class, 15057);
        objectArray[41] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5N.class, 15058);
        objectArray[42] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5N.class, 15059);
        objectArray[43] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5N.class, 15060);
        objectArray[44] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5N.class, 15061);
        objectArray[45] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5N.class, 15062);
        objectArray[46] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5N.class, 15063);
        objectArray[47] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5N.class, 15064);
        objectArray[48] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5N.class, 15065);
        objectArray[49] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5N.class, 15066);
        objectArray[50] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5N.class, 15067);
        objectArray[51] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5N.class, 15068);
        objectArray[52] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5N.class, 15069);
        objectArray[53] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5N.class, 15070);
        objectArray[54] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5N.class, 15071);
        objectArray[55] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5N.class, 15072);
        objectArray[56] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5N.class, 15073);
        objectArray[57] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5N.class, 15074);
        objectArray[58] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5N.class, 15075);
        objectArray[59] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5N.class, 15076);
        objectArray[60] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5N.class, 15077);
        objectArray[61] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5N.class, 15078);
        objectArray[62] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5N.class, 15079);
        objectArray[63] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5N.class, 15080);
        objectArray[64] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5N.class, 15081);
        objectArray[65] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5N.class, 15082);
        objectArray[66] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5N.class, 15083);
        objectArray[67] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5N.class, 15084);
        objectArray[68] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5N.class, 15085);
        objectArray[69] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5N.class, 15086);
        objectArray[70] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5N.class, 15087);
        objectArray[71] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5N.class, 15088);
        objectArray[72] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5N.class, 15089);
        objectArray[73] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5N.class, 15090);
        objectArray[74] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5N.class, 15091);
        objectArray[75] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5N.class, 15092);
        objectArray[76] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5N.class, 15093);
        objectArray[77] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5N.class, 15094);
        objectArray[78] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5N.class, 15095);
        objectArray[79] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5N.class, 15096);
        objectArray[80] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5N.class, 15097);
        objectArray[81] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5N.class, 15098);
        objectArray[82] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5N.class, 15099);
        objectArray[83] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5N.class, 15100);
        objectArray[84] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5N.class, 15101);
        objectArray[85] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5N.class, 15102);
        objectArray[86] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5N.class, 15103);
        objectArray[87] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5N.class, 15104);
        objectArray[88] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5N.class, 15105);
        objectArray[89] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5N.class, 15106);
        objectArray[90] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5N.class, 15107);
        objectArray[91] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5N.class, 15108);
        objectArray[92] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5N.class, 15109);
        objectArray[93] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5N.class, 15110);
        objectArray[94] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5N.class, 15111);
        objectArray[95] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5N.class, 15112);
        objectArray[96] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5N.class, 15113);
        objectArray[97] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5N.class, 15114);
        objectArray[98] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5N.class, 15115);
        objectArray[99] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5N.class, 15116);
        objectArray[100] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5N.class, 15117);
        objectArray[101] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5N.class, 15118);
        objectArray[102] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5N.class, 15119);
        objectArray[103] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5N.class, 15120);
        objectArray[104] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5N.class, 15121);
        objectArray[105] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5N.class, 15122);
        objectArray[106] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5N.class, 15123);
        objectArray[107] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5N.class, 15124);
        objectArray[108] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5N.class, 15125);
        objectArray[109] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5N.class, 15126);
        objectArray[110] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5N.class, 15127);
        objectArray[111] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5N.class, 15128);
        objectArray[112] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5N.class, 15129);
        objectArray[113] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5N.class, 15130);
        objectArray[114] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5N.class, 15131);
        objectArray[115] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5N.class, 15132);
        objectArray[116] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5N.class, 15133);
        objectArray[117] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5N.class, 15134);
        objectArray[118] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5N.class, 15135);
        objectArray[119] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5N.class, 15136);
        objectArray[120] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5N.class, 15137);
        objectArray[121] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5N.class, 15138);
        objectArray[122] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5N.class, 15139);
        objectArray[123] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5N.class, 15140);
        objectArray[124] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5N.class, 15141);
        objectArray[125] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5N.class, 15142);
        objectArray[126] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5N.class, 15143);
        objectArray[127] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5N.class, 15144);
        objectArray[128] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5N.class, 15145);
        objectArray[129] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5N.class, 15146);
        objectArray[130] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5N.class, 15147);
        objectArray[131] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5N.class, 15148);
        objectArray[132] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5N.class, 15149);
        Object[] objectArray2 = objectArray;
        objectArray[133] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5N.class, 15150);
    }

    private static Class f(long l, long l2) {
        Object object;
        Class<?> clazz;
        block2: {
            clazz = null;
            int n = 5N.e(l, l2);
            object = t[n];
            try {
                if (!(object instanceof String)) break block2;
                5N.t[n] = clazz = Class.forName(u[n]);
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
        int n = 5N.e(l, l2);
        Object object = t[n];
        if (object instanceof String) {
            String string = u[n];
            int n2 = string.indexOf(8);
            Class clazz = 5N.f(Long.parseLong(string.substring(0, n2), 36), 0L);
            int n3 = string.indexOf(8, ++n2);
            String string2 = string.substring(n2, n3);
            Class clazz2 = 5N.f(Long.parseLong(string.substring(++n3), 36), 0L);
            Class clazz3 = clazz;
            while (true) {
                Field field;
                if ((field = 5N.c(clazz3, string2, clazz2)) != null) {
                    5N.t[n] = field;
                    return field;
                }
                Class<?>[] classArray = clazz3.getInterfaces();
                if (classArray != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        field = 5N.d(classArray[i], string2, clazz2);
                        if (field == null) continue;
                        5N.t[n] = field;
                        return field;
                    }
                }
                if (clazz3.getName().equals( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5N.class, 15151))) break;
                if ((clazz3 = clazz3.getSuperclass()) != null) continue;
                clazz3 = 5N.f( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5N.class, 26205), 0L);
            }
            StringBuffer stringBuffer = new StringBuffer();
            stringBuffer.append( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5N.class, 15152)).append(clazz.getName()).append(' ').append(clazz2.getName()).append(' ').append(string2);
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

    private static native Method d(Class var0, String var1, Class var2, int var3, Class[] var4);

    private static Method h(long l, long l2) {
        int n = 5N.e(l, l2);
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
                clazz3 = 5N.f(Long.parseLong(string2.substring(0, n3), 36), 0L);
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
                    clazz2 = 5N.f(Long.parseLong(string2.substring(n6, n7), 36), 0L);
                    if (i < n2) {
                        classArray2[i] = clazz2;
                    }
                    n6 = n7 + 1;
                }
                clazz = clazz3;
                do {
                    if ((classArray = 5N.c(clazz, string, clazz2, n2, classArray2)) != null) {
                        5N.t[n] = classArray;
                        return classArray;
                    }
                    if (clazz.getName().equals( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5N.class, 15153))) break block10;
                } while ((clazz = clazz.getSuperclass()) != null);
                clazz = 5N.f( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5N.class, 26206), 0L);
            }
            clazz = clazz3;
            while (true) {
                if ((classArray = clazz.getInterfaces()) != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        Method method = 5N.d(classArray[i], string, clazz2, n2, classArray2);
                        if (method == null) continue;
                        5N.t[n] = method;
                        return method;
                    }
                }
                if (clazz.getName().equals( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5N.class, 15154))) break;
                if ((clazz = clazz.getSuperclass()) != null) continue;
                clazz = 5N.f( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5N.class, 26207), 0L);
            }
            StringBuffer stringBuffer = new StringBuffer();
            stringBuffer.append( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5N.class, 15155)).append(clazz3.getName()).append(' ').append(clazz2.getName()).append(' ').append(string).append('(');
            int n8 = 0;
            while (n8 < n2) {
                stringBuffer.append(classArray2[n8].getName());
                if (++n8 >= n2) continue;
                stringBuffer.append( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5N.class, 15156));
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
            if (c == 'C' || c == 'I' || c == '\u00cd' || c == '\u00fc') {
                field = 5N.g(l, l2);
                Class<?> clazz = field.getDeclaringClass();
                String string2 = field.getName();
                Class<?> clazz2 = field.getType();
                methodHandle = c == 'C' ? lookup.findGetter(clazz, string2, clazz2) : (c == 'I' ? lookup.findSetter(clazz, string2, clazz2) : (c == '\u00cd' ? lookup.findStaticGetter(clazz, string2, clazz2) : lookup.findStaticSetter(clazz, string2, clazz2)));
            } else {
                method = 5N.h(l, l2);
                Class<?> clazz = method.getDeclaringClass();
                String string3 = method.getName();
                MethodType methodType2 = MethodType.methodType(method.getReturnType(), method.getParameterTypes());
                methodHandle = c == '\u00d0' ? lookup.findVirtual(clazz, string3, methodType2) : (c == '\u00f4' ? lookup.findStatic(clazz, string3, methodType2) : lookup.findSpecial(clazz, string3, methodType2, clazz));
            }
            return MethodHandles.dropArguments(methodHandle, methodType.parameterCount() - 2, new Class[]{Long.TYPE, Long.TYPE});
        }
        catch (Exception exception) {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append(exception.getClass().getName()).append( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5N.class, 15157)).append(field != null ? field.toString() : (method != null ? method.toString() : ( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5N.class, 15158)))).append( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5N.class, 15159)).append(exception.toString());
            throw new RuntimeException(stringBuilder.toString());
        }
    }

    private static Object b(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, MethodType methodType, Object[] objectArray) {
        int n = objectArray.length - 2;
        long l = (Long)objectArray[n];
        long l2 = (Long)objectArray[++n];
        MethodHandle methodHandle = 5N.b(lookup, mutableCallSite, string, methodType, l, l2);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(methodHandle, methodType));
        return methodHandle.asSpreader(Object[].class, objectArray.length).invoke(objectArray);
    }

    private static CallSite g(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        try {
            mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(cfr_ldc_3().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string, methodType), methodType));
        }
        catch (Exception exception) {
            throw new RuntimeException(( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5N.class, 15160)) + ( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5N.class, 15161)) + string + ( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5N.class, 15162)) + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle cfr_ldc_0() {
        try {
            return MethodHandles.lookup().findStatic(5N.class, "a", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/Object;", null));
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
            return MethodHandles.lookup().findStatic(5N.class, "c", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)I", null));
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
            return MethodHandles.lookup().findStatic(5N.class, "e", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)J", null));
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
            return MethodHandles.lookup().findStatic(5N.class, "b", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;[Ljava/lang/Object;)Ljava/lang/Object;", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }
}

