/*
 * Decompiled with CFR 0.152.
 */
package dev.krypton;

import a.b804821ee8d998c32.a;
import dev.krypton.0Z;
import dev.krypton.0a;
import dev.krypton.2Q;
import dev.krypton.2l;
import dev.krypton.3T;
import dev.krypton.4T;
import dev.krypton.4X;
import dev.krypton.4e;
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
import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import java.util.Set;
import javax.crypto.Cipher;
import javax.crypto.SecretKey;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;
import net.minecraft.class_1657;
import org.joml.Matrix4f;

/*
 * Illegal identifiers - consider using --renameillegalidents true
 * Uses jvm11+ dynamic constants - pseudocode provided - see https://www.benf.org/other/cfr/dynamic-constants.html
 */
public class 6j
extends 5u {
    private 4e 2;
    private 4X 3E;
    private 4X 0;
    private 4j 34;
    private 4X 3r;
    private 4j 3N;
    private 4j 3X;
    private 4e 6;
    private 4e 3;
    private 4T 3a;
    private 4T 9;
    private 4T 3c;
    private 4T 8;
    private final Map 3Z;
    private final Set 3e;
    private final Matrix4f 3O;
    private final 2l 5;
    private final 2l 3A;
    private final 2l 3d;
    private final 2l 1;
    private final 2l 3P;
    private final 2l 4;
    private static final long b;
    private static final long[] c;
    private static final Integer[] d;
    private static final Map e;
    private static final Object[] i;
    private static final String[] j;
    private static transient /* synthetic */ String CdlslrUgiT = "LW+1JyYu6mHVMTAY5UwneZMFiBc3gyeJo7/AqXBycJU=";

    public 6j(long l) {
        long l2 = l = b ^ l;
        long l3 = (l2 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6j.class, 39750))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6j.class, 39751));
        int n = (int)(l3 >>> 48);
        int n2 = (int)(l3 << 16 >>> 48);
        int n3 = (int)(l3 << 32 >>> 32);
        long l4 = (l2 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6j.class, 39752))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6j.class, 39753));
        super(l4);
        this.3Z = new HashMap();
        this.3e = new HashSet();
        this.3O = new Matrix4f();
        this.5 = new 2l((short)n, (char)n2, n3);
        this.3A = new 2l((short)n, (char)n2, n3);
        this.3d = new 2l((short)n, (char)n2, n3);
        this.1 = new 2l((short)n, (char)n2, n3);
        this.3P = new 2l((short)n, (char)n2, n3);
        this.4 = new 2l((short)n, (char)n2, n3);
    }

    @Override
    public native void 0(Object[] var1);

    /*
     * Enabled force condition propagation
     * Lifted jumps to return sites
     */
    @3T
    public void 0(71 var1_1) {
        CallSite callSite;
        CallSite callSite2;
        CallSite callSite3;
        0Z[] zArray;
        long l;
        long l2;
        long l3;
        long l4;
        block30: {
            block27: {
                6j j;
                long l5;
                long l6;
                block26: {
                    6j j2;
                    long l7;
                    long l8;
                    block25: {
                        block23: {
                            block24: {
                                long l9 = l4 = b ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6j.class, 39754));
                                long l10 = (l9 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6j.class, 39755))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6j.class, 39756));
                                l6 = (l9 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6j.class, 39757))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6j.class, 39758));
                                l3 = (l9 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6j.class, 39759))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6j.class, 39760));
                                l2 = (l9 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6j.class, 39761))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6j.class, 39762));
                                l5 = (l9 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6j.class, 39763))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6j.class, 39764));
                                l = (l9 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6j.class, 39765))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6j.class, 39766));
                                l8 = (l9 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6j.class, 39767))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6j.class, 39768));
                                l7 = (l9 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6j.class, 39769))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6j.class, 39770));
                                zArray = 7G.1();
                                try {
                                    try {
                                        j2 = this;
                                        if (zArray != null) break block23;
                                        Object[] objectArray = new Object[2];
                                        objectArray[1] = 6j.c("\u00db", (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6j.class, 39772)), (long)l4);
                                        objectArray[0] = l10;
                                        if (6j.c("b", (Object)6j.c("\u00d9", (Object)j2, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6j.class, 39771)), (long)l4), (Object)objectArray, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6j.class, 39773)), (long)l4) != false) break block24;
                                        return;
                                    }
                                    catch (2Q q) {
                                        throw 6j.a(q);
                                    }
                                }
                                catch (2Q q) {
                                    throw 6j.a(q);
                                }
                            }
                            j2 = this;
                        }
                        try {
                            try {
                                if (zArray != null) break block25;
                                if (6j.c("\u00d9", (Object)6j.c("\u00d9", (Object)j2, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6j.class, 39774)), (long)l4), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6j.class, 39775)), (long)l4) == null) return;
                            }
                            catch (2Q q) {
                                throw 6j.a(q);
                            }
                            j2 = this;
                        }
                        catch (2Q q) {
                            throw 6j.a(q);
                        }
                    }
                    try {
                        if (6j.c("\u00d9", (Object)6j.c("\u00d9", (Object)j2, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6j.class, 39776)), (long)l4), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6j.class, 39777)), (long)l4) == null) {
                            return;
                        }
                    }
                    catch (2Q q) {
                        throw 6j.a(q);
                    }
                    callSite3 = 6j.c("\u00d9", (Object)var1_1, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6j.class, 39778)), (long)l4);
                    Object[] objectArray = new Object[1];
                    objectArray[0] = l8;
                    Object[] objectArray2 = new Object[3];
                    objectArray2[2] = 1;
                    objectArray2[1] = l6;
                    objectArray2[0] = (int)6j.c("b", (Object)6j.c("\u00d9", (Object)this, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6j.class, 39779)), (long)l4), (Object)objectArray, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6j.class, 39780)), (long)l4);
                    CallSite callSite4 = 6j.c("S", (Object)objectArray2, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6j.class, 39781)), (long)l4);
                    Object[] objectArray3 = new Object[3];
                    objectArray3[2] = callSite4;
                    objectArray3[1] = l7;
                    objectArray3[0] = 6j.c("\u00d9", (Object)this, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6j.class, 39782)), (long)l4);
                    callSite2 = 6j.c("b", (Object)this, (Object)objectArray3, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6j.class, 39783)), (long)l4);
                    try {
                        try {
                            j = this;
                            if (zArray != null) break block26;
                            if (6j.c("b", (Object)6j.c("\u00d9", (Object)j, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6j.class, 39784)), (long)l4), (long)l2, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6j.class, 39785)), (long)l4) == false) break block27;
                        }
                        catch (2Q q) {
                            throw 6j.a(q);
                        }
                        j = this;
                    }
                    catch (2Q q) {
                        throw 6j.a(q);
                    }
                }
                Object[] objectArray = new Object[3];
                objectArray[2] = 1;
                objectArray[1] = l6;
                objectArray[0] = (int)6j.a("v", (int)( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 6j.class, 4809)), (long)(( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6j.class, 39787)) ^ l4));
                Object[] objectArray4 = new Object[2];
                objectArray4[1] = l5;
                objectArray4[0] = 6j.c("S", (Object)objectArray, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6j.class, 39788)), (long)l4);
                callSite = 6j.c("b", (Object)6j.c("\u00d9", (Object)j, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6j.class, 39786)), (long)l4), (Object)objectArray4, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6j.class, 39789)), (long)l4);
                break block30;
            }
            callSite = null;
        }
        CallSite callSite5 = callSite;
        CallSite callSite6 = 6j.c("b", (Object)6j.c("b", (Object)6j.c("\u00d9", (Object)6j.c("\u00d9", (Object)this, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6j.class, 39790)), (long)l4), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6j.class, 39791)), (long)l4), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6j.class, 39792)), (long)l4), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6j.class, 39793)), (long)l4);
        while (6j.c("b", (Object)callSite6, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6j.class, 39794)), (long)l4) != false) {
            block29: {
                Object object;
                Object object2;
                Object object3;
                Object object4;
                Object object5;
                Object object6;
                CallSite callSite7;
                CallSite callSite8;
                block28: {
                    class_1657 class_16572 = (class_1657)6j.c("b", (Object)callSite6, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6j.class, 39795)), (long)l4);
                    try {
                        if (class_16572 == 6j.c("\u00d9", (Object)6j.c("\u00d9", (Object)this, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6j.class, 39796)), (long)l4), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6j.class, 39797)), (long)l4)) {
                            continue;
                        }
                    }
                    catch (2Q q) {
                        throw 6j.a(q);
                    }
                    CallSite callSite9 = 6j.c("S", (double)((double)callSite3), (double)6j.c("\u00d9", (Object)class_16572, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6j.class, 39798)), (long)l4), (double)6j.c("b", (Object)class_16572, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6j.class, 39799)), (long)l4), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6j.class, 39800)), (long)l4);
                    CallSite callSite10 = 6j.c("S", (double)((double)callSite3), (double)6j.c("\u00d9", (Object)class_16572, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6j.class, 39801)), (long)l4), (double)6j.c("b", (Object)class_16572, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6j.class, 39802)), (long)l4), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6j.class, 39803)), (long)l4);
                    callSite8 = 6j.c("S", (double)((double)callSite3), (double)6j.c("\u00d9", (Object)class_16572, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6j.class, 39804)), (long)l4), (double)6j.c("b", (Object)class_16572, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6j.class, 39805)), (long)l4), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6j.class, 39806)), (long)l4);
                    CallSite callSite11 = 6j.c("b", (Object)class_16572, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6j.class, 39807)), (long)l4);
                    reference var45_28 = callSite9 - 6j.c("b", (Object)class_16572, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6j.class, 39808)), (long)l4);
                    reference var47_29 = callSite10 - 6j.c("b", (Object)class_16572, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6j.class, 39809)), (long)l4);
                    reference var49_30 = callSite8 - 6j.c("b", (Object)class_16572, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6j.class, 39810)), (long)l4);
                    try {
                        try {
                            callSite7 = 6j.c("\u00d9", (Object)var1_1, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6j.class, 39811)), (long)l4);
                            Object object = (float)(6j.c("\u00d9", (Object)callSite11, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6j.class, 39812)), (long)l4) + var45_28);
                            object = (float)(6j.c("\u00d9", (Object)callSite11, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6j.class, 39813)), (long)l4) + var47_29);
                            object = (float)(6j.c("\u00d9", (Object)callSite11, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6j.class, 39814)), (long)l4) + var49_30);
                            object = (float)(6j.c("\u00d9", (Object)callSite11, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6j.class, 39815)), (long)l4) + var45_28);
                            object = (float)(6j.c("\u00d9", (Object)callSite11, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6j.class, 39816)), (long)l4) + var47_29);
                            object = (float)(6j.c("\u00d9", (Object)callSite11, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6j.class, 39817)), (long)l4) + var49_30);
                            if (zArray != null) break block28;
                            Object[] objectArray = new Object[11];
                            objectArray[10] = l;
                            objectArray[9] = 0;
                            objectArray[8] = 6j.c("\u00db", (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6j.class, 39818)), (long)l4);
                            objectArray[7] = callSite2;
                            objectArray[6] = callSite2;
                            objectArray[5] = (double)object;
                            objectArray[4] = object2;
                            objectArray[3] = object3;
                            objectArray[2] = object4;
                            objectArray[1] = object5;
                            objectArray[0] = object6;
                            6j.c("b", (Object)callSite7, (Object)objectArray, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6j.class, 39819)), (long)l4);
                            if (6j.c("b", (Object)6j.c("\u00d9", (Object)this, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6j.class, 39820)), (long)l4), (long)l2, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6j.class, 39821)), (long)l4) == false) break block29;
                        }
                        catch (2Q q) {
                            throw 6j.a(q);
                        }
                        callSite7 = 6j.c("\u00d9", (Object)var1_1, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6j.class, 39822)), (long)l4);
                        Object object = 6j.c("\u00d9", (Object)6j.c("\u00db", (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6j.class, 39823)), (long)l4), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6j.class, 39824)), (long)l4);
                        object = 6j.c("\u00d9", (Object)6j.c("\u00db", (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6j.class, 39825)), (long)l4), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6j.class, 39826)), (long)l4);
                        object = 6j.c("\u00d9", (Object)6j.c("\u00db", (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6j.class, 39827)), (long)l4), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6j.class, 39828)), (long)l4);
                        object = callSite9;
                        object = callSite10;
                        object = 6j.c("b", (Object)class_16572, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6j.class, 39829)), (long)l4) / ( /* dynamic constant */ (float)Constants.cf("c", MethodHandles.lookup(), "cf", 6j.class, 642));
                    }
                    catch (2Q q) {
                        throw 6j.a(q);
                    }
                }
                CallSite callSite12 = callSite5;
                CallSite callSite13 = callSite8;
                double d2 = object2 + (double)object;
                double d3 = object3;
                double d4 = object4;
                double d5 = object5;
                Object[] objectArray = new Object[8];
                objectArray[7] = callSite12;
                objectArray[6] = (double)callSite13;
                objectArray[5] = d2;
                objectArray[4] = d3;
                objectArray[3] = d4;
                objectArray[2] = d5;
                objectArray[1] = l3;
                objectArray[0] = object6;
                6j.c("b", (Object)callSite7, (Object)objectArray, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6j.class, 39830)), (long)l4);
            }
            if (zArray == null) continue;
        }
    }

    /*
     * Exception decompiling
     */
    @3T
    public void 1(0a var1_1) {
        /*
         * This method has failed to decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
         * 
         * org.benf.cfr.reader.util.ConfusedCFRException: Tried to end blocks [48[TRYBLOCK]], but top level block is 49[SWITCH]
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
    private 2l 8(Object[] var1_1) {
        block38: {
            block39: {
                block37: {
                    block35: {
                        block36: {
                            block33: {
                                block34: {
                                    block31: {
                                        block32: {
                                            var3_2 = (Long)var1_1[1];
                                            var5_3 = (2l)var1_1[0];
                                            var2_4 = (2l)var1_1[2];
                                            var6_5 = ((var3_2 = 6j.b ^ var3_2) ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6j.class, 40041))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6j.class, 40042));
                                            var9_6 /* !! */  = 6j.c("\u00d9", (Object)var2_4, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6j.class, 40043)), (long)var3_2);
                                            var10_7 /* !! */  = 6j.c("\u00d9", (Object)var2_4, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6j.class, 40044)), (long)var3_2);
                                            var8_8 = 7G.1();
                                            var11_9 = 6j.c("\u00d9", (Object)var2_4, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6j.class, 40045)), (long)var3_2);
                                            try {
                                                try {
                                                    try {
                                                        try {
                                                            try {
                                                                try {
                                                                    v0 /* !! */  = var9_6 /* !! */ ;
                                                                    if (var8_8 != null) break block31;
                                                                    if (v0 /* !! */  != false) break block32;
                                                                }
                                                                catch (2Q v1) {
                                                                    throw 6j.a(v1);
                                                                }
                                                                v0 /* !! */  = var10_7 /* !! */ ;
                                                                if (var8_8 != null) break block31;
                                                            }
                                                            catch (2Q v2) {
                                                                throw 6j.a(v2);
                                                            }
                                                            if (v0 /* !! */  != false) break block32;
                                                        }
                                                        catch (2Q v3) {
                                                            throw 6j.a(v3);
                                                        }
                                                        v0 /* !! */  = var11_9;
                                                        if (var3_2 >= ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6j.class, 40046)) || var8_8 != null) break block31;
                                                    }
                                                    catch (2Q v4) {
                                                        throw 6j.a(v4);
                                                    }
                                                    if (v0 /* !! */  != false) break block32;
                                                }
                                                catch (2Q v5) {
                                                    throw 6j.a(v5);
                                                }
                                                v6 = new Object[5];
                                                v6[4] = (int)6j.c("\u00d9", (Object)var2_4, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6j.class, 40047)), (long)var3_2);
                                                v6[3] = 3;
                                                v6[2] = 3;
                                                v6[1] = 3;
                                                v6[0] = var6_5;
                                                return 6j.c("b", (Object)var5_3, (Object)v6, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6j.class, 40048)), (long)var3_2);
                                            }
                                            catch (2Q v7) {
                                                throw 6j.a(v7);
                                            }
                                        }
                                        v0 /* !! */  = var9_6 /* !! */ ;
                                    }
                                    try {
                                        try {
                                            try {
                                                if (var8_8 != null) break block33;
                                                if (v0 /* !! */  <= 0) break block34;
                                            }
                                            catch (2Q v8) {
                                                throw 6j.a(v8);
                                            }
                                            v0 /* !! */  = var9_6 /* !! */ ;
                                            if (( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6j.class, 40049)) <= var3_2 || var8_8 != null) break block33;
                                        }
                                        catch (2Q v9) {
                                            throw 6j.a(v9);
                                        }
                                        if (v0 /* !! */  >= 3) break block34;
                                    }
                                    catch (2Q v10) {
                                        throw 6j.a(v10);
                                    }
                                    var9_6 /* !! */  = (CallSite)3;
                                }
                                v0 /* !! */  = var10_7 /* !! */ ;
                            }
                            try {
                                try {
                                    try {
                                        if (var8_8 != null) break block35;
                                        if (v0 /* !! */  <= 0) break block36;
                                    }
                                    catch (2Q v11) {
                                        throw 6j.a(v11);
                                    }
                                    v0 /* !! */  = var10_7 /* !! */ ;
                                    if (var3_2 > ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6j.class, 40050)) || var8_8 != null) break block35;
                                }
                                catch (2Q v12) {
                                    throw 6j.a(v12);
                                }
                                if (v0 /* !! */  >= 3) break block36;
                            }
                            catch (2Q v13) {
                                throw 6j.a(v13);
                            }
                            var10_7 /* !! */  = (CallSite)3;
                        }
                        v0 /* !! */  = var11_9;
                    }
                    try {
                        v14 = var8_8;
                        if (var3_2 <= ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6j.class, 40051))) {
                            if (v14 != null) break block37;
                            if (v0 /* !! */  <= 0) break block38;
                        }
                        ** GOTO lbl110
                    }
                    catch (2Q v15) {
                        throw 6j.a(v15);
                    }
                    v0 /* !! */  = var11_9;
                }
                try {
                    try {
                        v14 = var8_8;
lbl110:
                        // 2 sources

                        if (v14 != null) break block39;
                        if (v0 /* !! */  >= 3) break block38;
                    }
                    catch (2Q v16) {
                        throw 6j.a(v16);
                    }
                    v0 /* !! */  = (CallSite)3;
                }
                catch (2Q v17) {
                    throw 6j.a(v17);
                }
            }
            var11_9 = v0 /* !! */ ;
        }
        v18 = new Object[5];
        v18[4] = (int)6j.c("\u00d9", (Object)var2_4, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6j.class, 40058)), (long)var3_2);
        v18[3] = (int)6j.c("S", (int)((int)((double)var11_9 / ( /* dynamic constant */ (double)Constants.cd("c", MethodHandles.lookup(), "cd", 6j.class, 2376)))), (int)6j.a("v", (int)( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 6j.class, 4824)), (long)(( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6j.class, 40056)) ^ var3_2)), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6j.class, 40057)), (long)var3_2);
        v18[2] = (int)6j.c("S", (int)((int)((double)var10_7 /* !! */  / ( /* dynamic constant */ (double)Constants.cd("c", MethodHandles.lookup(), "cd", 6j.class, 2375)))), (int)6j.a("v", (int)( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 6j.class, 4823)), (long)(( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6j.class, 40054)) ^ var3_2)), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6j.class, 40055)), (long)var3_2);
        v18[1] = (int)6j.c("S", (int)((int)((double)var9_6 /* !! */  / ( /* dynamic constant */ (double)Constants.cd("c", MethodHandles.lookup(), "cd", 6j.class, 2374)))), (int)6j.a("v", (int)( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 6j.class, 4822)), (long)(( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6j.class, 40052)) ^ var3_2)), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6j.class, 40053)), (long)var3_2);
        v18[0] = var6_5;
        return 6j.c("b", (Object)var5_3, (Object)v18, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6j.class, 40059)), (long)var3_2);
    }

    private Boolean 5(long l) {
        Object object;
        block8: {
            block7: {
                6j j;
                0Z[] zArray;
                long l2;
                block6: {
                    long l3 = l = b ^ l;
                    long l4 = (l3 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6j.class, 40060))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6j.class, 40061));
                    l2 = (l3 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6j.class, 40062))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6j.class, 40063));
                    zArray = 7G.1();
                    try {
                        try {
                            j = this;
                            if (zArray != null) break block6;
                            Object[] objectArray = new Object[2];
                            objectArray[1] = 6j.c("\u00db", (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6j.class, 40065)), (long)l);
                            objectArray[0] = l4;
                            if (6j.c("b", (Object)6j.c("\u00d9", (Object)j, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6j.class, 40064)), (long)l), (Object)objectArray, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6j.class, 40066)), (long)l) == false) break block7;
                        }
                        catch (2Q q) {
                            throw 6j.a(q);
                        }
                        j = this;
                    }
                    catch (2Q q) {
                        throw 6j.a(q);
                    }
                }
                try {
                    object = 6j.c("b", (Object)6j.c("\u00d9", (Object)j, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6j.class, 40067)), (long)l), (long)l2, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6j.class, 40068)), (long)l);
                    if (zArray != null) break block8;
                    if (object == false) break block7;
                }
                catch (2Q q) {
                    throw 6j.a(q);
                }
                object = true;
                break block8;
            }
            object = false;
        }
        return 6j.c("S", (boolean)object, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6j.class, 40069)), (long)l);
    }

    private Boolean 1(long l) {
        long l2 = ((l = b ^ l) ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6j.class, 40070))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6j.class, 40071));
        Object[] objectArray = new Object[2];
        objectArray[1] = 6j.c("\u00db", (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6j.class, 40073)), (long)l);
        objectArray[0] = l2;
        return 6j.c("S", (boolean)6j.c("b", (Object)6j.c("\u00d9", (Object)this, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6j.class, 40072)), (long)l), (Object)objectArray, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6j.class, 40074)), (long)l), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6j.class, 40075)), (long)l);
    }

    private Boolean 9(int n, int n2, byte by) {
        long l = ((long)n << 32 | (long)n2 << 40 >>> 32 | (long)by << 56 >>> 56) ^ b;
        long l2 = (l ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6j.class, 40076))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6j.class, 40077));
        Object[] objectArray = new Object[2];
        objectArray[1] = 6j.c("\u00db", (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6j.class, 40079)), (long)l);
        objectArray[0] = l2;
        return 6j.c("S", (boolean)6j.c("b", (Object)6j.c("\u00d9", (Object)this, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6j.class, 40078)), (long)l), (Object)objectArray, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6j.class, 40080)), (long)l), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6j.class, 40081)), (long)l);
    }

    /*
     * Unable to fully structure code
     */
    static {
        block9: {
            block8: {
                a.init(6j.class, 101);
                6j.b = dev.krypton.d.a(-1420796764492732213L, 910369046703164801L, MethodHandles.lookup().lookupClass()).a(137552632847373L);
                6j.i = new Object[188];
                6j.j = new String[188];
                6j.b();
                6j.e = new HashMap<K, V>(13);
                var0 = 6j.b ^ 111664098233922L;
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
                var8_3 = new long[35];
                var5_4 = 0;
                var6_5 = "\u00f3/\u00cc4Y\u00e6\u00d8\u0094u\u00e7\u00cf\u00e9\u0086\u0016^\u009fA>\u00f6\u001e\u00ff\u00e9>+\u00ff\u00a5\u00d0\u00e3\u0096\u00c8l\u008dS_J\u00a0\u00ac\u001a7\u000b\u0087j\u00a8\u00cf\u00ea\n\u00a6\u00aec\u00c6\u00c7vD\u00d2\u00d1B\u00dc\u0012/\u00ac\bU\u00c0\u00f2\u001e\u0015O\u00d2\u009c\u00de\u00d5[\u0093&\\A\u00a2.\u00d2:u\u00c4/fn\u00dd_pT\u0000]}l\u008f\u001f+\u00cc\u00d8<\u00bf\u00c2\u000b\u000f\u0010\u0096]\u00c1,\u00f8\u00df\u00bb\u009f\u009cP\u00d8\u00bd\u00d4\u00fb\u001aL\u00986q\u00fa\u00d2\u00b2\u008cb\u00d5\u00da!\u00cb\u00ea\u001c\u009a\u00d7\u000f\u0002\u00cb\u00bfx\u0016\u00eb\u00e1\u00eei\u00c2\u0015y0\u00ea\u00f8+<\u00db\t\u00ab\u0081\u00af\u00f2\u00be\u00f1|\u00ca2\u0012\u00aa\u0088\u00ab\u00f7|KT\u00af\u00d0\u00fb\u00c7\u00cd\u009e\u00d7p\u00cd\u0015\u00d5`\u00a7\u00bd0R\t\u00c3f\u0081S\u00862\u00d1\u00f7r\u007fl\u00f0\u00e1LA\u00fcA\u0019\u00b4\u00e5/WO;\u00af\u009d\u0012Q8\u0003hu\u00b5?\u00ef\u00b2\u00e1\u00ec\u0011\u0096KZ\u00f3_\u00a2\u00ec\u00f0\u00b3/\u0014p\u009a:\u00c1y\u00ef\u00ff1\u007f\u00a06\u001fl\u0083\u00db\u0086=\u0086\u00dd\u0017\u00e2[\u00be\u00e0";
                var7_6 = "\u00f3/\u00cc4Y\u00e6\u00d8\u0094u\u00e7\u00cf\u00e9\u0086\u0016^\u009fA>\u00f6\u001e\u00ff\u00e9>+\u00ff\u00a5\u00d0\u00e3\u0096\u00c8l\u008dS_J\u00a0\u00ac\u001a7\u000b\u0087j\u00a8\u00cf\u00ea\n\u00a6\u00aec\u00c6\u00c7vD\u00d2\u00d1B\u00dc\u0012/\u00ac\bU\u00c0\u00f2\u001e\u0015O\u00d2\u009c\u00de\u00d5[\u0093&\\A\u00a2.\u00d2:u\u00c4/fn\u00dd_pT\u0000]}l\u008f\u001f+\u00cc\u00d8<\u00bf\u00c2\u000b\u000f\u0010\u0096]\u00c1,\u00f8\u00df\u00bb\u009f\u009cP\u00d8\u00bd\u00d4\u00fb\u001aL\u00986q\u00fa\u00d2\u00b2\u008cb\u00d5\u00da!\u00cb\u00ea\u001c\u009a\u00d7\u000f\u0002\u00cb\u00bfx\u0016\u00eb\u00e1\u00eei\u00c2\u0015y0\u00ea\u00f8+<\u00db\t\u00ab\u0081\u00af\u00f2\u00be\u00f1|\u00ca2\u0012\u00aa\u0088\u00ab\u00f7|KT\u00af\u00d0\u00fb\u00c7\u00cd\u009e\u00d7p\u00cd\u0015\u00d5`\u00a7\u00bd0R\t\u00c3f\u0081S\u00862\u00d1\u00f7r\u007fl\u00f0\u00e1LA\u00fcA\u0019\u00b4\u00e5/WO;\u00af\u009d\u0012Q8\u0003hu\u00b5?\u00ef\u00b2\u00e1\u00ec\u0011\u0096KZ\u00f3_\u00a2\u00ec\u00f0\u00b3/\u0014p\u009a:\u00c1y\u00ef\u00ff1\u007f\u00a06\u001fl\u0083\u00db\u0086=\u0086\u00dd\u0017\u00e2[\u00be\u00e0".length();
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
                    var6_5 = "\u00e1G\u00e9\u0081-1\u0096&\u001elPA\u00ce\u008a\u00a8\u00c9";
                    var7_6 = "\u00e1G\u00e9\u0081-1\u0096&\u001elPA\u00ce\u008a\u00a8\u00c9".length();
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
        6j.c = var8_3;
        6j.d = new Integer[35];
    }

    private static 2Q a(2Q q) {
        return q;
    }

    private static int a(int n, long l) {
        int n2 = n ^ (int)(l & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6j.class, 40082))) ^ ( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 6j.class, 4825));
        if (d[n2] == null) {
            byte[] byArray;
            byte[] byArray2 = new byte[]{(byte)(l >>> 56), (byte)(l >>> 48), (byte)(l >>> 40), (byte)(l >>> 32), (byte)(l >>> 24), (byte)(l >>> 16), (byte)(l >>> 8), (byte)l};
            long l2 = c[n2];
            byte[] byArray3 = new byte[]{(byte)(l2 >>> 56), (byte)(l2 >>> 48), (byte)(l2 >>> 40), (byte)(l2 >>> 32), (byte)(l2 >>> 24), (byte)(l2 >>> 16), (byte)(l2 >>> 8), (byte)l2};
            Long l3 = Thread.currentThread().threadId();
            Object[] objectArray = (Object[])e.get(l3);
            try {
                if (objectArray == null) {
                    objectArray = new Object[]{Cipher.getInstance( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6j.class, 23696)), SecretKeyFactory.getInstance( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6j.class, 23697)), new IvParameterSpec(new byte[8])};
                    e.put(l3, objectArray);
                }
                DESKeySpec dESKeySpec = new DESKeySpec(byArray2);
                SecretKey secretKey = ((SecretKeyFactory)objectArray[1]).generateSecret(dESKeySpec);
                Cipher cipher = (Cipher)objectArray[0];
                cipher.init(2, (Key)secretKey, (IvParameterSpec)objectArray[2]);
                byArray = cipher.doFinal(byArray3);
            }
            catch (Exception exception) {
                throw new RuntimeException( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6j.class, 23698), exception);
            }
            int n3 = (byArray[4] & ( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 6j.class, 4826))) << 24 | (byArray[5] & ( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 6j.class, 4827))) << 16 | (byArray[6] & ( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 6j.class, 4828))) << 8 | byArray[7] & ( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 6j.class, 4829));
            6j.d[n2] = n3;
        }
        return d[n2];
    }

    private static int a(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, Object[] objectArray) {
        int n = (Integer)objectArray[0];
        long l = (Long)objectArray[1];
        int n2 = 6j.a(n, l);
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
            throw new RuntimeException(( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6j.class, 23699)) + ( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6j.class, 23700)) + string + ( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6j.class, 23701)) + methodType.toString(), exception);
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
            case 0 -> 10;
            case 1 -> 43;
            case 2 -> 33;
            case 3 -> 47;
            case 4 -> 9;
            case 5 -> 16;
            case 6 -> 32;
            case 7 -> 5;
            case 8 -> 56;
            case 9 -> 11;
            case 10 -> 51;
            case 11 -> 58;
            case 12 -> 19;
            case 13 -> 29;
            case 14 -> 18;
            case 15 -> 1;
            case 16 -> 35;
            case 17 -> 31;
            case 18 -> 17;
            case 19 -> 4;
            case 20 -> 41;
            case 21 -> 28;
            case 22 -> 3;
            case 23 -> 44;
            case 24 -> 14;
            case 25 -> 27;
            case 26 -> 26;
            case 27 -> 7;
            case 28 -> 48;
            case 29 -> 52;
            case 30 -> 22;
            case 31 -> 49;
            case 32 -> 59;
            case 33 -> 57;
            case 34 -> 24;
            case 35 -> 38;
            case 36 -> 62;
            case 37 -> 61;
            case 38 -> 42;
            case 39 -> 34;
            case 40 -> 36;
            case 41 -> 0;
            case 42 -> 23;
            case 43 -> 46;
            case 44 -> 60;
            case 45 -> 13;
            case 46 -> 37;
            case 47 -> 6;
            case 48 -> 25;
            case 49 -> 45;
            case 50 -> 50;
            case 51 -> 21;
            case 52 -> 8;
            case 53 -> 53;
            case 54 -> 15;
            case 55 -> 40;
            case 56 -> 20;
            case 57 -> 55;
            case 58 -> 54;
            case 59 -> 39;
            case 60 -> 12;
            case 61 -> 2;
            case 62 -> 63;
            default -> 30;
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
        6j.j[n3] = new String(cArray);
        return n3;
    }

    private static void b() {
        Object[] objectArray = i;
        i[0] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6j.class, 23702);
        objectArray[1] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6j.class, 23703);
        objectArray[2] = Boolean.TYPE;
        6j.j[2] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6j.class, 23704);
        objectArray[3] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6j.class, 23705);
        objectArray[4] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6j.class, 23706);
        objectArray[5] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6j.class, 23707);
        objectArray[6] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6j.class, 23708);
        objectArray[7] = Double.TYPE;
        6j.j[7] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6j.class, 23709);
        objectArray[8] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6j.class, 23710);
        objectArray[9] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6j.class, 23711);
        objectArray[10] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6j.class, 23712);
        objectArray[11] = Float.TYPE;
        6j.j[11] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6j.class, 23713);
        objectArray[12] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6j.class, 23714);
        objectArray[13] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6j.class, 23715);
        objectArray[14] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6j.class, 23716);
        objectArray[15] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6j.class, 23717);
        objectArray[16] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6j.class, 23718);
        objectArray[17] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6j.class, 23719);
        objectArray[18] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6j.class, 23720);
        objectArray[19] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6j.class, 23721);
        objectArray[20] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6j.class, 23722);
        objectArray[21] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6j.class, 23723);
        objectArray[22] = Void.TYPE;
        6j.j[22] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6j.class, 23724);
        objectArray[23] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6j.class, 23725);
        objectArray[24] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6j.class, 23726);
        objectArray[25] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6j.class, 23727);
        objectArray[26] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6j.class, 23728);
        objectArray[27] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6j.class, 23729);
        objectArray[28] = Long.TYPE;
        6j.j[28] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6j.class, 23730);
        objectArray[29] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6j.class, 23731);
        objectArray[30] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6j.class, 23732);
        objectArray[31] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6j.class, 23733);
        objectArray[32] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6j.class, 23734);
        objectArray[33] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6j.class, 23735);
        objectArray[34] = Integer.TYPE;
        6j.j[34] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6j.class, 23736);
        objectArray[35] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6j.class, 23737);
        objectArray[36] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6j.class, 23738);
        objectArray[37] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6j.class, 23739);
        objectArray[38] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6j.class, 23740);
        objectArray[39] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6j.class, 23741);
        objectArray[40] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6j.class, 23742);
        objectArray[41] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6j.class, 23743);
        objectArray[42] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6j.class, 23744);
        objectArray[43] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6j.class, 23745);
        objectArray[44] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6j.class, 23746);
        objectArray[45] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6j.class, 23747);
        objectArray[46] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6j.class, 23748);
        objectArray[47] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6j.class, 23749);
        objectArray[48] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6j.class, 23750);
        objectArray[49] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6j.class, 23751);
        objectArray[50] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6j.class, 23752);
        objectArray[51] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6j.class, 23753);
        objectArray[52] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6j.class, 23754);
        objectArray[53] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6j.class, 23755);
        objectArray[54] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6j.class, 23756);
        objectArray[55] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6j.class, 23757);
        objectArray[56] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6j.class, 23758);
        objectArray[57] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6j.class, 23759);
        objectArray[58] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6j.class, 23760);
        objectArray[59] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6j.class, 23761);
        objectArray[60] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6j.class, 23762);
        objectArray[61] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6j.class, 23763);
        objectArray[62] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6j.class, 23764);
        objectArray[63] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6j.class, 23765);
        objectArray[64] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6j.class, 23766);
        objectArray[65] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6j.class, 23767);
        objectArray[66] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6j.class, 23768);
        objectArray[67] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6j.class, 23769);
        objectArray[68] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6j.class, 23770);
        objectArray[69] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6j.class, 23771);
        objectArray[70] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6j.class, 23772);
        objectArray[71] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6j.class, 23773);
        objectArray[72] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6j.class, 23774);
        objectArray[73] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6j.class, 23775);
        objectArray[74] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6j.class, 23776);
        objectArray[75] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6j.class, 23777);
        objectArray[76] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6j.class, 23778);
        objectArray[77] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6j.class, 23779);
        objectArray[78] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6j.class, 23780);
        objectArray[79] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6j.class, 23781);
        objectArray[80] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6j.class, 23782);
        objectArray[81] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6j.class, 23783);
        objectArray[82] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6j.class, 23784);
        objectArray[83] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6j.class, 23785);
        objectArray[84] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6j.class, 23786);
        objectArray[85] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6j.class, 23787);
        objectArray[86] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6j.class, 23788);
        objectArray[87] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6j.class, 23789);
        objectArray[88] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6j.class, 23790);
        objectArray[89] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6j.class, 23791);
        objectArray[90] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6j.class, 23792);
        objectArray[91] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6j.class, 23793);
        objectArray[92] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6j.class, 23794);
        objectArray[93] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6j.class, 23795);
        objectArray[94] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6j.class, 23796);
        objectArray[95] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6j.class, 23797);
        objectArray[96] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6j.class, 23798);
        objectArray[97] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6j.class, 23799);
        objectArray[98] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6j.class, 23800);
        objectArray[99] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6j.class, 23801);
        objectArray[100] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6j.class, 23802);
        objectArray[101] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6j.class, 23803);
        objectArray[102] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6j.class, 23804);
        objectArray[103] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6j.class, 23805);
        objectArray[104] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6j.class, 23806);
        objectArray[105] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6j.class, 23807);
        objectArray[106] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6j.class, 23808);
        objectArray[107] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6j.class, 23809);
        objectArray[108] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6j.class, 23810);
        objectArray[109] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6j.class, 23811);
        objectArray[110] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6j.class, 23812);
        objectArray[111] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6j.class, 23813);
        objectArray[112] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6j.class, 23814);
        objectArray[113] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6j.class, 23815);
        objectArray[114] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6j.class, 23816);
        objectArray[115] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6j.class, 23817);
        objectArray[116] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6j.class, 23818);
        objectArray[117] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6j.class, 23819);
        objectArray[118] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6j.class, 23820);
        objectArray[119] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6j.class, 23821);
        objectArray[120] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6j.class, 23822);
        objectArray[121] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6j.class, 23823);
        objectArray[122] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6j.class, 23824);
        objectArray[123] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6j.class, 23825);
        objectArray[124] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6j.class, 23826);
        objectArray[125] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6j.class, 23827);
        objectArray[126] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6j.class, 23828);
        objectArray[127] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6j.class, 23829);
        objectArray[128] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6j.class, 23830);
        objectArray[129] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6j.class, 23831);
        objectArray[130] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6j.class, 23832);
        objectArray[131] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6j.class, 23833);
        objectArray[132] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6j.class, 23834);
        objectArray[133] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6j.class, 23835);
        objectArray[134] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6j.class, 23836);
        objectArray[135] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6j.class, 23837);
        objectArray[136] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6j.class, 23838);
        objectArray[137] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6j.class, 23839);
        objectArray[138] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6j.class, 23840);
        objectArray[139] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6j.class, 23841);
        objectArray[140] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6j.class, 23842);
        objectArray[141] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6j.class, 23843);
        objectArray[142] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6j.class, 23844);
        objectArray[143] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6j.class, 23845);
        objectArray[144] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6j.class, 23846);
        objectArray[145] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6j.class, 23847);
        objectArray[146] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6j.class, 23848);
        objectArray[147] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6j.class, 23849);
        objectArray[148] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6j.class, 23850);
        objectArray[149] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6j.class, 23851);
        objectArray[150] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6j.class, 23852);
        objectArray[151] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6j.class, 23853);
        objectArray[152] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6j.class, 23854);
        objectArray[153] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6j.class, 23855);
        objectArray[154] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6j.class, 23856);
        objectArray[155] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6j.class, 23857);
        objectArray[156] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6j.class, 23858);
        objectArray[157] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6j.class, 23859);
        objectArray[158] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6j.class, 23860);
        objectArray[159] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6j.class, 23861);
        objectArray[160] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6j.class, 23862);
        objectArray[161] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6j.class, 23863);
        objectArray[162] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6j.class, 23864);
        objectArray[163] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6j.class, 23865);
        objectArray[164] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6j.class, 23866);
        objectArray[165] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6j.class, 23867);
        objectArray[166] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6j.class, 23868);
        objectArray[167] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6j.class, 23869);
        objectArray[168] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6j.class, 23870);
        objectArray[169] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6j.class, 23871);
        objectArray[170] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6j.class, 23872);
        objectArray[171] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6j.class, 23873);
        objectArray[172] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6j.class, 23874);
        objectArray[173] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6j.class, 23875);
        objectArray[174] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6j.class, 23876);
        objectArray[175] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6j.class, 23877);
        objectArray[176] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6j.class, 23878);
        objectArray[177] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6j.class, 23879);
        objectArray[178] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6j.class, 23880);
        objectArray[179] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6j.class, 23881);
        objectArray[180] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6j.class, 23882);
        objectArray[181] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6j.class, 23883);
        objectArray[182] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6j.class, 23884);
        objectArray[183] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6j.class, 23885);
        objectArray[184] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6j.class, 23886);
        objectArray[185] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6j.class, 23887);
        objectArray[186] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6j.class, 23888);
        Object[] objectArray2 = objectArray;
        objectArray[187] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6j.class, 23889);
    }

    private static Class f(long l, long l2) {
        Object object;
        Class<?> clazz;
        block2: {
            clazz = null;
            int n = 6j.e(l, l2);
            object = i[n];
            try {
                if (!(object instanceof String)) break block2;
                6j.i[n] = clazz = Class.forName(j[n]);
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
        Field field = 6j.c(clazz, string, clazz2);
        if (field != null) {
            return field;
        }
        Class<?>[] classArray = clazz.getInterfaces();
        if (classArray != null) {
            for (int i = 0; i < classArray.length; ++i) {
                field = 6j.d(classArray[i], string, clazz2);
                if (field == null) continue;
                return field;
            }
        }
        return null;
    }

    private static Field g(long l, long l2) {
        int n = 6j.e(l, l2);
        Object object = i[n];
        if (object instanceof String) {
            String string = j[n];
            int n2 = string.indexOf(8);
            Class clazz = 6j.f(Long.parseLong(string.substring(0, n2), 36), 0L);
            int n3 = string.indexOf(8, ++n2);
            String string2 = string.substring(n2, n3);
            Class clazz2 = 6j.f(Long.parseLong(string.substring(++n3), 36), 0L);
            Class clazz3 = clazz;
            while (true) {
                Field field;
                if ((field = 6j.c(clazz3, string2, clazz2)) != null) {
                    6j.i[n] = field;
                    return field;
                }
                Class<?>[] classArray = clazz3.getInterfaces();
                if (classArray != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        field = 6j.d(classArray[i], string2, clazz2);
                        if (field == null) continue;
                        6j.i[n] = field;
                        return field;
                    }
                }
                if (clazz3.getName().equals( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6j.class, 23890))) break;
                if ((clazz3 = clazz3.getSuperclass()) != null) continue;
                clazz3 = 6j.f( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6j.class, 40083), 0L);
            }
            StringBuffer stringBuffer = new StringBuffer();
            stringBuffer.append( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6j.class, 23891)).append(clazz.getName()).append(' ').append(clazz2.getName()).append(' ').append(string2);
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
        Method method = 6j.c(clazz, string, clazz2, n, classArray);
        if (method != null) {
            return method;
        }
        Class<?>[] classArray2 = clazz.getInterfaces();
        if (classArray2 != null) {
            for (int i = 0; i < classArray2.length; ++i) {
                method = 6j.d(classArray2[i], string, clazz2, n, classArray);
                if (method == null) continue;
                return method;
            }
        }
        return null;
    }

    private static Method h(long l, long l2) {
        int n = 6j.e(l, l2);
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
                clazz3 = 6j.f(Long.parseLong(string2.substring(0, n3), 36), 0L);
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
                    clazz2 = 6j.f(Long.parseLong(string2.substring(n6, n7), 36), 0L);
                    if (i < n2) {
                        classArray2[i] = clazz2;
                    }
                    n6 = n7 + 1;
                }
                clazz = clazz3;
                do {
                    if ((classArray = 6j.c(clazz, string, clazz2, n2, classArray2)) != null) {
                        6j.i[n] = classArray;
                        return classArray;
                    }
                    if (clazz.getName().equals( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6j.class, 23892))) break block10;
                } while ((clazz = clazz.getSuperclass()) != null);
                clazz = 6j.f( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6j.class, 40084), 0L);
            }
            clazz = clazz3;
            while (true) {
                if ((classArray = clazz.getInterfaces()) != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        Method method = 6j.d(classArray[i], string, clazz2, n2, classArray2);
                        if (method == null) continue;
                        6j.i[n] = method;
                        return method;
                    }
                }
                if (clazz.getName().equals( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6j.class, 23893))) break;
                if ((clazz = clazz.getSuperclass()) != null) continue;
                clazz = 6j.f( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 6j.class, 40085), 0L);
            }
            StringBuffer stringBuffer = new StringBuffer();
            stringBuffer.append( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6j.class, 23894)).append(clazz3.getName()).append(' ').append(clazz2.getName()).append(' ').append(string).append('(');
            int n8 = 0;
            while (n8 < n2) {
                stringBuffer.append(classArray2[n8].getName());
                if (++n8 >= n2) continue;
                stringBuffer.append( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6j.class, 23895));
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
            if (c == '\u00d9' || c == 'P' || c == '\u00db' || c == '\u00ec') {
                field = 6j.g(l, l2);
                Class<?> clazz = field.getDeclaringClass();
                String string2 = field.getName();
                Class<?> clazz2 = field.getType();
                methodHandle = c == '\u00d9' ? lookup.findGetter(clazz, string2, clazz2) : (c == 'P' ? lookup.findSetter(clazz, string2, clazz2) : (c == '\u00db' ? lookup.findStaticGetter(clazz, string2, clazz2) : lookup.findStaticSetter(clazz, string2, clazz2)));
            } else {
                method = 6j.h(l, l2);
                Class<?> clazz = method.getDeclaringClass();
                String string3 = method.getName();
                MethodType methodType2 = MethodType.methodType(method.getReturnType(), method.getParameterTypes());
                methodHandle = c == 'b' ? lookup.findVirtual(clazz, string3, methodType2) : (c == 'S' ? lookup.findStatic(clazz, string3, methodType2) : lookup.findSpecial(clazz, string3, methodType2, clazz));
            }
            return MethodHandles.dropArguments(methodHandle, methodType.parameterCount() - 2, new Class[]{Long.TYPE, Long.TYPE});
        }
        catch (Exception exception) {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append(exception.getClass().getName()).append( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6j.class, 23896)).append(field != null ? field.toString() : (method != null ? method.toString() : ( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6j.class, 23897)))).append( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6j.class, 23898)).append(exception.toString());
            throw new RuntimeException(stringBuilder.toString());
        }
    }

    private static Object b(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, MethodType methodType, Object[] objectArray) {
        int n = objectArray.length - 2;
        long l = (Long)objectArray[n];
        long l2 = (Long)objectArray[++n];
        MethodHandle methodHandle = 6j.b(lookup, mutableCallSite, string, methodType, l, l2);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(methodHandle, methodType));
        return methodHandle.asSpreader(Object[].class, objectArray.length).invoke(objectArray);
    }

    private static CallSite c(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        try {
            mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(cfr_ldc_1().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string, methodType), methodType));
        }
        catch (Exception exception) {
            throw new RuntimeException(( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6j.class, 23899)) + ( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6j.class, 23900)) + string + ( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 6j.class, 23901)) + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle cfr_ldc_0() {
        try {
            return MethodHandles.lookup().findStatic(6j.class, "a", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)I", null));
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
            return MethodHandles.lookup().findStatic(6j.class, "b", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;[Ljava/lang/Object;)Ljava/lang/Object;", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }
}

