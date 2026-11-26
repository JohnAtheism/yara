/*
 * Decompiled with CFR 0.152.
 */
package dev.krypton;

import com.google.gson.JsonArray;
import com.google.gson.JsonObject;
import dev.krypton.0Z;
import dev.krypton.2Q;
import dev.krypton.4f;
import dev.krypton.7U;
import dev.krypton.9k;
import dev.krypton.Constants;
import dev.krypton.Ik;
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
public class 3N {
    private String 9;
    private String 4;
    private 4f 2;
    private 9k 8;
    private List 1;
    private static boolean 0;
    private static final long a;
    private static final String[] b;
    private static final String[] c;
    private static final Map d;
    private static final Object[] e;
    private static final String[] f;
    private static transient /* synthetic */ String mJfSTJEtzF = "LW+1JyYu6mHVMTAY5UwneZMFiBc3gyeJo7/AqXBycJU=";

    public void 5(Object[] objectArray) {
        long l = (Long)objectArray[0];
        l = a ^ l;
        3N.b("\u00e7", (Object)this, (String)((String)objectArray[1]), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3N.class, 13032)), (long)l);
    }

    public void 1(Object[] objectArray) {
        long l = (Long)objectArray[1];
        l = a ^ l;
        3N.b("\u00e7", (Object)this, (String)((String)objectArray[0]), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3N.class, 13033)), (long)l);
    }

    public void 7(Object[] objectArray) {
        3N n;
        long l;
        block4: {
            3N n2;
            long l2;
            long l3;
            block5: {
                block6: {
                    l = (Long)objectArray[1];
                    l = a ^ l;
                    boolean bl = 3N.6();
                    try {
                        try {
                            n = this;
                            if (!bl) break block4;
                            l3 =  /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3N.class, 13034);
                            l2 = l;
                            if (l >= ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3N.class, 13035))) break block5;
                            if (3N.b("$", (Object)n, (long)l3, (long)l2) != null) break block6;
                        }
                        catch (2Q q) {
                            throw 3N.a(q);
                        }
                        3N.b("\u00e7", (Object)this, (4f)new 4f(), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3N.class, 13036)), (long)l);
                    }
                    catch (2Q q) {
                        throw 3N.a(q);
                    }
                }
                n2 = this;
                l3 =  /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3N.class, 13037);
                l2 = l;
            }
            3N.b("\u00e7", (Object)3N.b("$", (Object)n2, (long)l3, (long)l2), (String)((String)objectArray[0]), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3N.class, 13038)), (long)l);
            n = this;
        }
        3N.b("\u00e7", (Object)3N.b("$", (Object)n, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3N.class, 13039)), (long)l), (String)((String)objectArray[2]), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3N.class, 13040)), (long)l);
    }

    public void 9(Object[] objectArray) {
        3N n;
        long l;
        block4: {
            3N n2;
            long l2;
            long l3;
            block5: {
                block6: {
                    l = (Long)objectArray[0];
                    l = a ^ l;
                    boolean bl = 3N.6();
                    try {
                        try {
                            n = this;
                            if (!bl) break block4;
                            l3 =  /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3N.class, 13041);
                            l2 = l;
                            if (l > ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3N.class, 13042))) break block5;
                            if (3N.b("$", (Object)n, (long)l3, (long)l2) != null) break block6;
                        }
                        catch (2Q q) {
                            throw 3N.a(q);
                        }
                        3N.b("\u00e7", (Object)this, (4f)new 4f(), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3N.class, 13043)), (long)l);
                    }
                    catch (2Q q) {
                        throw 3N.a(q);
                    }
                }
                n2 = this;
                l3 =  /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3N.class, 13044);
                l2 = l;
            }
            3N.b("\u00e7", (Object)3N.b("$", (Object)n2, (long)l3, (long)l2), (String)((String)objectArray[1]), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3N.class, 13045)), (long)l);
            n = this;
        }
        3N.b("\u00e7", (Object)3N.b("$", (Object)n, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3N.class, 13046)), (long)l), (String)((String)objectArray[2]), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3N.class, 13047)), (long)l);
    }

    public void 3(Object[] objectArray) {
        3N n;
        long l;
        block4: {
            block5: {
                l = (Long)objectArray[1];
                l = a ^ l;
                boolean bl = 3N.9();
                try {
                    try {
                        n = this;
                        if (bl) break block4;
                        if (3N.b("$", (Object)n, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3N.class, 13048)), (long)l) != null) break block5;
                    }
                    catch (2Q q) {
                        throw 3N.a(q);
                    }
                    3N.b("\u00e7", (Object)this, (9k)new 9k(), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3N.class, 13049)), (long)l);
                }
                catch (2Q q) {
                    throw 3N.a(q);
                }
            }
            n = this;
        }
        3N.b("\u00e7", (Object)3N.b("$", (Object)n, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3N.class, 13050)), (long)l), (Long)((Object)3N.b("\u00d2", (long)((Long)objectArray[0]), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3N.class, 13051)), (long)l)), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3N.class, 13052)), (long)l);
    }

    public void 2(Object[] objectArray) {
        3N n;
        long l;
        block4: {
            block5: {
                l = (Long)objectArray[1];
                l = a ^ l;
                boolean bl = 3N.9();
                try {
                    try {
                        n = this;
                        if (bl) break block4;
                        if (3N.b("$", (Object)n, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3N.class, 13053)), (long)l) != null) break block5;
                    }
                    catch (2Q q) {
                        throw 3N.a(q);
                    }
                    3N.b("\u00e7", (Object)this, (9k)new 9k(), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3N.class, 13054)), (long)l);
                }
                catch (2Q q) {
                    throw 3N.a(q);
                }
            }
            n = this;
        }
        3N.b("\u00e7", (Object)3N.b("$", (Object)n, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3N.class, 13055)), (long)l), (Long)((Object)3N.b("\u00d2", (long)((Long)objectArray[0]), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3N.class, 13056)), (long)l)), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3N.class, 13057)), (long)l);
    }

    public void 6(Object[] objectArray) {
        block11: {
            CallSite callSite;
            long l;
            long l2;
            block10: {
                3N n;
                boolean bl;
                block8: {
                    block9: {
                        l2 = (Long)objectArray[2];
                        l = ((l2 = a ^ l2) ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3N.class, 13058))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3N.class, 13059));
                        bl = 3N.6();
                        try {
                            try {
                                n = this;
                                if (!bl) break block8;
                                if (3N.b("$", (Object)n, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3N.class, 13060)), (long)l2) != null) break block9;
                            }
                            catch (2Q q) {
                                throw 3N.a(q);
                            }
                            3N.b("\u00e7", (Object)this, new ArrayList(), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3N.class, 13061)), (long)l2);
                        }
                        catch (2Q q) {
                            throw 3N.a(q);
                        }
                    }
                    n = this;
                }
                try {
                    try {
                        callSite = 3N.b("$", (Object)n, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3N.class, 13062)), (long)l2);
                        if (!bl) break block10;
                        if (3N.b("N", (Object)callSite, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3N.class, 13063)), (long)l2) >= 2) break block11;
                    }
                    catch (2Q q) {
                        throw 3N.a(q);
                    }
                    callSite = 3N.b("$", (Object)this, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3N.class, 13064)), (long)l2);
                }
                catch (2Q q) {
                    throw 3N.a(q);
                }
            }
            3N.b("N", (Object)callSite, (Object)new 7U(l, (String)objectArray[0], (String)objectArray[1]), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3N.class, 13065)), (long)l2);
        }
    }

    public void 8(Object[] objectArray) {
        block12: {
            Object object;
            boolean bl;
            long l;
            String string;
            String string2;
            long l2;
            block10: {
                block11: {
                    l2 = (Long)objectArray[1];
                    string2 = (String)objectArray[2];
                    string = (String)objectArray[0];
                    l = ((l2 = a ^ l2) ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3N.class, 13066))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3N.class, 13067));
                    bl = 3N.6();
                    try {
                        try {
                            object = this;
                            if (!bl) break block10;
                            if (3N.b("$", (Object)object, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3N.class, 13068)), (long)l2) != null) break block11;
                        }
                        catch (2Q q) {
                            throw 3N.a(q);
                        }
                        3N.b("\u00e7", (Object)this, new ArrayList(), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3N.class, 13069)), (long)l2);
                    }
                    catch (2Q q) {
                        throw 3N.a(q);
                    }
                }
                object = this;
            }
            try {
                3N n;
                long l3;
                block13: {
                    block14: {
                        try {
                            try {
                                if (!bl) break block12;
                                l3 =  /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3N.class, 13070);
                                if (l2 >= ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3N.class, 13071))) break block13;
                                if (3N.b("N", (Object)3N.b("$", (Object)object, (long)l3, (long)l2), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3N.class, 13072)), (long)l2) == false) break block14;
                            }
                            catch (2Q q) {
                                throw 3N.a(q);
                            }
                            3N.b("N", (Object)3N.b("$", (Object)this, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3N.class, 13073)), (long)l2), (Object)new 7U(l, string, string2), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3N.class, 13074)), (long)l2);
                            if (bl) break block12;
                        }
                        catch (2Q q) {
                            throw 3N.a(q);
                        }
                    }
                    n = this;
                    l3 =  /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3N.class, 13075);
                }
                object = 3N.b("N", (Object)3N.b("$", (Object)n, (long)l3, (long)l2), (int)0, (Object)new 7U(l, string, string2), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3N.class, 13076)), (long)l2);
            }
            catch (2Q q) {
                throw 3N.a(q);
            }
        }
    }

    public void 4(Object[] objectArray) {
        block19: {
            boolean bl;
            block21: {
                block20: {
                    boolean bl2;
                    block16: {
                        Object object;
                        long l;
                        String string;
                        String string2;
                        long l2;
                        block14: {
                            block15: {
                                l2 = (Long)objectArray[2];
                                string2 = (String)objectArray[0];
                                string = (String)objectArray[1];
                                l = ((l2 = a ^ l2) ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3N.class, 13077))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3N.class, 13078));
                                bl2 = 3N.9();
                                try {
                                    try {
                                        object = this;
                                        if (bl2) break block14;
                                        if (3N.b("$", (Object)object, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3N.class, 13079)), (long)l2) != null) break block15;
                                    }
                                    catch (2Q q) {
                                        throw 3N.a(q);
                                    }
                                    3N.b("\u00e7", (Object)this, new ArrayList(), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3N.class, 13080)), (long)l2);
                                }
                                catch (2Q q) {
                                    throw 3N.a(q);
                                }
                            }
                            object = this;
                        }
                        try {
                            3N n;
                            long l3;
                            block17: {
                                block18: {
                                    try {
                                        try {
                                            if (bl2) break block16;
                                            l3 =  /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3N.class, 13081);
                                            if (( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3N.class, 13082)) < l2) break block17;
                                            if (3N.b("N", (Object)3N.b("$", (Object)object, (long)l3, (long)l2), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3N.class, 13083)), (long)l2) >= 2) break block18;
                                        }
                                        catch (2Q q) {
                                            throw 3N.a(q);
                                        }
                                        3N.b("N", (Object)3N.b("$", (Object)this, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3N.class, 13084)), (long)l2), (Object)new 7U(l, string2, string), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3N.class, 13085)), (long)l2);
                                        if (l2 >= ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3N.class, 13086)) || !bl2) break block16;
                                    }
                                    catch (2Q q) {
                                        throw 3N.a(q);
                                    }
                                }
                                n = this;
                                l3 =  /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3N.class, 13087);
                            }
                            object = 3N.b("N", (Object)3N.b("$", (Object)n, (long)l3, (long)l2), (int)1, (Object)new 7U(l, string2, string), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3N.class, 13088)), (long)l2);
                        }
                        catch (2Q q) {
                            throw 3N.a(q);
                        }
                    }
                    try {
                        try {
                            if (0Z.5() != null) break block19;
                            if (!bl2) break block20;
                        }
                        catch (2Q q) {
                            throw 3N.a(q);
                        }
                        bl = false;
                        break block21;
                    }
                    catch (2Q q) {
                        throw 3N.a(q);
                    }
                }
                bl = true;
            }
            3N.0(bl);
        }
    }

    public void 0(Object[] objectArray) {
        block5: {
            3N n;
            long l;
            block4: {
                l = (Long)objectArray[0];
                l = a ^ l;
                boolean bl = 3N.6();
                try {
                    try {
                        n = this;
                        if (!bl) break block4;
                        if (3N.b("$", (Object)n, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3N.class, 13089)), (long)l) == null) break block5;
                    }
                    catch (2Q q) {
                        throw 3N.a(q);
                    }
                    n = this;
                }
                catch (2Q q) {
                    throw 3N.a(q);
                }
            }
            3N.b("N", (Object)3N.b("$", (Object)n, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3N.class, 13090)), (long)l), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3N.class, 13091)), (long)l);
        }
    }

    /*
     * Unable to fully structure code
     */
    public JsonObject 0(Object[] var1_1) {
        block63: {
            block62: {
                block58: {
                    block59: {
                        block60: {
                            block61: {
                                block50: {
                                    block51: {
                                        block56: {
                                            block57: {
                                                block54: {
                                                    block55: {
                                                        block52: {
                                                            block53: {
                                                                block48: {
                                                                    block49: {
                                                                        block46: {
                                                                            block47: {
                                                                                var2_2 = (Long)var1_1[0];
                                                                                var2_2 = 3N.a ^ var2_2;
                                                                                var4_3 = 3N.6();
                                                                                var5_4 = new JsonObject();
                                                                                try {
                                                                                    try {
                                                                                        v0 = this;
                                                                                        if (!var4_3) break block46;
                                                                                        if (3N.b("$", (Object)v0, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3N.class, 13092)), (long)var2_2) == null) break block47;
                                                                                    }
                                                                                    catch (2Q v1) {
                                                                                        throw 3N.a(v1);
                                                                                    }
                                                                                    3N.b("N", (Object)var5_4, (Object)3N.a("l", (int)( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 3N.class, 1536)), (long)(( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3N.class, 13093)) ^ var2_2)), (Object)3N.b("$", (Object)this, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3N.class, 13094)), (long)var2_2), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3N.class, 13095)), (long)var2_2);
                                                                                }
                                                                                catch (2Q v2) {
                                                                                    throw 3N.a(v2);
                                                                                }
                                                                            }
                                                                            v0 = this;
                                                                        }
                                                                        try {
                                                                            try {
                                                                                v3 = var4_3;
                                                                                if (( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3N.class, 13096)) > var2_2) {
                                                                                    if (!v3) break block48;
                                                                                    if (3N.b("$", (Object)v0, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3N.class, 13097)), (long)var2_2) == null) break block49;
                                                                                }
                                                                                ** GOTO lbl40
                                                                            }
                                                                            catch (2Q v4) {
                                                                                throw 3N.a(v4);
                                                                            }
                                                                            3N.b("N", (Object)var5_4, (Object)3N.a("l", (int)( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 3N.class, 1537)), (long)(( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3N.class, 13098)) ^ var2_2)), (Object)3N.b("$", (Object)this, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3N.class, 13099)), (long)var2_2), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3N.class, 13100)), (long)var2_2);
                                                                        }
                                                                        catch (2Q v5) {
                                                                            throw 3N.a(v5);
                                                                        }
                                                                    }
                                                                    v0 = this;
                                                                }
                                                                try {
                                                                    v3 = var4_3;
lbl40:
                                                                    // 2 sources

                                                                    if (var2_2 <= ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3N.class, 13101))) {
                                                                        if (!v3) break block50;
                                                                        if (3N.b("$", (Object)v0, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3N.class, 13102)), (long)var2_2) == null) break block51;
                                                                    }
                                                                    ** GOTO lbl107
                                                                }
                                                                catch (2Q v6) {
                                                                    throw 3N.a(v6);
                                                                }
                                                                var6_5 = new JsonObject();
                                                                try {
                                                                    try {
                                                                        v7 = this;
                                                                        if (var2_2 >= ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3N.class, 13103)) || !var4_3) break block52;
                                                                        if (3N.b("$", (Object)3N.b("$", (Object)v7, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3N.class, 13104)), (long)var2_2), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3N.class, 13105)), (long)var2_2) == null) break block53;
                                                                    }
                                                                    catch (2Q v8) {
                                                                        throw 3N.a(v8);
                                                                    }
                                                                    3N.b("N", (Object)var6_5, (Object)3N.a("l", (int)( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 3N.class, 1538)), (long)(( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3N.class, 13106)) ^ var2_2)), (Object)3N.b("$", (Object)3N.b("$", (Object)this, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3N.class, 13107)), (long)var2_2), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3N.class, 13108)), (long)var2_2), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3N.class, 13109)), (long)var2_2);
                                                                }
                                                                catch (2Q v9) {
                                                                    throw 3N.a(v9);
                                                                }
                                                            }
                                                            v7 = this;
                                                        }
                                                        try {
                                                            try {
                                                                v10 = var4_3;
                                                                if (var2_2 < ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3N.class, 13110))) {
                                                                    if (!v10) break block54;
                                                                    if (3N.b("$", (Object)3N.b("$", (Object)v7, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3N.class, 13111)), (long)var2_2), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3N.class, 13112)), (long)var2_2) == null) break block55;
                                                                }
                                                                ** GOTO lbl83
                                                            }
                                                            catch (2Q v11) {
                                                                throw 3N.a(v11);
                                                            }
                                                            3N.b("N", (Object)var6_5, (Object)3N.a("l", (int)( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 3N.class, 1539)), (long)(( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3N.class, 13113)) ^ var2_2)), (Object)3N.b("$", (Object)3N.b("$", (Object)this, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3N.class, 13114)), (long)var2_2), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3N.class, 13115)), (long)var2_2), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3N.class, 13116)), (long)var2_2);
                                                        }
                                                        catch (2Q v12) {
                                                            throw 3N.a(v12);
                                                        }
                                                    }
                                                    v7 = this;
                                                }
                                                try {
                                                    try {
                                                        v10 = var4_3;
lbl83:
                                                        // 2 sources

                                                        if (!v10) break block56;
                                                        if (3N.b("$", (Object)3N.b("$", (Object)v7, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3N.class, 13117)), (long)var2_2), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3N.class, 13118)), (long)var2_2) == null) break block57;
                                                    }
                                                    catch (2Q v13) {
                                                        throw 3N.a(v13);
                                                    }
                                                    3N.b("N", (Object)var6_5, (Object)3N.a("l", (int)( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 3N.class, 1540)), (long)(( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3N.class, 13119)) ^ var2_2)), (Object)3N.b("$", (Object)3N.b("$", (Object)this, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3N.class, 13120)), (long)var2_2), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3N.class, 13121)), (long)var2_2), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3N.class, 13122)), (long)var2_2);
                                                }
                                                catch (2Q v14) {
                                                    throw 3N.a(v14);
                                                }
                                            }
                                            v7 = this;
                                        }
                                        try {
                                            if (3N.b("$", (Object)3N.b("$", (Object)v7, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3N.class, 13123)), (long)var2_2), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3N.class, 13124)), (long)var2_2) != null) {
                                                3N.b("N", (Object)var6_5, (Object)3N.a("l", (int)( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 3N.class, 1541)), (long)(( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3N.class, 13125)) ^ var2_2)), (Object)3N.b("$", (Object)3N.b("$", (Object)this, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3N.class, 13126)), (long)var2_2), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3N.class, 13127)), (long)var2_2), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3N.class, 13128)), (long)var2_2);
                                            }
                                        }
                                        catch (2Q v15) {
                                            throw 3N.a(v15);
                                        }
                                        3N.b("N", (Object)var5_4, (Object)3N.a("l", (int)( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 3N.class, 1542)), (long)(( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3N.class, 13129)) ^ var2_2)), (Object)var6_5, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3N.class, 13130)), (long)var2_2);
                                    }
                                    v0 = this;
                                }
                                try {
                                    v3 = var4_3;
lbl107:
                                    // 2 sources

                                    if (( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3N.class, 13131)) >= var2_2) {
                                        if (!v3) break block58;
                                        if (3N.b("$", (Object)v0, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3N.class, 13132)), (long)var2_2) == null) break block59;
                                    }
                                    ** GOTO lbl143
                                }
                                catch (2Q v16) {
                                    throw 3N.a(v16);
                                }
                                var6_5 = new JsonObject();
                                try {
                                    try {
                                        v17 = this;
                                        if (( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3N.class, 13133)) < var2_2 || !var4_3) break block60;
                                        if (3N.b("$", (Object)3N.b("$", (Object)v17, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3N.class, 13134)), (long)var2_2), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3N.class, 13135)), (long)var2_2) == null) break block61;
                                    }
                                    catch (2Q v18) {
                                        throw 3N.a(v18);
                                    }
                                    3N.b("N", (Object)var6_5, (Object)3N.a("l", (int)( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 3N.class, 1543)), (long)(( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3N.class, 13136)) ^ var2_2)), (Object)3N.b("$", (Object)3N.b("$", (Object)this, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3N.class, 13137)), (long)var2_2), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3N.class, 13138)), (long)var2_2), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3N.class, 13139)), (long)var2_2);
                                }
                                catch (2Q v19) {
                                    throw 3N.a(v19);
                                }
                            }
                            v17 = this;
                        }
                        try {
                            if (3N.b("$", (Object)3N.b("$", (Object)v17, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3N.class, 13140)), (long)var2_2), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3N.class, 13141)), (long)var2_2) != null) {
                                3N.b("N", (Object)var6_5, (Object)3N.a("l", (int)( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 3N.class, 1544)), (long)(( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3N.class, 13142)) ^ var2_2)), (Object)3N.b("$", (Object)3N.b("$", (Object)this, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3N.class, 13143)), (long)var2_2), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3N.class, 13144)), (long)var2_2), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3N.class, 13145)), (long)var2_2);
                            }
                        }
                        catch (2Q v20) {
                            throw 3N.a(v20);
                        }
                        3N.b("N", (Object)var5_4, (Object)3N.a("l", (int)( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 3N.class, 1545)), (long)(( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3N.class, 13146)) ^ var2_2)), (Object)var6_5, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3N.class, 13147)), (long)var2_2);
                    }
                    v0 = this;
                }
                try {
                    try {
                        v3 = var4_3;
lbl143:
                        // 2 sources

                        if (!v3) break block62;
                        if (3N.b("$", (Object)v0, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3N.class, 13148)), (long)var2_2) == null) break block63;
                    }
                    catch (2Q v21) {
                        throw 3N.a(v21);
                    }
                    v0 = this;
                }
                catch (2Q v22) {
                    throw 3N.a(v22);
                }
            }
            if (3N.b("N", (Object)3N.b("$", (Object)v0, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3N.class, 13149)), (long)var2_2), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3N.class, 13150)), (long)var2_2) != false) break block63;
            var6_5 = new JsonArray();
            var7_6 = 3N.b("N", (Object)3N.b("$", (Object)this, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3N.class, 13151)), (long)var2_2), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3N.class, 13152)), (long)var2_2);
            block38: while (3N.b("N", (Object)var7_6, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3N.class, 13153)), (long)var2_2) != false) {
                block64: {
                    var8_7 = (7U)3N.b("N", (Object)var7_6, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3N.class, 13154)), (long)var2_2);
                    do {
                        v23 = var4_3;
                        var9_8 = new JsonObject();
                        if (var2_2 >= ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3N.class, 13155))) ** GOTO lbl168
                        if (!v23) break block63;
                        3N.b("N", (Object)var9_8, (Object)3N.a("l", (int)( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 3N.class, 1546)), (long)(( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3N.class, 13156)) ^ var2_2)), (Object)3N.b("$", (Object)var8_7, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3N.class, 13157)), (long)var2_2), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3N.class, 13158)), (long)var2_2);
                        v23 = var4_3;
                        3N.b("N", (Object)var9_8, (Object)3N.a("l", (int)( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 3N.class, 1547)), (long)(( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3N.class, 13159)) ^ var2_2)), (Object)3N.b("$", (Object)var8_7, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3N.class, 13160)), (long)var2_2), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3N.class, 13161)), (long)var2_2);
                        3N.b("N", (Object)var6_5, (Object)var9_8, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3N.class, 13162)), (long)var2_2);
