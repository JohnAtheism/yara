/*
 * Decompiled with CFR 0.152.
 */
package dev.krypton;

import a.b804821ee8d998c32.a;
import com.google.gson.JsonObject;
import dev.krypton.0Z;
import dev.krypton.2H;
import dev.krypton.Constants;
import dev.krypton.d;
import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodHandles;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.lang.runtime.ObjectMethods;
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
public class 19
extends Record {
    private final String 6;
    private final String 1;
    private final String 5;
    private final long 7;
    private final long 3;
    private final boolean 8;
    private final double 0;
    private final long 2;
    private final long 9;
    private static final long a;
    private static final String[] b;
    private static final String[] c;
    private static final Map d;
    private static final Object[] e;
    private static final String[] f;
    private static transient /* synthetic */ String aUpTcmfKhM = "LW+1JyYu6mHVMTAY5UwneZMFiBc3gyeJo7/AqXBycJU=";

    public 19(String string, String string2, String string3, long l, long l2, boolean bl, double d2, long l3, long l4) {
        this.6 = string;
        this.1 = string2;
        this.5 = string3;
        this.7 = l;
        this.3 = l2;
        this.8 = bl;
        this.0 = d2;
        this.2 = l3;
        this.9 = l4;
    }

    public static 19 0(String string) {
        Object object;
        CallSite callSite;
        CallSite callSite2;
        CallSite callSite3;
        CallSite callSite4;
        CallSite callSite5;
        CallSite callSite6;
        19 v3;
        19 v1;
        int n;
        CallSite callSite7;
        long l;
        block7: {
            block6: {
                l = a ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 19.class, 2223));
                callSite7 = 19.b("I", (Object)19.b("L", (Object)19.b("I", string, (int)19.b("I", (Object)19.a("j", (int)( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 19.class, 287)), (long)(( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 19.class, 2224)) ^ l)), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 19.class, 2225)), (long)l), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 19.class, 2226)), (long)l), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 19.class, 2227)), (long)l), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 19.class, 2228)), (long)l);
                CallSite callSite8 = 19.b("L", (Object)callSite7, (Object)19.a("j", (int)( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 19.class, 288)), (long)(( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 19.class, 2229)) ^ l)), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 19.class, 2230)), (long)l);
                CallSite callSite9 = 19.b("L", (Object)callSite7, (Object)19.a("j", (int)( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 19.class, 289)), (long)(( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 19.class, 2231)) ^ l)), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 19.class, 2232)), (long)l);
                n = 2H.1();
                try {
                    if (19.b("I", (Object)callSite8, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 19.class, 2233)), (long)l) != false) {
                        throw new IllegalArgumentException((String)((Object)19.a("j", (int)( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 19.class, 290)), (long)(( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 19.class, 2234)) ^ l))));
                    }
                }
                catch (IllegalArgumentException illegalArgumentException) {
                    throw 19.a(illegalArgumentException);
                }
                try {
                    19 v2;
                    v1 = v2;
                    v3 = v2;
                    callSite6 = callSite8;
                    callSite5 = callSite9;
                    callSite4 = 19.b("L", (Object)callSite7, (Object)19.a("j", (int)( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 19.class, 291)), (long)(( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 19.class, 2235)) ^ l)), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 19.class, 2236)), (long)l);
                    callSite3 = 19.b("L", (long)0L, (long)19.b("I", (Object)19.b("I", (Object)callSite7, (Object)19.a("j", (int)( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 19.class, 292)), (long)(( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 19.class, 2237)) ^ l)), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 19.class, 2238)), (long)l), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 19.class, 2239)), (long)l), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 19.class, 2240)), (long)l);
                    callSite2 = 19.b("L", (long)0L, (long)19.b("I", (Object)19.b("I", (Object)callSite7, (Object)19.a("j", (int)( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 19.class, 293)), (long)(( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 19.class, 2241)) ^ l)), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 19.class, 2242)), (long)l), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 19.class, 2243)), (long)l), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 19.class, 2244)), (long)l);
                    callSite = 19.b("I", (Object)19.b("I", (Object)callSite7, (Object)19.a("j", (int)( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 19.class, 294)), (long)(( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 19.class, 2245)) ^ l)), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 19.class, 2246)), (long)l), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 19.class, 2247)), (long)l);
                    if (19.b("I", (Object)callSite7, (Object)19.a("j", (int)( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 19.class, 295)), (long)(( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 19.class, 2248)) ^ l)), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 19.class, 2249)), (long)l) == false || 19.b("I", (Object)19.b("I", (Object)callSite7, (Object)19.a("j", (int)( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 19.class, 296)), (long)(( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 19.class, 2250)) ^ l)), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 19.class, 2251)), (long)l), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 19.class, 2252)), (long)l) != false) break block6;
                }
                catch (IllegalArgumentException illegalArgumentException) {
                    throw 19.a(illegalArgumentException);
                }
                object = 19.b("I", (Object)19.b("I", (Object)callSite7, (Object)19.a("j", (int)( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 19.class, 297)), (long)(( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 19.class, 2253)) ^ l)), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 19.class, 2254)), (long)l), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 19.class, 2255)), (long)l);
                break block7;
            }
            object =  /* dynamic constant */ (double)Constants.cd("c", MethodHandles.lookup(), "cd", 19.class, 54);
        }
        v1((String)((Object)callSite6), (String)((Object)callSite5), (String)((Object)callSite4), (long)callSite3, (long)callSite2, (boolean)callSite, (double)object, (long)19.b("I", (Object)19.b("I", (Object)callSite7, (Object)19.a("j", (int)( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 19.class, 298)), (long)(( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 19.class, 2256)) ^ l)), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 19.class, 2257)), (long)l), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 19.class, 2258)), (long)l), (long)19.b("I", (Object)19.b("I", (Object)callSite7, (Object)19.a("j", (int)( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 19.class, 299)), (long)(( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 19.class, 2259)) ^ l)), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 19.class, 2260)), (long)l), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 19.class, 2261)), (long)l));
        if (n == 0) {
            0Z.7(new String[3]);
        }
        return v3;
    }

    private static String 0(JsonObject jsonObject, String string) {
        Object object;
        block11: {
            block9: {
                Object object2;
                long l;
                block10: {
                    String string2;
                    block8: {
                        l = a ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 19.class, 2262));
                        int n = 2H.5();
                        try {
                            try {
                                try {
                                    object2 = jsonObject;
                                    string2 = string;
                                    if (n != 0) break block8;
                                    if (19.b("I", (Object)object2, (Object)string2, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 19.class, 2263)), (long)l) == false) break block9;
                                }
                                catch (IllegalArgumentException illegalArgumentException) {
                                    throw 19.a(illegalArgumentException);
                                }
                                object2 = jsonObject;
                                if (n != 0) break block10;
                            }
                            catch (IllegalArgumentException illegalArgumentException) {
                                throw 19.a(illegalArgumentException);
                            }
                            string2 = string;
                        }
                        catch (IllegalArgumentException illegalArgumentException) {
                            throw 19.a(illegalArgumentException);
                        }
                    }
                    try {
                        if (19.b("I", (Object)19.b("I", (Object)object2, (Object)string2, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 19.class, 2264)), (long)l), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 19.class, 2265)), (long)l) != false) break block9;
                        object2 = 19.b("I", (Object)jsonObject, (Object)string, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 19.class, 2266)), (long)l);
                    }
                    catch (IllegalArgumentException illegalArgumentException) {
                        throw 19.a(illegalArgumentException);
                    }
                }
                object = 19.b("I", (Object)19.b("I", (Object)object2, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 19.class, 2267)), (long)l), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 19.class, 2268)), (long)l);
                break block11;
            }
            object =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 19.class, 1856);
        }
        return object;
    }

    @Override
    public final String toString() {
        return ObjectMethods.bootstrap("toString", new MethodHandle[]{19.class, "6;1;5;7;3;8;0;2;9", "6", "1", "5", "7", "3", "8", "0", "2", "9"}, this);
    }

    @Override
    public final int hashCode() {
        return (int)ObjectMethods.bootstrap("hashCode", new MethodHandle[]{19.class, "6;1;5;7;3;8;0;2;9", "6", "1", "5", "7", "3", "8", "0", "2", "9"}, this);
    }

    @Override
    public final boolean equals(Object object) {
        return (boolean)ObjectMethods.bootstrap("equals", new MethodHandle[]{19.class, "6;1;5;7;3;8;0;2;9", "6", "1", "5", "7", "3", "8", "0", "2", "9"}, this, object);
    }

    public String 8() {
        long l = a ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 19.class, 2269));
        return 19.b("\u00f2", (Object)this, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 19.class, 2270)), (long)l);
    }

    public String 7() {
        long l = a ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 19.class, 2271));
        return 19.b("\u00f2", (Object)this, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 19.class, 2272)), (long)l);
    }

    public String 1() {
        long l = a ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 19.class, 2273));
        return 19.b("\u00f2", (Object)this, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 19.class, 2274)), (long)l);
    }

    public long 7() {
        long l = a ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 19.class, 2275));
        return (long)19.b("\u00f2", (Object)this, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 19.class, 2276)), (long)l);
    }

    public long 8() {
        long l = a ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 19.class, 2277));
        return (long)19.b("\u00f2", (Object)this, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 19.class, 2278)), (long)l);
    }

    public boolean 6() {
        long l = a ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 19.class, 2279));
        return (boolean)19.b("\u00f2", (Object)this, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 19.class, 2280)), (long)l);
    }

    public double 3() {
        long l = a ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 19.class, 2281));
        return (double)19.b("\u00f2", (Object)this, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 19.class, 2282)), (long)l);
    }

    public long 5() {
        long l = a ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 19.class, 2283));
        return (long)19.b("\u00f2", (Object)this, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 19.class, 2284)), (long)l);
    }

    public long 0() {
        long l = a ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 19.class, 2285));
        return (long)19.b("\u00f2", (Object)this, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 19.class, 2286)), (long)l);
    }

    /*
     * Unable to fully structure code
     */
    static {
        block11: {
            block10: {
                a.b804821ee8d998c32.a.init(19.class, 20);
                19.a = dev.krypton.d.a(-5183183713245216225L, 7899406322798726964L, MethodHandles.lookup().lookupClass()).a(45653089821468L);
                19.e = new Object[35];
                19.f = new String[35];
                19.a();
                19.d = new HashMap<K, V>(13);
                var0 = 19.a ^ 12902431256914L;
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
                var9_3 = new String[12];
                var7_4 = 0;
                var6_5 = "\u00f4u\u00a2\u00f2I\u00e7\u00a7\u0011\t!\u00c0\u00e5g\u00d3\u00b5\u001f(\u001dv\u0092\t\u00aa\u008a\u00b9\u0084\u009eP\u001d)1`\u008cl\u00day\u008b-\u0099eD\u00c4K\u0092\bZ=C\u00af\u0098\rG\u00be\u0019e\u0018\u00bf\u009a\u0010x\u00a2\u00fd\u0086\u00c7m\u00d8\u0015\u00e5ey\u0084\u00ef\u00b0\u009c\u00a8\u0010\u00ddv\u009b\u007f!4\u00da\u009f\u00b7YA[\u00a6\u0000\u00ef\u00d0\u0018D1\u009a\u009a\u0087\u00e2'\u00dc\n\u0081<2\u00d6\u00da\b\u009f\u008c\u0096I6\u00b1m\u00f5\u008e\u0010\u001c/\u0004\u00b1xM\u00f3\u00cd\u00a0J\u0096\u00b7\u00ae\b\u00f1(\u0010\u00d35\u00b3:\u00a0\u0094\u008a\u0095\u00ce\u00a7\u0087l-\u00af\u00ff\u0092 \u00de\u0004\u00a2\u00b3\u001f\u008b\u00d8x\u00efD\u009b@\u00f4\u0083\u00cc\u00dd\u00cb#\u0006\u00f9\u00a69\u0012k\u00e6\u00fc|\u008b\u0083\u009ex&\u0018\u008d\u00d8\u00e6\u009d\u009e\u0088\u00e8d%\u00ec\u00f3\u001a\u00ad\u000f\u0084$%,\u00c9\u00a2\u001f\u0005\u001e\u009f\u0018;\u00c2\u0089*H\r\u00fd\u00a8~\u00b8~R\u00948\u00b4\u00d7\u00da\u00fe\u0081b\u00d5c\u00ecA";
                var8_6 = "\u00f4u\u00a2\u00f2I\u00e7\u00a7\u0011\t!\u00c0\u00e5g\u00d3\u00b5\u001f(\u001dv\u0092\t\u00aa\u008a\u00b9\u0084\u009eP\u001d)1`\u008cl\u00day\u008b-\u0099eD\u00c4K\u0092\bZ=C\u00af\u0098\rG\u00be\u0019e\u0018\u00bf\u009a\u0010x\u00a2\u00fd\u0086\u00c7m\u00d8\u0015\u00e5ey\u0084\u00ef\u00b0\u009c\u00a8\u0010\u00ddv\u009b\u007f!4\u00da\u009f\u00b7YA[\u00a6\u0000\u00ef\u00d0\u0018D1\u009a\u009a\u0087\u00e2'\u00dc\n\u0081<2\u00d6\u00da\b\u009f\u008c\u0096I6\u00b1m\u00f5\u008e\u0010\u001c/\u0004\u00b1xM\u00f3\u00cd\u00a0J\u0096\u00b7\u00ae\b\u00f1(\u0010\u00d35\u00b3:\u00a0\u0094\u008a\u0095\u00ce\u00a7\u0087l-\u00af\u00ff\u0092 \u00de\u0004\u00a2\u00b3\u001f\u008b\u00d8x\u00efD\u009b@\u00f4\u0083\u00cc\u00dd\u00cb#\u0006\u00f9\u00a69\u0012k\u00e6\u00fc|\u008b\u0083\u009ex&\u0018\u008d\u00d8\u00e6\u009d\u009e\u0088\u00e8d%\u00ec\u00f3\u001a\u00ad\u000f\u0084$%,\u00c9\u00a2\u001f\u0005\u001e\u009f\u0018;\u00c2\u0089*H\r\u00fd\u00a8~\u00b8~R\u00948\u00b4\u00d7\u00da\u00fe\u0081b\u00d5c\u00ecA".length();
                var5_7 = 16;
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
                    var9_3[var7_4++] = 19.a(var10_9).intern();
                    if ((var4_8 += var5_7) < var8_6) {
                        var5_7 = var6_5.charAt(var4_8);
                        ** continue;
                    }
                    var6_5 = "U\u0012\u00f2\u007fJ\u00a2\u0006^\u0003\u00dc\u009a\u00cc%L\u00ff8\u0010di\u0080\u00e8]\u00d7\u00e1\u0015\u00ff\u009d+\u00a7[.F{";
                    var8_6 = "U\u0012\u00f2\u007fJ\u00a2\u0006^\u0003\u00dc\u009a\u00cc%L\u00ff8\u0010di\u0080\u00e8]\u00d7\u00e1\u0015\u00ff\u009d+\u00a7[.F{".length();
                    var5_7 = 16;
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
                    var9_3[var7_4++] = 19.a(var10_9).intern();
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
        19.b = var9_3;
        19.c = new String[12];
    }

    private static IllegalArgumentException a(IllegalArgumentException illegalArgumentException) {
        return illegalArgumentException;
    }

    private static native String a(byte[] var0);

    private static String a(int n, long l) {
        int n2 = n ^ (int)(l & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 19.class, 2287))) ^ ( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 19.class, 300));
        if (c[n2] == null) {
            Object[] objectArray;
            try {
                Long l2 = Thread.currentThread().threadId();
                objectArray = (Object[])d.get(l2);
                if (objectArray == null) {
                    objectArray = new Object[]{Cipher.getInstance( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 19.class, 1857)), SecretKeyFactory.getInstance( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 19.class, 1858)), new IvParameterSpec(new byte[8])};
                    d.put(l2, objectArray);
                }
            }
            catch (Exception exception) {
                throw new RuntimeException( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 19.class, 1859), exception);
            }
            byte[] byArray = new byte[8];
            byArray[0] = (byte)(l >>> 56);
            for (int i = 1; i < 8; ++i) {
                byArray[i] = (byte)(l << i * 8 >>> 56);
            }
            DESKeySpec dESKeySpec = new DESKeySpec(byArray);
            SecretKey secretKey = ((SecretKeyFactory)objectArray[1]).generateSecret(dESKeySpec);
            ((Cipher)objectArray[0]).init(2, (Key)secretKey, (IvParameterSpec)objectArray[2]);
            byte[] byArray2 = b[n2].getBytes( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 19.class, 1860));
            19.c[n2] = 19.a(((Cipher)objectArray[0]).doFinal(byArray2));
        }
        return c[n2];
    }

    private static native Object a(MethodHandles.Lookup var0, MutableCallSite var1, String var2, Object[] var3);

    private static CallSite a(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        try {
            mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(cfr_ldc_0().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string), methodType));
        }
        catch (Exception exception) {
            throw new RuntimeException(( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 19.class, 1861)) + ( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 19.class, 1862)) + string + ( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 19.class, 1863)) + methodType.toString(), exception);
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
            case 0 -> 11;
            case 1 -> 17;
            case 2 -> 42;
            case 3 -> 7;
            case 4 -> 46;
            case 5 -> 14;
            case 6 -> 13;
            case 7 -> 60;
            case 8 -> 38;
            case 9 -> 61;
            case 10 -> 19;
            case 11 -> 30;
            case 12 -> 15;
            case 13 -> 43;
            case 14 -> 16;
            case 15 -> 37;
            case 16 -> 63;
            case 17 -> 62;
            case 18 -> 8;
            case 19 -> 54;
            case 20 -> 25;
            case 21 -> 55;
            case 22 -> 3;
            case 23 -> 48;
            case 24 -> 47;
            case 25 -> 44;
            case 26 -> 39;
            case 27 -> 18;
            case 28 -> 20;
            case 29 -> 6;
            case 30 -> 29;
            case 31 -> 35;
            case 32 -> 24;
            case 33 -> 0;
            case 34 -> 33;
            case 35 -> 49;
            case 36 -> 1;
            case 37 -> 52;
            case 38 -> 45;
            case 39 -> 58;
            case 40 -> 59;
            case 41 -> 34;
            case 42 -> 53;
            case 43 -> 27;
            case 44 -> 57;
            case 45 -> 5;
            case 46 -> 21;
            case 47 -> 2;
            case 48 -> 40;
            case 49 -> 32;
            case 50 -> 28;
            case 51 -> 36;
            case 52 -> 22;
            case 53 -> 56;
            case 54 -> 26;
            case 55 -> 12;
            case 56 -> 50;
            case 57 -> 23;
            case 58 -> 41;
            case 59 -> 10;
            case 60 -> 9;
            case 61 -> 4;
            case 62 -> 31;
            default -> 51;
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
        19.f[n3] = new String(cArray);
        return n3;
    }

    private static void a() {
        Object[] objectArray = e;
        e[0] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 19.class, 1864);
        objectArray[1] = Long.TYPE;
        19.f[1] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 19.class, 1865);
        objectArray[2] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 19.class, 1866);
        objectArray[3] = Boolean.TYPE;
        19.f[3] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 19.class, 1867);
        objectArray[4] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 19.class, 1868);
        objectArray[5] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 19.class, 1869);
        objectArray[6] = Double.TYPE;
        19.f[6] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 19.class, 1870);
        objectArray[7] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 19.class, 1871);
        objectArray[8] = Integer.TYPE;
        19.f[8] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 19.class, 1872);
        objectArray[9] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 19.class, 1873);
        objectArray[10] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 19.class, 1874);
        objectArray[11] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 19.class, 1875);
        objectArray[12] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 19.class, 1876);
        objectArray[13] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 19.class, 1877);
        objectArray[14] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 19.class, 1878);
        objectArray[15] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 19.class, 1879);
        objectArray[16] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 19.class, 1880);
        objectArray[17] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 19.class, 1881);
        objectArray[18] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 19.class, 1882);
        objectArray[19] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 19.class, 1883);
        objectArray[20] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 19.class, 1884);
        objectArray[21] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 19.class, 1885);
        objectArray[22] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 19.class, 1886);
        objectArray[23] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 19.class, 1887);
        objectArray[24] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 19.class, 1888);
        objectArray[25] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 19.class, 1889);
        objectArray[26] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 19.class, 1890);
        objectArray[27] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 19.class, 1891);
        objectArray[28] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 19.class, 1892);
        objectArray[29] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 19.class, 1893);
        objectArray[30] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 19.class, 1894);
        objectArray[31] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 19.class, 1895);
        objectArray[32] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 19.class, 1896);
        objectArray[33] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 19.class, 1897);
        Object[] objectArray2 = objectArray;
        objectArray[34] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 19.class, 1898);
    }

    private static native Class b(long var0, long var2);

    private static Field a(Class clazz, String string, Class clazz2) {
        for (Field field : clazz.getDeclaredFields()) {
            if (!field.getName().equals(string) || field.getType() != clazz2) continue;
            return field;
        }
        return null;
    }

    private static native Field b(Class var0, String var1, Class var2);

    private static Field c(long l, long l2) {
        int n = 19.a(l, l2);
        Object object = e[n];
        if (object instanceof String) {
            String string = f[n];
            int n2 = string.indexOf(8);
            Class clazz = 19.b(Long.parseLong(string.substring(0, n2), 36), 0L);
            int n3 = string.indexOf(8, ++n2);
            String string2 = string.substring(n2, n3);
            Class clazz2 = 19.b(Long.parseLong(string.substring(++n3), 36), 0L);
            Class clazz3 = clazz;
            while (true) {
                Field field;
                if ((field = 19.a(clazz3, string2, clazz2)) != null) {
                    19.e[n] = field;
                    return field;
                }
                Class<?>[] classArray = clazz3.getInterfaces();
                if (classArray != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        field = 19.b(classArray[i], string2, clazz2);
                        if (field == null) continue;
                        19.e[n] = field;
                        return field;
                    }
                }
                if (clazz3.getName().equals( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 19.class, 1899))) break;
                if ((clazz3 = clazz3.getSuperclass()) != null) continue;
                clazz3 = 19.b( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 19.class, 2288), 0L);
            }
            StringBuffer stringBuffer = new StringBuffer();
            stringBuffer.append( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 19.class, 1900)).append(clazz.getName()).append(' ').append(clazz2.getName()).append(' ').append(string2);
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
        Method method = 19.a(clazz, string, clazz2, n, classArray);
        if (method != null) {
            return method;
        }
        Class<?>[] classArray2 = clazz.getInterfaces();
        if (classArray2 != null) {
            for (int i = 0; i < classArray2.length; ++i) {
                method = 19.b(classArray2[i], string, clazz2, n, classArray);
                if (method == null) continue;
                return method;
            }
        }
        return null;
    }

    private static Method d(long l, long l2) {
        int n = 19.a(l, l2);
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
                clazz3 = 19.b(Long.parseLong(string2.substring(0, n3), 36), 0L);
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
                    clazz2 = 19.b(Long.parseLong(string2.substring(n6, n7), 36), 0L);
                    if (i < n2) {
                        classArray2[i] = clazz2;
                    }
                    n6 = n7 + 1;
                }
                clazz = clazz3;
                do {
                    if ((classArray = 19.a(clazz, string, clazz2, n2, classArray2)) != null) {
                        19.e[n] = classArray;
                        return classArray;
                    }
                    if (clazz.getName().equals( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 19.class, 1901))) break block10;
                } while ((clazz = clazz.getSuperclass()) != null);
                clazz = 19.b( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 19.class, 2289), 0L);
            }
            clazz = clazz3;
            while (true) {
                if ((classArray = clazz.getInterfaces()) != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        Method method = 19.b(classArray[i], string, clazz2, n2, classArray2);
                        if (method == null) continue;
                        19.e[n] = method;
                        return method;
                    }
                }
                if (clazz.getName().equals( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 19.class, 1902))) break;
                if ((clazz = clazz.getSuperclass()) != null) continue;
                clazz = 19.b( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 19.class, 2290), 0L);
            }
            StringBuffer stringBuffer = new StringBuffer();
            stringBuffer.append( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 19.class, 1903)).append(clazz3.getName()).append(' ').append(clazz2.getName()).append(' ').append(string).append('(');
            int n8 = 0;
            while (n8 < n2) {
                stringBuffer.append(classArray2[n8].getName());
                if (++n8 >= n2) continue;
                stringBuffer.append( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 19.class, 1904));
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
            if (c == '\u00f2' || c == '\u00c2' || c == '\u00cd' || c == 'i') {
                field = 19.c(l, l2);
                Class<?> clazz = field.getDeclaringClass();
                String string2 = field.getName();
                Class<?> clazz2 = field.getType();
                methodHandle = c == '\u00f2' ? lookup.findGetter(clazz, string2, clazz2) : (c == '\u00c2' ? lookup.findSetter(clazz, string2, clazz2) : (c == '\u00cd' ? lookup.findStaticGetter(clazz, string2, clazz2) : lookup.findStaticSetter(clazz, string2, clazz2)));
            } else {
                method = 19.d(l, l2);
                Class<?> clazz = method.getDeclaringClass();
                String string3 = method.getName();
                MethodType methodType2 = MethodType.methodType(method.getReturnType(), method.getParameterTypes());
                methodHandle = c == 'I' ? lookup.findVirtual(clazz, string3, methodType2) : (c == 'L' ? lookup.findStatic(clazz, string3, methodType2) : lookup.findSpecial(clazz, string3, methodType2, clazz));
            }
            return MethodHandles.dropArguments(methodHandle, methodType.parameterCount() - 2, new Class[]{Long.TYPE, Long.TYPE});
        }
        catch (Exception exception) {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append(exception.getClass().getName()).append( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 19.class, 1905)).append(field != null ? field.toString() : (method != null ? method.toString() : ( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 19.class, 1906)))).append( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 19.class, 1907)).append(exception.toString());
            throw new RuntimeException(stringBuilder.toString());
        }
    }

    private static Object a(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, MethodType methodType, Object[] objectArray) {
        int n = objectArray.length - 2;
        long l = (Long)objectArray[n];
        long l2 = (Long)objectArray[++n];
        MethodHandle methodHandle = 19.a(lookup, mutableCallSite, string, methodType, l, l2);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(methodHandle, methodType));
        return methodHandle.asSpreader(Object[].class, objectArray.length).invoke(objectArray);
    }

    private static CallSite b(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        try {
            mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(cfr_ldc_1().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string, methodType), methodType));
        }
        catch (Exception exception) {
            throw new RuntimeException(( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 19.class, 1908)) + ( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 19.class, 1909)) + string + ( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 19.class, 1910)) + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle cfr_ldc_0() {
        try {
            return MethodHandles.lookup().findStatic(19.class, "a", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/Object;", null));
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
            return MethodHandles.lookup().findStatic(19.class, "a", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;[Ljava/lang/Object;)Ljava/lang/Object;", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }
}

