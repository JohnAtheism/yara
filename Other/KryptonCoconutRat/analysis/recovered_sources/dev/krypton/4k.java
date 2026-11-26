/*
 * Decompiled with CFR 0.152.
 */
package dev.krypton;

import com.mojang.blaze3d.buffers.GpuBuffer;
import com.mojang.blaze3d.buffers.GpuBufferSlice;
import com.mojang.blaze3d.pipeline.RenderPipeline;
import com.mojang.blaze3d.systems.RenderPass;
import com.mojang.blaze3d.textures.GpuTextureView;
import dev.krypton.0Z;
import dev.krypton.2l;
import dev.krypton.9s;
import dev.krypton.Constants;
import dev.krypton.d;
import java.lang.invoke.CallSite;
import java.lang.invoke.LambdaMetafactory;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodHandles;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.security.Key;
import java.util.HashMap;
import java.util.Map;
import java.util.function.BiConsumer;
import java.util.function.Supplier;
import javax.crypto.Cipher;
import javax.crypto.SecretKey;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;
import net.minecraft.class_12137;
import net.minecraft.class_276;
import net.minecraft.class_3545;
import net.minecraft.class_4587;
import org.jetbrains.annotations.Nullable;
import org.joml.Matrix4f;

/*
 * Illegal identifiers - consider using --renameillegalidents true
 * Duplicate member names - consider using --renamedupmembers true
 * Uses jvm11+ dynamic constants - pseudocode provided - see https://www.benf.org/other/cfr/dynamic-constants.html
 */
public class 4k {
    private static final 4k 6;
    private static boolean 1;
    private final HashMap 7 = new HashMap();
    private final HashMap 3 = new HashMap();
    private GpuTextureView 77;
    private GpuTextureView 8;
    private 2l 4;
    private RenderPipeline 9;
    @Nullable
    private 9s 7X;
    @Nullable
    private GpuBuffer 0;
    @Nullable
    private GpuBuffer 5;
    private Matrix4f 2;
    private static final long a;
    private static final String[] b;
    private static final String[] c;
    private static final Map d;
    private static final long e;
    private static final long f;
    private static final Object[] g;
    private static final String[] h;
    private static transient /* synthetic */ String jBxTLEBJtY = "LW+1JyYu6mHVMTAY5UwneZMFiBc3gyeJo7/AqXBycJU=";

    private 4k() {
    }

