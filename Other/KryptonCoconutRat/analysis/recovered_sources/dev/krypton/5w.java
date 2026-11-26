/*
 * Decompiled with CFR 0.152.
 */
package dev.krypton;

import a.b804821ee8d998c32.a;
import dev.krypton.0U;
import dev.krypton.2Q;
import dev.krypton.2i;
import dev.krypton.3T;
import dev.krypton.49;
import dev.krypton.4C;
import dev.krypton.4a;
import dev.krypton.4e;
import dev.krypton.4j;
import dev.krypton.5R;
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
import net.minecraft.class_2583;
import net.minecraft.class_7472;
import net.minecraft.class_9449;

/*
 * Illegal identifiers - consider using --renameillegalidents true
 * Uses jvm11+ dynamic constants - pseudocode provided - see https://www.benf.org/other/cfr/dynamic-constants.html
 */
public class 5w
extends 5u {
    private 4e 6;
    private static final class_2583 0;
    private 49 5;
    private 49 2;
    private 4C 3;
    private 4j 9;
    private 4j 1;
    private boolean 8;
    private static final long b;
    private static final String[] c;
    private static final String[] d;
    private static final Map e;
    private static final long[] i;
    private static final Integer[] j;
    private static final Map k;
    private static final Object[] o;
    private static final String[] p;
    private static transient /* synthetic */ String JTvJzVyRtG = "LW+1JyYu6mHVMTAY5UwneZMFiBc3gyeJo7/AqXBycJU=";

    public 5w(long l) {
        long l2 = ((l = b ^ l) ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5w.class, 32513))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5w.class, 32514));
        super(l2);
    }

    @Override
    public native void 0(Object[] var1);

    /*
     * Unable to fully structure code
     */
    @3T
    public void 1(4a var1_1) {
        block25: {
            block23: {
                block24: {
                    block21: {
                        block22: {
                            block19: {
                                block20: {
                                    v0 = var2_2 = 5w.b ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5w.class, 32515));
                                    var4_3 = (v0 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5w.class, 32516))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5w.class, 32517));
                                    var6_4 = (v0 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5w.class, 32518))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5w.class, 32519));
                                    var8_5 = (v0 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5w.class, 32520))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5w.class, 32521));
                                    var10_6 = (v0 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5w.class, 32522))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5w.class, 32523));
                                    var12_7 = (v0 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5w.class, 32524))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5w.class, 32525));
                                    var14_8 = 0U.0();
                                    try {
                                        try {
                                            v1 = this;
                                            if (var14_8 != null) break block19;
                                            if (5w.e("\u00e7", (Object)5w.e("\u00e7", (Object)v1, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5w.class, 32526)), (long)var2_2), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5w.class, 32527)), (long)var2_2) != null) break block20;
                                        }
                                        catch (2Q v2) {
                                            throw 5w.a(v2);
                                        }
                                        return;
                                    }
                                    catch (2Q v3) {
                                        throw 5w.a(v3);
                                    }
                                }
                                v1 = this;
                            }
                            try {
                                try {
                                    if (var14_8 != null) break block21;
                                    v4 = new Object[2];
                                    v4[1] = 5w.e("\u00f5", (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5w.class, 32529)), (long)var2_2);
                                    v4[0] = var4_3;
                                    if (5w.e("\u00e2", (Object)5w.e("\u00e7", (Object)v1, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5w.class, 32528)), (long)var2_2), (Object)v4, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5w.class, 32530)), (long)var2_2) != false) break block22;
                                }
                                catch (2Q v5) {
                                    throw 5w.a(v5);
                                }
                                return;
                            }
                            catch (2Q v6) {
                                throw 5w.a(v6);
                            }
                        }
                        v1 = this;
                    }
                    try {
                        try {
                            try {
                                try {
                                    if (var14_8 != null) break block23;
                                    v7 = new Object[1];
                                    v7[0] = var10_6;
                                    v8 = new Object[2];
                                    v8[1] = var6_4;
                                    v8[0] = (int)5w.e("\u00e2", (Object)5w.e("\u00e7", (Object)v1, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5w.class, 32531)), (long)var2_2), (Object)v7, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5w.class, 32532)), (long)var2_2);
                                    if (5w.e("U", (Object)v8, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5w.class, 32533)), (long)var2_2) != false) {
                                    }
                                    ** GOTO lbl86
                                }
                                catch (2Q v9) {
                                    throw 5w.a(v9);
                                }
                                v10 = this;
                                if (var14_8 != null) break block24;
                            }
                            catch (2Q v11) {
                                throw 5w.a(v11);
                            }
                            if (5w.e("\u00e7", (Object)v10, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5w.class, 32534)), (long)var2_2) != false) break block25;
                        }
                        catch (2Q v12) {
                            throw 5w.a(v12);
                        }
                        5w.e("\u00ee", (Object)this, (boolean)5w.c("p", (int)( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 5w.class, 3664)), (long)(( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5w.class, 32535)) ^ var2_2)), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5w.class, 32536)), (long)var2_2);
                        v10 = this;
                    }
                    catch (2Q v13) {
                        throw 5w.a(v13);
                    }
                }
                try {
                    v14 = new Object[1];
                    v14[0] = var8_5;
                    v15 = new Object[1];
                    v15[0] = var8_5;
                    v16 = new Object[3];
                    v16[2] = var12_7;
                    v16[1] = 5w.e("\u00e2", (Object)5w.e("\u00e2", (Object)5w.e("\u00e7", (Object)this, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5w.class, 32540)), (long)var2_2), (Object)v15, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5w.class, 32541)), (long)var2_2), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5w.class, 32542)), (long)var2_2);
                    v16[0] = 5w.e("\u00e2", (Object)5w.e("\u00e2", (Object)5w.e("\u00e7", (Object)this, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5w.class, 32537)), (long)var2_2), (Object)v14, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5w.class, 32538)), (long)var2_2), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5w.class, 32539)), (long)var2_2);
                    5w.e("\u00e2", (Object)v10, (Object)v16, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5w.class, 32543)), (long)var2_2);
                    if (var14_8 == null) break block25;
