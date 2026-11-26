/*
 * Decompiled with CFR 0.152.
 */
package dev.krypton;

import com.mojang.blaze3d.buffers.GpuBuffer;
import com.mojang.blaze3d.pipeline.RenderPipeline;
import com.mojang.blaze3d.vertex.VertexFormat;
import dev.krypton.0Z;
import dev.krypton.2l;
import dev.krypton.Constants;
import dev.krypton.d;
import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodHandles;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.nio.ByteBuffer;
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
 * Duplicate member names - consider using --renamedupmembers true
 * Uses jvm11+ dynamic constants - pseudocode provided - see https://www.benf.org/other/cfr/dynamic-constants.html
 */
public class 9s {
    private final VertexFormat 0;
    private final int 29;
    public double 5;
    private ByteBuffer 6;
    private long 2L;
    private long 1;
    private ByteBuffer 9;
    private long 2i;
    private int 3;
    private int 4;
    private boolean 7;
    private double 2;
    private double 8;
    private static int 2l;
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
    private static transient /* synthetic */ String VlwPVxzyCu = "LW+1JyYu6mHVMTAY5UwneZMFiBc3gyeJo7/AqXBycJU=";

    public 9s(RenderPipeline renderPipeline, long l) {
        long l2 = ((l = a ^ l) ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 9s.class, 48443))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 9s.class, 48444));
        this(l2, renderPipeline.getVertexFormat(), renderPipeline.getVertexFormatMode());
    }

    public 9s(long l, VertexFormat vertexFormat, VertexFormat.class_5596 class_55962) {
        l = a ^ l;
        9s.d("T", (Object)this, (double)( /* dynamic constant */ (double)Constants.cd("c", MethodHandles.lookup(), "cd", 9s.class, 2698)), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 9s.class, 48445)), (long)l);
        9s.d("T", (Object)this, null, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 9s.class, 48446)), (long)l);
        9s.d("T", (Object)this, null, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 9s.class, 48447)), (long)l);
        this.0 = vertexFormat;
        this.29 = (int)9s.d("m", (Object)vertexFormat, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 9s.class, 48448)), (long)l);
    }

    public 9s(long l, VertexFormat vertexFormat, VertexFormat.class_5596 class_55962, int n, int n2) {
        long l2 = l = a ^ l;
        long l3 = (l2 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 9s.class, 48449))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 9s.class, 48450));
        long l4 = (l2 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 9s.class, 48451))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 9s.class, 48452));
        this(l3, vertexFormat, class_55962);
        Object[] objectArray = new Object[3];
        objectArray[2] = n2;
        objectArray[1] = l4;
        objectArray[0] = n;
        9s.d("m", (Object)this, (Object)objectArray, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 9s.class, 48453)), (long)l);
    }

    /*
     * Unable to fully structure code
     * Could not resolve type clashes
     */
    public void 3(Object[] var1_1) {
        block13: {
            block11: {
                block12: {
                    block9: {
                        block10: {
                            var2_2 = (Long)var1_1[0];
                            var2_2 = 9s.a ^ var2_2;
                            var4_3 = 9s.5();
                            try {
                                try {
                                    v0 = this;
                                    if (var4_3 == 0) break block9;
                                    v1 /* !! */  =  /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 9s.class, 48454);
                                    if (var2_2 <= ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 9s.class, 48455))) {
                                        if (9s.d("U", (Object)v0, (long)v1 /* !! */ , (long)var2_2) == false) break block10;
                                    }
                                    ** GOTO lbl24
                                }
                                catch (IllegalStateException v2) {
                                    throw 9s.a(v2);
                                }
                                throw new IllegalStateException((String)9s.a("v", (int)( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 9s.class, 5679)), (long)(( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 9s.class, 48456)) ^ var2_2)));
                            }
                            catch (IllegalStateException v3) {
                                throw 9s.a(v3);
                            }
                        }
                        try {
                            v4 = this;
                            if (( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 9s.class, 48457)) <= var2_2) break block11;
                            v1 /* !! */  = (long)9s.d("U", (Object)this, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 9s.class, 48458)), (long)var2_2);
lbl24:
                            // 2 sources

                            9s.d("T", (Object)v4, (long)v1 /* !! */ , (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 9s.class, 48459)), (long)var2_2);
                            9s.d("T", (Object)this, (int)9s.b("f", (int)( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 9s.class, 5680)), (long)(( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 9s.class, 48460)) ^ var2_2)), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 9s.class, 48461)), (long)var2_2);
                            if (var4_3 == 0) break block12;
                            9s.d("T", (Object)this, (int)9s.b("f", (int)( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 9s.class, 5681)), (long)(( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 9s.class, 48462)) ^ var2_2)), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 9s.class, 48463)), (long)var2_2);
                            v0 = this;
                        }
                        catch (IllegalStateException v5) {
                            throw 9s.a(v5);
                        }
                    }
                    9s.d("T", (Object)v0, (boolean)9s.b("f", (int)( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 9s.class, 5682)), (long)(( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 9s.class, 48464)) ^ var2_2)), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 9s.class, 48465)), (long)var2_2);
                    if (var2_2 > ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 9s.class, 48466))) break block12;
                    if (9s.d("X", (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 9s.class, 48467)), (long)var2_2) == false) ** GOTO lbl42
                    var5_4 = 9s.d("m", (Object)9s.d("m", (Object)9s.d("U", (Object)9s.d("X", (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 9s.class, 48468)), (long)var2_2), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 9s.class, 48469)), (long)var2_2), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 9s.class, 48470)), (long)var2_2), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 9s.class, 48471)), (long)var2_2);
                    if (( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 9s.class, 48472)) <= var2_2) break block12;
                    try {
                        9s.d("T", (Object)this, (double)9s.d("U", (Object)var5_4, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 9s.class, 48473)), (long)var2_2), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 9s.class, 48474)), (long)var2_2);
                        9s.d("T", (Object)this, (double)9s.d("U", (Object)var5_4, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 9s.class, 48475)), (long)var2_2), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 9s.class, 48476)), (long)var2_2);
                        if (var4_3 != 0) break block13;