    public static 4k 9(Object[] objectArray) {
        Object object;
        long l;
        block4: {
            block5: {
                l = (Long)objectArray[0];
                l = a ^ l;
                int n = 9s.5();
                try {
                    try {
                        object = 4k.b("d", (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 4k.class, 20599)), (long)l);
                        if (n == 0) break block4;
                        if (object == false) break block5;
                    }
                    catch (IllegalStateException illegalStateException) {
                        throw 4k.a(illegalStateException);
                    }
                    throw new IllegalStateException((String)((Object)4k.a("b", (int)( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 4k.class, 2258)), (long)(( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 4k.class, 20600)) ^ l))));
                }
                catch (IllegalStateException illegalStateException) {
                    throw 4k.a(illegalStateException);
                }
            }
            object = true;
        }
        4k.b("\u00f3", (boolean)object, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 4k.class, 20601)), (long)l);
        return 4k.b("d", (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 4k.class, 20602)), (long)l);
    }

    private static void 0(Object[] objectArray) {
        long l = (Long)objectArray[0];
        l = a ^ l;
        CallSite callSite = 4k.b("\u00c9", (Object)4k.b("\u00c9", (Object)4k.b("\u00b5", (Object)4k.b("d", (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 4k.class, 20603)), (long)l), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 4k.class, 20604)), (long)l), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 4k.class, 20605)), (long)l), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 4k.class, 20606)), (long)l);
        4k.b("\u00c9", (Object)4k.b("j", (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 4k.class, 20607)), (long)l), (float)( /* dynamic constant */ (float)Constants.cf("c", MethodHandles.lookup(), "cf", 4k.class, 242)), (float)((float)(-4k.b("\u00b5", (Object)callSite, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 4k.class, 20608)), (long)l))), (float)( /* dynamic constant */ (float)Constants.cf("c", MethodHandles.lookup(), "cf", 4k.class, 243)), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 4k.class, 20609)), (long)l);
    }

    public 4k 7(Object[] objectArray) {
        long l = (Long)objectArray[0];
        l = a ^ l;
        4k.b("\u00db", (Object)this, (GpuTextureView)((GpuTextureView)objectArray[1]), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 4k.class, 20610)), (long)l);
        4k.b("\u00db", (Object)this, (GpuTextureView)((GpuTextureView)objectArray[2]), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 4k.class, 20611)), (long)l);
        return this;
    }

    public 4k 1(Object[] objectArray) {
        long l = (Long)objectArray[0];
        class_276 class_2762 = (class_276)objectArray[1];
        l = a ^ l;
        4k.b("\u00db", (Object)this, (GpuTextureView)4k.b("\u00c9", (Object)class_2762, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 4k.class, 20612)), (long)l), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 4k.class, 20613)), (long)l);
        4k.b("\u00db", (Object)this, (GpuTextureView)4k.b("\u00c9", (Object)class_2762, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 4k.class, 20614)), (long)l), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 4k.class, 20615)), (long)l);
        return this;
    }

    public 4k 0(Object[] objectArray) {
        long l = (Long)objectArray[1];
        l = a ^ l;
        4k.b("\u00db", (Object)this, (2l)((2l)objectArray[0]), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 4k.class, 20616)), (long)l);
        return this;
    }

    public 4k 5(Object[] objectArray) {
        long l = (Long)objectArray[0];
        l = a ^ l;
        4k.b("\u00db", (Object)this, (RenderPipeline)((RenderPipeline)objectArray[1]), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 4k.class, 20617)), (long)l);
        return this;
    }

    public 4k 4b(Object[] objectArray) {
        long l = (Long)objectArray[2];
        l = a ^ l;
        4k.b("\u00db", (Object)this, (GpuBuffer)((GpuBuffer)objectArray[0]), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 4k.class, 20618)), (long)l);
        4k.b("\u00db", (Object)this, (GpuBuffer)((GpuBuffer)objectArray[1]), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 4k.class, 20619)), (long)l);
        return this;
    }

    public 4k 8g(Object[] objectArray) {
        long l = (Long)objectArray[0];
        l = a ^ l;
        4k.b("\u00db", (Object)this, (9s)((9s)objectArray[1]), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 4k.class, 20620)), (long)l);
        return this;
    }

    public 4k 6(Object[] objectArray) {
        Matrix4f matrix4f = (Matrix4f)objectArray[1];
        long l = (Long)objectArray[2];
        long l2 = ((l = a ^ l) ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 4k.class, 20621))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 4k.class, 20622));
        4k.b("\u00db", (Object)this, (9s)((9s)objectArray[0]), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 4k.class, 20623)), (long)l);
        Object[] objectArray2 = new Object[2];
        objectArray2[1] = l2;
        objectArray2[0] = matrix4f;
        return 4k.b("\u00c9", (Object)this, (Object)objectArray2, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 4k.class, 20624)), (long)l);
    }

    public 4k 8(Object[] objectArray) {
        class_4587 class_45872 = (class_4587)objectArray[2];
        long l = (Long)objectArray[1];
        long l2 = ((l = a ^ l) ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 4k.class, 20625))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 4k.class, 20626));
        4k.b("\u00db", (Object)this, (9s)((9s)objectArray[0]), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 4k.class, 20627)), (long)l);
        Object[] objectArray2 = new Object[2];
        objectArray2[1] = l2;
        objectArray2[0] = class_45872;
        return 4k.b("\u00c9", (Object)this, (Object)objectArray2, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 4k.class, 20628)), (long)l);
    }

    public 4k 4(Object[] objectArray) {
        long l = (Long)objectArray[1];
        l = a ^ l;
        4k.b("\u00db", (Object)this, (Matrix4f)((Matrix4f)objectArray[0]), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 4k.class, 20629)), (long)l);
        return this;
    }

    public 4k 2(Object[] objectArray) {
        long l = (Long)objectArray[1];
        l = a ^ l;
        4k.b("\u00db", (Object)this, (Matrix4f)4k.b("\u00c9", (Object)4k.b("\u00c9", (Object)((class_4587)objectArray[0]), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 4k.class, 20630)), (long)l), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 4k.class, 20631)), (long)l), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 4k.class, 20632)), (long)l);
        return this;
    }

    public 4k 3(Object[] objectArray) {
        long l = (Long)objectArray[0];
        long l2 = ((l = a ^ l) ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 4k.class, 20633))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 4k.class, 20634));
        Object[] objectArray2 = new Object[3];
        objectArray2[2] = l2;
        objectArray2[1] = 4k.b("d", (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 4k.class, 20636)), (long)l);
        objectArray2[0] = 4k.b("d", (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 4k.class, 20635)), (long)l);
        return 4k.b("\u00c9", (Object)this, (Object)objectArray2, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 4k.class, 20637)), (long)l);
    }

    public 4k 94(Object[] objectArray) {
        long l = (Long)objectArray[0];
        l = a ^ l;
        4k.b("\u00c9", (Object)4k.b("\u00b5", (Object)this, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 4k.class, 20638)), (long)l), (Object)objectArray[1], (Object)objectArray[2], (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 4k.class, 20639)), (long)l);
        return this;
    }

    public 4k 4L(Object[] objectArray) {
        block8: {
            GpuTextureView gpuTextureView = (GpuTextureView)objectArray[2];
            long l = (Long)objectArray[0];
            String string = (String)objectArray[1];
            class_12137 class_121372 = (class_12137)objectArray[3];
            l = a ^ l;
            int n = 9s.5();
            try {
                Object object;
                try {
                    try {
                        try {
                            if (string == null || gpuTextureView == null) break block8;
                        }
                        catch (IllegalStateException illegalStateException) {
                            throw 4k.a(illegalStateException);
                        }
                        object = class_121372;
                        if (n == 0) break block8;
                    }
                    catch (IllegalStateException illegalStateException) {
                        throw 4k.a(illegalStateException);
                    }
                    if (object == null) break block8;
                }
                catch (IllegalStateException illegalStateException) {
                    throw 4k.a(illegalStateException);
                }
                object = 4k.b("\u00c9", (Object)4k.b("\u00b5", (Object)this, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 4k.class, 20640)), (long)l), (Object)string, (Object)new class_3545((Object)gpuTextureView, (Object)class_121372), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 4k.class, 20641)), (long)l);
            }
            catch (IllegalStateException illegalStateException) {
                throw 4k.a(illegalStateException);
            }
        }
        return this;
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     * Unable to fully structure code
     * Could not resolve type clashes
     */
    public void 4(Object[] var1_1) {
        block122: {
            block119: {
                block120: {
                    block117: {
                        block116: {
                            block115: {
                                block114: {
                                    block113: {
                                        block111: {
                                            block112: {
                                                block110: {
                                                    block108: {
                                                        block109: {
                                                            block107: {
                                                                block105: {
                                                                    block106: {
                                                                        block104: {
                                                                            block103: {
                                                                                block101: {
                                                                                    block102: {
                                                                                        block100: {
                                                                                            block131: {
                                                                                                block130: {
                                                                                                    block99: {
                                                                                                        block98: {
                                                                                                            block95: {
                                                                                                                block96: {
                                                                                                                    block97: {
                                                                                                                        block94: {
                                                                                                                            var2_2 = (Long)var1_1[0];
                                                                                                                            v0 = var2_2 = 4k.a ^ var2_2;
                                                                                                                            var4_3 = (v0 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 4k.class, 20642))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 4k.class, 20643));
                                                                                                                            var6_4 = (v0 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 4k.class, 20644))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 4k.class, 20645));
                                                                                                                            var8_5 = (v0 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 4k.class, 20646))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 4k.class, 20647));
                                                                                                                            var10_6 = (v0 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 4k.class, 20648))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 4k.class, 20649));
                                                                                                                            var12_7 = (v0 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 4k.class, 20650))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 4k.class, 20651));
                                                                                                                            var14_8 = (v0 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 4k.class, 20652))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 4k.class, 20653));
                                                                                                                            var16_9 = (v0 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 4k.class, 20654))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 4k.class, 20655));
                                                                                                                            var18_10 = (v0 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 4k.class, 20656))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 4k.class, 20657));
                                                                                                                            var20_11 = (v0 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 4k.class, 20658))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 4k.class, 20659));
                                                                                                                            var22_12 = (v0 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 4k.class, 20660))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 4k.class, 20661));
                                                                                                                            var24_13 = 9s.1();
                                                                                                                            var25_14 /* !! */  = 0;
                                                                                                                            try {
                                                                                                                                block91: {
                                                                                                                                    block92: {
                                                                                                                                        block93: {
                                                                                                                                            block89: {
                                                                                                                                                block90: {
                                                                                                                                                    block87: {
                                                                                                                                                        block88: {
                                                                                                                                                            block124: {
                                                                                                                                                                block123: {
                                                                                                                                                                    v1 = this;
                                                                                                                                                                    if (var24_13 != 0) break block87;
                                                                                                                                                                    if (4k.b("\u00b5", (Object)v1, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 4k.class, 20662)), (long)var2_2) == null) break block88;
                                                                                                                                                                    break block123;
                                                                                                                                                                    catch (Throwable v2) {
                                                                                                                                                                        throw 4k.a(v2);
                                                                                                                                                                    }
                                                                                                                                                                }
                                                                                                                                                                v1 = this;
                                                                                                                                                                if (( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 4k.class, 20663)) < var2_2 || var24_13 != 0) break block87;
                                                                                                                                                                break block124;
                                                                                                                                                                catch (Throwable v3) {
                                                                                                                                                                    throw 4k.a(v3);
                                                                                                                                                                }
                                                                                                                                                            }
                                                                                                                                                            try {
                                                                                                                                                                block125: {
                                                                                                                                                                    v4 = new Object[1];
                                                                                                                                                                    v4[0] = var8_5;
                                                                                                                                                                    if (4k.b("\u00c9", (Object)4k.b("\u00b5", (Object)v1, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 4k.class, 20664)), (long)var2_2), (Object)v4, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 4k.class, 20665)), (long)var2_2) == false) break block88;
                                                                                                                                                                    break block125;
                                                                                                                                                                    catch (Throwable v5) {
                                                                                                                                                                        throw 4k.a(v5);
                                                                                                                                                                    }
                                                                                                                                                                }
                                                                                                                                                                v6 = new Object[1];
                                                                                                                                                                v6[0] = var20_11;
                                                                                                                                                                4k.b("\u00c9", (Object)4k.b("\u00b5", (Object)this, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 4k.class, 20666)), (long)var2_2), (Object)v6, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 4k.class, 20667)), (long)var2_2);
                                                                                                                                                            }
                                                                                                                                                            catch (Throwable v7) {
                                                                                                                                                                throw 4k.a(v7);
                                                                                                                                                            }
                                                                                                                                                        }
                                                                                                                                                        v1 = this;
                                                                                                                                                    }
                                                                                                                                                    v8 = var24_13;
                                                                                                                                                    if (var2_2 >= ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 4k.class, 20668))) ** GOTO lbl75
                                                                                                                                                    if (v8 != 0) break block89;
                                                                                                                                                    try {
                                                                                                                                                        block126: {
                                                                                                                                                            if (4k.b("\u00b5", (Object)v1, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 4k.class, 20669)), (long)var2_2) == null) break block90;
                                                                                                                                                            break block126;
                                                                                                                                                            catch (Throwable v9) {
                                                                                                                                                                throw 4k.a(v9);
                                                                                                                                                            }
                                                                                                                                                        }
                                                                                                                                                        v10 = new Object[1];
                                                                                                                                                        v10[0] = var22_12;
                                                                                                                                                        v11 /* !! */  = (int)4k.b("\u00c9", (Object)4k.b("\u00b5", (Object)this, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 4k.class, 20670)), (long)var2_2), (Object)v10, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 4k.class, 20671)), (long)var2_2);
                                                                                                                                                        break block91;
                                                                                                                                                    }
                                                                                                                                                    catch (Throwable v12) {
                                                                                                                                                        throw 4k.a(v12);
                                                                                                                                                    }
                                                                                                                                                }
                                                                                                                                                v1 = this;
                                                                                                                                            }
                                                                                                                                            v8 = var24_13;
