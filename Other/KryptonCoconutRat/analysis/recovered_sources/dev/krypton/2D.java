/*
 * Decompiled with CFR 0.152.
 */
package dev.krypton;

import com.mojang.blaze3d.textures.FilterMode;
import com.mojang.blaze3d.textures.TextureFormat;
import dev.krypton.0Z;
import dev.krypton.14;
import dev.krypton.1S;
import dev.krypton.2l;
import dev.krypton.3C;
import dev.krypton.9s;
import dev.krypton.Constants;
import dev.krypton.d;
import it.unimi.dsi.fastutil.ints.Int2ObjectOpenHashMap;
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
import org.lwjgl.stb.STBTTPackRange;
import org.lwjgl.stb.STBTTPackedchar;

/*
 * Illegal identifiers - consider using --renameillegalidents true
 * Uses jvm11+ dynamic constants - pseudocode provided - see https://www.benf.org/other/cfr/dynamic-constants.html
 */
public class 2D {
    private final int 2;
    public final 1S 5;
    private final int 4;
    private final float 0;
    private final float 1;
    private final Int2ObjectOpenHashMap 6;
    private static final long a;
    private static final String[] b;
    private static final String[] c;
    private static final Map d;
    private static final long[] e;
    private static final Integer[] f;
    private static final Map g;
    private static final Object[] h;
    private static final String[] i;
    private static transient /* synthetic */ String WuRFRkJIfi = "LW+1JyYu6mHVMTAY5UwneZMFiBc3gyeJo7/AqXBycJU=";