lbl42:
                        // 2 sources

                        9s.d("T", (Object)this, (double)( /* dynamic constant */ (double)Constants.cd("c", MethodHandles.lookup(), "cd", 9s.class, 2699)), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 9s.class, 48477)), (long)var2_2);
                    }
                    catch (IllegalStateException v6) {
                        throw 9s.a(v6);
                    }
                }
                v4 = this;
            }
            9s.d("T", (Object)v4, (double)( /* dynamic constant */ (double)Constants.cd("c", MethodHandles.lookup(), "cd", 9s.class, 2700)), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 9s.class, 48478)), (long)var2_2);
        }
    }

    public 9s 4(Object[] objectArray) {
        double d2 = (Double)objectArray[2];
        double d3 = (Double)objectArray[1];
        long l = (Long)objectArray[3];
        double d4 = (Double)objectArray[0];
        l = a ^ l;
        CallSite callSite = 9s.d("U", (Object)this, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 9s.class, 48479)), (long)l);
        9s.d("K", (long)callSite, (float)((float)(d4 - 9s.d("U", (Object)this, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 9s.class, 48480)), (long)l))), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 9s.class, 48481)), (long)l);
        9s.d("K", (long)(callSite + 9s.c("x", (int)( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 9s.class, 5683)), (long)(( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 9s.class, 48482)) ^ l))), (float)((float)d3), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 9s.class, 48483)), (long)l);
        9s.d("K", (long)(callSite + 9s.c("x", (int)( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 9s.class, 5684)), (long)(( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 9s.class, 48484)) ^ l))), (float)((float)(d2 - 9s.d("U", (Object)this, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 9s.class, 48485)), (long)l))), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 9s.class, 48486)), (long)l);
        9s s = this;
        9s.d("T", (Object)s, (long)(9s.d("U", (Object)s, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 9s.class, 48487)), (long)l) + 9s.c("x", (int)( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 9s.class, 5685)), (long)(( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 9s.class, 48488)) ^ l))), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 9s.class, 48489)), (long)l);
        return this;
    }

    public 9s 0(Object[] objectArray) {
        double d2 = (Double)objectArray[0];
        long l = (Long)objectArray[2];
        double d3 = (Double)objectArray[1];
        l = a ^ l;
        CallSite callSite = 9s.d("U", (Object)this, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 9s.class, 48490)), (long)l);
        9s.d("K", (long)callSite, (float)((float)d2), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 9s.class, 48491)), (long)l);
        9s.d("K", (long)(callSite + 9s.c("x", (int)( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 9s.class, 5686)), (long)(( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 9s.class, 48492)) ^ l))), (float)((float)d3), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 9s.class, 48493)), (long)l);
        9s s = this;
        9s.d("T", (Object)s, (long)(9s.d("U", (Object)s, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 9s.class, 48494)), (long)l) + 9s.c("x", (int)( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 9s.class, 5687)), (long)(( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 9s.class, 48495)) ^ l))), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 9s.class, 48496)), (long)l);
        return this;
    }

    public 9s 8(Object[] objectArray) {
        long l = (Long)objectArray[2];
        l = a ^ l;
        CallSite callSite = 9s.d("U", (Object)this, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 9s.class, 48497)), (long)l);
        9s.d("K", (long)callSite, (float)((Float)objectArray[0]).floatValue(), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 9s.class, 48498)), (long)l);
        9s.d("K", (long)(callSite + 9s.c("x", (int)( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 9s.class, 5688)), (long)(( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 9s.class, 48499)) ^ l))), (float)((Float)objectArray[1]).floatValue(), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 9s.class, 48500)), (long)l);
        9s.d("K", (long)(callSite + 9s.c("x", (int)( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 9s.class, 5689)), (long)(( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 9s.class, 48501)) ^ l))), (float)((Float)objectArray[3]).floatValue(), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 9s.class, 48502)), (long)l);
        9s.d("K", (long)(callSite + 9s.c("x", (int)( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 9s.class, 5690)), (long)(( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 9s.class, 48503)) ^ l))), (float)((Float)objectArray[4]).floatValue(), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 9s.class, 48504)), (long)l);
        9s s = this;
        9s.d("T", (Object)s, (long)(9s.d("U", (Object)s, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 9s.class, 48505)), (long)l) + 9s.c("x", (int)( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 9s.class, 5691)), (long)(( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 9s.class, 48506)) ^ l))), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 9s.class, 48507)), (long)l);
        return this;
    }

    public 9s 9(Object[] objectArray) {
        long l = (Long)objectArray[0];
        l = a ^ l;
        9s.d("K", (long)9s.d("U", (Object)this, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 9s.class, 48508)), (long)l), (float)((Float)objectArray[1]).floatValue(), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 9s.class, 48509)), (long)l);
        9s s = this;
        9s.d("T", (Object)s, (long)(9s.d("U", (Object)s, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 9s.class, 48510)), (long)l) + 9s.c("x", (int)( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 9s.class, 5692)), (long)(( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 9s.class, 48511)) ^ l))), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 9s.class, 48512)), (long)l);
        return this;
    }

    public 9s 3(Object[] objectArray) {
        long l = (Long)objectArray[0];
        l = a ^ l;
        CallSite callSite = 9s.d("U", (Object)this, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 9s.class, 48513)), (long)l);
        9s.d("K", (long)callSite, (float)((Float)objectArray[1]).floatValue(), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 9s.class, 48514)), (long)l);
        9s.d("K", (long)(callSite + 9s.c("x", (int)( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 9s.class, 5693)), (long)(( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 9s.class, 48515)) ^ l))), (float)((Float)objectArray[2]).floatValue(), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 9s.class, 48516)), (long)l);
        9s s = this;
        9s.d("T", (Object)s, (long)(9s.d("U", (Object)s, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 9s.class, 48517)), (long)l) + 9s.c("x", (int)( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 9s.class, 5694)), (long)(( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 9s.class, 48518)) ^ l))), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 9s.class, 48519)), (long)l);
        return this;
    }

    public 9s 7(Object[] objectArray) {
        2l l = (2l)objectArray[0];
        long l2 = (Long)objectArray[1];
        l2 = a ^ l2;
        CallSite callSite = 9s.d("U", (Object)this, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 9s.class, 48520)), (long)l2);
        9s.d("K", (long)callSite, (byte)((byte)9s.d("U", (Object)l, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 9s.class, 48521)), (long)l2)), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 9s.class, 48522)), (long)l2);
        9s.d("K", (long)(callSite + 1L), (byte)((byte)9s.d("U", (Object)l, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 9s.class, 48523)), (long)l2)), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 9s.class, 48524)), (long)l2);
        9s.d("K", (long)(callSite + 9s.c("x", (int)( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 9s.class, 5695)), (long)(( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 9s.class, 48525)) ^ l2))), (byte)((byte)9s.d("U", (Object)l, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 9s.class, 48526)), (long)l2)), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 9s.class, 48527)), (long)l2);
        9s.d("K", (long)(callSite + 9s.c("x", (int)( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 9s.class, 5696)), (long)(( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 9s.class, 48528)) ^ l2))), (byte)((byte)((float)9s.d("U", (Object)l, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 9s.class, 48529)), (long)l2) * (float)9s.d("U", (Object)this, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 9s.class, 48530)), (long)l2))), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 9s.class, 48531)), (long)l2);
        9s s = this;
        9s.d("T", (Object)s, (long)(9s.d("U", (Object)s, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 9s.class, 48532)), (long)l2) + 9s.c("x", (int)( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 9s.class, 5697)), (long)(( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 9s.class, 48533)) ^ l2))), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 9s.class, 48534)), (long)l2);
        return this;
    }

    public int 4(Object[] objectArray) {
        long l = (Long)objectArray[0];
        l = a ^ l;
        9s s = this;
        CallSite callSite = 9s.d("U", (Object)s, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 9s.class, 48535)), (long)l);
        9s.d("T", (Object)s, (int)(callSite + true), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 9s.class, 48536)), (long)l);
        return (int)callSite;
    }

    public void 1(Object[] objectArray) {
        int n = (Integer)objectArray[2];
        long l = (Long)objectArray[3];
        long l2 = ((long)n << 32 | l << 32 >>> 32) ^ a;
        reference var9_5 = 9s.d("U", (Object)this, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 9s.class, 48537)), (long)l2) + (long)9s.d("U", (Object)this, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 9s.class, 48538)), (long)l2) * 9s.c("x", (int)( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 9s.class, 5698)), (long)(( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 9s.class, 48539)) ^ l2));
        9s.d("K", (long)var9_5, (int)((Integer)objectArray[0]), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 9s.class, 48540)), (long)l2);
        9s.d("K", (long)(var9_5 + 9s.c("x", (int)( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 9s.class, 5699)), (long)(( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 9s.class, 48541)) ^ l2))), (int)((Integer)objectArray[1]), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 9s.class, 48542)), (long)l2);
        9s s = this;
        9s.d("T", (Object)s, (int)(9s.d("U", (Object)s, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 9s.class, 48543)), (long)l2) + 2), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 9s.class, 48544)), (long)l2);
    }

    public void 7(Object[] objectArray) {
        int n = (Integer)objectArray[2];
        long l = (Long)objectArray[3];
        int n2 = (Integer)objectArray[0];
        l = a ^ l;
        reference var9_5 = 9s.d("U", (Object)this, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 9s.class, 48545)), (long)l) + (long)9s.d("U", (Object)this, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 9s.class, 48546)), (long)l) * 9s.c("x", (int)( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 9s.class, 5700)), (long)(( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 9s.class, 48547)) ^ l));
        int n3 = 9s.5();
        9s.d("K", (long)var9_5, (int)n2, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 9s.class, 48548)), (long)l);
        9s.d("K", (long)(var9_5 + 9s.c("x", (int)( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 9s.class, 5701)), (long)(( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 9s.class, 48549)) ^ l))), (int)((Integer)objectArray[1]), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 9s.class, 48550)), (long)l);
        9s.d("K", (long)(var9_5 + 9s.c("x", (int)( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 9s.class, 5702)), (long)(( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 9s.class, 48551)) ^ l))), (int)n, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 9s.class, 48552)), (long)l);
        9s.d("K", (long)(var9_5 + 9s.c("x", (int)( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 9s.class, 5703)), (long)(( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 9s.class, 48553)) ^ l))), (int)n, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 9s.class, 48554)), (long)l);
        int n4 = n3;
        try {
            9s.d("K", (long)(var9_5 + 9s.c("x", (int)( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 9s.class, 5704)), (long)(( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 9s.class, 48555)) ^ l))), (int)((Integer)objectArray[4]), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 9s.class, 48556)), (long)l);
            9s.d("K", (long)(var9_5 + 9s.c("x", (int)( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 9s.class, 5705)), (long)(( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 9s.class, 48557)) ^ l))), (int)n2, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 9s.class, 48558)), (long)l);
            9s s = this;
            9s.d("T", (Object)s, (int)(9s.d("U", (Object)s, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 9s.class, 48559)), (long)l) + 9s.b("f", (int)( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 9s.class, 5706)), (long)(( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 9s.class, 48560)) ^ l))), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 9s.class, 48561)), (long)l);
            if (0Z.5() == null) {
                9s.9(++n4);
            }
        }
        catch (IllegalStateException illegalStateException) {
            throw 9s.a(illegalStateException);
        }
    }

    public void 6(Object[] objectArray) {
        long l = (Long)objectArray[3];
        l = a ^ l;
        reference var7_3 = 9s.d("U", (Object)this, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 9s.class, 48562)), (long)l) + (long)9s.d("U", (Object)this, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 9s.class, 48563)), (long)l) * 9s.c("x", (int)( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 9s.class, 5707)), (long)(( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 9s.class, 48564)) ^ l));
        9s.d("K", (long)var7_3, (int)((Integer)objectArray[0]), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 9s.class, 48565)), (long)l);
        9s.d("K", (long)(var7_3 + 9s.c("x", (int)( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 9s.class, 5708)), (long)(( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 9s.class, 48566)) ^ l))), (int)((Integer)objectArray[1]), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 9s.class, 48567)), (long)l);
        9s.d("K", (long)(var7_3 + 9s.c("x", (int)( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 9s.class, 5709)), (long)(( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 9s.class, 48568)) ^ l))), (int)((Integer)objectArray[2]), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 9s.class, 48569)), (long)l);
        9s s = this;
        9s.d("T", (Object)s, (int)(9s.d("U", (Object)s, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 9s.class, 48570)), (long)l) + 3), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 9s.class, 48571)), (long)l);
    }

    public void 9(Object[] objectArray) {
        long l = (Long)objectArray[0];
        long l2 = ((l = a ^ l) ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 9s.class, 48572))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 9s.class, 48573));
        Object[] objectArray2 = new Object[3];
        objectArray2[2] = (int)9s.b("f", (int)( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 9s.class, 5710)), (long)(( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 9s.class, 48574)) ^ l));
        objectArray2[1] = l2;
        objectArray2[0] = 4;
        9s.d("m", (Object)this, (Object)objectArray2, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 9s.class, 48575)), (long)l);
    }

    public void 5(Object[] objectArray) {
        long l = (Long)objectArray[0];
        long l2 = ((l = a ^ l) ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 9s.class, 48576))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 9s.class, 48577));
        Object[] objectArray2 = new Object[3];
        objectArray2[2] = 3;
        objectArray2[1] = l2;
        objectArray2[0] = 3;
        9s.d("m", (Object)this, (Object)objectArray2, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 9s.class, 48578)), (long)l);
    }

    public void 0(Object[] objectArray) {
        long l = (Long)objectArray[0];
        long l2 = ((l = a ^ l) ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 9s.class, 48579))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 9s.class, 48580));
        Object[] objectArray2 = new Object[3];
        objectArray2[2] = 2;
        objectArray2[1] = l2;
        objectArray2[0] = 2;
        9s.d("m", (Object)this, (Object)objectArray2, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 9s.class, 48581)), (long)l);
    }

    /*
     * Unable to fully structure code
     * Could not resolve type clashes
     */
    public void 2(Object[] var1_1) {
        block33: {
            block32: {
                block30: {
                    block31: {
                        block29: {
                            block25: {
                                block28: {
                                    block26: {
                                        block23: {
                                            block24: {
                                                block22: {
                                                    var3_2 = (Integer)var1_1[0];
                                                    var2_3 = (Integer)var1_1[2];
                                                    var4_4 = (Long)var1_1[1];
                                                    v0 = var4_4 = 9s.a ^ var4_4;
                                                    var6_5 = (v0 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 9s.class, 48582))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 9s.class, 48583));
                                                    var8_6 = (v0 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 9s.class, 48584))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 9s.class, 48585));
                                                    var10_7 = 9s.1();
                                                    try {
                                                        v1 /* !! */  = var3_2;
                                                        if (var10_7 != 0) break block22;
                                                        if (v1 /* !! */  >= 0) {
                                                        }
                                                        ** GOTO lbl27
                                                    }
                                                    catch (IllegalStateException v2) {
                                                        throw 9s.a(v2);
                                                    }
                                                    v1 /* !! */  = var2_3;
                                                }
                                                try {
                                                    try {
                                                        if (var10_7 != 0) break block23;
                                                        if (v1 /* !! */  >= 0) break block24;
                                                    }
                                                    catch (IllegalStateException v3) {
                                                        throw 9s.a(v3);
                                                    }
lbl27:
                                                    // 2 sources

                                                    throw new IllegalArgumentException((String)9s.a("v", (int)( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 9s.class, 5711)), (long)(( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 9s.class, 48586)) ^ var4_4)));
                                                }
                                                catch (IllegalStateException v4) {
                                                    throw 9s.a(v4);
                                                }
                                            }
                                            v1 /* !! */  = (int)9s.d("K", (int)9s.d("K", (int)9s.d("U", (Object)this, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 9s.class, 48587)), (long)var4_4), (int)var3_2, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 9s.class, 48588)), (long)var4_4), (int)9s.d("U", (Object)this, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 9s.class, 48589)), (long)var4_4), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 9s.class, 48590)), (long)var4_4);
                                        }
                                        var11_8 = v1 /* !! */ ;
                                        var12_9 = 9s.d("K", (int)9s.d("K", (int)9s.d("U", (Object)this, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 9s.class, 48591)), (long)var4_4), (int)var2_3, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 9s.class, 48592)), (long)var4_4), (int)4, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 9s.class, 48593)), (long)var4_4);
                                        try {
                                            block27: {
                                                try {
                                                    try {
                                                        try {
                                                            if (var10_7 != 0) break block25;
                                                            v5 = this;
                                                            if (( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 9s.class, 48594)) <= var4_4) break block26;
                                                            if (9s.d("U", (Object)v5, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 9s.class, 48595)), (long)var4_4) == null) break block27;
                                                        }
                                                        catch (IllegalStateException v6) {
                                                            throw 9s.a(v6);
                                                        }
                                                        v5 = this;
                                                        v7 /* !! */  = var10_7;
                                                        if (var4_4 > ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 9s.class, 48596))) break block28;
                                                        if (v7 /* !! */  != 0) break block26;
                                                    }
                                                    catch (IllegalStateException v8) {
                                                        throw 9s.a(v8);
                                                    }
                                                    if (9s.d("U", (Object)v5, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 9s.class, 48597)), (long)var4_4) != null) break block29;
                                                }
                                                catch (IllegalStateException v9) {
                                                    throw 9s.a(v9);
                                                }
                                            }
                                            v5 = this;
                                        }
                                        catch (IllegalStateException v10) {
                                            throw 9s.a(v10);
                                        }
                                    }
                                    v7 /* !! */  = (int)9s.d("K", (int)9s.b("f", (int)( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 9s.class, 5712)), (long)(( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 9s.class, 48598)) ^ var4_4)), (int)var3_2, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 9s.class, 48599)), (long)var4_4);
                                }
                                v11 = new Object[3];
                                v11[2] = (int)9s.d("K", (int)9s.b("f", (int)( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 9s.class, 5713)), (long)(( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 9s.class, 48600)) ^ var4_4)), (int)var2_3, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 9s.class, 48601)), (long)var4_4);
                                v11[1] = var8_6;
                                v11[0] = v7 /* !! */ ;
                                9s.d("m", (Object)v5, (Object)v11, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 9s.class, 48602)), (long)var4_4);
                            }
                            return;
                        }
                        try {
                            v12 = var11_8;
                            v13 = 9s.d("U", (Object)this, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 9s.class, 48603)), (long)var4_4);
                            if (( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 9s.class, 48604)) < var4_4 || var10_7 != 0) break block30;
                            v14 /* !! */  = 9s.d("m", (Object)v13, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 9s.class, 48605)), (long)var4_4);
                            if (( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 9s.class, 48606)) >= var4_4) {
                                if (v12 <= v14 /* !! */ ) break block31;
                            }
                            ** GOTO lbl100
                        }
                        catch (IllegalStateException v15) {
                            throw 9s.a(v15);
                        }
                        v16 = new Object[1];
                        v16[0] = var6_5;
                        var13_10 /* !! */  = (int)9s.d("m", (Object)this, (Object)v16, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 9s.class, 48607)), (long)var4_4);
                        var14_11 = (int)9s.d("K", (long)9s.c("x", (int)( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 9s.class, 5714)), (long)(( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 9s.class, 48608)) ^ var4_4)), (long)9s.d("K", (long)((long)9s.d("m", (Object)9s.d("U", (Object)this, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 9s.class, 48609)), (long)var4_4), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 9s.class, 48610)), (long)var4_4) * 9s.c("x", (int)( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 9s.class, 5715)), (long)(( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 9s.class, 48611)) ^ var4_4))), (long)var11_8, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 9s.class, 48612)), (long)var4_4), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 9s.class, 48613)), (long)var4_4);
                        var15_13 = 9s.d("K", (int)var14_11, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 9s.class, 48614)), (long)var4_4);
                        9s.d("K", (long)9s.d("K", (Object)9s.d("U", (Object)this, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 9s.class, 48615)), (long)var4_4), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 9s.class, 48616)), (long)var4_4), (long)9s.d("K", (Object)var15_13, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 9s.class, 48617)), (long)var4_4), (long)var13_10 /* !! */ , (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 9s.class, 48618)), (long)var4_4);
                        9s.d("T", (Object)this, (ByteBuffer)var15_13, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 9s.class, 48619)), (long)var4_4);
                        9s.d("T", (Object)this, (long)9s.d("K", (Object)9s.d("U", (Object)this, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 9s.class, 48620)), (long)var4_4), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 9s.class, 48621)), (long)var4_4), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 9s.class, 48622)), (long)var4_4);
                        9s.d("T", (Object)this, (long)(9s.d("U", (Object)this, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 9s.class, 48623)), (long)var4_4) + (long)var13_10 /* !! */ ), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 9s.class, 48624)), (long)var4_4);
                    }
                    try {
                        v12 = (int)var12_9;
                        v14 /* !! */  = (CallSite)var10_7;
lbl100:
                        // 2 sources

                        if (v14 /* !! */  != false) break block32;
                        v13 = 9s.d("U", (Object)this, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 9s.class, 48625)), (long)var4_4);
                    }
                    catch (IllegalStateException v17) {
                        throw 9s.a(v17);
                    }
                }
                try {
                    if (v12 <= 9s.d("m", (Object)v13, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 9s.class, 48626)), (long)var4_4)) break block33;
                    v12 = (int)9s.d("K", (long)9s.c("x", (int)( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 9s.class, 5716)), (long)(( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 9s.class, 48627)) ^ var4_4)), (long)9s.d("K", (long)((long)9s.d("m", (Object)9s.d("U", (Object)this, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 9s.class, 48628)), (long)var4_4), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 9s.class, 48629)), (long)var4_4) * 9s.c("x", (int)( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 9s.class, 5717)), (long)(( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 9s.class, 48630)) ^ var4_4))), (long)((long)var12_9), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 9s.class, 48631)), (long)var4_4), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 9s.class, 48632)), (long)var4_4);
                }
                catch (IllegalStateException v18) {
                    throw 9s.a(v18);
                }
            }
            var13_10 /* !! */  = v12;
            var14_12 = 9s.d("K", (int)var13_10 /* !! */ , (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 9s.class, 48633)), (long)var4_4);
            9s.d("K", (long)9s.d("K", (Object)9s.d("U", (Object)this, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 9s.class, 48634)), (long)var4_4), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 9s.class, 48635)), (long)var4_4), (long)9s.d("K", (Object)var14_12, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 9s.class, 48636)), (long)var4_4), (long)((long)9s.d("U", (Object)this, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 9s.class, 48637)), (long)var4_4) * 9s.c("x", (int)( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 9s.class, 5718)), (long)(( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 9s.class, 48638)) ^ var4_4))), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 9s.class, 48639)), (long)var4_4);
            9s.d("T", (Object)this, (ByteBuffer)var14_12, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 9s.class, 48640)), (long)var4_4);
            9s.d("T", (Object)this, (long)9s.d("K", (Object)9s.d("U", (Object)this, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 9s.class, 48641)), (long)var4_4), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 9s.class, 48642)), (long)var4_4), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 9s.class, 48643)), (long)var4_4);
        }
    }

    private void 8(Object[] objectArray) {
        long l = (Long)objectArray[1];
        l = a ^ l;
        9s.d("T", (Object)this, (ByteBuffer)((Object)9s.d("K", (int)9s.d("K", (int)9s.d("U", (Object)this, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 9s.class, 48644)), (long)l), (int)((Integer)objectArray[0]), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 9s.class, 48645)), (long)l), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 9s.class, 48646)), (long)l)), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 9s.class, 48647)), (long)l);
        CallSite callSite = 9s.d("K", (Object)9s.d("U", (Object)this, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 9s.class, 48648)), (long)l), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 9s.class, 48649)), (long)l);
        9s.d("T", (Object)this, (long)callSite, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 9s.class, 48650)), (long)l);
        9s.d("T", (Object)this, (long)callSite, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 9s.class, 48651)), (long)l);
        9s.d("T", (Object)this, (ByteBuffer)((Object)9s.d("K", (int)9s.d("K", (int)((Integer)objectArray[2]), (int)4, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 9s.class, 48652)), (long)l), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 9s.class, 48653)), (long)l)), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 9s.class, 48654)), (long)l);
        9s.d("T", (Object)this, (long)9s.d("K", (Object)9s.d("U", (Object)this, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 9s.class, 48655)), (long)l), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 9s.class, 48656)), (long)l), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 9s.class, 48657)), (long)l);
    }

    public void 4(Object[] objectArray) {
        9s s;
        long l;
        block4: {
            block5: {
                l = (Long)objectArray[0];
                l = a ^ l;
                int n = 9s.5();
                try {
                    try {
                        s = this;
                        if (n == 0) break block4;
                        if (9s.d("U", (Object)s, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 9s.class, 48658)), (long)l) != false) break block5;
                    }
                    catch (IllegalStateException illegalStateException) {
                        throw 9s.a(illegalStateException);
                    }
                    throw new IllegalStateException((String)((Object)9s.a("v", (int)( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 9s.class, 5719)), (long)(( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 9s.class, 48659)) ^ l))));
                }
                catch (IllegalStateException illegalStateException) {
                    throw 9s.a(illegalStateException);
                }
            }
            s = this;
        }
        9s.d("T", (Object)s, (boolean)9s.b("f", (int)( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 9s.class, 5720)), (long)(( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 9s.class, 48660)) ^ l)), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 9s.class, 48661)), (long)l);
    }

    public boolean 1(Object[] objectArray) {
        long l = (Long)objectArray[0];
        l = a ^ l;
        return (boolean)9s.d("U", (Object)this, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 9s.class, 48662)), (long)l);
    }

    public GpuBuffer 7(Object[] objectArray) {
        long l = (Long)objectArray[0];
        long l2 = ((l = a ^ l) ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 9s.class, 48663))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 9s.class, 48664));
        Object[] objectArray2 = new Object[1];
        objectArray2[0] = l2;
        9s.d("m", (Object)9s.d("U", (Object)this, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 9s.class, 48665)), (long)l), (int)9s.d("m", (Object)this, (Object)objectArray2, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 9s.class, 48666)), (long)l), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 9s.class, 48667)), (long)l);
        return 9s.d("m", (Object)9s.d("U", (Object)this, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 9s.class, 48668)), (long)l), (Object)9s.d("U", (Object)this, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 9s.class, 48669)), (long)l), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 9s.class, 48670)), (long)l);
    }

    public GpuBuffer 9(Object[] objectArray) {
        long l = (Long)objectArray[0];
        l = a ^ l;
        9s.d("m", (Object)9s.d("U", (Object)this, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 9s.class, 48671)), (long)l), (int)(9s.d("U", (Object)this, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 9s.class, 48672)), (long)l) * 4), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 9s.class, 48673)), (long)l);
        return 9s.d("m", (Object)9s.d("U", (Object)this, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 9s.class, 48674)), (long)l), (Object)9s.d("U", (Object)this, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 9s.class, 48675)), (long)l), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 9s.class, 48676)), (long)l);
    }

    public int 9(Object[] objectArray) {
        long l = (Long)objectArray[0];
        l = a ^ l;
        return (int)9s.d("U", (Object)this, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 9s.class, 48677)), (long)l);
    }

    private int 3(Object[] objectArray) {
        long l = (Long)objectArray[0];
        l = a ^ l;
        return (int)(9s.d("U", (Object)this, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 9s.class, 48678)), (long)l) - 9s.d("U", (Object)this, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 9s.class, 48679)), (long)l));
    }

    public static void 9(int n) {
        2l = n;
    }

    public static int 1() {
        return 2l;
    }

    public static int 5() {
        int n = 9s.1();
        if (n == 0) {
            return 64;
        }
        return 0;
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
                            9s.a = dev.krypton.d.a(4776476942375260214L, -6633103754682301622L, MethodHandles.lookup().lookupClass()).a(152491218734743L);
                            9s.k = new Object[69];
                            9s.l = new String[69];
                            9s.a();
                            9s.d = new HashMap<K, V>(13);
                            9s.9(0);
                            var22 = 9s.a ^ 5845509311599L;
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
                            var31_3 = new String[3];
                            var29_4 = 0;
                            var28_5 = "\r\u00bde\u00f9K\u008d\"t$n\u00c2\u00fa\u001d\u00e2&T\u00c2!\u00f630kG:^\u009fi\u00ee~ <\u0088\u00f3\u0000\u00f0\u00fbv\u00ac\u0090d\u00d4\u00a2\u00d8\u00b8\u0091\r\u0010\u00b9\u0081\u00f2o\r\u008f+\u0098\u00c0@}\u0007\u0094\u0011\u0094%\u00c4\u0003_\u00dbr\t-\u0084\u008a\u00e7x\u00a3F' 8q.Q5!h\u0019y\b\u00ce:Ox\u00ceOJI\u00a6\u00a7\u00bb\u00ca\u0094\u0093\u00c1\u00bfP\u008a\u00ae\u00ad\u00efr\u00c9\u001b\u00d6\u001a\u00e9O\u00af\u00c2~\u00ae\u00c9P\u00f1\u0091\u00bb\u00c8\u00c5\u008c;6k\u00daap\u00fb0\u00f6\u00ef\"\u008c\u00c5\u0003\u00d2#\u00a07\u00fc\u00d4\u00e4\u00af<V\u00144\u00d76\u0085!\u00d8K\u00be,\u009d\u00a0\u00ad\u009e.\u0089\u00c5[ 8\u00e9\u00d1\u0090\u00be#X\u00becj1\u00963\u0086\u00c3\u00b6\u0091c\u0087c\u000f\u00ed\u007f[W\u00b2\u0091\u00f7.\u00bb\u008a";
                            var30_6 = "\r\u00bde\u00f9K\u008d\"t$n\u00c2\u00fa\u001d\u00e2&T\u00c2!\u00f630kG:^\u009fi\u00ee~ <\u0088\u00f3\u0000\u00f0\u00fbv\u00ac\u0090d\u00d4\u00a2\u00d8\u00b8\u0091\r\u0010\u00b9\u0081\u00f2o\r\u008f+\u0098\u00c0@}\u0007\u0094\u0011\u0094%\u00c4\u0003_\u00dbr\t-\u0084\u008a\u00e7x\u00a3F' 8q.Q5!h\u0019y\b\u00ce:Ox\u00ceOJI\u00a6\u00a7\u00bb\u00ca\u0094\u0093\u00c1\u00bfP\u008a\u00ae\u00ad\u00efr\u00c9\u001b\u00d6\u001a\u00e9O\u00af\u00c2~\u00ae\u00c9P\u00f1\u0091\u00bb\u00c8\u00c5\u008c;6k\u00daap\u00fb0\u00f6\u00ef\"\u008c\u00c5\u0003\u00d2#\u00a07\u00fc\u00d4\u00e4\u00af<V\u00144\u00d76\u0085!\u00d8K\u00be,\u009d\u00a0\u00ad\u009e.\u0089\u00c5[ 8\u00e9\u00d1\u0090\u00be#X\u00becj1\u00963\u0086\u00c3\u00b6\u0091c\u0087c\u000f\u00ed\u007f[W\u00b2\u0091\u00f7.\u00bb\u008a".length();
                            var27_7 = 56;
                            var26_8 = -1;
lbl24:
                            // 2 sources

                            while (true) {
                                continue;
                                break;
                            }
lbl26:
                            // 1 sources

                            while (true) {
                                var31_3[var29_4++] = 9s.a(var32_9).intern();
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
                        9s.b = var31_3;
                        9s.c = new String[3];
                        9s.g = new HashMap<K, V>(13);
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
                        var17_12 = new long[7];
                        var14_13 = 0;
                        var15_14 = "jk\u00e3\u00ed\u00bel\u00c1\u00b9\u000f\u00eeO\u0095Q\"\u00c2#\u00cf1\u00f4-2\u008f^L\u00ca\u0010\u00b7L5A\u00e59\u00aa\u00d5\u00dfK\u0001\u0082Y\u00af";
                        var16_15 = "jk\u00e3\u00ed\u00bel\u00c1\u00b9\u000f\u00eeO\u0095Q\"\u00c2#\u00cf1\u00f4-2\u008f^L\u00ca\u0010\u00b7L5A\u00e59\u00aa\u00d5\u00dfK\u0001\u0082Y\u00af".length();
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
lbl62:
                        // 1 sources

                        while (true) {
                            v7[v8] = v11;
                            if (var13_16 < var16_15) ** continue;
                            var15_14 = "b\u00a0\u0082\u0005\u00ce\u001b_\r\u001c\u00be\u0019r\u00e9>\u00acn";
                            var16_15 = "b\u00a0\u0082\u0005\u00ce\u001b_\r\u001c\u00be\u0019r\u00e9>\u00acn".length();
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
lbl75:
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
lbl88:
                        // 1 sources

                        ** continue;
                    }
                }
                9s.e = var17_12;
                9s.f = new Integer[7];
                9s.j = new HashMap<K, V>(13);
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
                var6_22 = new long[14];
                var3_23 = 0;
                var4_24 = "*\u0010:Ho\u00c5z:\u00a4\u00c8\u00b58\u000b\u00b0?\u00fd\u00ed\u009a\u009d\u001d\u00bcQ\u00daF\u008b\u009d\u00e8\u0092\u000bx3\"H\u001d \u00d9\u00ad\u00fb\u009f\u008d\u00fa7Yi\u00a7\u00ddc\u00e52h\u008f\u00ef\u001ah\u0088\u009a^}\u00b7\u009dhv\u00ed\u00b8\u00a8\u00a2\u00ff\u0015Q\u00f6\u00e5\u00a4\u007f\u00f9\u00b4V\u00c6a2\u001c\u00da)\u00e1\u00b6\u0000\u0003a4\u0013\u00fe\u00ed\u00a5'\u009bx\u00ce";
                var5_25 = "*\u0010:Ho\u00c5z:\u00a4\u00c8\u00b58\u000b\u00b0?\u00fd\u00ed\u009a\u009d\u001d\u00bcQ\u00daF\u008b\u009d\u00e8\u0092\u000bx3\"H\u001d \u00d9\u00ad\u00fb\u009f\u008d\u00fa7Yi\u00a7\u00ddc\u00e52h\u008f\u00ef\u001ah\u0088\u009a^}\u00b7\u009dhv\u00ed\u00b8\u00a8\u00a2\u00ff\u0015Q\u00f6\u00e5\u00a4\u007f\u00f9\u00b4V\u00c6a2\u001c\u00da)\u00e1\u00b6\u0000\u0003a4\u0013\u00fe\u00ed\u00a5'\u009bx\u00ce".length();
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
lbl115:
                // 1 sources

                while (true) {
                    v15[v16] = v19;
                    if (var2_26 < var5_25) ** continue;
                    var4_24 = "\t\u00127J^\u00c9\u00ba\u0003\u00c0\u001e6\u00d6T|\u00cf\u001c";
                    var5_25 = "\t\u00127J^\u00c9\u00ba\u0003\u00c0\u001e6\u00d6T|\u00cf\u001c".length();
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
lbl128:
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
lbl141:
                // 1 sources

                ** continue;
            }
        }
        9s.h = var6_22;
        9s.i = new Long[14];
    }

    private static IllegalStateException a(IllegalStateException illegalStateException) {
        return illegalStateException;
    }

    private static String a(byte[] byArray) {
        int n = 0;
        int n2 = byArray.length;
        char[] cArray = new char[n2];
        for (int i = 0; i < n2; ++i) {
            char c;
            int n3 = ( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 9s.class, 5721)) & byArray[i];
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
        int n2 = n ^ (int)(l & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 9s.class, 48680))) ^ ( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 9s.class, 5722));
        if (c[n2] == null) {
            Object[] objectArray;
            try {
                Long l2 = Thread.currentThread().threadId();
                objectArray = (Object[])d.get(l2);
                if (objectArray == null) {
                    objectArray = new Object[]{Cipher.getInstance( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 9s.class, 30042)), SecretKeyFactory.getInstance( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 9s.class, 30043)), new IvParameterSpec(new byte[8])};
                    d.put(l2, objectArray);
                }
            }
            catch (Exception exception) {
                throw new RuntimeException( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 9s.class, 30044), exception);
            }
            byte[] byArray = new byte[8];
            byArray[0] = (byte)(l >>> 56);
            for (int i = 1; i < 8; ++i) {
                byArray[i] = (byte)(l << i * 8 >>> 56);
            }
            DESKeySpec dESKeySpec = new DESKeySpec(byArray);
            SecretKey secretKey = ((SecretKeyFactory)objectArray[1]).generateSecret(dESKeySpec);
            ((Cipher)objectArray[0]).init(2, (Key)secretKey, (IvParameterSpec)objectArray[2]);
            byte[] byArray2 = b[n2].getBytes( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 9s.class, 30045));
            9s.c[n2] = 9s.a(((Cipher)objectArray[0]).doFinal(byArray2));
        }
        return c[n2];
    }

    private static Object a(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, Object[] objectArray) {
        int n = (Integer)objectArray[0];
        long l = (Long)objectArray[1];
        String string2 = 9s.a(n, l);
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
            throw new RuntimeException(( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 9s.class, 30046)) + ( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 9s.class, 30047)) + string + ( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 9s.class, 30048)) + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    private static int b(int n, long l) {
        int n2 = n ^ (int)(l & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 9s.class, 48681))) ^ ( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 9s.class, 5723));
        if (f[n2] == null) {
            byte[] byArray;
            byte[] byArray2 = new byte[]{(byte)(l >>> 56), (byte)(l >>> 48), (byte)(l >>> 40), (byte)(l >>> 32), (byte)(l >>> 24), (byte)(l >>> 16), (byte)(l >>> 8), (byte)l};
            long l2 = e[n2];
            byte[] byArray3 = new byte[]{(byte)(l2 >>> 56), (byte)(l2 >>> 48), (byte)(l2 >>> 40), (byte)(l2 >>> 32), (byte)(l2 >>> 24), (byte)(l2 >>> 16), (byte)(l2 >>> 8), (byte)l2};
            Long l3 = Thread.currentThread().threadId();
            Object[] objectArray = (Object[])g.get(l3);
            try {
                if (objectArray == null) {
                    objectArray = new Object[]{Cipher.getInstance( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 9s.class, 30049)), SecretKeyFactory.getInstance( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 9s.class, 30050)), new IvParameterSpec(new byte[8])};
                    g.put(l3, objectArray);
                }
                DESKeySpec dESKeySpec = new DESKeySpec(byArray2);
                SecretKey secretKey = ((SecretKeyFactory)objectArray[1]).generateSecret(dESKeySpec);
                Cipher cipher = (Cipher)objectArray[0];
                cipher.init(2, (Key)secretKey, (IvParameterSpec)objectArray[2]);
                byArray = cipher.doFinal(byArray3);
            }
            catch (Exception exception) {
                throw new RuntimeException( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 9s.class, 30051), exception);
            }
            int n3 = (byArray[4] & ( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 9s.class, 5724))) << 24 | (byArray[5] & ( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 9s.class, 5725))) << 16 | (byArray[6] & ( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 9s.class, 5726))) << 8 | byArray[7] & ( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 9s.class, 5727));
            9s.f[n2] = n3;
        }
        return f[n2];
    }

    private static int b(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, Object[] objectArray) {
        int n = (Integer)objectArray[0];
        long l = (Long)objectArray[1];
        int n2 = 9s.b(n, l);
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
            throw new RuntimeException(( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 9s.class, 30052)) + ( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 9s.class, 30053)) + string + ( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 9s.class, 30054)) + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    private static long c(int n, long l) {
        int n2 = n ^ (int)(l & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 9s.class, 48682))) ^ ( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 9s.class, 5728));
        if (i[n2] == null) {
            byte[] byArray;
            byte[] byArray2 = new byte[]{(byte)(l >>> 56), (byte)(l >>> 48), (byte)(l >>> 40), (byte)(l >>> 32), (byte)(l >>> 24), (byte)(l >>> 16), (byte)(l >>> 8), (byte)l};
            long l2 = h[n2];
            byte[] byArray3 = new byte[]{(byte)(l2 >>> 56), (byte)(l2 >>> 48), (byte)(l2 >>> 40), (byte)(l2 >>> 32), (byte)(l2 >>> 24), (byte)(l2 >>> 16), (byte)(l2 >>> 8), (byte)l2};
            Long l3 = Thread.currentThread().threadId();
            Object[] objectArray = (Object[])j.get(l3);
            try {
                if (objectArray == null) {
                    objectArray = new Object[]{Cipher.getInstance( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 9s.class, 30055)), SecretKeyFactory.getInstance( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 9s.class, 30056)), new IvParameterSpec(new byte[8])};
                    j.put(l3, objectArray);
                }
                DESKeySpec dESKeySpec = new DESKeySpec(byArray2);
                SecretKey secretKey = ((SecretKeyFactory)objectArray[1]).generateSecret(dESKeySpec);
                Cipher cipher = (Cipher)objectArray[0];
                cipher.init(2, (Key)secretKey, (IvParameterSpec)objectArray[2]);
                byArray = cipher.doFinal(byArray3);
            }
            catch (Exception exception) {
                throw new RuntimeException( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 9s.class, 30057), exception);
            }
            long l4 = ((long)byArray[0] & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 9s.class, 48683))) << 56 | ((long)byArray[1] & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 9s.class, 48684))) << 48 | ((long)byArray[2] & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 9s.class, 48685))) << 40 | ((long)byArray[3] & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 9s.class, 48686))) << 32 | ((long)byArray[4] & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 9s.class, 48687))) << 24 | ((long)byArray[5] & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 9s.class, 48688))) << 16 | ((long)byArray[6] & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 9s.class, 48689))) << 8 | (long)byArray[7] & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 9s.class, 48690));
            9s.i[n2] = l4;
        }
        return i[n2];
    }

    private static long c(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, Object[] objectArray) {
        int n = (Integer)objectArray[0];
        long l = (Long)objectArray[1];
        long l2 = 9s.c(n, l);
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
            throw new RuntimeException(( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 9s.class, 30058)) + ( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 9s.class, 30059)) + string + ( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 9s.class, 30060)) + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    private static int a(long l, long l2) {
        int n;
        int n2;
        int n3 = (int)((l ^= l2 << 48 | l2) >>> 46);
        if (9s.l[n3] != null) {
            return n3;
        }
        Object object = k[n3];
        if (!(object instanceof String)) {
            return n3;
        }
        int n4 = 0;
        n4 = switch ((int)(l >>> 42 & 0x3FL)) {
            case 0 -> 61;
            case 1 -> 49;
            case 2 -> 11;
            case 3 -> 35;
            case 4 -> 52;
            case 5 -> 14;
            case 6 -> 20;
            case 7 -> 47;
            case 8 -> 21;
            case 9 -> 23;
            case 10 -> 29;
            case 11 -> 27;
            case 12 -> 40;
            case 13 -> 5;
            case 14 -> 10;
            case 15 -> 2;
            case 16 -> 58;
            case 17 -> 3;
            case 18 -> 62;
            case 19 -> 0;
            case 20 -> 24;
            case 21 -> 44;
            case 22 -> 4;
            case 23 -> 39;
            case 24 -> 43;
            case 25 -> 1;
            case 26 -> 17;
            case 27 -> 15;
            case 28 -> 25;
            case 29 -> 57;
            case 30 -> 38;
            case 31 -> 63;
            case 32 -> 12;
            case 33 -> 51;
            case 34 -> 45;
            case 35 -> 54;
            case 36 -> 32;
            case 37 -> 46;
            case 38 -> 42;
            case 39 -> 31;
            case 40 -> 8;
            case 41 -> 37;
            case 42 -> 41;
            case 43 -> 60;
            case 44 -> 6;
            case 45 -> 30;
            case 46 -> 59;
            case 47 -> 55;
            case 48 -> 18;
            case 49 -> 22;
            case 50 -> 36;
            case 51 -> 48;
            case 52 -> 50;
            case 53 -> 28;
            case 54 -> 7;
            case 55 -> 9;
            case 56 -> 56;
            case 57 -> 33;
            case 58 -> 16;
            case 59 -> 26;
            case 60 -> 13;
            case 61 -> 19;
            case 62 -> 34;
            default -> 53;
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
        9s.l[n3] = new String(cArray);
        return n3;
    }

    private static void a() {
        Object[] objectArray = k;
        k[0] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 9s.class, 30061);
        objectArray[1] = Long.TYPE;
        9s.l[1] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 9s.class, 30062);
        objectArray[2] = Float.TYPE;
        9s.l[2] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 9s.class, 30063);
        objectArray[3] = Void.TYPE;
        9s.l[3] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 9s.class, 30064);
        objectArray[4] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 9s.class, 30065);
        objectArray[5] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 9s.class, 30066);
        objectArray[6] = Integer.TYPE;
        9s.l[6] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 9s.class, 30067);
        objectArray[7] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 9s.class, 30068);
        objectArray[8] = Double.TYPE;
        9s.l[8] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 9s.class, 30069);
        objectArray[9] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 9s.class, 30070);
        objectArray[10] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 9s.class, 30071);
        objectArray[11] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 9s.class, 30072);
        objectArray[12] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 9s.class, 30073);
        objectArray[13] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 9s.class, 30074);
        objectArray[14] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 9s.class, 30075);
        objectArray[15] = Boolean.TYPE;
        9s.l[15] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 9s.class, 30076);
        objectArray[16] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 9s.class, 30077);
        objectArray[17] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 9s.class, 30078);
        objectArray[18] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 9s.class, 30079);
        objectArray[19] = Byte.TYPE;
        9s.l[19] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 9s.class, 30080);
        objectArray[20] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 9s.class, 30081);
        objectArray[21] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 9s.class, 30082);
        objectArray[22] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 9s.class, 30083);
        objectArray[23] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 9s.class, 30084);
        objectArray[24] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 9s.class, 30085);
        objectArray[25] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 9s.class, 30086);
        objectArray[26] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 9s.class, 30087);
        objectArray[27] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 9s.class, 30088);
        objectArray[28] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 9s.class, 30089);
        objectArray[29] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 9s.class, 30090);
        objectArray[30] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 9s.class, 30091);
        objectArray[31] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 9s.class, 30092);
        objectArray[32] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 9s.class, 30093);
        objectArray[33] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 9s.class, 30094);
        objectArray[34] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 9s.class, 30095);
        objectArray[35] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 9s.class, 30096);
        objectArray[36] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 9s.class, 30097);
        objectArray[37] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 9s.class, 30098);
        objectArray[38] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 9s.class, 30099);
        objectArray[39] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 9s.class, 30100);
        objectArray[40] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 9s.class, 30101);
        objectArray[41] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 9s.class, 30102);
        objectArray[42] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 9s.class, 30103);
        objectArray[43] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 9s.class, 30104);
        objectArray[44] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 9s.class, 30105);
        objectArray[45] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 9s.class, 30106);
        objectArray[46] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 9s.class, 30107);
        objectArray[47] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 9s.class, 30108);
        objectArray[48] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 9s.class, 30109);
        objectArray[49] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 9s.class, 30110);
        objectArray[50] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 9s.class, 30111);
        objectArray[51] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 9s.class, 30112);
        objectArray[52] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 9s.class, 30113);
        objectArray[53] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 9s.class, 30114);
        objectArray[54] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 9s.class, 30115);
        objectArray[55] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 9s.class, 30116);
        objectArray[56] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 9s.class, 30117);
        objectArray[57] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 9s.class, 30118);
        objectArray[58] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 9s.class, 30119);
        objectArray[59] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 9s.class, 30120);
        objectArray[60] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 9s.class, 30121);
        objectArray[61] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 9s.class, 30122);
        objectArray[62] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 9s.class, 30123);
        objectArray[63] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 9s.class, 30124);
        objectArray[64] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 9s.class, 30125);
        objectArray[65] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 9s.class, 30126);
        objectArray[66] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 9s.class, 30127);
        objectArray[67] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 9s.class, 30128);
        Object[] objectArray2 = objectArray;
        objectArray[68] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 9s.class, 30129);
    }

    private static Class b(long l, long l2) {
        Object object;
        Class<?> clazz;
        block2: {
            clazz = null;
            int n = 9s.a(l, l2);
            object = k[n];
            try {
                if (!(object instanceof String)) break block2;
                9s.k[n] = clazz = Class.forName(9s.l[n]);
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
        Field field = 9s.a(clazz, string, clazz2);
        if (field != null) {
            return field;
        }
        Class<?>[] classArray = clazz.getInterfaces();
        if (classArray != null) {
            for (int i = 0; i < classArray.length; ++i) {
                field = 9s.b(classArray[i], string, clazz2);
                if (field == null) continue;
                return field;
            }
        }
        return null;
    }

    private static Field c(long l, long l2) {
        int n = 9s.a(l, l2);
        Object object = k[n];
        if (object instanceof String) {
            String string = 9s.l[n];
            int n2 = string.indexOf(8);
            Class clazz = 9s.b(Long.parseLong(string.substring(0, n2), 36), 0L);
            int n3 = string.indexOf(8, ++n2);
            String string2 = string.substring(n2, n3);
            Class clazz2 = 9s.b(Long.parseLong(string.substring(++n3), 36), 0L);
            Class clazz3 = clazz;
            while (true) {
                Field field;
                if ((field = 9s.a(clazz3, string2, clazz2)) != null) {
                    9s.k[n] = field;
                    return field;
                }
                Class<?>[] classArray = clazz3.getInterfaces();
                if (classArray != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        field = 9s.b(classArray[i], string2, clazz2);
                        if (field == null) continue;
                        9s.k[n] = field;
                        return field;
                    }
                }
                if (clazz3.getName().equals( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 9s.class, 30130))) break;
                if ((clazz3 = clazz3.getSuperclass()) != null) continue;
                clazz3 = 9s.b( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 9s.class, 48691), 0L);
            }
            StringBuffer stringBuffer = new StringBuffer();
            stringBuffer.append( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 9s.class, 30131)).append(clazz.getName()).append(' ').append(clazz2.getName()).append(' ').append(string2);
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
        Method method = 9s.a(clazz, string, clazz2, n, classArray);
        if (method != null) {
            return method;
        }
        Class<?>[] classArray2 = clazz.getInterfaces();
        if (classArray2 != null) {
            for (int i = 0; i < classArray2.length; ++i) {
                method = 9s.b(classArray2[i], string, clazz2, n, classArray);
                if (method == null) continue;
                return method;
            }
        }
        return null;
    }

    private static Method d(long l, long l2) {
        int n = 9s.a(l, l2);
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
                String string2 = 9s.l[n];
                int n3 = string2.indexOf(8);
                clazz3 = 9s.b(Long.parseLong(string2.substring(0, n3), 36), 0L);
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
                    clazz2 = 9s.b(Long.parseLong(string2.substring(n6, n7), 36), 0L);
                    if (i < n2) {
                        classArray2[i] = clazz2;
                    }
                    n6 = n7 + 1;
                }
                clazz = clazz3;
                do {
                    if ((classArray = 9s.a(clazz, string, clazz2, n2, classArray2)) != null) {
                        9s.k[n] = classArray;
                        return classArray;
                    }
                    if (clazz.getName().equals( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 9s.class, 30132))) break block10;
                } while ((clazz = clazz.getSuperclass()) != null);
                clazz = 9s.b( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 9s.class, 48692), 0L);
            }
            clazz = clazz3;
            while (true) {
                if ((classArray = clazz.getInterfaces()) != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        Method method = 9s.b(classArray[i], string, clazz2, n2, classArray2);
                        if (method == null) continue;
                        9s.k[n] = method;
                        return method;
                    }
                }
                if (clazz.getName().equals( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 9s.class, 30133))) break;
                if ((clazz = clazz.getSuperclass()) != null) continue;
                clazz = 9s.b( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 9s.class, 48693), 0L);
            }
            StringBuffer stringBuffer = new StringBuffer();
            stringBuffer.append( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 9s.class, 30134)).append(clazz3.getName()).append(' ').append(clazz2.getName()).append(' ').append(string).append('(');
            int n8 = 0;
            while (n8 < n2) {
                stringBuffer.append(classArray2[n8].getName());
                if (++n8 >= n2) continue;
                stringBuffer.append( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 9s.class, 30135));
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
            if (c == 'U' || c == 'T' || c == 'X' || c == '\u00dd') {
                field = 9s.c(l, l2);
                Class<?> clazz = field.getDeclaringClass();
                String string2 = field.getName();
                Class<?> clazz2 = field.getType();
                methodHandle = c == 'U' ? lookup.findGetter(clazz, string2, clazz2) : (c == 'T' ? lookup.findSetter(clazz, string2, clazz2) : (c == 'X' ? lookup.findStaticGetter(clazz, string2, clazz2) : lookup.findStaticSetter(clazz, string2, clazz2)));
            } else {
                method = 9s.d(l, l2);
                Class<?> clazz = method.getDeclaringClass();
                String string3 = method.getName();
                MethodType methodType2 = MethodType.methodType(method.getReturnType(), method.getParameterTypes());
                methodHandle = c == 'm' ? lookup.findVirtual(clazz, string3, methodType2) : (c == 'K' ? lookup.findStatic(clazz, string3, methodType2) : lookup.findSpecial(clazz, string3, methodType2, clazz));
            }
            return MethodHandles.dropArguments(methodHandle, methodType.parameterCount() - 2, new Class[]{Long.TYPE, Long.TYPE});
        }
        catch (Exception exception) {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append(exception.getClass().getName()).append( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 9s.class, 30136)).append(field != null ? field.toString() : (method != null ? method.toString() : ( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 9s.class, 30137)))).append( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 9s.class, 30138)).append(exception.toString());
            throw new RuntimeException(stringBuilder.toString());
        }
    }

    private static Object a(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, MethodType methodType, Object[] objectArray) {
        int n = objectArray.length - 2;
        long l = (Long)objectArray[n];
        long l2 = (Long)objectArray[++n];
        MethodHandle methodHandle = 9s.a(lookup, mutableCallSite, string, methodType, l, l2);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(methodHandle, methodType));
        return methodHandle.asSpreader(Object[].class, objectArray.length).invoke(objectArray);
    }

    private static CallSite d(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        try {
            mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(cfr_ldc_3().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string, methodType), methodType));
        }
        catch (Exception exception) {
            throw new RuntimeException(( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 9s.class, 30139)) + ( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 9s.class, 30140)) + string + ( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 9s.class, 30141)) + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle cfr_ldc_0() {
        try {
            return MethodHandles.lookup().findStatic(9s.class, "a", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/Object;", null));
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
            return MethodHandles.lookup().findStatic(9s.class, "b", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)I", null));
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
            return MethodHandles.lookup().findStatic(9s.class, "c", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)J", null));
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
            return MethodHandles.lookup().findStatic(9s.class, "a", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;[Ljava/lang/Object;)Ljava/lang/Object;", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }
}