lbl75:
                                                                                                                                            // 2 sources

                                                                                                                                            if (v8 != 0) break block92;
                                                                                                                                            try {
                                                                                                                                                block127: {
                                                                                                                                                    if (4k.b("\u00b5", (Object)v1, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 4k.class, 20672)), (long)var2_2) != null) break block93;
                                                                                                                                                    break block127;
                                                                                                                                                    catch (Throwable v13) {
                                                                                                                                                        throw 4k.a(v13);
                                                                                                                                                    }
                                                                                                                                                }
                                                                                                                                                v11 /* !! */  = 0;
                                                                                                                                                break block91;
                                                                                                                                            }
                                                                                                                                            catch (Throwable v14) {
                                                                                                                                                throw 4k.a(v14);
                                                                                                                                            }
                                                                                                                                        }
                                                                                                                                        v1 = this;
                                                                                                                                    }
                                                                                                                                    v11 /* !! */  = (int)(4k.b("\u00c9", (Object)4k.b("\u00b5", (Object)v1, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 4k.class, 20673)), (long)var2_2), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 4k.class, 20674)), (long)var2_2) / 4k.f);
                                                                                                                                }
                                                                                                                                var26_15 = v11 /* !! */ ;
                                                                                                                                try {
                                                                                                                                    v15 = var26_15;
                                                                                                                                    if (( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 4k.class, 20675)) < var2_2 || var24_13 != 0) break block94;
                                                                                                                                    if (v15 > 0) break block95;
                                                                                                                                }
                                                                                                                                catch (Throwable v16) {
                                                                                                                                    throw 4k.a(v16);
                                                                                                                                }
                                                                                                                                v15 = var25_14 /* !! */ ;
                                                                                                                            }
                                                                                                                            catch (Throwable var34_23) {
                                                                                                                                if (var2_2 >= ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 4k.class, 20770)) || var24_13 == 0) {
                                                                                                                                    block121: {
                                                                                                                                        try {
                                                                                                                                            v17 = var25_14 /* !! */ ;
                                                                                                                                            if (( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 4k.class, 20771)) < var2_2) break block121;
                                                                                                                                            if (v17 != 0) {
                                                                                                                                                4k.b("\u00c9", (Object)4k.b("j", (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 4k.class, 20772)), (long)var2_2), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 4k.class, 20773)), (long)var2_2);
                                                                                                                                            }
                                                                                                                                        }
                                                                                                                                        catch (Throwable v18) {
                                                                                                                                            throw 4k.a(v18);
                                                                                                                                        }
                                                                                                                                        4k.b("\u00db", (Object)this, null, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 4k.class, 20774)), (long)var2_2);
                                                                                                                                        4k.b("\u00db", (Object)this, null, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 4k.class, 20775)), (long)var2_2);
                                                                                                                                        4k.b("\u00db", (Object)this, null, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 4k.class, 20776)), (long)var2_2);
                                                                                                                                        4k.b("\u00db", (Object)this, null, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 4k.class, 20777)), (long)var2_2);
                                                                                                                                        4k.b("\u00db", (Object)this, null, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 4k.class, 20778)), (long)var2_2);
                                                                                                                                        4k.b("\u00db", (Object)this, null, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 4k.class, 20779)), (long)var2_2);
                                                                                                                                        4k.b("\u00db", (Object)this, null, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 4k.class, 20780)), (long)var2_2);
                                                                                                                                        4k.b("\u00db", (Object)this, null, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 4k.class, 20781)), (long)var2_2);
                                                                                                                                        4k.b("\u00c9", (Object)4k.b("\u00b5", (Object)this, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 4k.class, 20782)), (long)var2_2), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 4k.class, 20783)), (long)var2_2);
                                                                                                                                        4k.b("\u00c9", (Object)4k.b("\u00b5", (Object)this, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 4k.class, 20784)), (long)var2_2), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 4k.class, 20785)), (long)var2_2);
                                                                                                                                        v17 = (int)4k.e;
                                                                                                                                    }
                                                                                                                                    4k.b("\u00f3", (boolean)v17, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 4k.class, 20786)), (long)var2_2);
                                                                                                                                }
                                                                                                                                throw var34_23;
                                                                                                                            }
                                                                                                                        }
                                                                                                                        if (var24_13 != 0) break block96;
                                                                                                                        try {
                                                                                                                            block128: {
                                                                                                                                if (v15 == 0) break block97;
                                                                                                                                break block128;
                                                                                                                                catch (Throwable v19) {
                                                                                                                                    throw 4k.a(v19);
                                                                                                                                }
                                                                                                                            }
                                                                                                                            4k.b("\u00c9", (Object)4k.b("j", (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 4k.class, 20676)), (long)var2_2), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 4k.class, 20677)), (long)var2_2);
                                                                                                                        }
                                                                                                                        catch (Throwable v20) {
                                                                                                                            throw 4k.a(v20);
                                                                                                                        }
                                                                                                                    }
                                                                                                                    4k.b("\u00db", (Object)this, null, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 4k.class, 20678)), (long)var2_2);
                                                                                                                    4k.b("\u00db", (Object)this, null, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 4k.class, 20679)), (long)var2_2);
                                                                                                                    4k.b("\u00db", (Object)this, null, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 4k.class, 20680)), (long)var2_2);
                                                                                                                    4k.b("\u00db", (Object)this, null, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 4k.class, 20681)), (long)var2_2);
                                                                                                                    4k.b("\u00db", (Object)this, null, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 4k.class, 20682)), (long)var2_2);
                                                                                                                    4k.b("\u00db", (Object)this, null, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 4k.class, 20683)), (long)var2_2);
                                                                                                                    4k.b("\u00db", (Object)this, null, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 4k.class, 20684)), (long)var2_2);
                                                                                                                    4k.b("\u00db", (Object)this, null, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 4k.class, 20685)), (long)var2_2);
                                                                                                                    4k.b("\u00c9", (Object)4k.b("\u00b5", (Object)this, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 4k.class, 20686)), (long)var2_2), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 4k.class, 20687)), (long)var2_2);
                                                                                                                    4k.b("\u00c9", (Object)4k.b("\u00b5", (Object)this, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 4k.class, 20688)), (long)var2_2), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 4k.class, 20689)), (long)var2_2);
                                                                                                                    v15 = 0;
                                                                                                                }
                                                                                                                4k.b("\u00f3", (boolean)v15, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 4k.class, 20690)), (long)var2_2);
                                                                                                                return;
                                                                                                            }
                                                                                                            v21 = this;
                                                                                                            if (( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 4k.class, 20691)) < var2_2 || var24_13 != 0) break block98;
                                                                                                            try {
                                                                                                                block129: {
                                                                                                                    if (4k.b("\u00b5", (Object)v21, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 4k.class, 20692)), (long)var2_2) == null) ** GOTO lbl172
                                                                                                                    break block129;
                                                                                                                    catch (Throwable v22) {
                                                                                                                        throw 4k.a(v22);
                                                                                                                    }
                                                                                                                }
                                                                                                                v21 = this;
                                                                                                            }
                                                                                                            catch (Throwable v23) {
                                                                                                                throw 4k.a(v23);
                                                                                                            }
                                                                                                        }
                                                                                                        try {
                                                                                                            if (4k.b("\u00b5", (Object)v21, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 4k.class, 20693)), (long)var2_2) != null) break block99;