    /*
     * Loose catch block
     * Could not resolve type clashes
     */
    public 2D(long l, ByteBuffer byteBuffer, int n) {
        CallSite callSite;
        CallSite callSite2;
        STBTTPackedchar.Buffer[] bufferArray;
        String string;
        block35: {
            CallSite callSite3;
            block42: {
                CallSite callSite4;
                block33: {
                    CallSite callSite5;
                    long l2;
                    long l3;
                    block34: {
                        reference v6;
                        block31: {
                            block32: {
                                Object object;
                                block28: {
                                    int n2;
                                    block29: {
                                        block30: {
                                            long l4 = l = a ^ l;
                                            l3 = (l4 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 2D.class, 4582))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 2D.class, 4583));
                                            l2 = (l4 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 2D.class, 4584))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 2D.class, 4585));
                                            this.6 = new Int2ObjectOpenHashMap();
                                            string = 14.0();
                                            2D d2 = this;
                                            object = n;
                                            if (string != null) break block28;
                                            try {
                                                block39: {
                                                    d2.4 = object;
                                                    d2 = this;
                                                    n2 = n;
                                                    if (l >= ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 2D.class, 4586))) break block29;
                                                    if (n2 <= 2D.b("v", (int)( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 2D.class, 544)), (long)(( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 2D.class, 4587)) ^ l))) break block30;
                                                    break block39;
                                                    catch (RuntimeException runtimeException) {
                                                        throw 2D.a(runtimeException);
                                                    }
                                                }
                                                object = 2D.b("v", (int)( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 2D.class, 545)), (long)(( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 2D.class, 4588)) ^ l));
                                                break block28;
                                            }
                                            catch (RuntimeException runtimeException) {
                                                throw 2D.a(runtimeException);
                                            }
                                        }
                                        n2 =  /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 2D.class, 546);
                                    }
                                    object = 2D.b("v", (int)n2, (long)(( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 2D.class, 4589)) ^ l));
                                }
                                d2.2 = object;
                                callSite4 = 2D.c("\u00c9", (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 2D.class, 4590)), (long)l);
                                v6 = 2D.c("\u00c9", (Object)callSite4, (Object)byteBuffer, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 2D.class, 4591)), (long)l);
                                if (string != null) break block31;
                                try {
                                    block40: {
                                        if (v6 != false) break block32;
                                        break block40;
                                        catch (RuntimeException runtimeException) {
                                            throw 2D.a(runtimeException);
                                        }
                                    }
                                    throw new IllegalArgumentException((String)((Object)2D.a("p", (int)( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 2D.class, 547)), (long)(( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 2D.class, 4592)) ^ l))));
                                }
                                catch (RuntimeException runtimeException) {
                                    throw 2D.a(runtimeException);
                                }
                            }
                            v6 = 2D.c("\u00c0", (Object)this, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 2D.class, 4593)), (long)l) * 2D.c("\u00c0", (Object)this, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 2D.class, 4594)), (long)l);
                        }
                        callSite5 = 2D.c("\u00c9", (int)v6, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 2D.class, 4595)), (long)l);
                        STBTTPackedchar.Buffer[] bufferArray2 = new STBTTPackedchar.Buffer[2D.b("v", (int)( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 2D.class, 548)), (long)(( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 2D.class, 4596)) ^ l))];
                        bufferArray2[0] = 2D.c("\u00c9", (int)2D.b("v", (int)( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 2D.class, 549)), (long)(( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 2D.class, 4597)) ^ l)), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 2D.class, 4598)), (long)l);
                        bufferArray2[1] = 2D.c("\u00c9", (int)2D.b("v", (int)( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 2D.class, 550)), (long)(( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 2D.class, 4599)) ^ l)), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 2D.class, 4600)), (long)l);
                        bufferArray2[2] = 2D.c("\u00c9", (int)2D.b("v", (int)( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 2D.class, 551)), (long)(( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 2D.class, 4601)) ^ l)), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 2D.class, 4602)), (long)l);
                        bufferArray2[3] = 2D.c("\u00c9", (int)2D.b("v", (int)( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 2D.class, 552)), (long)(( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 2D.class, 4603)) ^ l)), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 2D.class, 4604)), (long)l);
                        bufferArray2[4] = 2D.c("\u00c9", (int)2D.b("v", (int)( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 2D.class, 553)), (long)(( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 2D.class, 4605)) ^ l)), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 2D.class, 4606)), (long)l);
                        bufferArray2[5] = 2D.c("\u00c9", (int)1, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 2D.class, 4607)), (long)l);
                        bufferArray2[2D.b("v", (int)( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 2D.class, 554)), (long)(( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 2D.class, 4608)) ^ l))] = 2D.c("\u00c9", (int)2D.b("v", (int)( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 2D.class, 555)), (long)(( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 2D.class, 4609)) ^ l)), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 2D.class, 4610)), (long)l);
                        bufferArray = bufferArray2;
                        CallSite callSite6 = 2D.c("\u00c9", (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 2D.class, 4611)), (long)l);
                        2D.c("\u00c9", (Object)callSite6, (Object)callSite5, (int)2D.c("\u00c0", (Object)this, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 2D.class, 4612)), (long)l), (int)2D.c("\u00c0", (Object)this, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 2D.class, 4613)), (long)l), (int)0, (int)1, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 2D.class, 4614)), (long)l);
                        2D.c("\u00c9", (Object)callSite6, (int)2, (int)2, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 2D.class, 4615)), (long)l);
                        callSite2 = 2D.c("\u00c9", (int)bufferArray.length, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 2D.class, 4616)), (long)l);
                        2D.c("\u00ca", (Object)callSite2, (Object)2D.c("\u00ca", (Object)2D.c("\u00c9", (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 2D.class, 4617)), (long)l), (float)n, (int)2D.b("v", (int)( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 2D.class, 556)), (long)(( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 2D.class, 4618)) ^ l)), null, (int)2D.b("v", (int)( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 2D.class, 557)), (long)(( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 2D.class, 4619)) ^ l)), (Object)bufferArray[0], (byte)2, (byte)2, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 2D.class, 4620)), (long)l), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 2D.class, 4621)), (long)l);
                        2D.c("\u00ca", (Object)callSite2, (Object)2D.c("\u00ca", (Object)2D.c("\u00c9", (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 2D.class, 4622)), (long)l), (float)n, (int)2D.b("v", (int)( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 2D.class, 558)), (long)(( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 2D.class, 4623)) ^ l)), null, (int)2D.b("v", (int)( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 2D.class, 559)), (long)(( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 2D.class, 4624)) ^ l)), (Object)bufferArray[1], (byte)2, (byte)2, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 2D.class, 4625)), (long)l), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 2D.class, 4626)), (long)l);
                        2D.c("\u00ca", (Object)callSite2, (Object)2D.c("\u00ca", (Object)2D.c("\u00c9", (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 2D.class, 4627)), (long)l), (float)n, (int)2D.b("v", (int)( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 2D.class, 560)), (long)(( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 2D.class, 4628)) ^ l)), null, (int)2D.b("v", (int)( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 2D.class, 561)), (long)(( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 2D.class, 4629)) ^ l)), (Object)bufferArray[2], (byte)2, (byte)2, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 2D.class, 4630)), (long)l), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 2D.class, 4631)), (long)l);
                        2D.c("\u00ca", (Object)callSite2, (Object)2D.c("\u00ca", (Object)2D.c("\u00c9", (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 2D.class, 4632)), (long)l), (float)n, (int)2D.b("v", (int)( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 2D.class, 562)), (long)(( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 2D.class, 4633)) ^ l)), null, (int)2D.b("v", (int)( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 2D.class, 563)), (long)(( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 2D.class, 4634)) ^ l)), (Object)bufferArray[3], (byte)2, (byte)2, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 2D.class, 4635)), (long)l), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 2D.class, 4636)), (long)l);
                        2D.c("\u00ca", (Object)callSite2, (Object)2D.c("\u00ca", (Object)2D.c("\u00c9", (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 2D.class, 4637)), (long)l), (float)n, (int)2D.b("v", (int)( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 2D.class, 564)), (long)(( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 2D.class, 4638)) ^ l)), null, (int)2D.b("v", (int)( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 2D.class, 565)), (long)(( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 2D.class, 4639)) ^ l)), (Object)bufferArray[4], (byte)2, (byte)2, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 2D.class, 4640)), (long)l), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 2D.class, 4641)), (long)l);
                        2D.c("\u00ca", (Object)callSite2, (Object)2D.c("\u00ca", (Object)2D.c("\u00c9", (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 2D.class, 4642)), (long)l), (float)n, (int)2D.b("v", (int)( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 2D.class, 566)), (long)(( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 2D.class, 4643)) ^ l)), null, (int)1, (Object)bufferArray[5], (byte)2, (byte)2, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 2D.class, 4644)), (long)l), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 2D.class, 4645)), (long)l);
                        2D.c("\u00ca", (Object)callSite2, (Object)2D.c("\u00ca", (Object)2D.c("\u00c9", (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 2D.class, 4646)), (long)l), (float)n, (int)2D.b("v", (int)( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 2D.class, 567)), (long)(( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 2D.class, 4647)) ^ l)), null, (int)2D.b("v", (int)( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 2D.class, 568)), (long)(( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 2D.class, 4648)) ^ l)), (Object)bufferArray[2D.b("v", (int)( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 2D.class, 569)), (long)(( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 2D.class, 4649)) ^ l))], (byte)2, (byte)2, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 2D.class, 4650)), (long)l), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 2D.class, 4651)), (long)l);
                        2D.c("\u00ca", (Object)callSite2, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 2D.class, 4652)), (long)l);
                        CallSite callSite7 = 2D.c("\u00c9", (Object)callSite6, (Object)byteBuffer, (int)0, (Object)callSite2, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 2D.class, 4653)), (long)l);
                        if (string != null) break block33;
                        try {
                            block41: {
                                2D.c("\u00c9", (Object)callSite6, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 2D.class, 4654)), (long)l);
                                if (l > ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 2D.class, 4655))) break block33;
                                if (callSite7 != false) break block34;
                                break block41;
                                catch (RuntimeException runtimeException) {
                                    throw 2D.a(runtimeException);
                                }
                            }
                            throw new IllegalArgumentException((String)((Object)2D.c("\u00ca", (Object)2D.c("\u00ca", (Object)2D.c("\u00ca", (Object)new StringBuilder(), (Object)2D.a("p", (int)( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 2D.class, 570)), (long)(( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 2D.class, 4656)) ^ l)), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 2D.class, 4657)), (long)l), (int)n, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 2D.class, 4658)), (long)l), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 2D.class, 4659)), (long)l)));
                        }
                        catch (RuntimeException runtimeException) {
                            throw 2D.a(runtimeException);
                        }
                    }
                    this.5 = new 1S((int)2D.c("\u00c0", (Object)this, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 2D.class, 4660)), (long)l), (int)2D.c("\u00c0", (Object)this, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 2D.class, 4661)), (long)l), (TextureFormat)2D.c("h", (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 2D.class, 4662)), (long)l), l2, (FilterMode)2D.c("h", (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 2D.class, 4663)), (long)l), (FilterMode)2D.c("h", (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 2D.class, 4664)), (long)l));
                    try {
                        Object[] objectArray = new Object[2];
                        objectArray[1] = l3;
                        objectArray[0] = callSite5;
                        2D.c("\u00ca", (Object)2D.c("\u00c0", (Object)this, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 2D.class, 4665)), (long)l), (Object)objectArray, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 2D.class, 4666)), (long)l);
                    }
                    catch (RuntimeException runtimeException) {
                        2D.c("\u00ca", (Object)2D.c("\u00c0", (Object)this, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 2D.class, 4667)), (long)l), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 2D.class, 4668)), (long)l);
                        throw runtimeException;
                    }
                }
                this.0 = (float)2D.c("\u00c9", (Object)callSite4, (float)n, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 2D.class, 4669)), (long)l);
                CallSite callSite8 = 2D.c("\u00c9", (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 2D.class, 4670)), (long)l);
                try {
                    callSite = 2D.c("\u00ca", (Object)callSite8, (int)1, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 2D.class, 4671)), (long)l);
                    if (l <= ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 2D.class, 4672))) {
                        2D.c("\u00c9", (Object)callSite4, (Object)callSite, null, null, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 2D.class, 4673)), (long)l);
                        if (string != null) break block35;
                        this.1 = (float)2D.c("\u00ca", (Object)callSite, (int)0, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 2D.class, 4674)), (long)l);
                    }
                    callSite3 = callSite8;
                }
                catch (Throwable throwable) {
                    block36: {
                        try {
                            if (string != null || callSite8 == null) break block36;
                        }
                        catch (RuntimeException runtimeException) {
                            throw 2D.a(runtimeException);
                        }
                        try {
                            2D.c("\u00ca", (Object)callSite8, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 2D.class, 4677)), (long)l);
                        }
                        catch (Throwable throwable2) {
                            2D.c("\u00ca", (Object)throwable, (Object)throwable2, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 2D.class, 4678)), (long)l);
                        }
                    }
                    throw throwable;
                }
                if (l > ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 2D.class, 4675))) break block42;
                if (callSite3 == null) break block35;
                callSite3 = callSite8;
            }
            2D.c("\u00ca", (Object)callSite3, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 2D.class, 4676)), (long)l);
        }
        int n3 = 0;
        while (n3 < bufferArray.length) {
            String string2;
            block37: {
                block38: {
                    callSite = bufferArray[n3];
                    CallSite callSite9 = 2D.c("\u00ca", (Object)((STBTTPackRange)2D.c("\u00ca", (Object)callSite2, (int)n3, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 2D.class, 4679)), (long)l)), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 2D.class, 4680)), (long)l);
                    block23: for (int i = 0; i < 2D.c("\u00ca", (Object)callSite, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 2D.class, 4681)), (long)l); ++i) {
                        block43: {
                            STBTTPackedchar sTBTTPackedchar = (STBTTPackedchar)2D.c("\u00ca", (Object)callSite, (int)i, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 2D.class, 4682)), (long)l);
                            do {
                                string2 = string;
                                float f = ( /* dynamic constant */ (float)Constants.cf("c", MethodHandles.lookup(), "cf", 2D.class, 49)) / (float)2D.c("\u00c0", (Object)this, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 2D.class, 4683)), (long)l);
                                float f2 = ( /* dynamic constant */ (float)Constants.cf("c", MethodHandles.lookup(), "cf", 2D.class, 50)) / (float)2D.c("\u00c0", (Object)this, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 2D.class, 4684)), (long)l);
                                if (( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 2D.class, 4685)) <= l) break block37;
                                2D.c("\u00ca", (Object)2D.c("\u00c0", (Object)this, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 2D.class, 4686)), (long)l), (int)(i + callSite9), (Object)new 3C((float)2D.c("\u00ca", (Object)sTBTTPackedchar, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 2D.class, 4687)), (long)l), (float)2D.c("\u00ca", (Object)sTBTTPackedchar, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 2D.class, 4688)), (long)l), (float)2D.c("\u00ca", (Object)sTBTTPackedchar, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 2D.class, 4689)), (long)l), (float)2D.c("\u00ca", (Object)sTBTTPackedchar, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 2D.class, 4690)), (long)l), (float)2D.c("\u00ca", (Object)sTBTTPackedchar, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 2D.class, 4691)), (long)l) * f, (float)2D.c("\u00ca", (Object)sTBTTPackedchar, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 2D.class, 4692)), (long)l) * f2, (float)2D.c("\u00ca", (Object)sTBTTPackedchar, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 2D.class, 4693)), (long)l) * f, (float)2D.c("\u00ca", (Object)sTBTTPackedchar, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 2D.class, 4694)), (long)l) * f2, (float)2D.c("\u00ca", (Object)sTBTTPackedchar, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 2D.class, 4695)), (long)l)), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 2D.class, 4696)), (long)l);
                                if (string2 != null) break block38;
                                if (string == null) continue block23;
                            } while (( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 2D.class, 4697)) < l);
                            break block43;
                            catch (RuntimeException runtimeException) {
                                throw 2D.a(runtimeException);
                            }
                        }
                        0Z.7(new String[2]);
                        break;
                    }
                    ++n3;
                }
                string2 = string;
            }
            if (string2 == null) continue;
        }
    }

    public double 4(Object[] objectArray) {
        int n = (Integer)objectArray[2];
        long l = (Long)objectArray[1];
        l = a ^ l;
        double d2 =  /* dynamic constant */ (double)Constants.cd("c", MethodHandles.lookup(), "cd", 2D.class, 212);
        int n2 = 0;
        String string = 14.0();
        while (n2 < n) {
            CallSite callSite = 2D.c("\u00ca", (String)objectArray[0], (int)n2, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 2D.class, 4698)), (long)l);
            String string2 = string;
            n2 += 2D.c("\u00c9", (int)callSite, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 2D.class, 4699)), (long)l);
            3C c = (3C)((Object)2D.c("\u00ca", (Object)2D.c("\u00c0", (Object)this, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 2D.class, 4700)), (long)l), (int)callSite, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 2D.class, 4701)), (long)l));
            if (l < ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 2D.class, 4702))) {
                block4: {
                    block5: {
                        try {
                            if (string2 != null) break block4;
                            if (c != null) break block5;
                        }
                        catch (RuntimeException runtimeException) {
                            throw 2D.a(runtimeException);
                        }
                        c = (3C)((Object)2D.c("\u00ca", (Object)2D.c("\u00c0", (Object)this, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 2D.class, 4703)), (long)l), (int)2D.b("v", (int)( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 2D.class, 571)), (long)(( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 2D.class, 4704)) ^ l)), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 2D.class, 4705)), (long)l));
                    }
                    d2 += (double)2D.c("\u00c0", (Object)c, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 2D.class, 4706)), (long)l);
                }
                string2 = string;
            }
            if (string2 == null) continue;
        }
        return d2;
    }

    public int 1(Object[] objectArray) {
        long l = (Long)objectArray[0];
        l = a ^ l;
        return (int)2D.c("\u00c0", (Object)this, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 2D.class, 4707)), (long)l);
    }

    public double 5(Object[] objectArray) {
        long l = (Long)objectArray[0];
        l = a ^ l;
        3C c = (3C)((Object)2D.c("\u00ca", (Object)2D.c("\u00c0", (Object)this, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 2D.class, 4708)), (long)l), (int)2D.b("v", (int)( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 2D.class, 572)), (long)(( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 2D.class, 4709)) ^ l)), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 2D.class, 4710)), (long)l));
        return (double)(2D.c("\u00c0", (Object)this, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 2D.class, 4711)), (long)l) * 2D.c("\u00c0", (Object)this, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 2D.class, 4712)), (long)l)) + (double)(2D.c("\u00c0", (Object)c, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 2D.class, 4713)), (long)l) + 2D.c("\u00c0", (Object)c, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 2D.class, 4714)), (long)l)) * ( /* dynamic constant */ (double)Constants.cd("c", MethodHandles.lookup(), "cd", 2D.class, 213));
    }

    /*
     * Unable to fully structure code
     * Could not resolve type clashes
     */
    public double 9(Object[] var1_1) {
        block21: {
            block22: {
                block16: {
                    var3_2 = (Long)var1_1[1];
                    var2_3 = (String)var1_1[0];
                    var5_4 = ((var3_2 = 2D.a ^ var3_2) ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 2D.class, 4715))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 2D.class, 4716));
                    var8_5 /* !! */  =  /* dynamic constant */ (double)Constants.cd("c", MethodHandles.lookup(), "cd", 2D.class, 214);
                    var10_6 /* !! */  =  /* dynamic constant */ (double)Constants.cd("c", MethodHandles.lookup(), "cd", 2D.class, 215);
                    var12_7 = 0;
                    var7_8 = 14.0();
                    while (true) {
                        block20: {
                            block18: {
                                block19: {
                                    block17: {
                                        try {
                                            v0 /* !! */  = var12_7;
lbl13:
                                            // 2 sources

                                            while (v0 /* !! */  < 2D.c("\u00ca", var2_3, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 2D.class, 4717)), (long)var3_2)) {
                                                v1 = 2D.c("\u00ca", var2_3, (int)var12_7, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 2D.class, 4718)), (long)var3_2);
                                                if (( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 2D.class, 4719)) <= var3_2 || ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 2D.class, 4720)) < var3_2 || var7_8 != null) break block16;
                                                break block17;
                                            }
                                            break;
                                        }
                                        catch (RuntimeException v2) {
                                            throw 2D.a(v2);
                                        }
                                    }
                                    var13_9 = v1;
                                    var12_7 += 2D.c("\u00c9", (int)var13_9, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 2D.class, 4721)), (long)var3_2);
                                    var14_10 = (3C)2D.c("\u00ca", (Object)2D.c("\u00c0", (Object)this, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 2D.class, 4722)), (long)var3_2), (int)var13_9, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 2D.class, 4723)), (long)var3_2);
                                    try {
                                        v3 = var14_10;
                                        if (var3_2 >= ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 2D.class, 4724)) || var7_8 != null) break block18;
                                        if (v3 != null) break block19;
                                    }
                                    catch (RuntimeException v4) {
                                        throw 2D.a(v4);
                                    }
                                    var14_10 = (3C)2D.c("\u00ca", (Object)2D.c("\u00c0", (Object)this, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 2D.class, 4725)), (long)var3_2), (int)2D.b("v", (int)( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 2D.class, 573)), (long)(( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 2D.class, 4726)) ^ var3_2)), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 2D.class, 4727)), (long)var3_2);
                                }
                                v3 = var14_10;
                            }
                            try {
                                v5 = 2D.c("\u00c0", (Object)v3, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 2D.class, 4728)), (long)var3_2);
                                v6 = var14_10;
                                if (var3_2 >= ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 2D.class, 4729)) || var7_8 != null) break block20;
                                cfr_temp_0 = v5 - 2D.c("\u00c0", (Object)v6, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 2D.class, 4730)), (long)var3_2);
                                v0 /* !! */  = cfr_temp_0 == 0 ? 0 : (cfr_temp_0 > 0 ? 1 : -1);
                                if (( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 2D.class, 4731)) <= var3_2) ** GOTO lbl13
                                if (v0 /* !! */  == 0) continue;
                            }
                            catch (RuntimeException v7) {
                                throw 2D.a(v7);
                            }
                            v5 = 2D.c("\u00c0", (Object)var14_10, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 2D.class, 4732)), (long)var3_2);
                            v6 = var14_10;
                        }
                        try {
                            if (v5 == 2D.c("\u00c0", (Object)v6, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 2D.class, 4733)), (long)var3_2)) {
                                continue;
                            }
                        }
                        catch (RuntimeException v8) {
                            throw 2D.a(v8);
                        }
                        v9 = var8_5 /* !! */ ;
                        if (( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 2D.class, 4734)) > var3_2) {
                            var8_5 /* !! */  = (double)2D.c("\u00c9", (double)v9, (double)((double)2D.c("\u00c0", (Object)var14_10, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 2D.class, 4735)), (long)var3_2)), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 2D.class, 4736)), (long)var3_2);
                            var10_6 /* !! */  = (double)2D.c("\u00c9", (double)var10_6 /* !! */ , (double)((double)2D.c("\u00c0", (Object)var14_10, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 2D.class, 4737)), (long)var3_2)), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 2D.class, 4738)), (long)var3_2);
                            if (var7_8 != null) break;
                            continue;
                        }
                        ** GOTO lbl64
                        break;
                    }
                    try {
                        v9 = var8_5 /* !! */ ;
lbl64:
                        // 2 sources

                        if (var7_8 != null) break block21;
                        v1 = 2D.c("\u00c9", (double)v9, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 2D.class, 4739)), (long)var3_2);
                    }
                    catch (RuntimeException v10) {
                        throw 2D.a(v10);
                    }
                }
                try {
                    if (v1 == false) break block22;
                    v9 = (double)(2D.c("\u00c0", (Object)this, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 2D.class, 4740)), (long)var3_2) * 2D.c("\u00c0", (Object)this, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 2D.class, 4741)), (long)var3_2)) + (var8_5 /* !! */  + var10_6 /* !! */ ) * ( /* dynamic constant */ (double)Constants.cd("c", MethodHandles.lookup(), "cd", 2D.class, 216));
                    break block21;
                }
                catch (RuntimeException v11) {
                    throw 2D.a(v11);
                }
            }
            v12 = new Object[1];
            v12[0] = var5_4;
            v9 = (double)2D.c("\u00ca", (Object)this, (Object)v12, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 2D.class, 4742)), (long)var3_2);
        }
        return v9;
    }

    public double 6(Object[] objectArray) {
        9s s = (9s)objectArray[0];
        2l l = (2l)objectArray[5];
        double d2 = (Double)objectArray[3];
        String string = (String)objectArray[2];
        long l2 = (Long)objectArray[1];
        double d3 = (Double)objectArray[6];
        double d4 = (Double)objectArray[4];
        long l3 = l2 = a ^ l2;
        long l4 = (l3 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 2D.class, 4743))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 2D.class, 4744));
        long l5 = (l3 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 2D.class, 4745))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 2D.class, 4746));
        long l6 = (l3 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 2D.class, 4747))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 2D.class, 4748));
        long l7 = (l3 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 2D.class, 4749))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 2D.class, 4750));
        long l8 = (l3 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 2D.class, 4751))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 2D.class, 4752));
        d4 += (double)(2D.c("\u00c0", (Object)this, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 2D.class, 4753)), (long)l2) * 2D.c("\u00c0", (Object)this, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 2D.class, 4754)), (long)l2)) * d3;
        String string2 = 14.0();
        CallSite callSite = 2D.c("\u00ca", string, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 2D.class, 4755)), (long)l2);
        Object[] objectArray2 = new Object[3];
        objectArray2[2] = (int)2D.c("\u00c9", (int)callSite, (int)2D.b("v", (int)( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 2D.class, 574)), (long)(( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 2D.class, 4757)) ^ l2)), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 2D.class, 4758)), (long)l2);
        objectArray2[1] = l8;
        objectArray2[0] = (int)2D.c("\u00c9", (int)callSite, (int)4, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 2D.class, 4756)), (long)l2);
        2D.c("\u00ca", (Object)s, (Object)objectArray2, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 2D.class, 4759)), (long)l2);
        String string3 = string2;
        int n = 0;
        while (n < callSite) {
            CallSite callSite2 = 2D.c("\u00ca", string, (int)n, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 2D.class, 4760)), (long)l2);
            String string4 = string3;
            n += 2D.c("\u00c9", (int)callSite2, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 2D.class, 4761)), (long)l2);
            3C c = (3C)((Object)2D.c("\u00ca", (Object)2D.c("\u00c0", (Object)this, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 2D.class, 4762)), (long)l2), (int)callSite2, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 2D.class, 4763)), (long)l2));
            if (( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 2D.class, 4764)) > l2) {
                block4: {
                    block5: {
                        try {
                            if (string4 != null) break block4;
                            if (c != null) break block5;
                        }
                        catch (RuntimeException runtimeException) {
                            throw 2D.a(runtimeException);
                        }
                        c = (3C)((Object)2D.c("\u00ca", (Object)2D.c("\u00c0", (Object)this, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 2D.class, 4765)), (long)l2), (int)2D.b("v", (int)( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 2D.class, 575)), (long)(( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 2D.class, 4766)) ^ l2)), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 2D.class, 4767)), (long)l2));
                    }
                    Object[] objectArray3 = new Object[3];
                    objectArray3[2] = l4;
                    objectArray3[1] = d4 + (double)2D.c("\u00c0", (Object)c, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 2D.class, 4769)), (long)l2) * d3;
                    objectArray3[0] = d2 + (double)2D.c("\u00c0", (Object)c, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 2D.class, 4768)), (long)l2) * d3;
                    Object[] objectArray4 = new Object[3];
                    objectArray4[2] = l4;
                    objectArray4[1] = (double)2D.c("\u00c0", (Object)c, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 2D.class, 4772)), (long)l2);
                    objectArray4[0] = (double)2D.c("\u00c0", (Object)c, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 2D.class, 4771)), (long)l2);
                    Object[] objectArray5 = new Object[2];
                    objectArray5[1] = l6;
                    objectArray5[0] = l;
                    Object[] objectArray6 = new Object[1];
                    objectArray6[0] = l5;
                    Object[] objectArray7 = new Object[3];
                    objectArray7[2] = l4;
                    objectArray7[1] = d4 + (double)2D.c("\u00c0", (Object)c, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 2D.class, 4777)), (long)l2) * d3;
                    objectArray7[0] = d2 + (double)2D.c("\u00c0", (Object)c, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 2D.class, 4776)), (long)l2) * d3;
                    Object[] objectArray8 = new Object[3];
                    objectArray8[2] = l4;
                    objectArray8[1] = (double)2D.c("\u00c0", (Object)c, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 2D.class, 4780)), (long)l2);
                    objectArray8[0] = (double)2D.c("\u00c0", (Object)c, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 2D.class, 4779)), (long)l2);
                    Object[] objectArray9 = new Object[2];
                    objectArray9[1] = l6;
                    objectArray9[0] = l;
                    Object[] objectArray10 = new Object[1];
                    objectArray10[0] = l5;
                    Object[] objectArray11 = new Object[3];
                    objectArray11[2] = l4;
                    objectArray11[1] = d4 + (double)2D.c("\u00c0", (Object)c, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 2D.class, 4785)), (long)l2) * d3;
                    objectArray11[0] = d2 + (double)2D.c("\u00c0", (Object)c, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 2D.class, 4784)), (long)l2) * d3;
                    Object[] objectArray12 = new Object[3];
                    objectArray12[2] = l4;
                    objectArray12[1] = (double)2D.c("\u00c0", (Object)c, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 2D.class, 4788)), (long)l2);
                    objectArray12[0] = (double)2D.c("\u00c0", (Object)c, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 2D.class, 4787)), (long)l2);
                    Object[] objectArray13 = new Object[2];
                    objectArray13[1] = l6;
                    objectArray13[0] = l;
                    Object[] objectArray14 = new Object[1];
                    objectArray14[0] = l5;
                    Object[] objectArray15 = new Object[3];
                    objectArray15[2] = l4;
                    objectArray15[1] = d4 + (double)2D.c("\u00c0", (Object)c, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 2D.class, 4793)), (long)l2) * d3;
                    objectArray15[0] = d2 + (double)2D.c("\u00c0", (Object)c, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 2D.class, 4792)), (long)l2) * d3;
                    Object[] objectArray16 = new Object[3];
                    objectArray16[2] = l4;
                    objectArray16[1] = (double)2D.c("\u00c0", (Object)c, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 2D.class, 4796)), (long)l2);
                    objectArray16[0] = (double)2D.c("\u00c0", (Object)c, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 2D.class, 4795)), (long)l2);
                    Object[] objectArray17 = new Object[2];
                    objectArray17[1] = l6;
                    objectArray17[0] = l;
                    Object[] objectArray18 = new Object[1];
                    objectArray18[0] = l5;
                    Object[] objectArray19 = new Object[5];
                    objectArray19[4] = (int)2D.c("\u00ca", (Object)2D.c("\u00ca", (Object)2D.c("\u00ca", (Object)2D.c("\u00ca", (Object)s, (Object)objectArray15, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 2D.class, 4794)), (long)l2), (Object)objectArray16, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 2D.class, 4797)), (long)l2), (Object)objectArray17, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 2D.class, 4798)), (long)l2), (Object)objectArray18, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 2D.class, 4799)), (long)l2);
                    objectArray19[3] = l7;
                    objectArray19[2] = (int)2D.c("\u00ca", (Object)2D.c("\u00ca", (Object)2D.c("\u00ca", (Object)2D.c("\u00ca", (Object)s, (Object)objectArray11, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 2D.class, 4786)), (long)l2), (Object)objectArray12, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 2D.class, 4789)), (long)l2), (Object)objectArray13, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 2D.class, 4790)), (long)l2), (Object)objectArray14, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 2D.class, 4791)), (long)l2);
                    objectArray19[1] = (int)2D.c("\u00ca", (Object)2D.c("\u00ca", (Object)2D.c("\u00ca", (Object)2D.c("\u00ca", (Object)s, (Object)objectArray7, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 2D.class, 4778)), (long)l2), (Object)objectArray8, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 2D.class, 4781)), (long)l2), (Object)objectArray9, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 2D.class, 4782)), (long)l2), (Object)objectArray10, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 2D.class, 4783)), (long)l2);
                    objectArray19[0] = (int)2D.c("\u00ca", (Object)2D.c("\u00ca", (Object)2D.c("\u00ca", (Object)2D.c("\u00ca", (Object)s, (Object)objectArray3, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 2D.class, 4770)), (long)l2), (Object)objectArray4, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 2D.class, 4773)), (long)l2), (Object)objectArray5, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 2D.class, 4774)), (long)l2), (Object)objectArray6, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 2D.class, 4775)), (long)l2);
                    2D.c("\u00ca", (Object)s, (Object)objectArray19, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 2D.class, 4800)), (long)l2);
                    d2 += (double)2D.c("\u00c0", (Object)c, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 2D.class, 4801)), (long)l2) * d3;
                }
                string4 = string3;
            }
            if (string4 == null) continue;
        }
        return d2;
    }

    /*
     * Unable to fully structure code
     */
    static {
        block14: {
            block13: {
                block12: {
                    2D.a = dev.krypton.d.a(2335340764477441764L, 5913552910032828490L, MethodHandles.lookup().lookupClass()).a(179935976615871L);
                    2D.h = new Object[113];
                    2D.i = new String[113];
                    2D.a();
                    2D.d = new HashMap<K, V>(13);
                    var11 = 2D.a ^ 138160295325822L;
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
                    var20_3 = new String[2];
                    var18_4 = 0;
                    var17_5 = ".\u00de\u001c\u00eb\u00de=\u00bdL\u008f;+)ojA#?\u00d4\u00a8\u00c1F\u0081\u001d(\u00fd\u009c\u001e\u00f0y\u0096\u00fb\u0015R\u0093\u00f3\u00a9\t\u0094\u00ecB&\u00a0\u00d7\u00d2\u0011\u001cB\u00ee0\u00c5\u00cdn \u0006\u00fdq\b\u00fa\u000e\u00ab\f\u00f9_\u0083g\b_\u0011\u0001\u000b\u0001A,jn*\u00c2\u00a9\u00df\u00e0\u0087)\u0081\u00dd\u0095\u00feI\u00bd\u008d\u0096\u00b5\u00d60\u00ac\u0018\u0014\u00f4";
                    var19_6 = ".\u00de\u001c\u00eb\u00de=\u00bdL\u008f;+)ojA#?\u00d4\u00a8\u00c1F\u0081\u001d(\u00fd\u009c\u001e\u00f0y\u0096\u00fb\u0015R\u0093\u00f3\u00a9\t\u0094\u00ecB&\u00a0\u00d7\u00d2\u0011\u001cB\u00ee0\u00c5\u00cdn \u0006\u00fdq\b\u00fa\u000e\u00ab\f\u00f9_\u0083g\b_\u0011\u0001\u000b\u0001A,jn*\u00c2\u00a9\u00df\u00e0\u0087)\u0081\u00dd\u0095\u00feI\u00bd\u008d\u0096\u00b5\u00d60\u00ac\u0018\u0014\u00f4".length();
                    var16_7 = 48;
                    var15_8 = -1;
lbl23:
                    // 2 sources

                    while (true) {
                        continue;
                        break;
                    }
lbl25:
                    // 1 sources

                    while (true) {
                        var20_3[var18_4++] = 2D.a(var21_9).intern();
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
                2D.b = var20_3;
                2D.c = new String[2];
                2D.g = new HashMap<K, V>(13);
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
                var6_12 = new long[27];
                var3_13 = 0;
                var4_14 = ";\u0098x\u00cc\u0094\u00da\u00fd\u0084\u00b98\u008e\u009fL\u00f1\u000f.~\t\u001f\u00a0<\u00ae\u001b\u00c2\u00e2\u00cc\u0094\u008f\u00c6\u0093)\u0090\u0013\u00da\u0004\u00cf`\u00c4\u00bb\u00c6\u0005\u009c.\u00b8\u00c64\"\u00f8>\u00f2/\u00c6\u00f9X\u00b0#Afw\u00cf\u00b7\u00ba1^\u00fe9Q\u00ebc\u0015\u00fboA\u0000WK\u0091\u0000U/\u0002\u00f6\u0084\u00f9\u0011\u00de\u00f9\u00e3\u008b\r\u00c6\u00dc\"\u001f\u00f1q@\u00bf\u009b-\u00b8\u009b{\u0016\u001a;2\u0088'\u00e7\u000b\u0018\u00ba\u00cc\u00e7n1\u009a\u0000\u00ac\u00c9b\u00ba\u00b5\r\u0007KL\u0093\u0000L\u008a\u000b1\u00be\u00f1\u00a5Yv\u00d5\u00ae$#\u0006\u0016\u00e8\u00c2[@\u00c3\u0014j\u00be\u00d0\u00cc\u00ac\u001e\u00a6$\u0005\u00f1aEXz|6\u007f7\u00f9\u00d6\u00ac\u001a\u00a0\u000b\u0098\u00f9y\u00b4\u009e\u00bd\u00dcrI\u001f\r\u00e3t\u009b\u00ea\u0081\u0085r\u00a9Cc-\u00dd\u00b7C";
                var5_15 = ";\u0098x\u00cc\u0094\u00da\u00fd\u0084\u00b98\u008e\u009fL\u00f1\u000f.~\t\u001f\u00a0<\u00ae\u001b\u00c2\u00e2\u00cc\u0094\u008f\u00c6\u0093)\u0090\u0013\u00da\u0004\u00cf`\u00c4\u00bb\u00c6\u0005\u009c.\u00b8\u00c64\"\u00f8>\u00f2/\u00c6\u00f9X\u00b0#Afw\u00cf\u00b7\u00ba1^\u00fe9Q\u00ebc\u0015\u00fboA\u0000WK\u0091\u0000U/\u0002\u00f6\u0084\u00f9\u0011\u00de\u00f9\u00e3\u008b\r\u00c6\u00dc\"\u001f\u00f1q@\u00bf\u009b-\u00b8\u009b{\u0016\u001a;2\u0088'\u00e7\u000b\u0018\u00ba\u00cc\u00e7n1\u009a\u0000\u00ac\u00c9b\u00ba\u00b5\r\u0007KL\u0093\u0000L\u008a\u000b1\u00be\u00f1\u00a5Yv\u00d5\u00ae$#\u0006\u0016\u00e8\u00c2[@\u00c3\u0014j\u00be\u00d0\u00cc\u00ac\u001e\u00a6$\u0005\u00f1aEXz|6\u007f7\u00f9\u00d6\u00ac\u001a\u00a0\u000b\u0098\u00f9y\u00b4\u009e\u00bd\u00dcrI\u001f\r\u00e3t\u009b\u00ea\u0081\u0085r\u00a9Cc-\u00dd\u00b7C".length();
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
lbl61:
                // 1 sources

                while (true) {
                    v7[v8] = v11;
                    if (var2_16 < var5_15) ** continue;
                    var4_14 = "\u00bfbO\u00d2\u00fc\b\u008e\u0091\u00e5\u009a\b\u001f\u00cc\f\\\u00e0";
                    var5_15 = "\u00bfbO\u00d2\u00fc\b\u008e\u0091\u00e5\u009a\b\u001f\u00cc\f\\\u00e0".length();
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
lbl74:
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
lbl87:
                // 1 sources

                ** continue;
            }
        }
        2D.e = var6_12;
        2D.f = new Integer[27];
    }

    private static RuntimeException a(RuntimeException runtimeException) {
        return runtimeException;
    }

    private static String a(byte[] byArray) {
        int n = 0;
        int n2 = byArray.length;
        char[] cArray = new char[n2];
        for (int i = 0; i < n2; ++i) {
            char c;
            int n3 = ( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 2D.class, 576)) & byArray[i];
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
        int n2 = n ^ (int)(l & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 2D.class, 4802))) ^ ( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 2D.class, 577));
        if (c[n2] == null) {
            Object[] objectArray;
            try {
                Long l2 = Thread.currentThread().threadId();
                objectArray = (Object[])d.get(l2);
                if (objectArray == null) {
                    objectArray = new Object[]{Cipher.getInstance( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 2D.class, 3892)), SecretKeyFactory.getInstance( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 2D.class, 3893)), new IvParameterSpec(new byte[8])};
                    d.put(l2, objectArray);
                }
            }
            catch (Exception exception) {
                throw new RuntimeException( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 2D.class, 3894), exception);
            }
            byte[] byArray = new byte[8];
            byArray[0] = (byte)(l >>> 56);
            for (int i = 1; i < 8; ++i) {
                byArray[i] = (byte)(l << i * 8 >>> 56);
            }
            DESKeySpec dESKeySpec = new DESKeySpec(byArray);
            SecretKey secretKey = ((SecretKeyFactory)objectArray[1]).generateSecret(dESKeySpec);
            ((Cipher)objectArray[0]).init(2, (Key)secretKey, (IvParameterSpec)objectArray[2]);
            byte[] byArray2 = b[n2].getBytes( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 2D.class, 3895));
            2D.c[n2] = 2D.a(((Cipher)objectArray[0]).doFinal(byArray2));
        }
        return c[n2];
    }

    private static Object a(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, Object[] objectArray) {
        int n = (Integer)objectArray[0];
        long l = (Long)objectArray[1];
        String string2 = 2D.a(n, l);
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
            throw new RuntimeException(( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 2D.class, 3896)) + ( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 2D.class, 3897)) + string + ( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 2D.class, 3898)) + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    private static int b(int n, long l) {
        int n2 = n ^ (int)(l & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 2D.class, 4803))) ^ ( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 2D.class, 578));
        if (f[n2] == null) {
            byte[] byArray;
            byte[] byArray2 = new byte[]{(byte)(l >>> 56), (byte)(l >>> 48), (byte)(l >>> 40), (byte)(l >>> 32), (byte)(l >>> 24), (byte)(l >>> 16), (byte)(l >>> 8), (byte)l};
            long l2 = e[n2];
            byte[] byArray3 = new byte[]{(byte)(l2 >>> 56), (byte)(l2 >>> 48), (byte)(l2 >>> 40), (byte)(l2 >>> 32), (byte)(l2 >>> 24), (byte)(l2 >>> 16), (byte)(l2 >>> 8), (byte)l2};
            Long l3 = Thread.currentThread().threadId();
            Object[] objectArray = (Object[])g.get(l3);
            try {
                if (objectArray == null) {
                    objectArray = new Object[]{Cipher.getInstance( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 2D.class, 3899)), SecretKeyFactory.getInstance( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 2D.class, 3900)), new IvParameterSpec(new byte[8])};
                    g.put(l3, objectArray);
                }
                DESKeySpec dESKeySpec = new DESKeySpec(byArray2);
                SecretKey secretKey = ((SecretKeyFactory)objectArray[1]).generateSecret(dESKeySpec);
                Cipher cipher = (Cipher)objectArray[0];
                cipher.init(2, (Key)secretKey, (IvParameterSpec)objectArray[2]);
                byArray = cipher.doFinal(byArray3);
            }
            catch (Exception exception) {
                throw new RuntimeException( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 2D.class, 3901), exception);
            }
            int n3 = (byArray[4] & ( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 2D.class, 579))) << 24 | (byArray[5] & ( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 2D.class, 580))) << 16 | (byArray[6] & ( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 2D.class, 581))) << 8 | byArray[7] & ( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 2D.class, 582));
            2D.f[n2] = n3;
        }
        return f[n2];
    }

    private static int b(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, Object[] objectArray) {
        int n = (Integer)objectArray[0];
        long l = (Long)objectArray[1];
        int n2 = 2D.b(n, l);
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
            throw new RuntimeException(( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 2D.class, 3902)) + ( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 2D.class, 3903)) + string + ( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 2D.class, 3904)) + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    private static int a(long l, long l2) {
        int n;
        int n2;
        int n3 = (int)((l ^= l2 << 48 | l2) >>> 46);
        if (i[n3] != null) {
            return n3;
        }
        Object object = h[n3];
        if (!(object instanceof String)) {
            return n3;
        }
        int n4 = 0;
        n4 = switch ((int)(l >>> 42 & 0x3FL)) {
            case 0 -> 47;
            case 1 -> 32;
            case 2 -> 41;
            case 3 -> 19;
            case 4 -> 63;
            case 5 -> 39;
            case 6 -> 0;
            case 7 -> 56;
            case 8 -> 57;
            case 9 -> 52;
            case 10 -> 35;
            case 11 -> 60;
            case 12 -> 50;
            case 13 -> 27;
            case 14 -> 30;
            case 15 -> 37;
            case 16 -> 58;
            case 17 -> 3;
            case 18 -> 28;
            case 19 -> 40;
            case 20 -> 38;
            case 21 -> 53;
            case 22 -> 44;
            case 23 -> 5;
            case 24 -> 13;
            case 25 -> 36;
            case 26 -> 51;
            case 27 -> 22;
            case 28 -> 9;
            case 29 -> 18;
            case 30 -> 42;
            case 31 -> 62;
            case 32 -> 10;
            case 33 -> 4;
            case 34 -> 25;
            case 35 -> 14;
            case 36 -> 45;
            case 37 -> 33;
            case 38 -> 7;
            case 39 -> 20;
            case 40 -> 6;
            case 41 -> 16;
            case 42 -> 11;
            case 43 -> 12;
            case 44 -> 26;
            case 45 -> 34;
            case 46 -> 49;
            case 47 -> 61;
            case 48 -> 29;
            case 49 -> 54;
            case 50 -> 48;
            case 51 -> 23;
            case 52 -> 59;
            case 53 -> 55;
            case 54 -> 8;
            case 55 -> 46;
            case 56 -> 31;
            case 57 -> 17;
            case 58 -> 43;
            case 59 -> 21;
            case 60 -> 1;
            case 61 -> 24;
            case 62 -> 2;
            default -> 15;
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
        2D.i[n3] = new String(cArray);
        return n3;
    }

    private static void a() {
        Object[] objectArray = h;
        h[0] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 2D.class, 3905);
        objectArray[1] = Double.TYPE;
        2D.i[1] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 2D.class, 3906);
        objectArray[2] = Boolean.TYPE;
        2D.i[2] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 2D.class, 3907);
        objectArray[3] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 2D.class, 3908);
        objectArray[4] = Float.TYPE;
        2D.i[4] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 2D.class, 3909);
        objectArray[5] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 2D.class, 3910);
        objectArray[6] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 2D.class, 3911);
        objectArray[7] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 2D.class, 3912);
        objectArray[8] = Integer.TYPE;
        2D.i[8] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 2D.class, 3913);
        objectArray[9] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 2D.class, 3914);
        objectArray[10] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 2D.class, 3915);
        objectArray[11] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 2D.class, 3916);
        objectArray[12] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 2D.class, 3917);
        objectArray[13] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 2D.class, 3918);
        objectArray[14] = Short.TYPE;
        2D.i[14] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 2D.class, 3919);
        objectArray[15] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 2D.class, 3920);
        objectArray[16] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 2D.class, 3921);
        objectArray[17] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 2D.class, 3922);
        objectArray[18] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 2D.class, 3923);
        objectArray[19] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 2D.class, 3924);
        objectArray[20] = Byte.TYPE;
        2D.i[20] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 2D.class, 3925);
        objectArray[21] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 2D.class, 3926);
        objectArray[22] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 2D.class, 3927);
        objectArray[23] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 2D.class, 3928);
        objectArray[24] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 2D.class, 3929);
        objectArray[25] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 2D.class, 3930);
        objectArray[26] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 2D.class, 3931);
        objectArray[27] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 2D.class, 3932);
        objectArray[28] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 2D.class, 3933);
        objectArray[29] = Void.TYPE;
        2D.i[29] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 2D.class, 3934);
        objectArray[30] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 2D.class, 3935);
        objectArray[31] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 2D.class, 3936);
        objectArray[32] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 2D.class, 3937);
        objectArray[33] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 2D.class, 3938);
        objectArray[34] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 2D.class, 3939);
        objectArray[35] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 2D.class, 3940);
        objectArray[36] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 2D.class, 3941);
        objectArray[37] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 2D.class, 3942);
        objectArray[38] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 2D.class, 3943);
        objectArray[39] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 2D.class, 3944);
        objectArray[40] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 2D.class, 3945);
        objectArray[41] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 2D.class, 3946);
        objectArray[42] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 2D.class, 3947);
        objectArray[43] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 2D.class, 3948);
        objectArray[44] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 2D.class, 3949);
        objectArray[45] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 2D.class, 3950);
        objectArray[46] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 2D.class, 3951);
        objectArray[47] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 2D.class, 3952);
        objectArray[48] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 2D.class, 3953);
        objectArray[49] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 2D.class, 3954);
        objectArray[50] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 2D.class, 3955);
        objectArray[51] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 2D.class, 3956);
        objectArray[52] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 2D.class, 3957);
        objectArray[53] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 2D.class, 3958);
        objectArray[54] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 2D.class, 3959);
        objectArray[55] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 2D.class, 3960);
        objectArray[56] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 2D.class, 3961);
        objectArray[57] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 2D.class, 3962);
        objectArray[58] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 2D.class, 3963);
        objectArray[59] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 2D.class, 3964);
        objectArray[60] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 2D.class, 3965);
        objectArray[61] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 2D.class, 3966);
        objectArray[62] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 2D.class, 3967);
        objectArray[63] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 2D.class, 3968);
        objectArray[64] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 2D.class, 3969);
        objectArray[65] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 2D.class, 3970);
        objectArray[66] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 2D.class, 3971);
        objectArray[67] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 2D.class, 3972);
        objectArray[68] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 2D.class, 3973);
        objectArray[69] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 2D.class, 3974);
        objectArray[70] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 2D.class, 3975);
        objectArray[71] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 2D.class, 3976);
        objectArray[72] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 2D.class, 3977);
        objectArray[73] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 2D.class, 3978);
        objectArray[74] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 2D.class, 3979);
        objectArray[75] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 2D.class, 3980);
        objectArray[76] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 2D.class, 3981);
        objectArray[77] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 2D.class, 3982);
        objectArray[78] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 2D.class, 3983);
        objectArray[79] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 2D.class, 3984);
        objectArray[80] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 2D.class, 3985);
        objectArray[81] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 2D.class, 3986);
        objectArray[82] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 2D.class, 3987);
        objectArray[83] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 2D.class, 3988);
        objectArray[84] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 2D.class, 3989);
        objectArray[85] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 2D.class, 3990);
        objectArray[86] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 2D.class, 3991);
        objectArray[87] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 2D.class, 3992);
        objectArray[88] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 2D.class, 3993);
        objectArray[89] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 2D.class, 3994);
        objectArray[90] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 2D.class, 3995);
        objectArray[91] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 2D.class, 3996);
        objectArray[92] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 2D.class, 3997);
        objectArray[93] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 2D.class, 3998);
        objectArray[94] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 2D.class, 3999);
        objectArray[95] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 2D.class, 4000);
        objectArray[96] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 2D.class, 4001);
        objectArray[97] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 2D.class, 4002);
        objectArray[98] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 2D.class, 4003);
        objectArray[99] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 2D.class, 4004);
        objectArray[100] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 2D.class, 4005);
        objectArray[101] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 2D.class, 4006);
        objectArray[102] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 2D.class, 4007);
        objectArray[103] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 2D.class, 4008);
        objectArray[104] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 2D.class, 4009);
        objectArray[105] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 2D.class, 4010);
        objectArray[106] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 2D.class, 4011);
        objectArray[107] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 2D.class, 4012);
        objectArray[108] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 2D.class, 4013);
        objectArray[109] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 2D.class, 4014);
        objectArray[110] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 2D.class, 4015);
        objectArray[111] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 2D.class, 4016);
        Object[] objectArray2 = objectArray;
        objectArray[112] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 2D.class, 4017);
    }

    private static Class b(long l, long l2) {
        Object object;
        Class<?> clazz;
        block2: {
            clazz = null;
            int n = 2D.a(l, l2);
            object = h[n];
            try {
                if (!(object instanceof String)) break block2;
                2D.h[n] = clazz = Class.forName(i[n]);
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
        Field field = 2D.a(clazz, string, clazz2);
        if (field != null) {
            return field;
        }
        Class<?>[] classArray = clazz.getInterfaces();
        if (classArray != null) {
            for (int i = 0; i < classArray.length; ++i) {
                field = 2D.b(classArray[i], string, clazz2);
                if (field == null) continue;
                return field;
            }
        }
        return null;
    }

    private static Field c(long l, long l2) {
        int n = 2D.a(l, l2);
        Object object = h[n];
        if (object instanceof String) {
            String string = i[n];
            int n2 = string.indexOf(8);
            Class clazz = 2D.b(Long.parseLong(string.substring(0, n2), 36), 0L);
            int n3 = string.indexOf(8, ++n2);
            String string2 = string.substring(n2, n3);
            Class clazz2 = 2D.b(Long.parseLong(string.substring(++n3), 36), 0L);
            Class clazz3 = clazz;
            while (true) {
                Field field;
                if ((field = 2D.a(clazz3, string2, clazz2)) != null) {
                    2D.h[n] = field;
                    return field;
                }
                Class<?>[] classArray = clazz3.getInterfaces();
                if (classArray != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        field = 2D.b(classArray[i], string2, clazz2);
                        if (field == null) continue;
                        2D.h[n] = field;
                        return field;
                    }
                }
                if (clazz3.getName().equals( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 2D.class, 4018))) break;
                if ((clazz3 = clazz3.getSuperclass()) != null) continue;
                clazz3 = 2D.b( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 2D.class, 4804), 0L);
            }
            StringBuffer stringBuffer = new StringBuffer();
            stringBuffer.append( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 2D.class, 4019)).append(clazz.getName()).append(' ').append(clazz2.getName()).append(' ').append(string2);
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
        Method method = 2D.a(clazz, string, clazz2, n, classArray);
        if (method != null) {
            return method;
        }
        Class<?>[] classArray2 = clazz.getInterfaces();
        if (classArray2 != null) {
            for (int i = 0; i < classArray2.length; ++i) {
                method = 2D.b(classArray2[i], string, clazz2, n, classArray);
                if (method == null) continue;
                return method;
            }
        }
        return null;
    }

    private static Method d(long l, long l2) {
        int n = 2D.a(l, l2);
        Object object = h[n];
        if (object instanceof String) {
            Class<?>[] classArray;
            Class clazz;
            Class clazz2;
            Class[] classArray2;
            int n2;
            String string;
            Class clazz3;
            block10: {
                String string2 = i[n];
                int n3 = string2.indexOf(8);
                clazz3 = 2D.b(Long.parseLong(string2.substring(0, n3), 36), 0L);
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
                    clazz2 = 2D.b(Long.parseLong(string2.substring(n6, n7), 36), 0L);
                    if (i < n2) {
                        classArray2[i] = clazz2;
                    }
                    n6 = n7 + 1;
                }
                clazz = clazz3;
                do {
                    if ((classArray = 2D.a(clazz, string, clazz2, n2, classArray2)) != null) {
                        2D.h[n] = classArray;
                        return classArray;
                    }
                    if (clazz.getName().equals( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 2D.class, 4020))) break block10;
                } while ((clazz = clazz.getSuperclass()) != null);
                clazz = 2D.b( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 2D.class, 4805), 0L);
            }
            clazz = clazz3;
            while (true) {
                if ((classArray = clazz.getInterfaces()) != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        Method method = 2D.b(classArray[i], string, clazz2, n2, classArray2);
                        if (method == null) continue;
                        2D.h[n] = method;
                        return method;
                    }
                }
                if (clazz.getName().equals( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 2D.class, 4021))) break;
                if ((clazz = clazz.getSuperclass()) != null) continue;
                clazz = 2D.b( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 2D.class, 4806), 0L);
            }
            StringBuffer stringBuffer = new StringBuffer();
            stringBuffer.append( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 2D.class, 4022)).append(clazz3.getName()).append(' ').append(clazz2.getName()).append(' ').append(string).append('(');
            int n8 = 0;
            while (n8 < n2) {
                stringBuffer.append(classArray2[n8].getName());
                if (++n8 >= n2) continue;
                stringBuffer.append( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 2D.class, 4023));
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
            if (c == '\u00c0' || c == 'x' || c == 'h' || c == '\u00f4') {
                field = 2D.c(l, l2);
                Class<?> clazz = field.getDeclaringClass();
                String string2 = field.getName();
                Class<?> clazz2 = field.getType();
                methodHandle = c == '\u00c0' ? lookup.findGetter(clazz, string2, clazz2) : (c == 'x' ? lookup.findSetter(clazz, string2, clazz2) : (c == 'h' ? lookup.findStaticGetter(clazz, string2, clazz2) : lookup.findStaticSetter(clazz, string2, clazz2)));
            } else {
                method = 2D.d(l, l2);
                Class<?> clazz = method.getDeclaringClass();
                String string3 = method.getName();
                MethodType methodType2 = MethodType.methodType(method.getReturnType(), method.getParameterTypes());
                methodHandle = c == '\u00ca' ? lookup.findVirtual(clazz, string3, methodType2) : (c == '\u00c9' ? lookup.findStatic(clazz, string3, methodType2) : lookup.findSpecial(clazz, string3, methodType2, clazz));
            }
            return MethodHandles.dropArguments(methodHandle, methodType.parameterCount() - 2, new Class[]{Long.TYPE, Long.TYPE});
        }
        catch (Exception exception) {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append(exception.getClass().getName()).append( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 2D.class, 4024)).append(field != null ? field.toString() : (method != null ? method.toString() : ( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 2D.class, 4025)))).append( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 2D.class, 4026)).append(exception.toString());
            throw new RuntimeException(stringBuilder.toString());
        }
    }

    private static Object a(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, MethodType methodType, Object[] objectArray) {
        int n = objectArray.length - 2;
        long l = (Long)objectArray[n];
        long l2 = (Long)objectArray[++n];
        MethodHandle methodHandle = 2D.a(lookup, mutableCallSite, string, methodType, l, l2);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(methodHandle, methodType));
        return methodHandle.asSpreader(Object[].class, objectArray.length).invoke(objectArray);
    }

    private static CallSite c(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        try {
            mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(cfr_ldc_2().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string, methodType), methodType));
        }
        catch (Exception exception) {
            throw new RuntimeException(( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 2D.class, 4027)) + ( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 2D.class, 4028)) + string + ( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 2D.class, 4029)) + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle cfr_ldc_0() {
        try {
            return MethodHandles.lookup().findStatic(2D.class, "a", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/Object;", null));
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
            return MethodHandles.lookup().findStatic(2D.class, "b", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)I", null));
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
            return MethodHandles.lookup().findStatic(2D.class, "a", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;[Ljava/lang/Object;)Ljava/lang/Object;", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }
}