lbl86:
                    // 2 sources

                    v1 = this;
                }
                catch (2Q v17) {
                    throw 5w.a(v17);
                }
            }
            5w.e("\u00ee", (Object)v1, (boolean)5w.c("p", (int)( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 5w.class, 3665)), (long)(( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5w.class, 32544)) ^ var2_2)), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5w.class, 32545)), (long)var2_2);
        }
    }

    /*
     * Unable to fully structure code
     * Could not resolve type clashes
     */
    @3T
    public void 0(2i var1_1) {
        block43: {
            block41: {
                block42: {
                    block40: {
                        block37: {
                            block39: {
                                block38: {
                                    block36: {
                                        block34: {
                                            block35: {
                                                v0 = var2_2 = 5w.b ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5w.class, 32546));
                                                var4_3 = (v0 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5w.class, 32547))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5w.class, 32548));
                                                var6_4 = (v0 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5w.class, 32549))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5w.class, 32550));
                                                var8_5 = (v0 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5w.class, 32551))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5w.class, 32552));
                                                var10_6 = 0U.0();
                                                try {
                                                    try {
                                                        v1 = this;
                                                        if (var10_6 != null) break block34;
                                                        if (5w.e("\u00e7", (Object)5w.e("\u00e7", (Object)v1, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5w.class, 32553)), (long)var2_2), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5w.class, 32554)), (long)var2_2) != null) break block35;
                                                    }
                                                    catch (2Q v2) {
                                                        throw 5w.a(v2);
                                                    }
                                                    return;
                                                }
                                                catch (2Q v3) {
                                                    throw 5w.a(v3);
                                                }
                                            }
                                            v1 = this;
                                        }
                                        try {
                                            v4 = new Object[2];
                                            v4[1] = 5w.e("\u00f5", (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5w.class, 32556)), (long)var2_2);
                                            v4[0] = var4_3;
                                            if (5w.e("\u00e2", (Object)5w.e("\u00e7", (Object)v1, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5w.class, 32555)), (long)var2_2), (Object)v4, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5w.class, 32557)), (long)var2_2) == false) {
                                                return;
                                            }
                                        }
                                        catch (2Q v5) {
                                            throw 5w.a(v5);
                                        }
                                        var14_7 = 5w.e("\u00e7", (Object)var1_1, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5w.class, 32558)), (long)var2_2);
                                        try {
                                            if (var10_6 != null) break block36;
                                            if (var14_7 instanceof class_7472) {
                                            }
                                            ** GOTO lbl43
                                        }
                                        catch (2Q v6) {
                                            throw 5w.a(v6);
                                        }
                                        var13_8 /* !! */  = (class_7472)var14_7;
                                        var11_9 = 5w.e("\u00e2", (Object)var13_8 /* !! */ , (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5w.class, 32559)), (long)var2_2);
                                        try {
                                            if (var10_6 == null) break block37;
lbl43:
                                            // 2 sources

                                            v7 = 5w.e("\u00e7", (Object)var1_1, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5w.class, 32560)), (long)var2_2);
                                            if (var10_6 != null) break block38;
                                        }
                                        catch (2Q v8) {
                                            throw 5w.a(v8);
                                        }
                                        var14_7 = v7;
                                    }
                                    try {
                                        if (!(var14_7 instanceof class_9449)) break block39;
                                        v7 = var14_7;
                                    }
                                    catch (2Q v9) {
                                        throw 5w.a(v9);
                                    }
                                }
                                var12_10 = (class_9449)v7;
                                var11_9 = 5w.e("\u00e2", (Object)var12_10, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5w.class, 32561)), (long)var2_2);
                                if (var10_6 == null) break block37;
                            }
                            return;
                        }
                        var13_8 /* !! */  = 5w.e("\u00e2", (Object)5w.e("\u00e2", (Object)var11_9, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5w.class, 32562)), (long)var2_2), (Object)5w.a("s", (int)( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 5w.class, 3666)), (long)(( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5w.class, 32563)) ^ var2_2)), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5w.class, 32564)), (long)var2_2);
                        v10 = new Object[2];
                        v10[1] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5w.class, 18908);
                        v10[0] = var6_4;
                        var14_7 = 5w.e("\u00e2", (Object)this, (Object)v10, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5w.class, 32565)), (long)var2_2);
                        try {
                            try {
                                v11 /* !! */  = var13_8 /* !! */ ;
                                if (var10_6 != null) break block40;
                                if (((class_7472)v11 /* !! */ ).length != 0) {
                                }
                                ** GOTO lbl90
                            }
                            catch (2Q v12) {
                                throw 5w.a(v12);
                            }
                            v11 /* !! */  = var13_8 /* !! */ ;
                        }
                        catch (2Q v13) {
                            throw 5w.a(v13);
                        }
                    }
                    try {
                        try {
                            if (var10_6 != null) break block41;
                            if (5w.e("\u00e2", (Object)v11 /* !! */ [0], (Object)var14_7, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5w.class, 32566)), (long)var2_2) != false) break block42;
                        }
                        catch (2Q v14) {
                            throw 5w.a(v14);
                        }