lbl172:
                                                                                                            // 2 sources

                                                                                                            throw new IllegalStateException((String)4k.a("b", (int)( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 4k.class, 2259)), (long)(( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 4k.class, 20694)) ^ var2_2)));
                                                                                                        }
                                                                                                        catch (Throwable v24) {
                                                                                                            throw 4k.a(v24);
                                                                                                        }
                                                                                                    }
                                                                                                    v25 /* !! */  = 4k.b("d", (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 4k.class, 20695)), (long)var2_2);
                                                                                                    if (var24_13 != 0) break block100;
                                                                                                    if (v25 /* !! */  != false) ** GOTO lbl197
                                                                                                    break block130;
                                                                                                    catch (Throwable v26) {
                                                                                                        throw 4k.a(v26);
                                                                                                    }
                                                                                                }
                                                                                                v27 = this;
                                                                                                if (var2_2 >= ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 4k.class, 20696)) || var24_13 != 0) break block101;
                                                                                                break block131;
                                                                                                catch (Throwable v28) {
                                                                                                    throw 4k.a(v28);
                                                                                                }
                                                                                            }
                                                                                            try {
                                                                                                block132: {
                                                                                                    if (4k.b("\u00b5", (Object)v27, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 4k.class, 20697)), (long)var2_2) == null) break block102;
                                                                                                    break block132;
                                                                                                    catch (Throwable v29) {
                                                                                                        throw 4k.a(v29);
                                                                                                    }
                                                                                                }
                                                                                                4k.b("\u00c9", (Object)4k.b("j", (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 4k.class, 20698)), (long)var2_2), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 4k.class, 20699)), (long)var2_2);
                                                                                                v25 /* !! */  = (CallSite)true;
                                                                                            }
                                                                                            catch (Throwable v30) {
                                                                                                throw 4k.a(v30);
                                                                                            }
                                                                                        }
                                                                                        var25_14 /* !! */  = v25 /* !! */ ;
                                                                                    }
                                                                                    v27 = this;
                                                                                }
                                                                                v31 = 4k.b("\u00b5", (Object)v27, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 4k.class, 20700)), (long)var2_2);
                                                                                if (var24_13 != 0) break block103;
                                                                                try {
                                                                                    block133: {
                                                                                        if (v31 == null) break block103;
                                                                                        break block133;
                                                                                        catch (Throwable v32) {
                                                                                            throw 4k.a(v32);
                                                                                        }
                                                                                    }
                                                                                    v31 = 4k.b("\u00c9", (Object)4k.b("j", (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 4k.class, 20701)), (long)var2_2), (Object)4k.b("\u00b5", (Object)this, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 4k.class, 20702)), (long)var2_2), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 4k.class, 20703)), (long)var2_2);
                                                                                }
                                                                                catch (Throwable v33) {
                                                                                    throw 4k.a(v33);
                                                                                }
                                                                            }
                                                                            try {
                                                                                v34 =  /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 4k.class, 20704);
                                                                                if (( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 4k.class, 20705)) > var2_2) {
                                                                                    if (4k.b("d", (long)v34, (long)var2_2) == false) break block104;
                                                                                    v34 = var10_6;
                                                                                }
                                                                                v35 = new Object[1];
                                                                                v35[0] = v34;
                                                                                4k.b("j", (Object)v35, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 4k.class, 20706)), (long)var2_2);
                                                                            }
                                                                            catch (Throwable v36) {
                                                                                throw 4k.a(v36);
                                                                            }
                                                                        }
                                                                        v37 = this;
                                                                        if (var24_13 != 0) break block105;
                                                                        try {
                                                                            block134: {
                                                                                if (4k.b("\u00b5", (Object)v37, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 4k.class, 20707)), (long)var2_2) == null) break block106;
                                                                                break block134;
                                                                                catch (Throwable v38) {
                                                                                    throw 4k.a(v38);
                                                                                }
                                                                            }
                                                                            v39 = new Object[1];
                                                                            v39[0] = var4_3;
                                                                            v40 = 4k.b("\u00c9", (Object)4k.b("\u00b5", (Object)this, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 4k.class, 20708)), (long)var2_2), (Object)v39, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 4k.class, 20709)), (long)var2_2);
                                                                            break block107;
                                                                        }
                                                                        catch (Throwable v41) {
                                                                            throw 4k.a(v41);
                                                                        }
                                                                    }
                                                                    v37 = this;
                                                                }
                                                                v40 = 4k.b("\u00b5", (Object)v37, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 4k.class, 20710)), (long)var2_2);
                                                            }
                                                            var27_16 = v40;
                                                            v42 = this;
                                                            if (var24_13 != 0) break block108;
                                                            try {
                                                                block135: {
                                                                    if (4k.b("\u00b5", (Object)v42, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 4k.class, 20711)), (long)var2_2) == null) break block109;
                                                                    break block135;
                                                                    catch (Throwable v43) {
                                                                        throw 4k.a(v43);
                                                                    }
                                                                }
                                                                v44 = new Object[1];
                                                                v44[0] = var12_7;
                                                                v45 = 4k.b("\u00c9", (Object)4k.b("\u00b5", (Object)this, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 4k.class, 20712)), (long)var2_2), (Object)v44, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 4k.class, 20713)), (long)var2_2);
                                                                break block110;
                                                            }
                                                            catch (Throwable v46) {
                                                                throw 4k.a(v46);
                                                            }
                                                        }
                                                        v42 = this;
                                                    }
                                                    v45 = 4k.b("\u00b5", (Object)v42, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 4k.class, 20714)), (long)var2_2);
                                                }
                                                var28_17 = v45;
                                                v47 = this;
                                                if (var24_13 != 0) break block111;
                                                try {
                                                    block136: {
                                                        if (4k.b("\u00b5", (Object)v47, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 4k.class, 20715)), (long)var2_2) != null) break block112;
                                                        break block136;
                                                        catch (Throwable v48) {
                                                            throw 4k.a(v48);
                                                        }
                                                    }
                                                    v49 = 4k.b("j", (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 4k.class, 20716)), (long)var2_2);
                                                    break block113;
                                                }
                                                catch (Throwable v50) {
                                                    throw 4k.a(v50);
                                                }
                                            }
                                            v47 = this;
                                        }
                                        v51 = new Object[1];
                                        v51[0] = var14_8;
                                        v49 = 4k.b("j", (int)4k.b("\u00c9", (Object)4k.b("\u00b5", (Object)v47, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 4k.class, 20717)), (long)var2_2), (Object)v51, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 4k.class, 20718)), (long)var2_2), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 4k.class, 20719)), (long)var2_2);
                                    }
                                    var29_18 = v49;
                                    v52 = new Object[3];
                                    v52[2] = 4k.b("j", (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 4k.class, 20721)), (long)var2_2);
                                    v52[1] = 4k.b("d", (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 4k.class, 20720)), (long)var2_2);
                                    v52[0] = var16_9;
                                    var30_19 = 4k.b("j", (Object)v52, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 4k.class, 20722)), (long)var2_2);
                                    v53 = this;
                                    if (var2_2 > ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 4k.class, 20723)) || var24_13 != 0) break block114;
                                    try {
                                        block137: {
                                            if (4k.b("\u00b5", (Object)v53, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 4k.class, 20724)), (long)var2_2) == null) break block115;
                                            break block137;
                                            catch (Throwable v54) {
                                                throw 4k.a(v54);
                                            }
                                        }
                                        v53 = this;
                                    }
                                    catch (Throwable v55) {
                                        throw 4k.a(v55);
                                    }
                                }
                                try {
                                    if (4k.b("\u00c9", (Object)4k.b("\u00b5", (Object)v53, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 4k.class, 20725)), (long)var2_2), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 4k.class, 20726)), (long)var2_2) == false) break block115;
                                    v56 = 4k.b("\u00c9", (Object)4k.b("\u00c9", (Object)4k.b("j", (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 4k.class, 20727)), (long)var2_2), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 4k.class, 20728)), (long)var2_2), (Supplier<String>)LambdaMetafactory.metafactory(null, null, null, ()Ljava/lang/Object;, 8(long ), ()Ljava/lang/String;)((long)var6_4), (Object)4k.b("\u00b5", (Object)this, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 4k.class, 20729)), (long)var2_2), (Object)var29_18, (Object)4k.b("\u00b5", (Object)this, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 4k.class, 20730)), (long)var2_2), (Object)4k.b("j", (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 4k.class, 20731)), (long)var2_2), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 4k.class, 20732)), (long)var2_2);
                                    break block116;
                                }
                                catch (Throwable v57) {
                                    throw 4k.a(v57);
                                }
                            }
                            v56 = var31_20 = 4k.b("\u00c9", (Object)4k.b("\u00c9", (Object)4k.b("j", (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 4k.class, 20733)), (long)var2_2), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 4k.class, 20734)), (long)var2_2), (Supplier<String>)LambdaMetafactory.metafactory(null, null, null, ()Ljava/lang/Object;, 8(long ), ()Ljava/lang/String;)((long)var6_4), (Object)4k.b("\u00b5", (Object)this, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 4k.class, 20735)), (long)var2_2), (Object)var29_18, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 4k.class, 20736)), (long)var2_2);
                        }
                        if (( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 4k.class, 20737)) >= var2_2) {
                            if (var24_13 != 0) break block117;
                            4k.b("\u00c9", (Object)var31_20, (Object)4k.b("\u00b5", (Object)this, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 4k.class, 20738)), (long)var2_2), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 4k.class, 20739)), (long)var2_2);
                            v58 =  /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 4k.class, 20740);
                            4k.b("\u00c9", (Object)var31_20, (Object)4k.a("b", (int)( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 4k.class, 2260)), (long)(( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 4k.class, 20741)) ^ var2_2)), (Object)var30_19, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 4k.class, 20742)), (long)var2_2);
                            if (v58 <= var2_2) break block117;
                            v59 = 4k.b("\u00b5", (Object)this, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 4k.class, 20743)), (long)var2_2);
                            v60 = var31_20;
                            4k.b("j", (Object)v60, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 4k.class, 20744)), (long)var2_2);
                            4k.b("\u00c9", (Object)v59, (BiConsumer<String, GpuBufferSlice>)LambdaMetafactory.metafactory(null, null, null, (Ljava/lang/Object;Ljava/lang/Object;)V, setUniform(java.lang.String com.mojang.blaze3d.buffers.GpuBufferSlice ), (Ljava/lang/String;Lcom/mojang/blaze3d/buffers/GpuBufferSlice;)V)((RenderPass)v60), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 4k.class, 20745)), (long)var2_2);
                            4k.b("\u00c9", (Object)4k.b("\u00b5", (Object)this, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 4k.class, 20746)), (long)var2_2), (BiConsumer<String, class_3545>)LambdaMetafactory.metafactory(null, null, null, (Ljava/lang/Object;Ljava/lang/Object;)V, 9(com.mojang.blaze3d.systems.RenderPass long java.lang.String net.minecraft.class_3545 ), (Ljava/lang/String;Lnet/minecraft/class_3545;)V)((RenderPass)var31_20, (long)var18_10), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 4k.class, 20747)), (long)var2_2);
                            4k.b("\u00c9", (Object)var31_20, (int)0, (Object)var27_16, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 4k.class, 20748)), (long)var2_2);
                            4k.b("\u00c9", (Object)var31_20, (Object)var28_17, (Object)4k.b("d", (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 4k.class, 20749)), (long)var2_2), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 4k.class, 20750)), (long)var2_2);
                            4k.b("\u00c9", (Object)var31_20, (int)0, (int)0, (int)var26_15, (int)1, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 4k.class, 20751)), (long)var2_2);
                        }
                        if (var31_20 != null) {
                            4k.b("\u00c9", (Object)var31_20, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 4k.class, 20752)), (long)var2_2);
                        }
                        break block117;
                        catch (Throwable var32_21) {
                            block118: {
                                try {
                                    if (var24_13 != 0 || var31_20 == null) break block118;
                                }
                                catch (Throwable v61) {
                                    throw 4k.a(v61);
                                }
                                try {
                                    4k.b("\u00c9", (Object)var31_20, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 4k.class, 20753)), (long)var2_2);
                                }
                                catch (Throwable var33_22) {
                                    4k.b("\u00c9", (Object)var32_21, (Object)var33_22, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 4k.class, 20754)), (long)var2_2);
                                }
                            }
                            throw var32_21;
                        }
                    }
                    v62 /* !! */  = var25_14 /* !! */ ;
                    if (var24_13 != 0) break block119;
                    try {
                        block138: {
                            if (v62 /* !! */  == 0) break block120;
                            break block138;
                            catch (Throwable v63) {
                                throw 4k.a(v63);
                            }
                        }
                        4k.b("\u00c9", (Object)4k.b("j", (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 4k.class, 20755)), (long)var2_2), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 4k.class, 20756)), (long)var2_2);
                    }
                    catch (Throwable v64) {
                        throw 4k.a(v64);
                    }
                }
                4k.b("\u00db", (Object)this, null, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 4k.class, 20757)), (long)var2_2);
                4k.b("\u00db", (Object)this, null, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 4k.class, 20758)), (long)var2_2);
                4k.b("\u00db", (Object)this, null, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 4k.class, 20759)), (long)var2_2);
                4k.b("\u00db", (Object)this, null, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 4k.class, 20760)), (long)var2_2);
                4k.b("\u00db", (Object)this, null, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 4k.class, 20761)), (long)var2_2);
                4k.b("\u00db", (Object)this, null, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 4k.class, 20762)), (long)var2_2);
                4k.b("\u00db", (Object)this, null, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 4k.class, 20763)), (long)var2_2);
                4k.b("\u00db", (Object)this, null, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 4k.class, 20764)), (long)var2_2);
                4k.b("\u00c9", (Object)4k.b("\u00b5", (Object)this, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 4k.class, 20765)), (long)var2_2), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 4k.class, 20766)), (long)var2_2);
                4k.b("\u00c9", (Object)4k.b("\u00b5", (Object)this, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 4k.class, 20767)), (long)var2_2), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 4k.class, 20768)), (long)var2_2);
                v62 /* !! */  = 0;
            }
            4k.b("\u00f3", (boolean)v62 /* !! */ , (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 4k.class, 20769)), (long)var2_2);
            try {
                v65 = var24_13;
                if (var2_2 <= ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 4k.class, 20787))) {
                    if (v65 == 0) break block122;
                    v65 = 5;
                }
                0Z.7(new String[v65]);
            }
            catch (Throwable v66) {
                throw 4k.a(v66);
            }
        }
    }

    private static void 9(RenderPass renderPass, long l, String string, class_3545 class_35452) {
        l = a ^ l;
        4k.b("\u00c9", (Object)renderPass, (Object)string, (Object)((GpuTextureView)4k.b("\u00c9", (Object)class_35452, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 4k.class, 20788)), (long)l)), (Object)((class_12137)4k.b("\u00c9", (Object)class_35452, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 4k.class, 20789)), (long)l)), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 4k.class, 20790)), (long)l);
    }

    private static String 8(long l) {
        l = a ^ l;
        return 4k.a("b", (int)( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 4k.class, 2261)), (long)(( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 4k.class, 20791)) ^ l));
    }

    /*
     * Unable to fully structure code
     */
    static {
        block17: {
            block16: {
                block15: {
                    block14: {
                        4k.a = dev.krypton.d.a(1214751247104404396L, -7186747662445840907L, MethodHandles.lookup().lookupClass()).a(59959937845191L);
                        4k.g = new Object[119];
                        4k.h = new String[119];
                        4k.a();
                        4k.d = new HashMap<K, V>(13);
                        var10 = 4k.a ^ 94635440839687L;
                        var12_1 = Cipher.getInstance("DES/CBC/PKCS5Padding");
                        v0 = SecretKeyFactory.getInstance("DES");
                        v1 = new byte[8];
                        v2 = v1;
                        v1[0] = (byte)(var10 >>> 56);
                        for (var13_2 = 1; var13_2 < 8; ++var13_2) {
                            v2 = v2;
                            v2[var13_2] = (byte)(var10 << var13_2 * 8 >>> 56);
                        }
                        var12_1.init(2, (Key)v0.generateSecret(new DESKeySpec(v2)), new IvParameterSpec(new byte[8]));
                        var19_3 = new String[4];
                        var17_4 = 0;
                        var16_5 = "\u00db\u001f\u00a7\u00d8v\t\u0000\u00a7\rE\\y\u00de\u008d\u0080i:\f\u0013\u00f0\u00e35\u00b2j\u00f1k\u00ee;\u00d0}\u0098\u00c8]G$\f\u001bL\u0098j\u00ac\u009c\u00b6\u00c4\u00ce\u00c3V?\u001c\u00f4\u00b1\u000f\u009c\u0080!phK\u00f6f\u00e6\u00c0\u00d3\u0017\u00c0!U\u00daQ\u00f0\u00d0VFb\u0012\u0014\u00b4\u000f\u00eaU@\u00b7\u007fpz7\u008f\u0004q\u007f\u00d9\u00a8\u0013\u00dd\u000b\u0011\u00cd\u001c\u00c8;#0-\u00e2pJ<\u00afb\u009a\u0017\u00af9\u00c8B7\u00cb\u00d83\u00e1\u008c:}~\u00ccv)\u00e3\u00fe\u00a6\u00e2\u00bd\u0088O\u008e\u00d9\u008a4DR/6\u00d7p.";
                        var18_6 = "\u00db\u001f\u00a7\u00d8v\t\u0000\u00a7\rE\\y\u00de\u008d\u0080i:\f\u0013\u00f0\u00e35\u00b2j\u00f1k\u00ee;\u00d0}\u0098\u00c8]G$\f\u001bL\u0098j\u00ac\u009c\u00b6\u00c4\u00ce\u00c3V?\u001c\u00f4\u00b1\u000f\u009c\u0080!phK\u00f6f\u00e6\u00c0\u00d3\u0017\u00c0!U\u00daQ\u00f0\u00d0VFb\u0012\u0014\u00b4\u000f\u00eaU@\u00b7\u007fpz7\u008f\u0004q\u007f\u00d9\u00a8\u0013\u00dd\u000b\u0011\u00cd\u001c\u00c8;#0-\u00e2pJ<\u00afb\u009a\u0017\u00af9\u00c8B7\u00cb\u00d83\u00e1\u008c:}~\u00ccv)\u00e3\u00fe\u00a6\u00e2\u00bd\u0088O\u008e\u00d9\u008a4DR/6\u00d7p.".length();
                        var15_7 = 80;
                        var14_8 = -1;
lbl23:
                        // 2 sources

                        while (true) {
                            v3 = ++var14_8;
                            v4 = var16_5.substring(v3, v3 + var15_7);
                            v5 = -1;
                            break block14;
                            break;
                        }
lbl28:
                        // 1 sources

                        while (true) {
                            var19_3[var17_4++] = 4k.a(var20_9).intern();
                            if ((var14_8 += var15_7) < var18_6) {
                                var15_7 = var16_5.charAt(var14_8);
                                ** continue;
                            }
                            var16_5 = "a8\\\b\u00eb\u00b8\u0084\u0015\b\u009d}`\t/\u0081\u00d5/\u00e2\u00cc\u00d3&[ME\u00ec\u0014\u00c4\u00b3SnR\u00fa\u0018Z-\u00db3`\u0089tp\u008d\u008b\u00b2\u00c6\u00c1\u00b1U/g\u00c5\u001d\u00b2T2\u0010k";
                            var18_6 = "a8\\\b\u00eb\u00b8\u0084\u0015\b\u009d}`\t/\u0081\u00d5/\u00e2\u00cc\u00d3&[ME\u00ec\u0014\u00c4\u00b3SnR\u00fa\u0018Z-\u00db3`\u0089tp\u008d\u008b\u00b2\u00c6\u00c1\u00b1U/g\u00c5\u001d\u00b2T2\u0010k".length();
                            var15_7 = 32;
                            var14_8 = -1;
lbl37:
                            // 2 sources

                            while (true) {
                                v6 = ++var14_8;
                                v4 = var16_5.substring(v6, v6 + var15_7);
                                v5 = 0;
                                break block14;
                                break;
                            }
                            break;
                        }
lbl42:
                        // 1 sources

                        while (true) {
                            var19_3[var17_4++] = 4k.a(var20_9).intern();
                            if ((var14_8 += var15_7) < var18_6) {
                                var15_7 = var16_5.charAt(var14_8);
                                ** continue;
                            }
                            break block15;
                            break;
                        }
                    }
                    var20_9 = var12_1.doFinal(v4.getBytes("ISO-8859-1"));
                    switch (v5) {
                        default: {
                            ** continue;
                        }
                        ** case 0:
lbl54:
                        // 1 sources

                        ** continue;
                    }
                }
                4k.b = var19_3;
                4k.c = new String[4];
                var5_10 = Cipher.getInstance("DES/CBC/NoPadding");
                v7 = SecretKeyFactory.getInstance("DES");
                v8 = new byte[8];
                v9 = v8;
                v8[0] = (byte)(var10 >>> 56);
                for (var6_11 = 1; var6_11 < 8; ++var6_11) {
                    v9 = v9;
                    v9[var6_11] = (byte)(var10 << var6_11 * 8 >>> 56);
                }
                break block16;
lbl68:
                // 1 sources

                while (true) {
                    continue;
                    break;
                }
            }
            var5_10.init(2, (Key)v7.generateSecret(new DESKeySpec(v9)), new IvParameterSpec(new byte[8]));
            var7_12 = 318019720743186184L;
            var9_13 = var5_10.doFinal(new byte[]{(byte)(var7_12 >>> 56), (byte)(var7_12 >>> 48), (byte)(var7_12 >>> 40), (byte)(var7_12 >>> 32), (byte)(var7_12 >>> 24), (byte)(var7_12 >>> 16), (byte)(var7_12 >>> 8), (byte)var7_12});
            ** while (true)
            4k.e = ((long)var9_13[0] & 255L) << 56 | ((long)var9_13[1] & 255L) << 48 | ((long)var9_13[2] & 255L) << 40 | ((long)var9_13[3] & 255L) << 32 | ((long)var9_13[4] & 255L) << 24 | ((long)var9_13[5] & 255L) << 16 | ((long)var9_13[6] & 255L) << 8 | (long)var9_13[7] & 255L;
            var0_14 = Cipher.getInstance("DES/CBC/NoPadding");
            v10 = SecretKeyFactory.getInstance("DES");
            v11 = new byte[8];
            v12 = v11;
            v11[0] = (byte)(var10 >>> 56);
            for (var1_15 = 1; var1_15 < 8; ++var1_15) {
                v12 = v12;
                v12[var1_15] = (byte)(var10 << var1_15 * 8 >>> 56);
            }
            break block17;
lbl89:
            // 1 sources

            while (true) {
                continue;
                break;
            }
        }
        var0_14.init(2, (Key)v10.generateSecret(new DESKeySpec(v12)), new IvParameterSpec(new byte[8]));
        var2_16 = -1786159401739460195L;
        var4_17 = var0_14.doFinal(new byte[]{(byte)(var2_16 >>> 56), (byte)(var2_16 >>> 48), (byte)(var2_16 >>> 40), (byte)(var2_16 >>> 32), (byte)(var2_16 >>> 24), (byte)(var2_16 >>> 16), (byte)(var2_16 >>> 8), (byte)var2_16});
        ** while (true)
        4k.f = ((long)var4_17[0] & 255L) << 56 | ((long)var4_17[1] & 255L) << 48 | ((long)var4_17[2] & 255L) << 40 | ((long)var4_17[3] & 255L) << 32 | ((long)var4_17[4] & 255L) << 24 | ((long)var4_17[5] & 255L) << 16 | ((long)var4_17[6] & 255L) << 8 | (long)var4_17[7] & 255L;
        4k.6 = new 4k();
    }

    private static Throwable a(Throwable throwable) {
        return throwable;
    }

    private static String a(byte[] byArray) {
        int n = 0;
        int n2 = byArray.length;
        char[] cArray = new char[n2];
        for (int i = 0; i < n2; ++i) {
            char c;
            int n3 = ( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 4k.class, 2262)) & byArray[i];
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
        int n2 = n ^ (int)(l & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 4k.class, 20792))) ^ ( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 4k.class, 2263));
        if (c[n2] == null) {
            Object[] objectArray;
            try {
                Long l2 = Thread.currentThread().threadId();
                objectArray = (Object[])d.get(l2);
                if (objectArray == null) {
                    objectArray = new Object[]{Cipher.getInstance( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 4k.class, 11796)), SecretKeyFactory.getInstance( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 4k.class, 11797)), new IvParameterSpec(new byte[8])};
                    d.put(l2, objectArray);
                }
            }
            catch (Exception exception) {
                throw new RuntimeException( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 4k.class, 11798), exception);
            }
            byte[] byArray = new byte[8];
            byArray[0] = (byte)(l >>> 56);
            for (int i = 1; i < 8; ++i) {
                byArray[i] = (byte)(l << i * 8 >>> 56);
            }
            DESKeySpec dESKeySpec = new DESKeySpec(byArray);
            SecretKey secretKey = ((SecretKeyFactory)objectArray[1]).generateSecret(dESKeySpec);
            ((Cipher)objectArray[0]).init(2, (Key)secretKey, (IvParameterSpec)objectArray[2]);
            byte[] byArray2 = b[n2].getBytes( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 4k.class, 11799));
            4k.c[n2] = 4k.a(((Cipher)objectArray[0]).doFinal(byArray2));
        }
        return c[n2];
    }

    private static Object a(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, Object[] objectArray) {
        int n = (Integer)objectArray[0];
        long l = (Long)objectArray[1];
        String string2 = 4k.a(n, l);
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
            throw new RuntimeException(( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 4k.class, 11800)) + ( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 4k.class, 11801)) + string + ( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 4k.class, 11802)) + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    private static int a(long l, long l2) {
        int n;
        int n2;
        int n3 = (int)((l ^= l2 << 48 | l2) >>> 46);
        if (h[n3] != null) {
            return n3;
        }
        Object object = g[n3];
        if (!(object instanceof String)) {
            return n3;
        }
        int n4 = 0;
        n4 = switch ((int)(l >>> 42 & 0x3FL)) {
            case 0 -> 47;
            case 1 -> 42;
            case 2 -> 27;
            case 3 -> 17;
            case 4 -> 5;
            case 5 -> 55;
            case 6 -> 1;
            case 7 -> 15;
            case 8 -> 57;
            case 9 -> 19;
            case 10 -> 12;
            case 11 -> 10;
            case 12 -> 56;
            case 13 -> 0;
            case 14 -> 14;
            case 15 -> 3;
            case 16 -> 36;
            case 17 -> 26;
            case 18 -> 31;
            case 19 -> 40;
            case 20 -> 59;
            case 21 -> 23;
            case 22 -> 2;
            case 23 -> 18;
            case 24 -> 25;
            case 25 -> 4;
            case 26 -> 6;
            case 27 -> 61;
            case 28 -> 16;
            case 29 -> 8;
            case 30 -> 21;
            case 31 -> 13;
            case 32 -> 38;
            case 33 -> 49;
            case 34 -> 37;
            case 35 -> 7;
            case 36 -> 44;
            case 37 -> 58;
            case 38 -> 63;
            case 39 -> 43;
            case 40 -> 41;
            case 41 -> 30;
            case 42 -> 34;
            case 43 -> 22;
            case 44 -> 11;
            case 45 -> 39;
            case 46 -> 50;
            case 47 -> 60;
            case 48 -> 29;
            case 49 -> 53;
            case 50 -> 9;
            case 51 -> 51;
            case 52 -> 52;
            case 53 -> 35;
            case 54 -> 46;
            case 55 -> 62;
            case 56 -> 45;
            case 57 -> 54;
            case 58 -> 20;
            case 59 -> 28;
            case 60 -> 33;
            case 61 -> 32;
            case 62 -> 48;
            default -> 24;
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
        4k.h[n3] = new String(cArray);
        return n3;
    }

    private static void a() {
        Object[] objectArray = g;
        g[0] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 4k.class, 11803);
        objectArray[1] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 4k.class, 11804);
        objectArray[2] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 4k.class, 11805);
        objectArray[3] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 4k.class, 11806);
        objectArray[4] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 4k.class, 11807);
        objectArray[5] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 4k.class, 11808);
        objectArray[6] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 4k.class, 11809);
        objectArray[7] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 4k.class, 11810);
        objectArray[8] = Boolean.TYPE;
        4k.h[8] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 4k.class, 11811);
        objectArray[9] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 4k.class, 11812);
        objectArray[10] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 4k.class, 11813);
        objectArray[11] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 4k.class, 11814);
        objectArray[12] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 4k.class, 11815);
        objectArray[13] = Void.TYPE;
        4k.h[13] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 4k.class, 11816);
        objectArray[14] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 4k.class, 11817);
        objectArray[15] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 4k.class, 11818);
        objectArray[16] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 4k.class, 11819);
        objectArray[17] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 4k.class, 11820);
        objectArray[18] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 4k.class, 11821);
        objectArray[19] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 4k.class, 11822);
        objectArray[20] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 4k.class, 11823);
        objectArray[21] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 4k.class, 11824);
        objectArray[22] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 4k.class, 11825);
        objectArray[23] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 4k.class, 11826);
        objectArray[24] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 4k.class, 11827);
        objectArray[25] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 4k.class, 11828);
        objectArray[26] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 4k.class, 11829);
        objectArray[27] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 4k.class, 11830);
        objectArray[28] = Double.TYPE;
        4k.h[28] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 4k.class, 11831);
        objectArray[29] = Float.TYPE;
        4k.h[29] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 4k.class, 11832);
        objectArray[30] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 4k.class, 11833);
        objectArray[31] = Integer.TYPE;
        4k.h[31] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 4k.class, 11834);
        objectArray[32] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 4k.class, 11835);
        objectArray[33] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 4k.class, 11836);
        objectArray[34] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 4k.class, 11837);
        objectArray[35] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 4k.class, 11838);
        objectArray[36] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 4k.class, 11839);
        objectArray[37] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 4k.class, 11840);
        objectArray[38] = Long.TYPE;
        4k.h[38] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 4k.class, 11841);
        objectArray[39] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 4k.class, 11842);
        objectArray[40] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 4k.class, 11843);
        objectArray[41] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 4k.class, 11844);
        objectArray[42] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 4k.class, 11845);
        objectArray[43] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 4k.class, 11846);
        objectArray[44] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 4k.class, 11847);
        objectArray[45] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 4k.class, 11848);
        objectArray[46] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 4k.class, 11849);
        objectArray[47] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 4k.class, 11850);
        objectArray[48] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 4k.class, 11851);
        objectArray[49] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 4k.class, 11852);
        objectArray[50] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 4k.class, 11853);
        objectArray[51] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 4k.class, 11854);
        objectArray[52] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 4k.class, 11855);
        objectArray[53] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 4k.class, 11856);
        objectArray[54] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 4k.class, 11857);
        objectArray[55] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 4k.class, 11858);
        objectArray[56] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 4k.class, 11859);
        objectArray[57] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 4k.class, 11860);
        objectArray[58] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 4k.class, 11861);
        objectArray[59] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 4k.class, 11862);
        objectArray[60] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 4k.class, 11863);
        objectArray[61] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 4k.class, 11864);
        objectArray[62] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 4k.class, 11865);
        objectArray[63] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 4k.class, 11866);
        objectArray[64] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 4k.class, 11867);
        objectArray[65] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 4k.class, 11868);
        objectArray[66] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 4k.class, 11869);
        objectArray[67] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 4k.class, 11870);
        objectArray[68] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 4k.class, 11871);
        objectArray[69] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 4k.class, 11872);
        objectArray[70] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 4k.class, 11873);
        objectArray[71] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 4k.class, 11874);
        objectArray[72] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 4k.class, 11875);
        objectArray[73] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 4k.class, 11876);
        objectArray[74] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 4k.class, 11877);
        objectArray[75] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 4k.class, 11878);
        objectArray[76] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 4k.class, 11879);
        objectArray[77] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 4k.class, 11880);
        objectArray[78] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 4k.class, 11881);
        objectArray[79] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 4k.class, 11882);
        objectArray[80] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 4k.class, 11883);
        objectArray[81] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 4k.class, 11884);
        objectArray[82] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 4k.class, 11885);
        objectArray[83] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 4k.class, 11886);
        objectArray[84] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 4k.class, 11887);
        objectArray[85] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 4k.class, 11888);
        objectArray[86] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 4k.class, 11889);
        objectArray[87] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 4k.class, 11890);
        objectArray[88] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 4k.class, 11891);
        objectArray[89] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 4k.class, 11892);
        objectArray[90] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 4k.class, 11893);
        objectArray[91] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 4k.class, 11894);
        objectArray[92] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 4k.class, 11895);
        objectArray[93] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 4k.class, 11896);
        objectArray[94] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 4k.class, 11897);
        objectArray[95] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 4k.class, 11898);
        objectArray[96] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 4k.class, 11899);
        objectArray[97] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 4k.class, 11900);
        objectArray[98] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 4k.class, 11901);
        objectArray[99] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 4k.class, 11902);
        objectArray[100] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 4k.class, 11903);
        objectArray[101] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 4k.class, 11904);
        objectArray[102] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 4k.class, 11905);
        objectArray[103] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 4k.class, 11906);
        objectArray[104] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 4k.class, 11907);
        objectArray[105] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 4k.class, 11908);
        objectArray[106] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 4k.class, 11909);
        objectArray[107] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 4k.class, 11910);
        objectArray[108] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 4k.class, 11911);
        objectArray[109] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 4k.class, 11912);
        objectArray[110] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 4k.class, 11913);
        objectArray[111] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 4k.class, 11914);
        objectArray[112] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 4k.class, 11915);
        objectArray[113] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 4k.class, 11916);
        objectArray[114] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 4k.class, 11917);
        objectArray[115] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 4k.class, 11918);
        objectArray[116] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 4k.class, 11919);
        objectArray[117] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 4k.class, 11920);
        Object[] objectArray2 = objectArray;
        objectArray[118] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 4k.class, 11921);
    }

    private static Class b(long l, long l2) {
        Object object;
        Class<?> clazz;
        block2: {
            clazz = null;
            int n = 4k.a(l, l2);
            object = g[n];
            try {
                if (!(object instanceof String)) break block2;
                4k.g[n] = clazz = Class.forName(h[n]);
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
        Field field = 4k.a(clazz, string, clazz2);
        if (field != null) {
            return field;
        }
        Class<?>[] classArray = clazz.getInterfaces();
        if (classArray != null) {
            for (int i = 0; i < classArray.length; ++i) {
                field = 4k.b(classArray[i], string, clazz2);
                if (field == null) continue;
                return field;
            }
        }
        return null;
    }

    private static Field c(long l, long l2) {
        int n = 4k.a(l, l2);
        Object object = g[n];
        if (object instanceof String) {
            String string = h[n];
            int n2 = string.indexOf(8);
            Class clazz = 4k.b(Long.parseLong(string.substring(0, n2), 36), 0L);
            int n3 = string.indexOf(8, ++n2);
            String string2 = string.substring(n2, n3);
            Class clazz2 = 4k.b(Long.parseLong(string.substring(++n3), 36), 0L);
            Class clazz3 = clazz;
            while (true) {
                Field field;
                if ((field = 4k.a(clazz3, string2, clazz2)) != null) {
                    4k.g[n] = field;
                    return field;
                }
                Class<?>[] classArray = clazz3.getInterfaces();
                if (classArray != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        field = 4k.b(classArray[i], string2, clazz2);
                        if (field == null) continue;
                        4k.g[n] = field;
                        return field;
                    }
                }
                if (clazz3.getName().equals( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 4k.class, 11922))) break;
                if ((clazz3 = clazz3.getSuperclass()) != null) continue;
                clazz3 = 4k.b( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 4k.class, 20793), 0L);
            }
            StringBuffer stringBuffer = new StringBuffer();
            stringBuffer.append( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 4k.class, 11923)).append(clazz.getName()).append(' ').append(clazz2.getName()).append(' ').append(string2);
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
        Method method = 4k.a(clazz, string, clazz2, n, classArray);
        if (method != null) {
            return method;
        }
        Class<?>[] classArray2 = clazz.getInterfaces();
        if (classArray2 != null) {
            for (int i = 0; i < classArray2.length; ++i) {
                method = 4k.b(classArray2[i], string, clazz2, n, classArray);
                if (method == null) continue;
                return method;
            }
        }
        return null;
    }

    private static Method d(long l, long l2) {
        int n = 4k.a(l, l2);
        Object object = g[n];
        if (object instanceof String) {
            Class<?>[] classArray;
            Class clazz;
            Class clazz2;
            Class[] classArray2;
            int n2;
            String string;
            Class clazz3;
            block10: {
                String string2 = h[n];
                int n3 = string2.indexOf(8);
                clazz3 = 4k.b(Long.parseLong(string2.substring(0, n3), 36), 0L);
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
                    clazz2 = 4k.b(Long.parseLong(string2.substring(n6, n7), 36), 0L);
                    if (i < n2) {
                        classArray2[i] = clazz2;
                    }
                    n6 = n7 + 1;
                }
                clazz = clazz3;
                do {
                    if ((classArray = 4k.a(clazz, string, clazz2, n2, classArray2)) != null) {
                        4k.g[n] = classArray;
                        return classArray;
                    }
                    if (clazz.getName().equals( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 4k.class, 11924))) break block10;
                } while ((clazz = clazz.getSuperclass()) != null);
                clazz = 4k.b( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 4k.class, 20794), 0L);
            }
            clazz = clazz3;
            while (true) {
                if ((classArray = clazz.getInterfaces()) != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        Method method = 4k.b(classArray[i], string, clazz2, n2, classArray2);
                        if (method == null) continue;
                        4k.g[n] = method;
                        return method;
                    }
                }
                if (clazz.getName().equals( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 4k.class, 11925))) break;
                if ((clazz = clazz.getSuperclass()) != null) continue;
                clazz = 4k.b( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 4k.class, 20795), 0L);
            }
            StringBuffer stringBuffer = new StringBuffer();
            stringBuffer.append( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 4k.class, 11926)).append(clazz3.getName()).append(' ').append(clazz2.getName()).append(' ').append(string).append('(');
            int n8 = 0;
            while (n8 < n2) {
                stringBuffer.append(classArray2[n8].getName());
                if (++n8 >= n2) continue;
                stringBuffer.append( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 4k.class, 11927));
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
            if (c == '\u00b5' || c == '\u00db' || c == 'd' || c == '\u00f3') {
                field = 4k.c(l, l2);
                Class<?> clazz = field.getDeclaringClass();
                String string2 = field.getName();
                Class<?> clazz2 = field.getType();
                methodHandle = c == '\u00b5' ? lookup.findGetter(clazz, string2, clazz2) : (c == '\u00db' ? lookup.findSetter(clazz, string2, clazz2) : (c == 'd' ? lookup.findStaticGetter(clazz, string2, clazz2) : lookup.findStaticSetter(clazz, string2, clazz2)));
            } else {
                method = 4k.d(l, l2);
                Class<?> clazz = method.getDeclaringClass();
                String string3 = method.getName();
                MethodType methodType2 = MethodType.methodType(method.getReturnType(), method.getParameterTypes());
                methodHandle = c == '\u00c9' ? lookup.findVirtual(clazz, string3, methodType2) : (c == 'j' ? lookup.findStatic(clazz, string3, methodType2) : lookup.findSpecial(clazz, string3, methodType2, clazz));
            }
            return MethodHandles.dropArguments(methodHandle, methodType.parameterCount() - 2, new Class[]{Long.TYPE, Long.TYPE});
        }
        catch (Exception exception) {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append(exception.getClass().getName()).append( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 4k.class, 11928)).append(field != null ? field.toString() : (method != null ? method.toString() : ( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 4k.class, 11929)))).append( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 4k.class, 11930)).append(exception.toString());
            throw new RuntimeException(stringBuilder.toString());
        }
    }

    private static Object a(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, MethodType methodType, Object[] objectArray) {
        int n = objectArray.length - 2;
        long l = (Long)objectArray[n];
        long l2 = (Long)objectArray[++n];
        MethodHandle methodHandle = 4k.a(lookup, mutableCallSite, string, methodType, l, l2);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(methodHandle, methodType));
        return methodHandle.asSpreader(Object[].class, objectArray.length).invoke(objectArray);
    }

    private static CallSite b(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        try {
            mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(cfr_ldc_1().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string, methodType), methodType));
        }
        catch (Exception exception) {
            throw new RuntimeException(( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 4k.class, 11931)) + ( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 4k.class, 11932)) + string + ( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 4k.class, 11933)) + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle cfr_ldc_0() {
        try {
            return MethodHandles.lookup().findStatic(4k.class, "a", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/Object;", null));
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
            return MethodHandles.lookup().findStatic(4k.class, "a", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;[Ljava/lang/Object;)Ljava/lang/Object;", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }
}

