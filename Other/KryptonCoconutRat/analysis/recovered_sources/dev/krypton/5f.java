/*
 * Decompiled with CFR 0.152.
 */
package dev.krypton;

import a.b804821ee8d998c32.a;
import dev.krypton.0Z;
import dev.krypton.0a;
import dev.krypton.2Q;
import dev.krypton.3T;
import dev.krypton.4X;
import dev.krypton.4j;
import dev.krypton.5u;
import dev.krypton.9J;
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

/*
 * Illegal identifiers - consider using --renameillegalidents true
 * Uses jvm11+ dynamic constants - pseudocode provided - see https://www.benf.org/other/cfr/dynamic-constants.html
 */
public class 5f
extends 5u {
    private 4j 6;
    private 4j 0;
    private 4j 2;
    private 4j 4;
    private 4X 5;
    private boolean 3;
    private boolean 9;
    private boolean 8;
    private static final long b;
    private static final long[] c;
    private static final Integer[] d;
    private static final Map e;
    private static final Object[] i;
    private static final String[] j;
    private static transient /* synthetic */ String mBeSVfnwuq = "LW+1JyYu6mHVMTAY5UwneZMFiBc3gyeJo7/AqXBycJU=";

    public 5f(int n, char c, int n2) {
        long l = ((long)n << 32 | (long)c << 48 >>> 32 | (long)n2 << 48 >>> 48) ^ b;
        long l2 = (l ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5f.class, 30017))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5f.class, 30018));
        super(l2);
    }

    @Override
    public native void 0(Object[] var1);

    @3T
    public void 2(0a a2) {
        block79: {
            5f f;
            long l;
            block78: {
                CallSite callSite;
                block75: {
                    0Z[] zArray;
                    block77: {
                        block76: {
                            CallSite callSite2;
                            long l2;
                            long l3;
                            block73: {
                                block74: {
                                    CallSite callSite3;
                                    long l4;
                                    block70: {
                                        5f f2;
                                        block72: {
                                            block71: {
                                                block69: {
                                                    CallSite callSite4;
                                                    block66: {
                                                        5f f3;
                                                        block68: {
                                                            block67: {
                                                                CallSite callSite5;
                                                                block65: {
                                                                    5f f4;
                                                                    block63: {
                                                                        block64: {
                                                                            5f f5;
                                                                            block61: {
                                                                                block62: {
                                                                                    long l5 = l = b ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5f.class, 30019));
                                                                                    l4 = (l5 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5f.class, 30020))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5f.class, 30021));
                                                                                    l3 = (l5 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5f.class, 30022))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5f.class, 30023));
                                                                                    l2 = (l5 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5f.class, 30024))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5f.class, 30025));
                                                                                    zArray = 9J.5();
                                                                                    try {
                                                                                        try {
                                                                                            f5 = this;
                                                                                            if (zArray == null) break block61;
                                                                                            if (5f.c("E", (Object)5f.c("E", (Object)f5, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5f.class, 30026)), (long)l), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5f.class, 30027)), (long)l) != null) break block62;
                                                                                        }
                                                                                        catch (2Q q) {
                                                                                            throw 5f.a(q);
                                                                                        }
                                                                                        return;
                                                                                    }
                                                                                    catch (2Q q) {
                                                                                        throw 5f.a(q);
                                                                                    }
                                                                                }
                                                                                f5 = this;
                                                                            }
                                                                            CallSite callSite6 = 5f.c("J", (Object)5f.c("E", (Object)5f.c("E", (Object)f5, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5f.class, 30028)), (long)l), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5f.class, 30029)), (long)l), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5f.class, 30030)), (long)l);
                                                                            try {
                                                                                try {
                                                                                    try {
                                                                                        try {
                                                                                            f4 = this;
                                                                                            if (zArray == null) break block63;
                                                                                            if (5f.c("J", (Object)5f.c("E", (Object)f4, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5f.class, 30031)), (long)l), (long)l3, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5f.class, 30032)), (long)l) == false) break block64;
                                                                                        }
                                                                                        catch (2Q q) {
                                                                                            throw 5f.a(q);
                                                                                        }
                                                                                        callSite5 = 5f.c("E", (Object)this, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5f.class, 30033)), (long)l);
                                                                                        if (zArray == null) break block65;
                                                                                    }
                                                                                    catch (2Q q) {
                                                                                        throw 5f.a(q);
                                                                                    }
                                                                                    if (5f.c("J", (Object)5f.c("E", (Object)callSite5, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5f.class, 30034)), (long)l), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5f.class, 30035)), (long)l) == false) break block64;
                                                                                }
                                                                                catch (2Q q) {
                                                                                    throw 5f.a(q);
                                                                                }
                                                                                return;
                                                                            }
                                                                            catch (2Q q) {
                                                                                throw 5f.a(q);
                                                                            }
                                                                        }
                                                                        f4 = this;
                                                                    }
                                                                    callSite5 = 5f.c("E", (Object)f4, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5f.class, 30036)), (long)l);
                                                                }
                                                                try {
                                                                    try {
                                                                        try {
                                                                            try {
                                                                                try {
                                                                                    try {
                                                                                        callSite4 = 5f.c("E", (Object)callSite5, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5f.class, 30037)), (long)l);
                                                                                        if (zArray == null) break block66;
                                                                                        if (5f.c("J", (Object)5f.c("J", (Object)callSite4, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5f.class, 30038)), (long)l), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5f.class, 30039)), (long)l) == 5f.c("D", (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5f.class, 30040)), (long)l)) break block67;
                                                                                    }
                                                                                    catch (2Q q) {
                                                                                        throw 5f.a(q);
                                                                                    }
                                                                                    f3 = this;
                                                                                    if (zArray == null) break block68;
                                                                                }
                                                                                catch (2Q q) {
                                                                                    throw 5f.a(q);
                                                                                }
                                                                                if (5f.c("J", (Object)5f.c("E", (Object)f3, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5f.class, 30041)), (long)l), (long)l3, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5f.class, 30042)), (long)l) == false) break block67;
                                                                            }
                                                                            catch (2Q q) {
                                                                                throw 5f.a(q);
                                                                            }
                                                                            f3 = this;
                                                                            if (zArray == null) break block68;
                                                                        }
                                                                        catch (2Q q) {
                                                                            throw 5f.a(q);
                                                                        }
                                                                        if (5f.c("E", (Object)f3, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5f.class, 30043)), (long)l) != false) break block67;
                                                                    }
                                                                    catch (2Q q) {
                                                                        throw 5f.a(q);
                                                                    }
                                                                    5f.c("\u00ed", (Object)this, (boolean)5f.a("h", (int)( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 5f.class, 3418)), (long)(( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5f.class, 30044)) ^ l)), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5f.class, 30045)), (long)l);
                                                                    Object[] objectArray = new Object[2];
                                                                    objectArray[1] = l2;
                                                                    objectArray[0] = 5f.c("D", (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5f.class, 30046)), (long)l);
                                                                    5f.c("s", (Object)objectArray, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5f.class, 30047)), (long)l);
                                                                }
                                                                catch (2Q q) {
                                                                    throw 5f.a(q);
                                                                }
                                                            }
                                                            f3 = this;
                                                        }
                                                        try {
                                                            callSite3 = 5f.c("E", (Object)f3, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5f.class, 30048)), (long)l);
                                                            if (zArray == null) break block69;
                                                            callSite4 = 5f.c("E", (Object)callSite3, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5f.class, 30049)), (long)l);
                                                        }
                                                        catch (2Q q) {
                                                            throw 5f.a(q);
                                                        }
                                                    }
                                                    try {
                                                        if (5f.c("J", (Object)5f.c("J", (Object)callSite4, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5f.class, 30050)), (long)l), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5f.class, 30051)), (long)l) == 5f.c("D", (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5f.class, 30052)), (long)l)) {
                                                            5f.c("\u00ed", (Object)this, (boolean)5f.a("h", (int)( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 5f.class, 3419)), (long)(( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5f.class, 30053)) ^ l)), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5f.class, 30054)), (long)l);
                                                        }
                                                    }
                                                    catch (2Q q) {
                                                        throw 5f.a(q);
                                                    }
                                                    callSite3 = 5f.c("E", (Object)this, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5f.class, 30055)), (long)l);
                                                }
                                                try {
                                                    try {
                                                        try {
                                                            try {
                                                                try {
                                                                    try {
                                                                        if (zArray == null) break block70;
                                                                        Object[] objectArray = new Object[1];
                                                                        objectArray[0] = l4;
                                                                        if (!((double)5f.c("J", (Object)5f.c("E", (Object)callSite3, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5f.class, 30056)), (long)l), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5f.class, 30057)), (long)l) <= 5f.c("J", (Object)5f.c("E", (Object)this, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5f.class, 30058)), (long)l), (Object)objectArray, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5f.class, 30059)), (long)l))) break block71;
                                                                    }
                                                                    catch (2Q q) {
                                                                        throw 5f.a(q);
                                                                    }
                                                                    f2 = this;
                                                                    if (zArray == null) break block72;
                                                                }
                                                                catch (2Q q) {
                                                                    throw 5f.a(q);
                                                                }
                                                                if (5f.c("J", (Object)5f.c("E", (Object)f2, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5f.class, 30060)), (long)l), (long)l3, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5f.class, 30061)), (long)l) == false) break block71;
                                                            }
                                                            catch (2Q q) {
                                                                throw 5f.a(q);
                                                            }
                                                            f2 = this;
                                                            if (zArray == null) break block72;
                                                        }
                                                        catch (2Q q) {
                                                            throw 5f.a(q);
                                                        }
                                                        if (5f.c("E", (Object)f2, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5f.class, 30062)), (long)l) != false) break block71;
                                                    }
                                                    catch (2Q q) {
                                                        throw 5f.a(q);
                                                    }
                                                    5f.c("\u00ed", (Object)this, (boolean)5f.a("h", (int)( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 5f.class, 3420)), (long)(( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5f.class, 30063)) ^ l)), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5f.class, 30064)), (long)l);
                                                    Object[] objectArray = new Object[2];
                                                    objectArray[1] = l2;
                                                    objectArray[0] = 5f.c("D", (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5f.class, 30065)), (long)l);
                                                    5f.c("s", (Object)objectArray, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5f.class, 30066)), (long)l);
                                                }
                                                catch (2Q q) {
                                                    throw 5f.a(q);
                                                }
                                            }
                                            f2 = this;
                                        }
                                        callSite3 = 5f.c("E", (Object)f2, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5f.class, 30067)), (long)l);
                                    }
                                    try {
                                        try {
                                            callSite2 = 5f.c("E", (Object)callSite3, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5f.class, 30068)), (long)l);
                                            if (zArray == null) break block73;
                                            Object[] objectArray = new Object[1];
                                            objectArray[0] = l4;
                                            if (!((double)5f.c("J", (Object)callSite2, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5f.class, 30069)), (long)l) > 5f.c("J", (Object)5f.c("E", (Object)this, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5f.class, 30070)), (long)l), (Object)objectArray, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5f.class, 30071)), (long)l))) break block74;
                                        }
                                        catch (2Q q) {
                                            throw 5f.a(q);
                                        }
                                        5f.c("\u00ed", (Object)this, (boolean)5f.a("h", (int)( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 5f.class, 3421)), (long)(( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5f.class, 30072)) ^ l)), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5f.class, 30073)), (long)l);
                                    }
                                    catch (2Q q) {
                                        throw 5f.a(q);
                                    }
                                }
                                try {
                                    callSite = 5f.c("E", (Object)this, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5f.class, 30074)), (long)l);
                                    if (zArray == null) break block75;
                                    callSite2 = 5f.c("E", (Object)callSite, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5f.class, 30075)), (long)l);
                                }
                                catch (2Q q) {
                                    throw 5f.a(q);
                                }
                            }
                            try {
                                try {
                                    try {
                                        try {
                                            try {
                                                if (5f.c("J", (Object)callSite2, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5f.class, 30076)), (long)l) != false) break block76;
                                                f = this;
                                                if (zArray == null) break block77;
                                            }
                                            catch (2Q q) {
                                                throw 5f.a(q);
                                            }
                                            if (5f.c("J", (Object)5f.c("E", (Object)f, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5f.class, 30077)), (long)l), (long)l3, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5f.class, 30078)), (long)l) == false) break block76;
                                        }
                                        catch (2Q q) {
                                            throw 5f.a(q);
                                        }
                                        f = this;
                                        if (zArray == null) break block77;
                                    }
                                    catch (2Q q) {
                                        throw 5f.a(q);
                                    }
                                    if (5f.c("E", (Object)f, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5f.class, 30079)), (long)l) != false) break block76;
                                }
                                catch (2Q q) {
                                    throw 5f.a(q);
                                }
                                5f.c("\u00ed", (Object)this, (boolean)5f.a("h", (int)( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 5f.class, 3422)), (long)(( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5f.class, 30080)) ^ l)), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5f.class, 30081)), (long)l);
                                Object[] objectArray = new Object[2];
                                objectArray[1] = l2;
                                objectArray[0] = 5f.c("D", (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5f.class, 30082)), (long)l);
                                5f.c("s", (Object)objectArray, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5f.class, 30083)), (long)l);
                            }
                            catch (2Q q) {
                                throw 5f.a(q);
                            }
                        }
                        f = this;
                    }
                    try {
                        if (zArray == null) break block78;
                        callSite = 5f.c("E", (Object)f, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5f.class, 30084)), (long)l);
                    }
                    catch (2Q q) {
                        throw 5f.a(q);
                    }
                }
                try {
                    if (5f.c("J", (Object)5f.c("E", (Object)callSite, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5f.class, 30085)), (long)l), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5f.class, 30086)), (long)l) == false) break block79;
                    f = this;
                }
                catch (2Q q) {
                    throw 5f.a(q);
                }
            }
            5f.c("\u00ed", (Object)f, (boolean)5f.a("h", (int)( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 5f.class, 3423)), (long)(( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5f.class, 30087)) ^ l)), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5f.class, 30088)), (long)l);
        }
    }

    /*
     * Unable to fully structure code
     */
    static {
        block9: {
            block8: {
                a.init(5f.class, 65);
                5f.b = dev.krypton.d.a(1662501012900044718L, 2930213387409733256L, MethodHandles.lookup().lookupClass()).a(29747201871238L);
                5f.i = new Object[50];
                5f.j = new String[50];
                5f.b();
                5f.e = new HashMap<K, V>(13);
                var0 = 5f.b ^ 123349762236248L;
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
                var6_5 = "\u00a9\u00e6\u00eb\u0085\u00a6\f\u0093\u00b1\u000baf\u00b3\u008c\u0018\u00c4\u009c\u0098\u00ef\u0014\u00c8\u00ba-\u00d6\u00ee\u00ef_\u0007f@U\u00b5D\u00f7\u009e\u00cf\u00cey\u001en\u00b0\u00e7\r5lZ\u00ab\u00dc\u00abg\u00a2zF\u0081\u0096\u0083W\u0088\u00ee\u0000\u00ed\u0015\u0085\u0097\u00f2";
                var7_6 = "\u00a9\u00e6\u00eb\u0085\u00a6\f\u0093\u00b1\u000baf\u00b3\u008c\u0018\u00c4\u009c\u0098\u00ef\u0014\u00c8\u00ba-\u00d6\u00ee\u00ef_\u0007f@U\u00b5D\u00f7\u009e\u00cf\u00cey\u001en\u00b0\u00e7\r5lZ\u00ab\u00dc\u00abg\u00a2zF\u0081\u0096\u0083W\u0088\u00ee\u0000\u00ed\u0015\u0085\u0097\u00f2".length();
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
                    var6_5 = "JdOz\u00d1\u00c1\u000b\u00d7\u000ey\nZ\u00cd\u008a\u00e4e";
                    var7_6 = "JdOz\u00d1\u00c1\u000b\u00d7\u000ey\nZ\u00cd\u008a\u00e4e".length();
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
        5f.c = var8_3;
        5f.d = new Integer[10];
    }

    private static 2Q a(2Q q) {
        return q;
    }

    private static int a(int n, long l) {
        int n2 = n ^ (int)(l & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5f.class, 30089))) ^ 0x89;
        if (d[n2] == null) {
            byte[] byArray;
            byte[] byArray2 = new byte[]{(byte)(l >>> 56), (byte)(l >>> 48), (byte)(l >>> 40), (byte)(l >>> 32), (byte)(l >>> 24), (byte)(l >>> 16), (byte)(l >>> 8), (byte)l};
            long l2 = c[n2];
            byte[] byArray3 = new byte[]{(byte)(l2 >>> 56), (byte)(l2 >>> 48), (byte)(l2 >>> 40), (byte)(l2 >>> 32), (byte)(l2 >>> 24), (byte)(l2 >>> 16), (byte)(l2 >>> 8), (byte)l2};
            Long l3 = Thread.currentThread().threadId();
            Object[] objectArray = (Object[])e.get(l3);
            try {
                if (objectArray == null) {
                    objectArray = new Object[]{Cipher.getInstance( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5f.class, 17216)), SecretKeyFactory.getInstance( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5f.class, 17217)), new IvParameterSpec(new byte[8])};
                    e.put(l3, objectArray);
                }
                DESKeySpec dESKeySpec = new DESKeySpec(byArray2);
                SecretKey secretKey = ((SecretKeyFactory)objectArray[1]).generateSecret(dESKeySpec);
                Cipher cipher = (Cipher)objectArray[0];
                cipher.init(2, (Key)secretKey, (IvParameterSpec)objectArray[2]);
                byArray = cipher.doFinal(byArray3);
            }
            catch (Exception exception) {
                throw new RuntimeException( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5f.class, 17218), exception);
            }
            int n3 = (byArray[4] & ( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 5f.class, 3424))) << 24 | (byArray[5] & ( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 5f.class, 3425))) << 16 | (byArray[6] & ( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 5f.class, 3426))) << 8 | byArray[7] & ( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 5f.class, 3427));
            5f.d[n2] = n3;
        }
        return d[n2];
    }

    private static int a(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, Object[] objectArray) {
        int n = (Integer)objectArray[0];
        long l = (Long)objectArray[1];
        int n2 = 5f.a(n, l);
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
            throw new RuntimeException(( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5f.class, 17219)) + ( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5f.class, 17220)) + string + ( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5f.class, 17221)) + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    private static native int e(long var0, long var2);

    private static void b() {
        Object[] objectArray = i;
        i[0] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5f.class, 17222);
        objectArray[1] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5f.class, 17223);
        objectArray[2] = Double.TYPE;
        5f.j[2] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5f.class, 17224);
        objectArray[3] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5f.class, 17225);
        objectArray[4] = Float.TYPE;
        5f.j[4] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5f.class, 17226);
        objectArray[5] = Boolean.TYPE;
        5f.j[5] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5f.class, 17227);
        objectArray[6] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5f.class, 17228);
        objectArray[7] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5f.class, 17229);
        objectArray[8] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5f.class, 17230);
        objectArray[9] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5f.class, 17231);
        objectArray[10] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5f.class, 17232);
        objectArray[11] = Long.TYPE;
        5f.j[11] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5f.class, 17233);
        objectArray[12] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5f.class, 17234);
        objectArray[13] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5f.class, 17235);
        objectArray[14] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5f.class, 17236);
        objectArray[15] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5f.class, 17237);
        objectArray[16] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5f.class, 17238);
        objectArray[17] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5f.class, 17239);
        objectArray[18] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5f.class, 17240);
        objectArray[19] = Void.TYPE;
        5f.j[19] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5f.class, 17241);
        objectArray[20] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5f.class, 17242);
        objectArray[21] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5f.class, 17243);
        objectArray[22] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5f.class, 17244);
        objectArray[23] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5f.class, 17245);
        objectArray[24] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5f.class, 17246);
        objectArray[25] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5f.class, 17247);
        objectArray[26] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5f.class, 17248);
        objectArray[27] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5f.class, 17249);
        objectArray[28] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5f.class, 17250);
        objectArray[29] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5f.class, 17251);
        objectArray[30] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5f.class, 17252);
        objectArray[31] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5f.class, 17253);
        objectArray[32] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5f.class, 17254);
        objectArray[33] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5f.class, 17255);
        objectArray[34] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5f.class, 17256);
        objectArray[35] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5f.class, 17257);
        objectArray[36] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5f.class, 17258);
        objectArray[37] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5f.class, 17259);
        objectArray[38] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5f.class, 17260);
        objectArray[39] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5f.class, 17261);
        objectArray[40] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5f.class, 17262);
        objectArray[41] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5f.class, 17263);
        objectArray[42] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5f.class, 17264);
        objectArray[43] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5f.class, 17265);
        objectArray[44] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5f.class, 17266);
        objectArray[45] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5f.class, 17267);
        objectArray[46] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5f.class, 17268);
        objectArray[47] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5f.class, 17269);
        objectArray[48] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5f.class, 17270);
        Object[] objectArray2 = objectArray;
        objectArray[49] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5f.class, 17271);
    }

    private static Class f(long l, long l2) {
        Object object;
        Class<?> clazz;
        block2: {
            clazz = null;
            int n = 5f.e(l, l2);
            object = i[n];
            try {
                if (!(object instanceof String)) break block2;
                5f.i[n] = clazz = Class.forName(j[n]);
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
        Field field = 5f.c(clazz, string, clazz2);
        if (field != null) {
            return field;
        }
        Class<?>[] classArray = clazz.getInterfaces();
        if (classArray != null) {
            for (int i = 0; i < classArray.length; ++i) {
                field = 5f.d(classArray[i], string, clazz2);
                if (field == null) continue;
                return field;
            }
        }
        return null;
    }

    private static Field g(long l, long l2) {
        int n = 5f.e(l, l2);
        Object object = i[n];
        if (object instanceof String) {
            String string = j[n];
            int n2 = string.indexOf(8);
            Class clazz = 5f.f(Long.parseLong(string.substring(0, n2), 36), 0L);
            int n3 = string.indexOf(8, ++n2);
            String string2 = string.substring(n2, n3);
            Class clazz2 = 5f.f(Long.parseLong(string.substring(++n3), 36), 0L);
            Class clazz3 = clazz;
            while (true) {
                Field field;
                if ((field = 5f.c(clazz3, string2, clazz2)) != null) {
                    5f.i[n] = field;
                    return field;
                }
                Class<?>[] classArray = clazz3.getInterfaces();
                if (classArray != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        field = 5f.d(classArray[i], string2, clazz2);
                        if (field == null) continue;
                        5f.i[n] = field;
                        return field;
                    }
                }
                if (clazz3.getName().equals( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5f.class, 17272))) break;
                if ((clazz3 = clazz3.getSuperclass()) != null) continue;
                clazz3 = 5f.f( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5f.class, 30090), 0L);
            }
            StringBuffer stringBuffer = new StringBuffer();
            stringBuffer.append( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5f.class, 17273)).append(clazz.getName()).append(' ').append(clazz2.getName()).append(' ').append(string2);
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
        Method method = 5f.c(clazz, string, clazz2, n, classArray);
        if (method != null) {
            return method;
        }
        Class<?>[] classArray2 = clazz.getInterfaces();
        if (classArray2 != null) {
            for (int i = 0; i < classArray2.length; ++i) {
                method = 5f.d(classArray2[i], string, clazz2, n, classArray);
                if (method == null) continue;
                return method;
            }
        }
        return null;
    }

    private static Method h(long l, long l2) {
        int n = 5f.e(l, l2);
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
                clazz3 = 5f.f(Long.parseLong(string2.substring(0, n3), 36), 0L);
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
                    clazz2 = 5f.f(Long.parseLong(string2.substring(n6, n7), 36), 0L);
                    if (i < n2) {
                        classArray2[i] = clazz2;
                    }
                    n6 = n7 + 1;
                }
                clazz = clazz3;
                do {
                    if ((classArray = 5f.c(clazz, string, clazz2, n2, classArray2)) != null) {
                        5f.i[n] = classArray;
                        return classArray;
                    }
                    if (clazz.getName().equals( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5f.class, 17274))) break block10;
                } while ((clazz = clazz.getSuperclass()) != null);
                clazz = 5f.f( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5f.class, 30091), 0L);
            }
            clazz = clazz3;
            while (true) {
                if ((classArray = clazz.getInterfaces()) != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        Method method = 5f.d(classArray[i], string, clazz2, n2, classArray2);
                        if (method == null) continue;
                        5f.i[n] = method;
                        return method;
                    }
                }
                if (clazz.getName().equals( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5f.class, 17275))) break;
                if ((clazz = clazz.getSuperclass()) != null) continue;
                clazz = 5f.f( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 5f.class, 30092), 0L);
            }
            StringBuffer stringBuffer = new StringBuffer();
            stringBuffer.append( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5f.class, 17276)).append(clazz3.getName()).append(' ').append(clazz2.getName()).append(' ').append(string).append('(');
            int n8 = 0;
            while (n8 < n2) {
                stringBuffer.append(classArray2[n8].getName());
                if (++n8 >= n2) continue;
                stringBuffer.append( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5f.class, 17277));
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
            if (c == 'E' || c == '\u00ed' || c == 'D' || c == 'K') {
                field = 5f.g(l, l2);
                Class<?> clazz = field.getDeclaringClass();
                String string2 = field.getName();
                Class<?> clazz2 = field.getType();
                methodHandle = c == 'E' ? lookup.findGetter(clazz, string2, clazz2) : (c == '\u00ed' ? lookup.findSetter(clazz, string2, clazz2) : (c == 'D' ? lookup.findStaticGetter(clazz, string2, clazz2) : lookup.findStaticSetter(clazz, string2, clazz2)));
            } else {
                method = 5f.h(l, l2);
                Class<?> clazz = method.getDeclaringClass();
                String string3 = method.getName();
                MethodType methodType2 = MethodType.methodType(method.getReturnType(), method.getParameterTypes());
                methodHandle = c == 'J' ? lookup.findVirtual(clazz, string3, methodType2) : (c == 's' ? lookup.findStatic(clazz, string3, methodType2) : lookup.findSpecial(clazz, string3, methodType2, clazz));
            }
            return MethodHandles.dropArguments(methodHandle, methodType.parameterCount() - 2, new Class[]{Long.TYPE, Long.TYPE});
        }
        catch (Exception exception) {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append(exception.getClass().getName()).append( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5f.class, 17278)).append(field != null ? field.toString() : (method != null ? method.toString() : ( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5f.class, 17279)))).append( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5f.class, 17280)).append(exception.toString());
            throw new RuntimeException(stringBuilder.toString());
        }
    }

    private static Object b(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, MethodType methodType, Object[] objectArray) {
        int n = objectArray.length - 2;
        long l = (Long)objectArray[n];
        long l2 = (Long)objectArray[++n];
        MethodHandle methodHandle = 5f.b(lookup, mutableCallSite, string, methodType, l, l2);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(methodHandle, methodType));
        return methodHandle.asSpreader(Object[].class, objectArray.length).invoke(objectArray);
    }

    private static CallSite c(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        try {
            mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(cfr_ldc_1().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string, methodType), methodType));
        }
        catch (Exception exception) {
            throw new RuntimeException(( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5f.class, 17281)) + ( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5f.class, 17282)) + string + ( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 5f.class, 17283)) + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle cfr_ldc_0() {
        try {
            return MethodHandles.lookup().findStatic(5f.class, "a", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)I", null));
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
            return MethodHandles.lookup().findStatic(5f.class, "b", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;[Ljava/lang/Object;)Ljava/lang/Object;", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }
}