lbl90:
                        // 2 sources

                        return;
                    }
                    catch (2Q v15) {
                        throw 5w.a(v15);
                    }
                }
                try {
                    5w.e("\u00e2", (Object)var1_1, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5w.class, 32567)), (long)var2_2);
                    if (var10_6 != null) break block43;
                    v11 /* !! */  = var13_8 /* !! */ ;
                }
                catch (2Q v16) {
                    throw 5w.a(v16);
                }
            }
            try {
                if (((class_7472)v11 /* !! */ ).length < 3) {
                    5w.e("\u00e2", (Object)5w.e("\u00e7", (Object)5w.e("\u00e7", (Object)this, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5w.class, 32568)), (long)var2_2), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5w.class, 32569)), (long)var2_2), (Object)5w.e("\u00e2", (Object)5w.e("U", (Object)5w.a("s", (int)( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 5w.class, 3667)), (long)(( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5w.class, 32570)) ^ var2_2)), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5w.class, 32571)), (long)var2_2), (Object)5w.e("\u00e2", (Object)5w.e("\u00f5", (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5w.class, 32572)), (long)var2_2), (Object)5w.e("\u00f5", (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5w.class, 32573)), (long)var2_2), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5w.class, 32574)), (long)var2_2), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5w.class, 32575)), (long)var2_2), (boolean)false, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5w.class, 32576)), (long)var2_2);
                    return;
                }
            }
            catch (2Q v17) {
                throw 5w.a(v17);
            }
            v18 = new Object[3];
            v18[2] = var8_5;
            v18[1] = var13_8 /* !! */ [2];
            v18[0] = var13_8 /* !! */ [1];
            5w.e("\u00e2", (Object)this, (Object)v18, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5w.class, 32577)), (long)var2_2);
        }
    }

    private void 7A(Object[] objectArray) {
        block29: {
            5w w;
            long l;
            block30: {
                block31: {
                    String[] stringArray;
                    long l2;
                    String string;
                    String string2;
                    block24: {
                        Object[] objectArray2;
                        5R r2;
                        5R r3;
                        long l3;
                        long l4;
                        long l5;
                        long l6;
                        block25: {
                            long l7;
                            block26: {
                                Object object;
                                long l8;
                                long l9;
                                block21: {
                                    String string3;
                                    long l10;
                                    block22: {
                                        block23: {
                                            l = (Long)objectArray[2];
                                            string2 = (String)objectArray[0];
                                            string = (String)objectArray[1];
                                            long l11 = l = b ^ l;
                                            l7 = (l11 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5w.class, 32578))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5w.class, 32579));
                                            l9 = (l11 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5w.class, 32580))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5w.class, 32581));
                                            l2 = (l11 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5w.class, 32582))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5w.class, 32583));
                                            l6 = (l11 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5w.class, 32584))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5w.class, 32585));
                                            l5 = (l11 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5w.class, 32586))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5w.class, 32587));
                                            l8 = (l11 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5w.class, 32588))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5w.class, 32589));
                                            l4 = (l11 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5w.class, 32590))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5w.class, 32591));
                                            l3 = (l11 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5w.class, 32592))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5w.class, 32593));
                                            stringArray = 0U.0();
                                            try {
                                                try {
                                                    object = string2;
                                                    if (stringArray != null) break block21;
                                                    l10 =  /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5w.class, 32594);
                                                    if (l > ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5w.class, 32595))) break block22;
                                                    if (5w.e("\u00e2", (Object)object, (long)l10, (long)l) == false) break block23;
                                                }
                                                catch (2Q q) {
                                                    throw 5w.a(q);
                                                }
                                                return;
                                            }
                                            catch (2Q q) {
                                                throw 5w.a(q);
                                            }
                                        }
                                        string3 = string;
                                        l10 =  /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5w.class, 32596);
                                    }
                                    object = 5w.e("\u00e2", string3, (long)l10, (long)l);
                                }
                                string = object;
                                Object[] objectArray3 = new Object[1];
                                objectArray3[0] = l9;
                                Object[] objectArray4 = new Object[2];
                                objectArray4[1] = l8;
                                objectArray4[0] = 5R.class;
                                r3 = (5R)((Object)5w.e("\u00e2", (Object)5w.e("\u00e2", (Object)5w.e("\u00f5", (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5w.class, 32597)), (long)l), (Object)objectArray3, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5w.class, 32598)), (long)l), (Object)objectArray4, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5w.class, 32599)), (long)l));
                                try {
                                    try {
                                        if (5w.e("\u00e2", (Object)5w.e("\u00e7", (Object)this, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5w.class, 32600)), (long)l), (long)l2, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5w.class, 32601)), (long)l) == false) break block24;
                                        r2 = r3;
                                        objectArray2 = stringArray;
                                        if (l >= ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5w.class, 32602))) break block25;
                                        if (objectArray2 != null) break block26;
                                    }
                                    catch (2Q q) {
                                        throw 5w.a(q);
                                    }
                                    if (r2 == null) break block24;
                                }
                                catch (2Q q) {
                                    throw 5w.a(q);
                                }
                                r2 = r3;
                            }
                            Object[] objectArray5 = new Object[1];
                            objectArray2 = objectArray5;
                            objectArray5[0] = l7;
                        }
                        if (5w.e("\u00e2", (Object)r2, (Object)objectArray2, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5w.class, 32603)), (long)l) != false) {
                            CallSite callSite;
                            block28: {
                                double d2;
                                CallSite callSite2;
                                CallSite callSite3;
                                block27: {
                                    Object[] objectArray6 = new Object[2];
                                    objectArray6[1] = l6;
                                    objectArray6[0] = string;
                                    callSite3 = 5w.e("U", (Object)objectArray6, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5w.class, 32604)), (long)l);
                                    Object[] objectArray7 = new Object[1];
                                    objectArray7[0] = l4;
                                    Object[] objectArray8 = new Object[2];
                                    objectArray8[1] = l6;
                                    objectArray8[0] = 5w.e("\u00e2", (Object)r3, (Object)objectArray7, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5w.class, 32605)), (long)l);
                                    callSite2 = 5w.e("U", (Object)objectArray8, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5w.class, 32606)), (long)l);
                                    try {
                                        try {
                                            try {
                                                callSite = callSite3;
                                                d2 =  /* dynamic constant */ (double)Constants.cd("c", MethodHandles.lookup(), "cd", 5w.class, 2092);
                                                if (( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5w.class, 32607)) <= l || stringArray != null) break block27;
                                                if (!(callSite > d2)) break block24;
                                            }
                                            catch (2Q q) {
                                                throw 5w.a(q);
                                            }
                                            callSite = callSite2;
                                            if (stringArray != null) break block28;
                                        }
                                        catch (2Q q) {
                                            throw 5w.a(q);
                                        }
                                        d2 =  /* dynamic constant */ (double)Constants.cd("c", MethodHandles.lookup(), "cd", 5w.class, 2093);
                                    }
                                    catch (2Q q) {
                                        throw 5w.a(q);
                                    }
                                }
                                try {
                                    if (!(callSite > d2)) break block24;
                                    callSite = 5w.e("U", (double)( /* dynamic constant */ (double)Constants.cd("c", MethodHandles.lookup(), "cd", 5w.class, 2094)), (double)(callSite2 - callSite3), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5w.class, 32608)), (long)l);
                                }
                                catch (2Q q) {
                                    throw 5w.a(q);
                                }
                            }
                            CallSite callSite4 = callSite;
                            Object[] objectArray9 = new Object[2];
                            objectArray9[1] = l3;
                            objectArray9[0] = (double)callSite4;
                            Object[] objectArray10 = new Object[2];
                            objectArray10[1] = l5;
                            objectArray10[0] = 5w.e("\u00e2", (Object)this, (Object)objectArray9, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5w.class, 32609)), (long)l);
                            5w.e("\u00e2", (Object)r3, (Object)objectArray10, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5w.class, 32610)), (long)l);
                        }
                    }
                    CallSite callSite = 5w.e("\u00e2", (Object)5w.e("\u00e2", (Object)5w.e("\u00e2", (Object)5w.e("U", (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5w.class, 32611)), (long)l), (Object)5w.e("\u00e2", (Object)5w.e("U", (Object)5w.e("\u00e2", (Object)5w.e("\u00e2", (Object)5w.e("\u00e2", (Object)5w.e("\u00e2", (Object)new StringBuilder(), (Object)5w.a("s", (int)( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 5w.class, 3668)), (long)(( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5w.class, 32612)) ^ l)), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5w.class, 32613)), (long)l), (Object)string2, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5w.class, 32614)), (long)l), (Object)( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5w.class, 18909)), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5w.class, 32615)), (long)l), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5w.class, 32616)), (long)l), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5w.class, 32617)), (long)l), (Object)5w.e("\u00e2", (Object)5w.e("\u00f5", (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5w.class, 32618)), (long)l), (Object)5w.e("\u00f5", (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5w.class, 32619)), (long)l), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5w.class, 32620)), (long)l), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5w.class, 32621)), (long)l), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5w.class, 32622)), (long)l), (Object)5w.e("\u00e2", (Object)5w.e("U",  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5w.class, 18910), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5w.class, 32623)), (long)l), (Object)5w.e("\u00e2", (Object)5w.e("\u00f5", (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5w.class, 32624)), (long)l), (Object)5w.e("U", (int)5w.c("p", (int)( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 5w.class, 3669)), (long)(( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5w.class, 32625)) ^ l)), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5w.class, 32626)), (long)l), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5w.class, 32627)), (long)l), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5w.class, 32628)), (long)l), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5w.class, 32629)), (long)l), (Object)5w.e("\u00e2", (Object)5w.e("U", (Object)5w.e("\u00e2", (Object)5w.e("\u00e2", (Object)5w.e("\u00e2", (Object)new StringBuilder(), (Object)( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5w.class, 18911)), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5w.class, 32630)), (long)l), (Object)string, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5w.class, 32631)), (long)l), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5w.class, 32632)), (long)l), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5w.class, 32633)), (long)l), (Object)5w.e("\u00e2", (Object)5w.e("\u00f5", (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5w.class, 32634)), (long)l), (Object)5w.e("\u00f5", (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5w.class, 32635)), (long)l), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5w.class, 32636)), (long)l), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5w.class, 32637)), (long)l), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5w.class, 32638)), (long)l);
                    try {
                        try {
                            5w.e("\u00e2", (Object)5w.e("\u00e7", (Object)5w.e("\u00e7", (Object)this, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5w.class, 32639)), (long)l), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5w.class, 32640)), (long)l), (Object)callSite, (boolean)false, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5w.class, 32641)), (long)l);
                            if (stringArray != null) break block29;
                            w = this;
                            if (( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5w.class, 32642)) <= l) break block30;
                            if (5w.e("\u00e2", (Object)5w.e("\u00e7", (Object)w, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5w.class, 32643)), (long)l), (long)l2, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5w.class, 32644)), (long)l) == false) break block31;
                        }
                        catch (2Q q) {
                            throw 5w.a(q);
                        }
                        5w.e("\u00e2", (Object)5w.e("\u00e7", (Object)5w.e("\u00e7", (Object)this, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5w.class, 32645)), (long)l), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5w.class, 32646)), (long)l), (Object)callSite, (boolean)true, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5w.class, 32647)), (long)l);
                    }
                    catch (2Q q) {
                        throw 5w.a(q);
                    }
                }
                w = this;
            }
            5w.e("\u00e2", (Object)5w.e("\u00e2", (Object)5w.e("\u00e7", (Object)w, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5w.class, 32648)), (long)l), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5w.class, 32649)), (long)l), (Object)5w.e("U", (Object)5w.e("\u00f5", (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5w.class, 32650)), (long)l), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5w.class, 32651)), (long)l), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5w.class, 32652)), (long)l);
        }
    }

    /*
     * Unable to fully structure code
     */
    private String 6(Object[] var1_1) {
        block42: {
            block40: {
                block41: {
                    block35: {
                        block36: {
                            block39: {
                                block37: {
                                    block38: {
                                        block30: {
                                            block31: {
                                                block34: {
                                                    block32: {
                                                        block33: {
                                                            block25: {
                                                                block26: {
                                                                    block29: {
                                                                        block27: {
                                                                            block28: {
                                                                                block20: {
                                                                                    block21: {
                                                                                        block24: {
                                                                                            block22: {
                                                                                                block23: {
                                                                                                    var2_2 = (Double)var1_1[0];
                                                                                                    var4_3 = (Long)var1_1[1];
                                                                                                    var4_3 = 5w.b ^ var4_3;
                                                                                                    var6_4 = 0U.0();
                                                                                                    try {
                                                                                                        v0 = var2_2;
                                                                                                        v1 =  /* dynamic constant */ (double)Constants.cd("c", MethodHandles.lookup(), "cd", 5w.class, 2095);
                                                                                                        if (var6_4 != null) break block20;
                                                                                                        if (!(v0 >= v1)) break block21;
                                                                                                    }
                                                                                                    catch (2Q v2) {
                                                                                                        throw 5w.a(v2);
                                                                                                    }
                                                                                                    var7_5 = var2_2 / ( /* dynamic constant */ (double)Constants.cd("c", MethodHandles.lookup(), "cd", 5w.class, 2096));
                                                                                                    try {
                                                                                                        cfr_temp_0 = var7_5 - (double)((long)var7_5);
                                                                                                        v3 = cfr_temp_0 == 0.0 ? 0 : (cfr_temp_0 > 0.0 ? 1 : -1);
                                                                                                        if (var4_3 > ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5w.class, 32653))) break block22;
                                                                                                        if (v3 != false) break block23;
                                                                                                        v4 = 5w.e("U", (Object)5w.a("s", (int)( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 5w.class, 3670)), (long)(( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5w.class, 32654)) ^ var4_3)), (Object)new Object[]{5w.e("U", (long)((long)var7_5), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5w.class, 32655)), (long)var4_3)}, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5w.class, 32656)), (long)var4_3);
                                                                                                        break block24;
                                                                                                    }
                                                                                                    catch (2Q v5) {
                                                                                                        throw 5w.a(v5);
                                                                                                    }
                                                                                                }
                                                                                                v3 =  /* dynamic constant */ (double)(double)Constants.ci("c", MethodHandles.lookup(), "ci", 5w.class, 3671);
                                                                                            }
                                                                                            v4 = 5w.e("U", (Object)5w.a("s", (int)v3, (long)(( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5w.class, 32657)) ^ var4_3)), (Object)new Object[]{5w.e("U", (double)var7_5, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5w.class, 32658)), (long)var4_3)}, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5w.class, 32659)), (long)var4_3);
                                                                                        }
                                                                                        return v4;
                                                                                    }
                                                                                    v0 = var2_2;
                                                                                    v1 =  /* dynamic constant */ (double)Constants.cd("c", MethodHandles.lookup(), "cd", 5w.class, 2097);
                                                                                }
                                                                                try {
                                                                                    v6 = var6_4;
                                                                                    if (( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5w.class, 32660)) >= var4_3) {
                                                                                        if (v6 != null) break block25;
                                                                                        if (!(v0 >= v1)) break block26;
                                                                                    }
                                                                                    ** GOTO lbl65
                                                                                }
                                                                                catch (2Q v7) {
                                                                                    throw 5w.a(v7);
                                                                                }
                                                                                var7_6 = var2_2 / ( /* dynamic constant */ (double)Constants.cd("c", MethodHandles.lookup(), "cd", 5w.class, 2098));
                                                                                try {
                                                                                    cfr_temp_1 = var7_6 - (double)((long)var7_6);
                                                                                    v8 = cfr_temp_1 == 0.0 ? 0 : (cfr_temp_1 > 0.0 ? 1 : -1);
                                                                                    if (var4_3 >= ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5w.class, 32661))) break block27;
                                                                                    if (v8 != false) break block28;
                                                                                    v9 = 5w.e("U", (Object)5w.a("s", (int)( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 5w.class, 3672)), (long)(( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5w.class, 32662)) ^ var4_3)), (Object)new Object[]{5w.e("U", (long)((long)var7_6), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5w.class, 32663)), (long)var4_3)}, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5w.class, 32664)), (long)var4_3);
                                                                                    break block29;
                                                                                }
                                                                                catch (2Q v10) {
                                                                                    throw 5w.a(v10);
                                                                                }
                                                                            }
                                                                            v8 =  /* dynamic constant */ (double)(double)Constants.ci("c", MethodHandles.lookup(), "ci", 5w.class, 3673);
                                                                        }
                                                                        v9 = 5w.e("U", (Object)5w.a("s", (int)v8, (long)(( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5w.class, 32665)) ^ var4_3)), (Object)new Object[]{5w.e("U", (double)var7_6, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5w.class, 32666)), (long)var4_3)}, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5w.class, 32667)), (long)var4_3);
                                                                    }
                                                                    return v9;
                                                                }
                                                                v0 = var2_2;
                                                                v1 =  /* dynamic constant */ (double)Constants.cd("c", MethodHandles.lookup(), "cd", 5w.class, 2099);
                                                            }
                                                            try {
                                                                v6 = var6_4;
lbl65:
                                                                // 2 sources

                                                                if (var4_3 <= ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5w.class, 32668))) {
                                                                    if (v6 != null) break block30;
                                                                    if (!(v0 >= v1)) break block31;
                                                                }
                                                                ** GOTO lbl94
                                                            }
                                                            catch (2Q v11) {
                                                                throw 5w.a(v11);
                                                            }
                                                            var7_7 = var2_2 / ( /* dynamic constant */ (double)Constants.cd("c", MethodHandles.lookup(), "cd", 5w.class, 2100));
                                                            try {
                                                                cfr_temp_2 = var7_7 - (double)((long)var7_7);
                                                                v12 = cfr_temp_2 == 0.0 ? 0 : (cfr_temp_2 > 0.0 ? 1 : -1);
                                                                if (( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5w.class, 32669)) <= var4_3) break block32;
                                                                if (v12 != false) break block33;
                                                                v13 = 5w.e("U", (Object)5w.a("s", (int)( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 5w.class, 3674)), (long)(( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5w.class, 32670)) ^ var4_3)), (Object)new Object[]{5w.e("U", (long)((long)var7_7), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5w.class, 32671)), (long)var4_3)}, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5w.class, 32672)), (long)var4_3);
                                                                break block34;
                                                            }
                                                            catch (2Q v14) {
                                                                throw 5w.a(v14);
                                                            }
                                                        }
                                                        v12 =  /* dynamic constant */ (double)(double)Constants.ci("c", MethodHandles.lookup(), "ci", 5w.class, 3675);
                                                    }
                                                    v13 = 5w.e("U", (Object)5w.a("s", (int)v12, (long)(( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5w.class, 32673)) ^ var4_3)), (Object)new Object[]{5w.e("U", (double)var7_7, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5w.class, 32674)), (long)var4_3)}, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5w.class, 32675)), (long)var4_3);
                                                }
                                                return v13;
                                            }
                                            v0 = var2_2;
                                            v1 =  /* dynamic constant */ (double)Constants.cd("c", MethodHandles.lookup(), "cd", 5w.class, 2101);
                                        }
                                        try {
                                            v6 = var6_4;
lbl94:
                                            // 2 sources

                                            if (v6 != null) break block35;
                                            if (!(v0 >= v1)) break block36;
                                        }
                                        catch (2Q v15) {
                                            throw 5w.a(v15);
                                        }
                                        var7_8 = var2_2 / ( /* dynamic constant */ (double)Constants.cd("c", MethodHandles.lookup(), "cd", 5w.class, 2102));
                                        try {
                                            cfr_temp_3 = var7_8 - (double)((long)var7_8);
                                            v16 = cfr_temp_3 == 0.0 ? 0 : (cfr_temp_3 > 0.0 ? 1 : -1);
                                            if (( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5w.class, 32676)) < var4_3) break block37;
                                            if (v16 != false) break block38;
                                            v17 = 5w.e("U", (Object)5w.a("s", (int)( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 5w.class, 3676)), (long)(( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5w.class, 32677)) ^ var4_3)), (Object)new Object[]{5w.e("U", (long)((long)var7_8), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5w.class, 32678)), (long)var4_3)}, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5w.class, 32679)), (long)var4_3);
                                            break block39;
                                        }
                                        catch (2Q v18) {
                                            throw 5w.a(v18);
                                        }
                                    }
                                    v16 =  /* dynamic constant */ (double)(double)Constants.ci("c", MethodHandles.lookup(), "ci", 5w.class, 3677);
                                }
                                v17 = 5w.e("U", (Object)5w.a("s", (int)v16, (long)(( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5w.class, 32680)) ^ var4_3)), (Object)new Object[]{5w.e("U", (double)var7_8, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5w.class, 32681)), (long)var4_3)}, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5w.class, 32682)), (long)var4_3);
                            }
                            return v17;
                        }
                        v0 = var2_2;
                        v1 = (long)var2_2;
                    }
                    try {
                        cfr_temp_4 = v0 - v1;
                        v19 = cfr_temp_4 == 0.0 ? 0 : (cfr_temp_4 > 0.0 ? 1 : -1);
                        if (var4_3 > ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5w.class, 32683))) break block40;
                        if (v19 != false) break block41;
                        v20 = 5w.e("U", (Object)5w.a("s", (int)( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 5w.class, 3678)), (long)(( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5w.class, 32684)) ^ var4_3)), (Object)new Object[]{5w.e("U", (long)((long)var2_2), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5w.class, 32685)), (long)var4_3)}, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5w.class, 32686)), (long)var4_3);
                        break block42;
                    }
                    catch (2Q v21) {
                        throw 5w.a(v21);
                    }
                }
                v19 =  /* dynamic constant */ (double)(double)Constants.ci("c", MethodHandles.lookup(), "ci", 5w.class, 3679);
            }
            v20 = 5w.e("U", (Object)5w.a("s", (int)v19, (long)(( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5w.class, 32687)) ^ var4_3)), (Object)new Object[]{5w.e("U", (double)var2_2, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5w.class, 32688)), (long)var4_3)}, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5w.class, 32689)), (long)var4_3);
        }
        return v20;
    }

    private Boolean 6(long l) {
        long l2 = ((l = b ^ l) ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5w.class, 32690))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5w.class, 32691));
        Object[] objectArray = new Object[2];
        objectArray[1] = 5w.e("\u00f5", (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5w.class, 32693)), (long)l);
        objectArray[0] = l2;
        return 5w.e("U", (boolean)5w.e("\u00e2", (Object)5w.e("\u00e7", (Object)this, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5w.class, 32692)), (long)l), (Object)objectArray, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5w.class, 32694)), (long)l), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5w.class, 32695)), (long)l);
    }

    /*
     * Unable to fully structure code
     */
    static {
        block21: {
            block20: {
                block19: {
                    block18: {
                        a.init(5w.class, 106);
                        5w.b = dev.krypton.d.a(8892773921612879988L, -2508360900806893954L, MethodHandles.lookup().lookupClass()).a(54746969586650L);
                        var20 = 5w.b ^ 139551250612670L;
                        5w.o = new Object[129];
                        5w.p = new String[129];
                        5w.b();
                        5w.e = new HashMap<K, V>(13);
                        var11_1 = Cipher.getInstance("DES/CBC/PKCS5Padding");
                        v0 = SecretKeyFactory.getInstance("DES");
                        v1 = new byte[8];
                        v2 = v1;
                        v1[0] = (byte)(var20 >>> 56);
                        for (var12_2 = 1; var12_2 < 8; ++var12_2) {
                            v2 = v2;
                            v2[var12_2] = (byte)(var20 << var12_2 * 8 >>> 56);
                        }
                        var11_1.init(2, (Key)v0.generateSecret(new DESKeySpec(v2)), new IvParameterSpec(new byte[8]));
                        var18_3 = new String[13];
                        var16_4 = 0;
                        var15_5 = "\u00f8\u00af\u001e\u008eM\u00be\u00c0\u008f\u0013ye\u000bU\u00ab<\u0094\u00102`\u0000\u00a9\u00a5*\u00a8\u0085\u00e3=\u00ce\u00fe,\u00af\u00c9B0\u001a\u00b3v^:\u00dc\u00d7\u000bD\u00ad\u009c\u00bc\u00b7\u00f4\"\u00b5\u00c0\u00a7\u0082\u00c6\u00a3\r\u00a5\b\u0014N\u001d8\u00c0s\u0000\u00fd\u0088v\u0098m\u0007r9\u00c7\u00df\u00b4\u0084\u00f3+\u0085\u0081\u00dd\u0010q%m\u00e5\u00d0b\u009c\u0006\u00e4\u0093A\u009f\u00dfD\u00bc\u009e\u0010r\u00f9D\u00e3\u00bfh\u00a9->6\u00e6o\u00b5(\u0088E\u0010sD\u00ec\u00c9\u00ec\u000f\u00e1\u0013\u00ef\u0090Y\u00a3\u0011b\u000b\u0003 !\u0017\u00c4^\u00cd\u00d0ii\u00ed\u00ab\u00d8\u00a4a\u0098~t\u001d\u00b0@\u0017\u0087t\u00950c\u00d2l\u0096\u00834\u0000\u008b\u0010\u000bv\u0000\u00d7\u00b7\u00d9\u00a0\u00d9\u00f6\\\u009e&,/h(\u0010\u00ee4<\u00c1\u00d9\u00da\u00a8og\u001e\u00fb=\u00a4\u0080\u0082\u00c1\u0010e\u008a\u0004\u0090\u009c\u00f9B\u00c10\u0088L\u000b\u0089\u00c7\r\u0000\u0018\u00c1A$E\u00acr\u00b8U\u001cG\u0019\u00f8\u00ae\u00a3\u0014's\u00a8\u00eb\u0089\f\u00df\u00d1M";
                        var17_6 = "\u00f8\u00af\u001e\u008eM\u00be\u00c0\u008f\u0013ye\u000bU\u00ab<\u0094\u00102`\u0000\u00a9\u00a5*\u00a8\u0085\u00e3=\u00ce\u00fe,\u00af\u00c9B0\u001a\u00b3v^:\u00dc\u00d7\u000bD\u00ad\u009c\u00bc\u00b7\u00f4\"\u00b5\u00c0\u00a7\u0082\u00c6\u00a3\r\u00a5\b\u0014N\u001d8\u00c0s\u0000\u00fd\u0088v\u0098m\u0007r9\u00c7\u00df\u00b4\u0084\u00f3+\u0085\u0081\u00dd\u0010q%m\u00e5\u00d0b\u009c\u0006\u00e4\u0093A\u009f\u00dfD\u00bc\u009e\u0010r\u00f9D\u00e3\u00bfh\u00a9->6\u00e6o\u00b5(\u0088E\u0010sD\u00ec\u00c9\u00ec\u000f\u00e1\u0013\u00ef\u0090Y\u00a3\u0011b\u000b\u0003 !\u0017\u00c4^\u00cd\u00d0ii\u00ed\u00ab\u00d8\u00a4a\u0098~t\u001d\u00b0@\u0017\u0087t\u00950c\u00d2l\u0096\u00834\u0000\u008b\u0010\u000bv\u0000\u00d7\u00b7\u00d9\u00a0\u00d9\u00f6\\\u009e&,/h(\u0010\u00ee4<\u00c1\u00d9\u00da\u00a8og\u001e\u00fb=\u00a4\u0080\u0082\u00c1\u0010e\u008a\u0004\u0090\u009c\u00f9B\u00c10\u0088L\u000b\u0089\u00c7\r\u0000\u0018\u00c1A$E\u00acr\u00b8U\u001cG\u0019\u00f8\u00ae\u00a3\u0014's\u00a8\u00eb\u0089\f\u00df\u00d1M".length();
                        var14_7 = 16;
                        var13_8 = -1;
lbl24:
                        // 2 sources

                        while (true) {
                            v3 = ++var13_8;
                            v4 = var15_5.substring(v3, v3 + var14_7);
                            v5 = -1;
                            break block18;
                            break;
                        }
lbl29:
                        // 1 sources

                        while (true) {
                            var18_3[var16_4++] = 5w.a(var19_9).intern();
                            if ((var13_8 += var14_7) < var17_6) {
                                var14_7 = var15_5.charAt(var13_8);
                                ** continue;
                            }
                            var15_5 = "\u00cd\u00b9\u00e6\u00ac\u00b9e\u00a8\u007fwf;\u0098\u0011MM2\u0010G\u0088J\u00e3\u0001\u0005S\u009bZ#\u0002|\u00d3\u00e8\u001d\u008c";
                            var17_6 = "\u00cd\u00b9\u00e6\u00ac\u00b9e\u00a8\u007fwf;\u0098\u0011MM2\u0010G\u0088J\u00e3\u0001\u0005S\u009bZ#\u0002|\u00d3\u00e8\u001d\u008c".length();
                            var14_7 = 16;
                            var13_8 = -1;
lbl38:
                            // 2 sources

                            while (true) {
                                v6 = ++var13_8;
                                v4 = var15_5.substring(v6, v6 + var14_7);
                                v5 = 0;
                                break block18;
                                break;
                            }
                            break;
                        }
lbl43:
                        // 1 sources

                        while (true) {
                            var18_3[var16_4++] = 5w.a(var19_9).intern();
                            if ((var13_8 += var14_7) < var17_6) {
                                var14_7 = var15_5.charAt(var13_8);
                                ** continue;
                            }
                            break block19;
                            break;
                        }
                    }
                    var19_9 = var11_1.doFinal(v4.getBytes("ISO-8859-1"));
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
                5w.c = var18_3;
                5w.d = new String[13];
                5w.k = new HashMap<K, V>(13);
                var0_10 = Cipher.getInstance("DES/CBC/NoPadding");
                v7 = SecretKeyFactory.getInstance("DES");
                v8 = new byte[8];
                v9 = v8;
                v8[0] = (byte)(var20 >>> 56);
                for (var1_11 = 1; var1_11 < 8; ++var1_11) {
                    v9 = v9;
                    v9[var1_11] = (byte)(var20 << var1_11 * 8 >>> 56);
                }
                var0_10.init(2, (Key)v7.generateSecret(new DESKeySpec(v9)), new IvParameterSpec(new byte[8]));
                var6_12 = new long[11];
                var3_13 = 0;
                var4_14 = "\u0080ds\u00805\u00cb\u0011y\u0001\u0094\u00d9\u00f7p\u0019\u00b5\u00d6\u00d5\u00f2P\u001dT\u0015F\u00fa\u00a20\u00c4;[W\u0096h\u00a3\u00b3j\u00a6\u0089\u0097}Y{'\u00cd\u00c4\u0005(\u00ca\u00e41\u00ff\u0080\u0097\u00bc\u00ea\u00b0C\u00e2\u0089\u00dcC\u0010Q\u00ae\u000b\u0098\u009b\u00e7\u0003\u00ec\u00e2\u00b2\u00c8";
                var5_15 = "\u0080ds\u00805\u00cb\u0011y\u0001\u0094\u00d9\u00f7p\u0019\u00b5\u00d6\u00d5\u00f2P\u001dT\u0015F\u00fa\u00a20\u00c4;[W\u0096h\u00a3\u00b3j\u00a6\u0089\u0097}Y{'\u00cd\u00c4\u0005(\u00ca\u00e41\u00ff\u0080\u0097\u00bc\u00ea\u00b0C\u00e2\u0089\u00dcC\u0010Q\u00ae\u000b\u0098\u009b\u00e7\u0003\u00ec\u00e2\u00b2\u00c8".length();
                var2_16 = 0;
                while (true) {
                    var7_17 = var4_14.substring(var2_16, var2_16 += 8).getBytes("ISO-8859-1");
                    v10 = var6_12;
                    v11 = var3_13++;
                    v12 = ((long)var7_17[0] & 255L) << 56 | ((long)var7_17[1] & 255L) << 48 | ((long)var7_17[2] & 255L) << 40 | ((long)var7_17[3] & 255L) << 32 | ((long)var7_17[4] & 255L) << 24 | ((long)var7_17[5] & 255L) << 16 | ((long)var7_17[6] & 255L) << 8 | (long)var7_17[7] & 255L;
                    v13 = -1;
                    break block20;
                    break;
                }
lbl82:
                // 1 sources

                while (true) {
                    v10[v11] = v14;
                    if (var2_16 < var5_15) ** continue;
                    var4_14 = "\u0019\u0006'K\u00c1\u00e7H\u00b74\u00f6\u00d7\u009f_N\u00dfV";
                    var5_15 = "\u0019\u0006'K\u00c1\u00e7H\u00b74\u00f6\u00d7\u009f_N\u00dfV".length();
                    var2_16 = 0;
                    while (true) {
                        var7_17 = var4_14.substring(var2_16, var2_16 += 8).getBytes("ISO-8859-1");
                        v10 = var6_12;
                        v11 = var3_13++;
                        v12 = ((long)var7_17[0] & 255L) << 56 | ((long)var7_17[1] & 255L) << 48 | ((long)var7_17[2] & 255L) << 40 | ((long)var7_17[3] & 255L) << 32 | ((long)var7_17[4] & 255L) << 24 | ((long)var7_17[5] & 255L) << 16 | ((long)var7_17[6] & 255L) << 8 | (long)var7_17[7] & 255L;
                        v13 = 0;
                        break block20;
                        break;
                    }
                    break;
                }
lbl95:
                // 1 sources

                while (true) {
                    v10[v11] = v14;
                    if (var2_16 < var5_15) ** continue;
                    break block21;
                    break;
                }
            }
            var8_18 = v12;
            var10_19 = var0_10.doFinal(new byte[]{(byte)(var8_18 >>> 56), (byte)(var8_18 >>> 48), (byte)(var8_18 >>> 40), (byte)(var8_18 >>> 32), (byte)(var8_18 >>> 24), (byte)(var8_18 >>> 16), (byte)(var8_18 >>> 8), (byte)var8_18});
            v14 = ((long)var10_19[0] & 255L) << 56 | ((long)var10_19[1] & 255L) << 48 | ((long)var10_19[2] & 255L) << 40 | ((long)var10_19[3] & 255L) << 32 | ((long)var10_19[4] & 255L) << 24 | ((long)var10_19[5] & 255L) << 16 | ((long)var10_19[6] & 255L) << 8 | (long)var10_19[7] & 255L;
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
        5w.i = var6_12;
        5w.j = new Integer[11];
        5w.0 = 5w.e("\u00e2", (Object)5w.e("\u00e2", (Object)5w.e("\u00e2", (Object)5w.e("\u00e2", (Object)5w.e("\u00e2", (Object)5w.e("\u00f5", (long)5427997467167126118L, (long)var20), (Object)5w.e("U", (boolean)false, (long)5427348493562057660L, (long)var20), (long)5427135880094496491L, (long)var20), (Object)5w.e("U", (boolean)false, (long)5427348493562057660L, (long)var20), (long)5431279645722206865L, (long)var20), (Object)5w.e("U", (boolean)false, (long)5427348493562057660L, (long)var20), (long)5428326563187806225L, (long)var20), (Object)5w.e("U", (boolean)false, (long)5427348493562057660L, (long)var20), (long)5428890588564541982L, (long)var20), (Object)5w.e("U", (boolean)false, (long)5427348493562057660L, (long)var20), (long)5429224950621238307L, (long)var20);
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
            int n3 = ( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 5w.class, 3680)) & byArray[i];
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
        int n2 = n ^ (int)(l & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5w.class, 32696))) ^ ( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 5w.class, 3681));
        if (d[n2] == null) {
            Object[] objectArray;
            try {
                Long l2 = Thread.currentThread().threadId();
                objectArray = (Object[])e.get(l2);
                if (objectArray == null) {
                    objectArray = new Object[]{Cipher.getInstance( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5w.class, 18912)), SecretKeyFactory.getInstance( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5w.class, 18913)), new IvParameterSpec(new byte[8])};
                    e.put(l2, objectArray);
                }
            }
            catch (Exception exception) {
                throw new RuntimeException( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5w.class, 18914), exception);
            }
            byte[] byArray = new byte[8];
            byArray[0] = (byte)(l >>> 56);
            for (int i = 1; i < 8; ++i) {
                byArray[i] = (byte)(l << i * 8 >>> 56);
            }
            DESKeySpec dESKeySpec = new DESKeySpec(byArray);
            SecretKey secretKey = ((SecretKeyFactory)objectArray[1]).generateSecret(dESKeySpec);
            ((Cipher)objectArray[0]).init(2, (Key)secretKey, (IvParameterSpec)objectArray[2]);
            byte[] byArray2 = c[n2].getBytes( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5w.class, 18915));
            5w.d[n2] = 5w.a(((Cipher)objectArray[0]).doFinal(byArray2));
        }
        return d[n2];
    }

    private static Object a(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, Object[] objectArray) {
        int n = (Integer)objectArray[0];
        long l = (Long)objectArray[1];
        String string2 = 5w.a(n, l);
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
            throw new RuntimeException(( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5w.class, 18916)) + ( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5w.class, 18917)) + string + ( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5w.class, 18918)) + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    private static int c(int n, long l) {
        int n2 = n ^ (int)(l & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5w.class, 32697))) ^ ( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 5w.class, 3682));
        if (j[n2] == null) {
            byte[] byArray;
            byte[] byArray2 = new byte[]{(byte)(l >>> 56), (byte)(l >>> 48), (byte)(l >>> 40), (byte)(l >>> 32), (byte)(l >>> 24), (byte)(l >>> 16), (byte)(l >>> 8), (byte)l};
            long l2 = i[n2];
            byte[] byArray3 = new byte[]{(byte)(l2 >>> 56), (byte)(l2 >>> 48), (byte)(l2 >>> 40), (byte)(l2 >>> 32), (byte)(l2 >>> 24), (byte)(l2 >>> 16), (byte)(l2 >>> 8), (byte)l2};
            Long l3 = Thread.currentThread().threadId();
            Object[] objectArray = (Object[])k.get(l3);
            try {
                if (objectArray == null) {
                    objectArray = new Object[]{Cipher.getInstance( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5w.class, 18919)), SecretKeyFactory.getInstance( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5w.class, 18920)), new IvParameterSpec(new byte[8])};
                    k.put(l3, objectArray);
                }
                DESKeySpec dESKeySpec = new DESKeySpec(byArray2);
                SecretKey secretKey = ((SecretKeyFactory)objectArray[1]).generateSecret(dESKeySpec);
                Cipher cipher = (Cipher)objectArray[0];
                cipher.init(2, (Key)secretKey, (IvParameterSpec)objectArray[2]);
                byArray = cipher.doFinal(byArray3);
            }
            catch (Exception exception) {
                throw new RuntimeException( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5w.class, 18921), exception);
            }
            int n3 = (byArray[4] & ( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 5w.class, 3683))) << 24 | (byArray[5] & ( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 5w.class, 3684))) << 16 | (byArray[6] & ( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 5w.class, 3685))) << 8 | byArray[7] & ( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 5w.class, 3686));
            5w.j[n2] = n3;
        }
        return j[n2];
    }

    private static int c(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, Object[] objectArray) {
        int n = (Integer)objectArray[0];
        long l = (Long)objectArray[1];
        int n2 = 5w.c(n, l);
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
            throw new RuntimeException(( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5w.class, 18922)) + ( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5w.class, 18923)) + string + ( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5w.class, 18924)) + methodType.toString(), exception);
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
            case 0 -> 38;
            case 1 -> 20;
            case 2 -> 63;
            case 3 -> 37;
            case 4 -> 19;
            case 5 -> 6;
            case 6 -> 52;
            case 7 -> 11;
            case 8 -> 27;
            case 9 -> 31;
            case 10 -> 53;
            case 11 -> 12;
            case 12 -> 14;
            case 13 -> 55;
            case 14 -> 45;
            case 15 -> 57;
            case 16 -> 61;
            case 17 -> 43;
            case 18 -> 46;
            case 19 -> 2;
            case 20 -> 49;
            case 21 -> 58;
            case 22 -> 44;
            case 23 -> 54;
            case 24 -> 21;
            case 25 -> 62;
            case 26 -> 48;
            case 27 -> 29;
            case 28 -> 50;
            case 29 -> 34;
            case 30 -> 26;
            case 31 -> 18;
            case 32 -> 17;
            case 33 -> 40;
            case 34 -> 41;
            case 35 -> 7;
            case 36 -> 22;
            case 37 -> 23;
            case 38 -> 42;
            case 39 -> 1;
            case 40 -> 5;
            case 41 -> 15;
            case 42 -> 56;
            case 43 -> 16;
            case 44 -> 36;
            case 45 -> 30;
            case 46 -> 59;
            case 47 -> 8;
            case 48 -> 35;
            case 49 -> 10;
            case 50 -> 47;
            case 51 -> 33;
            case 52 -> 13;
            case 53 -> 0;
            case 54 -> 32;
            case 55 -> 25;
            case 56 -> 28;
            case 57 -> 3;
            case 58 -> 24;
            case 59 -> 51;
            case 60 -> 9;
            case 61 -> 60;
            case 62 -> 4;
            default -> 39;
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
        5w.p[n3] = new String(cArray);
        return n3;
    }

    private static void b() {
        Object[] objectArray = o;
        o[0] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5w.class, 18925);
        objectArray[1] = Long.TYPE;
        5w.p[1] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5w.class, 18926);
        objectArray[2] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5w.class, 18927);
        objectArray[3] = Double.TYPE;
        5w.p[3] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5w.class, 18928);
        objectArray[4] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5w.class, 18929);
        objectArray[5] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5w.class, 18930);
        objectArray[6] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5w.class, 18931);
        objectArray[7] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5w.class, 18932);
        objectArray[8] = Boolean.TYPE;
        5w.p[8] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5w.class, 18933);
        objectArray[9] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5w.class, 18934);
        objectArray[10] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5w.class, 18935);
        objectArray[11] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5w.class, 18936);
        objectArray[12] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5w.class, 18937);
        objectArray[13] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5w.class, 18938);
        objectArray[14] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5w.class, 18939);
        objectArray[15] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5w.class, 18940);
        objectArray[16] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5w.class, 18941);
        objectArray[17] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5w.class, 18942);
        objectArray[18] = Void.TYPE;
        5w.p[18] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5w.class, 18943);
        objectArray[19] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5w.class, 18944);
        objectArray[20] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5w.class, 18945);
        objectArray[21] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5w.class, 18946);
        objectArray[22] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5w.class, 18947);
        objectArray[23] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5w.class, 18948);
        objectArray[24] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5w.class, 18949);
        objectArray[25] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5w.class, 18950);
        objectArray[26] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5w.class, 18951);
        objectArray[27] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5w.class, 18952);
        objectArray[28] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5w.class, 18953);
        objectArray[29] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5w.class, 18954);
        objectArray[30] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5w.class, 18955);
        objectArray[31] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5w.class, 18956);
        objectArray[32] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5w.class, 18957);
        objectArray[33] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5w.class, 18958);
        objectArray[34] = Integer.TYPE;
        5w.p[34] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5w.class, 18959);
        objectArray[35] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5w.class, 18960);
        objectArray[36] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5w.class, 18961);
        objectArray[37] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5w.class, 18962);
        objectArray[38] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5w.class, 18963);
        objectArray[39] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5w.class, 18964);
        objectArray[40] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5w.class, 18965);
        objectArray[41] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5w.class, 18966);
        objectArray[42] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5w.class, 18967);
        objectArray[43] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5w.class, 18968);
        objectArray[44] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5w.class, 18969);
        objectArray[45] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5w.class, 18970);
        objectArray[46] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5w.class, 18971);
        objectArray[47] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5w.class, 18972);
        objectArray[48] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5w.class, 18973);
        objectArray[49] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5w.class, 18974);
        objectArray[50] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5w.class, 18975);
        objectArray[51] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5w.class, 18976);
        objectArray[52] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5w.class, 18977);
        objectArray[53] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5w.class, 18978);
        objectArray[54] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5w.class, 18979);
        objectArray[55] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5w.class, 18980);
        objectArray[56] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5w.class, 18981);
        objectArray[57] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5w.class, 18982);
        objectArray[58] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5w.class, 18983);
        objectArray[59] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5w.class, 18984);
        objectArray[60] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5w.class, 18985);
        objectArray[61] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5w.class, 18986);
        objectArray[62] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5w.class, 18987);
        objectArray[63] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5w.class, 18988);
        objectArray[64] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5w.class, 18989);
        objectArray[65] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5w.class, 18990);
        objectArray[66] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5w.class, 18991);
        objectArray[67] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5w.class, 18992);
        objectArray[68] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5w.class, 18993);
        objectArray[69] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5w.class, 18994);
        objectArray[70] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5w.class, 18995);
        objectArray[71] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5w.class, 18996);
        objectArray[72] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5w.class, 18997);
        objectArray[73] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5w.class, 18998);
        objectArray[74] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5w.class, 18999);
        objectArray[75] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5w.class, 19000);
        objectArray[76] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5w.class, 19001);
        objectArray[77] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5w.class, 19002);
        objectArray[78] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5w.class, 19003);
        objectArray[79] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5w.class, 19004);
        objectArray[80] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5w.class, 19005);
        objectArray[81] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5w.class, 19006);
        objectArray[82] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5w.class, 19007);
        objectArray[83] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5w.class, 19008);
        objectArray[84] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5w.class, 19009);
        objectArray[85] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5w.class, 19010);
        objectArray[86] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5w.class, 19011);
        objectArray[87] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5w.class, 19012);
        objectArray[88] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5w.class, 19013);
        objectArray[89] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5w.class, 19014);
        objectArray[90] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5w.class, 19015);
        objectArray[91] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5w.class, 19016);
        objectArray[92] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5w.class, 19017);
        objectArray[93] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5w.class, 19018);
        objectArray[94] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5w.class, 19019);
        objectArray[95] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5w.class, 19020);
        objectArray[96] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5w.class, 19021);
        objectArray[97] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5w.class, 19022);
        objectArray[98] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5w.class, 19023);
        objectArray[99] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5w.class, 19024);
        objectArray[100] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5w.class, 19025);
        objectArray[101] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5w.class, 19026);
        objectArray[102] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5w.class, 19027);
        objectArray[103] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5w.class, 19028);
        objectArray[104] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5w.class, 19029);
        objectArray[105] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5w.class, 19030);
        objectArray[106] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5w.class, 19031);
        objectArray[107] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5w.class, 19032);
        objectArray[108] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5w.class, 19033);
        objectArray[109] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5w.class, 19034);
        objectArray[110] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5w.class, 19035);
        objectArray[111] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5w.class, 19036);
        objectArray[112] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5w.class, 19037);
        objectArray[113] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5w.class, 19038);
        objectArray[114] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5w.class, 19039);
        objectArray[115] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5w.class, 19040);
        objectArray[116] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5w.class, 19041);
        objectArray[117] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5w.class, 19042);
        objectArray[118] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5w.class, 19043);
        objectArray[119] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5w.class, 19044);
        objectArray[120] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5w.class, 19045);
        objectArray[121] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5w.class, 19046);
        objectArray[122] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5w.class, 19047);
        objectArray[123] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5w.class, 19048);
        objectArray[124] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5w.class, 19049);
        objectArray[125] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5w.class, 19050);
        objectArray[126] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5w.class, 19051);
        objectArray[127] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5w.class, 19052);
        Object[] objectArray2 = objectArray;
        objectArray[128] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5w.class, 19053);
    }

    private static Class f(long l, long l2) {
        Object object;
        Class<?> clazz;
        block2: {
            clazz = null;
            int n = 5w.e(l, l2);
            object = o[n];
            try {
                if (!(object instanceof String)) break block2;
                5w.o[n] = clazz = Class.forName(p[n]);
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
        Field field = 5w.c(clazz, string, clazz2);
        if (field != null) {
            return field;
        }
        Class<?>[] classArray = clazz.getInterfaces();
        if (classArray != null) {
            for (int i = 0; i < classArray.length; ++i) {
                field = 5w.d(classArray[i], string, clazz2);
                if (field == null) continue;
                return field;
            }
        }
        return null;
    }

    private static Field g(long l, long l2) {
        int n = 5w.e(l, l2);
        Object object = o[n];
        if (object instanceof String) {
            String string = p[n];
            int n2 = string.indexOf(8);
            Class clazz = 5w.f(Long.parseLong(string.substring(0, n2), 36), 0L);
            int n3 = string.indexOf(8, ++n2);
            String string2 = string.substring(n2, n3);
            Class clazz2 = 5w.f(Long.parseLong(string.substring(++n3), 36), 0L);
            Class clazz3 = clazz;
            while (true) {
                Field field;
                if ((field = 5w.c(clazz3, string2, clazz2)) != null) {
                    5w.o[n] = field;
                    return field;
                }
                Class<?>[] classArray = clazz3.getInterfaces();
                if (classArray != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        field = 5w.d(classArray[i], string2, clazz2);
                        if (field == null) continue;
                        5w.o[n] = field;
                        return field;
                    }
                }
                if (clazz3.getName().equals( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5w.class, 19054))) break;
                if ((clazz3 = clazz3.getSuperclass()) != null) continue;
                clazz3 = 5w.f( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5w.class, 32698), 0L);
            }
            StringBuffer stringBuffer = new StringBuffer();
            stringBuffer.append( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5w.class, 19055)).append(clazz.getName()).append(' ').append(clazz2.getName()).append(' ').append(string2);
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
        Method method = 5w.c(clazz, string, clazz2, n, classArray);
        if (method != null) {
            return method;
        }
        Class<?>[] classArray2 = clazz.getInterfaces();
        if (classArray2 != null) {
            for (int i = 0; i < classArray2.length; ++i) {
                method = 5w.d(classArray2[i], string, clazz2, n, classArray);
                if (method == null) continue;
                return method;
            }
        }
        return null;
    }

    private static Method h(long l, long l2) {
        int n = 5w.e(l, l2);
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
                clazz3 = 5w.f(Long.parseLong(string2.substring(0, n3), 36), 0L);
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
                    clazz2 = 5w.f(Long.parseLong(string2.substring(n6, n7), 36), 0L);
                    if (i < n2) {
                        classArray2[i] = clazz2;
                    }
                    n6 = n7 + 1;
                }
                clazz = clazz3;
                do {
                    if ((classArray = 5w.c(clazz, string, clazz2, n2, classArray2)) != null) {
                        5w.o[n] = classArray;
                        return classArray;
                    }
                    if (clazz.getName().equals( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5w.class, 19056))) break block10;
                } while ((clazz = clazz.getSuperclass()) != null);
                clazz = 5w.f( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5w.class, 32699), 0L);
            }
            clazz = clazz3;
            while (true) {
                if ((classArray = clazz.getInterfaces()) != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        Method method = 5w.d(classArray[i], string, clazz2, n2, classArray2);
                        if (method == null) continue;
                        5w.o[n] = method;
                        return method;
                    }
                }
                if (clazz.getName().equals( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5w.class, 19057))) break;
                if ((clazz = clazz.getSuperclass()) != null) continue;
                clazz = 5w.f( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5w.class, 32700), 0L);
            }
            StringBuffer stringBuffer = new StringBuffer();
            stringBuffer.append( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5w.class, 19058)).append(clazz3.getName()).append(' ').append(clazz2.getName()).append(' ').append(string).append('(');
            int n8 = 0;
            while (n8 < n2) {
                stringBuffer.append(classArray2[n8].getName());
                if (++n8 >= n2) continue;
                stringBuffer.append( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5w.class, 19059));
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
            if (c == '\u00e7' || c == '\u00ee' || c == '\u00f5' || c == '\u00e0') {
                field = 5w.g(l, l2);
                Class<?> clazz = field.getDeclaringClass();
                String string2 = field.getName();
                Class<?> clazz2 = field.getType();
                methodHandle = c == '\u00e7' ? lookup.findGetter(clazz, string2, clazz2) : (c == '\u00ee' ? lookup.findSetter(clazz, string2, clazz2) : (c == '\u00f5' ? lookup.findStaticGetter(clazz, string2, clazz2) : lookup.findStaticSetter(clazz, string2, clazz2)));
            } else {
                method = 5w.h(l, l2);
                Class<?> clazz = method.getDeclaringClass();
                String string3 = method.getName();
                MethodType methodType2 = MethodType.methodType(method.getReturnType(), method.getParameterTypes());
                methodHandle = c == '\u00e2' ? lookup.findVirtual(clazz, string3, methodType2) : (c == 'U' ? lookup.findStatic(clazz, string3, methodType2) : lookup.findSpecial(clazz, string3, methodType2, clazz));
            }
            return MethodHandles.dropArguments(methodHandle, methodType.parameterCount() - 2, new Class[]{Long.TYPE, Long.TYPE});
        }
        catch (Exception exception) {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append(exception.getClass().getName()).append( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5w.class, 19060)).append(field != null ? field.toString() : (method != null ? method.toString() : ( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5w.class, 19061)))).append( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5w.class, 19062)).append(exception.toString());
            throw new RuntimeException(stringBuilder.toString());
        }
    }

    private static native Object b(MethodHandles.Lookup var0, MutableCallSite var1, String var2, MethodType var3, Object[] var4);

    private static CallSite e(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        try {
            mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(cfr_ldc_2().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string, methodType), methodType));
        }
        catch (Exception exception) {
            throw new RuntimeException(( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5w.class, 19063)) + ( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5w.class, 19064)) + string + ( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5w.class, 19065)) + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle cfr_ldc_0() {
        try {
            return MethodHandles.lookup().findStatic(5w.class, "a", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/Object;", null));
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
            return MethodHandles.lookup().findStatic(5w.class, "c", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)I", null));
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
            return MethodHandles.lookup().findStatic(5w.class, "b", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;[Ljava/lang/Object;)Ljava/lang/Object;", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }
}