lbl168:
                        // 2 sources

                        if (v23) continue block38;
                    } while (var2_2 >= ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3N.class, 13163)));
                    break block64;
                    catch (2Q v24) {
                        throw 3N.a(v24);
                    }
                }
                0Z.7(new String[1]);
                break;
            }
            3N.b("N", (Object)var5_4, (Object)3N.a("l", (int)( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 3N.class, 1548)), (long)(( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3N.class, 13164)) ^ var2_2)), (Object)var6_5, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3N.class, 13165)), (long)var2_2);
        }
        return Ik.presence(var5_4);
    }

    public static void 0(boolean bl) {
        0 = bl;
    }

    public static boolean 6() {
        return 0;
    }

    public static boolean 9() {
        boolean bl = 3N.6();
        return !bl;
    }

    /*
     * Unable to fully structure code
     */
    static {
        block11: {
            block10: {
                3N.a = dev.krypton.d.a(2826242540231794475L, -2911500692539166949L, MethodHandles.lookup().lookupClass()).a(122395906566213L);
                3N.e = new Object[43];
                3N.f = new String[43];
                3N.a();
                3N.d = new HashMap<K, V>(13);
                3N.0(true);
                var0 = 3N.a ^ 120529830912322L;
                var2_1 = Cipher.getInstance("DES/CBC/PKCS5Padding");
                v0 = SecretKeyFactory.getInstance("DES");
                v1 = new byte[8];
                v2 = v1;
                v1[0] = (byte)(var0 >>> 56);
                for (var3_2 = 1; var3_2 < 8; ++var3_2) {
                    v2 = v2;
                    v2[var3_2] = (byte)(var0 << var3_2 * 8 >>> 56);
                }
                var2_1.init(2, (Key)v0.generateSecret(new DESKeySpec(v2)), new IvParameterSpec(new byte[8]));
                var9_3 = new String[13];
                var7_4 = 0;
                var6_5 = "]\u00cc\u00af\u0017t$\u00d2\u00d1\u00f3\u008f\u00c1+\u00af\u00d6\u008d\u0080\u00c1J\u0015?\u00d05\u00d5\u001b\u00e2\u0010\u009eCj(\u00ab\u0088\u0010\u00e5w\u00bbQEz\u0098\u00c1\u0098\u00a1:{\u00ac\u00b3\u00faZ\u0010\u00eaF[+5\u00ee\u00fc\u00d6\u00f8{\u00d2A\u00cc\u00d6\u00a1\u0086\u0018\u0001\u00d5\u0019\u00c2\u00952\u00c1\u00d9V\u00de\u00f7U;\u0094;\\\u00d5\u0091\u00172\u00ab\u0095\u000f\u0015 G\u009b\u00e73[^\u00c96\u008f\u00af\u00a1\u00b3\u00a1\u009a\u00df\u0086\u00afu\u00d8\u0080N\u00b5\u00a3[2\u00c5\u00b2j\u00a1\u00ac\u007f\u00d4\u0010\u00f7\u00af^M\u00d3\u00d9\u00ed\u00c2\u008e\u00a5\u0006l\u00e4\u00d6\u00d2\\\u0010\tB\u00ca\u00d2\u00c2\u00da\u0015\u00ae)\u0016\u00af\u008a\u00e0\u00f4g\u00ad\u0010X\u0099P0\u00ffow\u0099\u00ff^\u00db\u0003x\u00bdz\u00d4\u0010\u00ffh\u009b\u009fJ0s\u00a9\u00da\u00b6e\u00d8$kg\u000f\u0010=\u00ec\u00c3-\u00dcn\u009d\u00d2\u00a3\u0094[#X\u00c1>F\u0010\r\u00abX#\u00f8?\u00076D8Ad\u0093\u00d0Di";
                var8_6 = "]\u00cc\u00af\u0017t$\u00d2\u00d1\u00f3\u008f\u00c1+\u00af\u00d6\u008d\u0080\u00c1J\u0015?\u00d05\u00d5\u001b\u00e2\u0010\u009eCj(\u00ab\u0088\u0010\u00e5w\u00bbQEz\u0098\u00c1\u0098\u00a1:{\u00ac\u00b3\u00faZ\u0010\u00eaF[+5\u00ee\u00fc\u00d6\u00f8{\u00d2A\u00cc\u00d6\u00a1\u0086\u0018\u0001\u00d5\u0019\u00c2\u00952\u00c1\u00d9V\u00de\u00f7U;\u0094;\\\u00d5\u0091\u00172\u00ab\u0095\u000f\u0015 G\u009b\u00e73[^\u00c96\u008f\u00af\u00a1\u00b3\u00a1\u009a\u00df\u0086\u00afu\u00d8\u0080N\u00b5\u00a3[2\u00c5\u00b2j\u00a1\u00ac\u007f\u00d4\u0010\u00f7\u00af^M\u00d3\u00d9\u00ed\u00c2\u008e\u00a5\u0006l\u00e4\u00d6\u00d2\\\u0010\tB\u00ca\u00d2\u00c2\u00da\u0015\u00ae)\u0016\u00af\u008a\u00e0\u00f4g\u00ad\u0010X\u0099P0\u00ffow\u0099\u00ff^\u00db\u0003x\u00bdz\u00d4\u0010\u00ffh\u009b\u009fJ0s\u00a9\u00da\u00b6e\u00d8$kg\u000f\u0010=\u00ec\u00c3-\u00dcn\u009d\u00d2\u00a3\u0094[#X\u00c1>F\u0010\r\u00abX#\u00f8?\u00076D8Ad\u0093\u00d0Di".length();
                var5_7 = 32;
                var4_8 = -1;
lbl24:
                // 2 sources

                while (true) {
                    v3 = ++var4_8;
                    v4 = var6_5.substring(v3, v3 + var5_7);
                    v5 = -1;
                    break block10;
                    break;
                }
lbl29:
                // 1 sources

                while (true) {
                    var9_3[var7_4++] = 3N.a(var10_9).intern();
                    if ((var4_8 += var5_7) < var8_6) {
                        var5_7 = var6_5.charAt(var4_8);
                        ** continue;
                    }
                    var6_5 = "\u00bd\u00a6\u00d9\u00c5J\u00a4\u001b\u0002\u00ab\u00ba\u0080{\u00d4\u001c\u00f8al\u0080\u00d1\u0083xi\u008dp\u00f8\u009e\u0082\u0081\u00f9\u00f14\u00b6\u0018CPD2F\u00a4\u0010\u009a4U\u001a\u00be\u00a3\u0018?\u0006\u0090j\u00e8\u00cd\u0005\u00d1@>";
                    var8_6 = "\u00bd\u00a6\u00d9\u00c5J\u00a4\u001b\u0002\u00ab\u00ba\u0080{\u00d4\u001c\u00f8al\u0080\u00d1\u0083xi\u008dp\u00f8\u009e\u0082\u0081\u00f9\u00f14\u00b6\u0018CPD2F\u00a4\u0010\u009a4U\u001a\u00be\u00a3\u0018?\u0006\u0090j\u00e8\u00cd\u0005\u00d1@>".length();
                    var5_7 = 32;
                    var4_8 = -1;
lbl38:
                    // 2 sources

                    while (true) {
                        v6 = ++var4_8;
                        v4 = var6_5.substring(v6, v6 + var5_7);
                        v5 = 0;
                        break block10;
                        break;
                    }
                    break;
                }
lbl43:
                // 1 sources

                while (true) {
                    var9_3[var7_4++] = 3N.a(var10_9).intern();
                    if ((var4_8 += var5_7) < var8_6) {
                        var5_7 = var6_5.charAt(var4_8);
                        ** continue;
                    }
                    break block11;
                    break;
                }
            }
            var10_9 = var2_1.doFinal(v4.getBytes("ISO-8859-1"));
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
        3N.b = var9_3;
        3N.c = new String[13];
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
            int n3 = ( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 3N.class, 1549)) & byArray[i];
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
        int n2 = n ^ (int)(l & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3N.class, 13166))) ^ ( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 3N.class, 1550));
        if (c[n2] == null) {
            Object[] objectArray;
            try {
                Long l2 = Thread.currentThread().threadId();
                objectArray = (Object[])d.get(l2);
                if (objectArray == null) {
                    objectArray = new Object[]{Cipher.getInstance( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 3N.class, 7720)), SecretKeyFactory.getInstance( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 3N.class, 7721)), new IvParameterSpec(new byte[8])};
                    d.put(l2, objectArray);
                }
            }
            catch (Exception exception) {
                throw new RuntimeException( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 3N.class, 7722), exception);
            }
            byte[] byArray = new byte[8];
            byArray[0] = (byte)(l >>> 56);
            for (int i = 1; i < 8; ++i) {
                byArray[i] = (byte)(l << i * 8 >>> 56);
            }
            DESKeySpec dESKeySpec = new DESKeySpec(byArray);
            SecretKey secretKey = ((SecretKeyFactory)objectArray[1]).generateSecret(dESKeySpec);
            ((Cipher)objectArray[0]).init(2, (Key)secretKey, (IvParameterSpec)objectArray[2]);
            byte[] byArray2 = b[n2].getBytes( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 3N.class, 7723));
            3N.c[n2] = 3N.a(((Cipher)objectArray[0]).doFinal(byArray2));
        }
        return c[n2];
    }

    private static Object a(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, Object[] objectArray) {
        int n = (Integer)objectArray[0];
        long l = (Long)objectArray[1];
        String string2 = 3N.a(n, l);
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
            throw new RuntimeException(( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 3N.class, 7724)) + ( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 3N.class, 7725)) + string + ( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 3N.class, 7726)) + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    private static int a(long l, long l2) {
        int n;
        int n2;
        int n3 = (int)((l ^= l2 << 48 | l2) >>> 46);
        if (f[n3] != null) {
            return n3;
        }
        Object object = e[n3];
        if (!(object instanceof String)) {
            return n3;
        }
        int n4 = 0;
        n4 = switch ((int)(l >>> 42 & 0x3FL)) {
            case 0 -> 56;
            case 1 -> 23;
            case 2 -> 40;
            case 3 -> 24;
            case 4 -> 43;
            case 5 -> 13;
            case 6 -> 10;
            case 7 -> 53;
            case 8 -> 51;
            case 9 -> 55;
            case 10 -> 4;
            case 11 -> 9;
            case 12 -> 0;
            case 13 -> 42;
            case 14 -> 63;
            case 15 -> 32;
            case 16 -> 7;
            case 17 -> 58;
            case 18 -> 62;
            case 19 -> 3;
            case 20 -> 33;
            case 21 -> 52;
            case 22 -> 61;
            case 23 -> 39;
            case 24 -> 29;
            case 25 -> 44;
            case 26 -> 57;
            case 27 -> 17;
            case 28 -> 48;
            case 29 -> 22;
            case 30 -> 30;
            case 31 -> 47;
            case 32 -> 8;
            case 33 -> 34;
            case 34 -> 16;
            case 35 -> 41;
            case 36 -> 26;
            case 37 -> 2;
            case 38 -> 15;
            case 39 -> 11;
            case 40 -> 60;
            case 41 -> 28;
            case 42 -> 14;
            case 43 -> 12;
            case 44 -> 45;
            case 45 -> 5;
            case 46 -> 27;
            case 47 -> 50;
            case 48 -> 6;
            case 49 -> 21;
            case 50 -> 18;
            case 51 -> 20;
            case 52 -> 36;
            case 53 -> 37;
            case 54 -> 19;
            case 55 -> 54;
            case 56 -> 49;
            case 57 -> 46;
            case 58 -> 59;
            case 59 -> 31;
            case 60 -> 1;
            case 61 -> 35;
            case 62 -> 38;
            default -> 25;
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
        3N.f[n3] = new String(cArray);
        return n3;
    }

    private static void a() {
        Object[] objectArray = e;
        e[0] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 3N.class, 7727);
        objectArray[1] = Integer.TYPE;
        3N.f[1] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 3N.class, 7728);
        objectArray[2] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 3N.class, 7729);
        objectArray[3] = Boolean.TYPE;
        3N.f[3] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 3N.class, 7730);
        objectArray[4] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 3N.class, 7731);
        objectArray[5] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 3N.class, 7732);
        objectArray[6] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 3N.class, 7733);
        objectArray[7] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 3N.class, 7734);
        objectArray[8] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 3N.class, 7735);
        objectArray[9] = Void.TYPE;
        3N.f[9] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 3N.class, 7736);
        objectArray[10] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 3N.class, 7737);
        objectArray[11] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 3N.class, 7738);
        objectArray[12] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 3N.class, 7739);
        objectArray[13] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 3N.class, 7740);
        objectArray[14] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 3N.class, 7741);
        objectArray[15] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 3N.class, 7742);
        objectArray[16] = Long.TYPE;
        3N.f[16] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 3N.class, 7743);
        objectArray[17] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 3N.class, 7744);
        objectArray[18] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 3N.class, 7745);
        objectArray[19] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 3N.class, 7746);
        objectArray[20] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 3N.class, 7747);
        objectArray[21] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 3N.class, 7748);
        objectArray[22] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 3N.class, 7749);
        objectArray[23] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 3N.class, 7750);
        objectArray[24] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 3N.class, 7751);
        objectArray[25] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 3N.class, 7752);
        objectArray[26] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 3N.class, 7753);
        objectArray[27] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 3N.class, 7754);
        objectArray[28] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 3N.class, 7755);
        objectArray[29] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 3N.class, 7756);
        objectArray[30] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 3N.class, 7757);
        objectArray[31] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 3N.class, 7758);
        objectArray[32] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 3N.class, 7759);
        objectArray[33] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 3N.class, 7760);
        objectArray[34] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 3N.class, 7761);
        objectArray[35] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 3N.class, 7762);
        objectArray[36] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 3N.class, 7763);
        objectArray[37] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 3N.class, 7764);
        objectArray[38] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 3N.class, 7765);
        objectArray[39] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 3N.class, 7766);
        objectArray[40] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 3N.class, 7767);
        objectArray[41] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 3N.class, 7768);
        Object[] objectArray2 = objectArray;
        objectArray[42] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 3N.class, 7769);
    }

    private static Class b(long l, long l2) {
        Object object;
        Class<?> clazz;
        block2: {
            clazz = null;
            int n = 3N.a(l, l2);
            object = e[n];
            try {
                if (!(object instanceof String)) break block2;
                3N.e[n] = clazz = Class.forName(f[n]);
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
        Field field = 3N.a(clazz, string, clazz2);
        if (field != null) {
            return field;
        }
        Class<?>[] classArray = clazz.getInterfaces();
        if (classArray != null) {
            for (int i = 0; i < classArray.length; ++i) {
                field = 3N.b(classArray[i], string, clazz2);
                if (field == null) continue;
                return field;
            }
        }
        return null;
    }

    private static Field c(long l, long l2) {
        int n = 3N.a(l, l2);
        Object object = e[n];
        if (object instanceof String) {
            String string = f[n];
            int n2 = string.indexOf(8);
            Class clazz = 3N.b(Long.parseLong(string.substring(0, n2), 36), 0L);
            int n3 = string.indexOf(8, ++n2);
            String string2 = string.substring(n2, n3);
            Class clazz2 = 3N.b(Long.parseLong(string.substring(++n3), 36), 0L);
            Class clazz3 = clazz;
            while (true) {
                Field field;
                if ((field = 3N.a(clazz3, string2, clazz2)) != null) {
                    3N.e[n] = field;
                    return field;
                }
                Class<?>[] classArray = clazz3.getInterfaces();
                if (classArray != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        field = 3N.b(classArray[i], string2, clazz2);
                        if (field == null) continue;
                        3N.e[n] = field;
                        return field;
                    }
                }
                if (clazz3.getName().equals( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 3N.class, 7770))) break;
                if ((clazz3 = clazz3.getSuperclass()) != null) continue;
                clazz3 = 3N.b( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3N.class, 13167), 0L);
            }
            StringBuffer stringBuffer = new StringBuffer();
            stringBuffer.append( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 3N.class, 7771)).append(clazz.getName()).append(' ').append(clazz2.getName()).append(' ').append(string2);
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
        Method method = 3N.a(clazz, string, clazz2, n, classArray);
        if (method != null) {
            return method;
        }
        Class<?>[] classArray2 = clazz.getInterfaces();
        if (classArray2 != null) {
            for (int i = 0; i < classArray2.length; ++i) {
                method = 3N.b(classArray2[i], string, clazz2, n, classArray);
                if (method == null) continue;
                return method;
            }
        }
        return null;
    }

    private static Method d(long l, long l2) {
        int n = 3N.a(l, l2);
        Object object = e[n];
        if (object instanceof String) {
            Class<?>[] classArray;
            Class clazz;
            Class clazz2;
            Class[] classArray2;
            int n2;
            String string;
            Class clazz3;
            block10: {
                String string2 = f[n];
                int n3 = string2.indexOf(8);
                clazz3 = 3N.b(Long.parseLong(string2.substring(0, n3), 36), 0L);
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
                    clazz2 = 3N.b(Long.parseLong(string2.substring(n6, n7), 36), 0L);
                    if (i < n2) {
                        classArray2[i] = clazz2;
                    }
                    n6 = n7 + 1;
                }
                clazz = clazz3;
                do {
                    if ((classArray = 3N.a(clazz, string, clazz2, n2, classArray2)) != null) {
                        3N.e[n] = classArray;
                        return classArray;
                    }
                    if (clazz.getName().equals( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 3N.class, 7772))) break block10;
                } while ((clazz = clazz.getSuperclass()) != null);
                clazz = 3N.b( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3N.class, 13168), 0L);
            }
            clazz = clazz3;
            while (true) {
                if ((classArray = clazz.getInterfaces()) != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        Method method = 3N.b(classArray[i], string, clazz2, n2, classArray2);
                        if (method == null) continue;
                        3N.e[n] = method;
                        return method;
                    }
                }
                if (clazz.getName().equals( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 3N.class, 7773))) break;
                if ((clazz = clazz.getSuperclass()) != null) continue;
                clazz = 3N.b( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3N.class, 13169), 0L);
            }
            StringBuffer stringBuffer = new StringBuffer();
            stringBuffer.append( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 3N.class, 7774)).append(clazz3.getName()).append(' ').append(clazz2.getName()).append(' ').append(string).append('(');
            int n8 = 0;
            while (n8 < n2) {
                stringBuffer.append(classArray2[n8].getName());
                if (++n8 >= n2) continue;
                stringBuffer.append( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 3N.class, 7775));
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
            if (c == '$' || c == '\u00e7' || c == ( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 3N.class, 1551)) || c == 'p') {
                field = 3N.c(l, l2);
                Class<?> clazz = field.getDeclaringClass();
                String string2 = field.getName();
                Class<?> clazz2 = field.getType();
                methodHandle = c == '$' ? lookup.findGetter(clazz, string2, clazz2) : (c == '\u00e7' ? lookup.findSetter(clazz, string2, clazz2) : (c == ( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 3N.class, 1552)) ? lookup.findStaticGetter(clazz, string2, clazz2) : lookup.findStaticSetter(clazz, string2, clazz2)));
            } else {
                method = 3N.d(l, l2);
                Class<?> clazz = method.getDeclaringClass();
                String string3 = method.getName();
                MethodType methodType2 = MethodType.methodType(method.getReturnType(), method.getParameterTypes());
                methodHandle = c == 'N' ? lookup.findVirtual(clazz, string3, methodType2) : (c == '\u00d2' ? lookup.findStatic(clazz, string3, methodType2) : lookup.findSpecial(clazz, string3, methodType2, clazz));
            }
            return MethodHandles.dropArguments(methodHandle, methodType.parameterCount() - 2, new Class[]{Long.TYPE, Long.TYPE});
        }
        catch (Exception exception) {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append(exception.getClass().getName()).append( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 3N.class, 7776)).append(field != null ? field.toString() : (method != null ? method.toString() : ( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 3N.class, 7777)))).append( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 3N.class, 7778)).append(exception.toString());
            throw new RuntimeException(stringBuilder.toString());
        }
    }

    private static Object a(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, MethodType methodType, Object[] objectArray) {
        int n = objectArray.length - 2;
        long l = (Long)objectArray[n];
        long l2 = (Long)objectArray[++n];
        MethodHandle methodHandle = 3N.a(lookup, mutableCallSite, string, methodType, l, l2);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(methodHandle, methodType));
        return methodHandle.asSpreader(Object[].class, objectArray.length).invoke(objectArray);
    }

    private static CallSite b(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        try {
            mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(cfr_ldc_1().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string, methodType), methodType));
        }
        catch (Exception exception) {
            throw new RuntimeException(( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 3N.class, 7779)) + ( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 3N.class, 7780)) + string + ( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 3N.class, 7781)) + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle cfr_ldc_0() {
        try {
            return MethodHandles.lookup().findStatic(3N.class, "a", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/Object;", null));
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
            return MethodHandles.lookup().findStatic(3N.class, "a", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;[Ljava/lang/Object;)Ljava/lang/Object;", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }
}

