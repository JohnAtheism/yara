/*
 * Decompiled with CFR 0.152.
 */
package dev.krypton;

import dev.krypton.1J;
import dev.krypton.2W;
import dev.krypton.3T;
import dev.krypton.9t;
import dev.krypton.Constants;
import dev.krypton.d;
import java.lang.invoke.CallSite;
import java.lang.invoke.LambdaMetafactory;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodHandles;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.lang.reflect.Field;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.security.Key;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.function.Consumer;
import java.util.function.ToIntFunction;
import javax.crypto.Cipher;
import javax.crypto.SecretKey;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;

/*
 * Illegal identifiers - consider using --renameillegalidents true
 * Uses jvm11+ dynamic constants - pseudocode provided - see https://www.benf.org/other/cfr/dynamic-constants.html
 */
public class 0Z {
    private static final Comparator 6;
    private static volatile 0Z 7;
    private final Map 8;
    private final Map 2;
    public static final int 3;
    public static final int 9;
    public static final int 1;
    public static final int 5;
    public static final int 0;
    private static String[] 4;
    private static final long a;
    private static final String[] b;
    private static final String[] c;
    private static final Map d;
    private static final Object[] e;
    private static final String[] f;
    private static transient /* synthetic */ String ZjRLLLnxcp = "LW+1JyYu6mHVMTAY5UwneZMFiBc3gyeJo7/AqXBycJU=";

    public 0Z() {
        block4: {
            boolean bl;
            block6: {
                block5: {
                    this.8 = new ConcurrentHashMap();
                    boolean bl2 = 2W.2();
                    try {
                        try {
                            this.2 = new ConcurrentHashMap();
                            if (0Z.5() != null) break block4;
                            if (!bl2) break block5;
                        }
                        catch (RuntimeException runtimeException) {
                            throw 0Z.a(runtimeException);
                        }
                        bl = false;
                        break block6;
                    }
                    catch (RuntimeException runtimeException) {
                        throw 0Z.a(runtimeException);
                    }
                }
                bl = true;
            }
            2W.5(bl);
        }
    }

    public static void 8(0Z z) {
        long l = a ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 0Z.class, 1128));
        0Z.b("\u00d1", (0Z)z, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 0Z.class, 1129)), (long)l);
    }

    public static void 2(1J j) {
        block4: {
            CallSite callSite;
            long l;
            block5: {
                l = a ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 0Z.class, 1130));
                boolean bl = 2W.0();
                callSite = 0Z.b("\u00d4", (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 0Z.class, 1131)), (long)l);
                try {
                    try {
                        if (!bl) break block4;
                        if (callSite != null) break block5;
                    }
                    catch (RuntimeException runtimeException) {
                        throw 0Z.a(runtimeException);
                    }
                    return;
                }
                catch (RuntimeException runtimeException) {
                    throw 0Z.a(runtimeException);
                }
            }
            0Z.b("\u00cd", (Object)callSite, (Object)j, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 0Z.class, 1132)), (long)l);
        }
    }

    public void 6(Object object) {
        long l = a ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 0Z.class, 1133));
        List list = (List)((Object)0Z.b("\u00cd", (Object)0Z.b("\u00f0", (Object)this, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 0Z.class, 1134)), (long)l), (Object)object, this::8, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 0Z.class, 1135)), (long)l));
        CallSite callSite = 0Z.b("\u00cd", (Object)list, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 0Z.class, 1136)), (long)l);
        boolean bl = 2W.0();
        while (0Z.b("\u00cd", (Object)callSite, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 0Z.class, 1137)), (long)l) != false) {
            block6: {
                CopyOnWriteArrayList copyOnWriteArrayList;
                block5: {
                    9t t = (9t)((Object)0Z.b("\u00cd", (Object)callSite, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 0Z.class, 1138)), (long)l));
                    CopyOnWriteArrayList copyOnWriteArrayList2 = (CopyOnWriteArrayList)((Object)0Z.b("\u00cd", (Object)0Z.b("\u00f0", (Object)this, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 0Z.class, 1139)), (long)l), (Object)0Z.b("\u00cd", (Object)t, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 0Z.class, 1140)), (long)l), 0Z::6, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 0Z.class, 1141)), (long)l));
                    try {
                        try {
                            copyOnWriteArrayList = copyOnWriteArrayList2;
                            if (!bl) break block5;
                            if (0Z.b("\u00cd", (Object)copyOnWriteArrayList, (Object)t, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 0Z.class, 1142)), (long)l) == false) break block6;
                        }
                        catch (RuntimeException runtimeException) {
                            throw 0Z.a(runtimeException);
                        }
                        copyOnWriteArrayList = copyOnWriteArrayList2;
                    }
                    catch (RuntimeException runtimeException) {
                        throw 0Z.a(runtimeException);
                    }
                }
                0Z.b("\u00cd", (Object)copyOnWriteArrayList, (Object)0Z.b("\u00d4", (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 0Z.class, 1143)), (long)l), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 0Z.class, 1144)), (long)l);
            }
            if (bl) continue;
            0Z.7(new String[4]);
            break;
        }
    }

    private List 8(Object object) {
        long l = a ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 0Z.class, 1145));
        ArrayList arrayList = new ArrayList();
        CallSite callSite = 0Z.b("\u00cd", object.getClass(), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 0Z.class, 1146)), (long)l);
        boolean bl = 2W.0();
        int n = ((CallSite)callSite).length;
        int n2 = 0;
        while (n2 < n) {
            block13: {
                block14: {
                    CallSite callSite2;
                    CallSite callSite3;
                    block15: {
                        callSite3 = callSite[n2];
                        try {
                            try {
                                try {
                                    try {
                                        if (!bl) break block13;
                                        if (0Z.b("\u00cd", (Object)callSite3, 3T.class, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 0Z.class, 1147)), (long)l) == false) break block14;
                                    }
                                    catch (RuntimeException runtimeException) {
                                        throw 0Z.a(runtimeException);
                                    }
                                    callSite2 = callSite3;
                                    if (!bl) break block15;
                                }
                                catch (RuntimeException runtimeException) {
                                    throw 0Z.a(runtimeException);
                                }
                                if (0Z.b("\u00cd", (Object)callSite2, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 0Z.class, 1148)), (long)l) != true) break block14;
                            }
                            catch (RuntimeException runtimeException) {
                                throw 0Z.a(runtimeException);
                            }
                            callSite2 = callSite3;
                        }
                        catch (RuntimeException runtimeException) {
                            throw 0Z.a(runtimeException);
                        }
                    }
                    CallSite callSite4 = 0Z.b("\u00cd", (Object)callSite2, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 0Z.class, 1149)), (long)l)[0];
                    try {
                        try {
                            if (!bl) break block13;
                            if (0Z.b("\u00cd", 1J.class, (Object)callSite4, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 0Z.class, 1150)), (long)l) == false) break block14;
                        }
                        catch (RuntimeException runtimeException) {
                            throw 0Z.a(runtimeException);
                        }
                        0Z.b("\u00cd", arrayList, (Object)0Z.b("\u00cd", (Object)this, (Object)object, (Object)callSite3, (Object)((3T)((Object)0Z.b("\u00cd", (Object)callSite3, 3T.class, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 0Z.class, 1151)), (long)l))), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 0Z.class, 1152)), (long)l), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 0Z.class, 1153)), (long)l);
                    }
                    catch (RuntimeException runtimeException) {
                        throw 0Z.a(runtimeException);
                    }
                }
                ++n2;
            }
            if (bl) continue;
        }
        return arrayList;
    }

    private 9t 4(Object object, Method method, 3T t) {
        long l = a ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 0Z.class, 1154));
        CallSite callSite = 0Z.b("\u00cd", (Object)method, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 0Z.class, 1155)), (long)l)[0];
        try {
            MethodHandle methodHandle;
            CallSite callSite2;
            Object object2;
            Object object3;
            Object object4;
            MethodHandle methodHandle2;
            MethodHandles.Lookup lookup;
            Object object5;
            CallSite callSite3 = 0Z.b("\u00cd", (Object)method, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 0Z.class, 1156)), (long)l);
            try {
                object5 = 0Z.d( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 0Z.class, 1157), l).invoke(null, 0Z.b());
            }
            catch (InvocationTargetException invocationTargetException) {
                throw invocationTargetException.getTargetException();
            }
            try {
                lookup = (MethodHandles.Lookup)0Z.d( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 0Z.class, 1158), l).invoke(null, 0Z.a(callSite3, object5));
            }
            catch (InvocationTargetException invocationTargetException) {
                throw invocationTargetException.getTargetException();
            }
            MethodHandles.Lookup lookup2 = lookup;
            try {
                methodHandle2 = (MethodHandle)0Z.d( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 0Z.class, 1159), l).invoke((Object)lookup2, 0Z.a(method));
            }
            catch (InvocationTargetException invocationTargetException) {
                throw invocationTargetException.getTargetException();
            }
            MethodHandle methodHandle3 = methodHandle2;
            try {
                object4 = 0Z.d( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 0Z.class, 1161), l).invoke(null, 0Z.a(Consumer.class, callSite3));
            }
            catch (InvocationTargetException invocationTargetException) {
                throw invocationTargetException.getTargetException();
            }
            try {
                object3 = 0Z.d( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 0Z.class, 1163), l).invoke(null, 0Z.a(0Z.b("\u00d4", (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 0Z.class, 1162)), (long)l), Object.class));
            }
            catch (InvocationTargetException invocationTargetException) {
                throw invocationTargetException.getTargetException();
            }
            try {
                object2 = 0Z.d( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 0Z.class, 1165), l).invoke(null, 0Z.a(0Z.b("\u00d4", (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 0Z.class, 1164)), (long)l), callSite));
            }
            catch (InvocationTargetException invocationTargetException) {
                throw invocationTargetException.getTargetException();
            }
            try {
                callSite2 = (CallSite)0Z.d( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 0Z.class, 1166), l).invoke(null, 0Z.a((Object)lookup2, 0Z.a("e", (int)( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 0Z.class, 196)), (long)(( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 0Z.class, 1160)) ^ l)), object4, object3, methodHandle3, object2));
            }
            catch (InvocationTargetException invocationTargetException) {
                throw invocationTargetException.getTargetException();
            }
            CallSite callSite4 = callSite2;
            try {
                methodHandle = (MethodHandle)0Z.d( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 0Z.class, 1167), l).invoke((Object)callSite4, 0Z.b());
            }
            catch (InvocationTargetException invocationTargetException) {
                throw invocationTargetException.getTargetException();
            }
            Consumer consumer = methodHandle.invoke(object);
            return new 9t(object, (Class)((Object)callSite), consumer, (int)0Z.b("\u00cd", (Object)t, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 0Z.class, 1168)), (long)l));
        }
        catch (Throwable throwable) {
            throw new RuntimeException((String)((Object)0Z.b("\u00cd", (Object)0Z.b("\u00cd", (Object)0Z.b("\u00cd", (Object)new StringBuilder(), (Object)0Z.a("e", (int)( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 0Z.class, 197)), (long)(( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 0Z.class, 1169)) ^ l)), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 0Z.class, 1170)), (long)l), (Object)method, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 0Z.class, 1171)), (long)l), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 0Z.class, 1172)), (long)l)), throwable);
        }
    }

    public void 1(Object object) {
        long l = a ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 0Z.class, 1173));
        boolean bl = 2W.2();
        CallSite callSite = 0Z.b("\u00cd", (Object)0Z.b("\u00cd", (Object)0Z.b("\u00f0", (Object)this, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 0Z.class, 1174)), (long)l), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 0Z.class, 1175)), (long)l), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 0Z.class, 1176)), (long)l);
        while (0Z.b("\u00cd", (Object)callSite, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 0Z.class, 1177)), (long)l) != false) {
            List list = (List)((Object)0Z.b("\u00cd", (Object)callSite, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 0Z.class, 1178)), (long)l));
            0Z.b("\u00cd", (Object)list, arg_0 -> 0Z.8(object, arg_0), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 0Z.class, 1179)), (long)l);
            if (!bl) continue;
        }
    }

    public void 8() {
        long l = a ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 0Z.class, 1180));
        0Z.b("\u00cd", (Object)0Z.b("\u00f0", (Object)this, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 0Z.class, 1181)), (long)l), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 0Z.class, 1182)), (long)l);
        0Z.b("\u00cd", (Object)0Z.b("\u00f0", (Object)this, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 0Z.class, 1183)), (long)l), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 0Z.class, 1184)), (long)l);
    }

    public void 8(1J j) {
        block6: {
            List list;
            boolean bl;
            long l;
            block5: {
                l = a ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 0Z.class, 1185));
                bl = 2W.2();
                List list2 = (List)((Object)0Z.b("\u00cd", (Object)0Z.b("\u00f0", (Object)this, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 0Z.class, 1186)), (long)l), j.getClass(), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 0Z.class, 1187)), (long)l));
                try {
                    list = list2;
                    if (bl) break block5;
                    if (list == null) break block6;
                }
                catch (Throwable throwable) {
                    throw 0Z.a(throwable);
                }
                list = list2;
            }
            CallSite callSite = 0Z.b("\u00cd", (Object)list, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 0Z.class, 1188)), (long)l);
            while (0Z.b("\u00cd", (Object)callSite, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 0Z.class, 1189)), (long)l) != false) {
                9t t = (9t)((Object)0Z.b("\u00cd", (Object)callSite, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 0Z.class, 1190)), (long)l));
                try {
                    0Z.b("\u00cd", (Object)t, (Object)j, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 0Z.class, 1191)), (long)l);
                }
                catch (Throwable throwable) {
                    0Z.b("\u00cd", (Object)0Z.b("\u00d4", (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 0Z.class, 1192)), (long)l), (Object)0Z.b("\u00cd", (Object)0Z.b("\u00cd", (Object)0Z.b("\u00cd", (Object)0Z.b("\u00cd", (Object)0Z.b("\u00cd", (Object)new StringBuilder(), (Object)0Z.a("e", (int)( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 0Z.class, 198)), (long)(( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 0Z.class, 1193)) ^ l)), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 0Z.class, 1194)), (long)l), (Object)0Z.b("\u00cd", j.getClass(), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 0Z.class, 1195)), (long)l), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 0Z.class, 1196)), (long)l), (Object)0Z.a("e", (int)( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 0Z.class, 199)), (long)(( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 0Z.class, 1197)) ^ l)), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 0Z.class, 1198)), (long)l), (Object)0Z.b("\u00cd", 0Z.b("\u00cd", (Object)t, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 0Z.class, 1199)), (long)l).getClass(), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 0Z.class, 1200)), (long)l), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 0Z.class, 1201)), (long)l), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 0Z.class, 1202)), (long)l), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 0Z.class, 1203)), (long)l);
                    0Z.b("\u00cd", (Object)throwable, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 0Z.class, 1204)), (long)l);
                }
                if (!bl) continue;
            }
        }
    }

    private static boolean 8(Object object, 9t t) {
        boolean bl;
        long l = a ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 0Z.class, 1205));
        try {
            bl = 0Z.b("\u00cd", (Object)t, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 0Z.class, 1206)), (long)l) == object;
        }
        catch (RuntimeException runtimeException) {
            throw 0Z.a(runtimeException);
        }
        return bl;
    }

    private static CopyOnWriteArrayList 6(Class clazz) {
        return new CopyOnWriteArrayList();
    }

    /*
     * Unable to fully structure code
     */
    static {
        block21: {
            block20: {
                block19: {
                    block18: {
                        0Z.a = dev.krypton.d.a(8385869007557834840L, -7328572917829057569L, MethodHandles.lookup().lookupClass()).a(2259713183163L);
                        var20 = 0Z.a ^ 59848665855464L;
                        0Z.e = new Object[78];
                        0Z.f = new String[78];
                        0Z.a();
                        0Z.d = new HashMap<K, V>(13);
                        0Z.7(new String[1]);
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
                        var18_3 = new String[4];
                        var16_4 = 0;
                        var15_5 = "\u00a5[8a\u00dc\u00b1(\u00e1\u0016\u00a0\u00f3J\u008f\u000b\u00a4\u00f3)c\n\u0091\u00a3\u008b<GI\u00de*\n\u001aYG\u00ae\u00d8Z,\u008f\u008a\u00fc\u00f7\u00a8\u00ddC\u0090d\u0098\u00d3\u009d\u00ef;\u00c0_R\u00ddN\u00f7\u00f3\u00ed\u0098,x6\u0086\u00ec'0;W$\u00e5\u0090o1vv\u0082:B\u00e5\u00b1\n\u0090\u00bc-\u00f2\u008a\u0090\u001a\u0098j\u0011\u001a\u00887\u00dbi\u0012\u00ec\u0085\u00e7\u00a10a\u001c&a5\b\u008d\u00d661\u008f\u0095";
                        var17_6 = "\u00a5[8a\u00dc\u00b1(\u00e1\u0016\u00a0\u00f3J\u008f\u000b\u00a4\u00f3)c\n\u0091\u00a3\u008b<GI\u00de*\n\u001aYG\u00ae\u00d8Z,\u008f\u008a\u00fc\u00f7\u00a8\u00ddC\u0090d\u0098\u00d3\u009d\u00ef;\u00c0_R\u00ddN\u00f7\u00f3\u00ed\u0098,x6\u0086\u00ec'0;W$\u00e5\u0090o1vv\u0082:B\u00e5\u00b1\n\u0090\u00bc-\u00f2\u008a\u0090\u001a\u0098j\u0011\u001a\u00887\u00dbi\u0012\u00ec\u0085\u00e7\u00a10a\u001c&a5\b\u008d\u00d661\u008f\u0095".length();
                        var14_7 = 64;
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
                            var18_3[var16_4++] = 0Z.a(var19_9).intern();
                            if ((var13_8 += var14_7) < var17_6) {
                                var14_7 = var15_5.charAt(var13_8);
                                ** continue;
                            }
                            var15_5 = "\u00ad`\u000f\u00c7A\u00cc\u00a0\u00c6k\u0093\fE\u00a1\u00f7\u00f4\u00dd\u0010\u00ea\u00cem\u00cc\u0016:\u0016S\u00e7\u00ed\u00bf\u00bd\u009a\u0086wS";
                            var17_6 = "\u00ad`\u000f\u00c7A\u00cc\u00a0\u00c6k\u0093\fE\u00a1\u00f7\u00f4\u00dd\u0010\u00ea\u00cem\u00cc\u0016:\u0016S\u00e7\u00ed\u00bf\u00bd\u009a\u0086wS".length();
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
                            var18_3[var16_4++] = 0Z.a(var19_9).intern();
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
                0Z.b = var18_3;
                0Z.c = new String[4];
                var1_10 = Cipher.getInstance("DES/CBC/NoPadding");
                v7 = SecretKeyFactory.getInstance("DES");
                v8 = new byte[8];
                v9 = v8;
                v8[0] = (byte)(var20 >>> 56);
                for (var2_11 = 1; var2_11 < 8; ++var2_11) {
                    v9 = v9;
                    v9[var2_11] = (byte)(var20 << var2_11 * 8 >>> 56);
                }
                var1_10.init(2, (Key)v7.generateSecret(new DESKeySpec(v9)), new IvParameterSpec(new byte[8]));
                var0_12 = new long[5];
                var4_13 = 0;
                var5_14 = "\u00f7\u00cbH\u00fd;\u00b9\u00f9\u0083q\u00e4A\u00e1a;\u00919\u00f4\u0087\u00e5\u00d1\u0007k\u00d9\b";
                var6_15 = "\u00f7\u00cbH\u00fd;\u00b9\u00f9\u0083q\u00e4A\u00e1a;\u00919\u00f4\u0087\u00e5\u00d1\u0007k\u00d9\b".length();
                var3_16 = 0;
                while (true) {
                    var7_17 = var5_14.substring(var3_16, var3_16 += 8).getBytes("ISO-8859-1");
                    v10 = var0_12;
                    v11 = var4_13++;
                    v12 = ((long)var7_17[0] & 255L) << 56 | ((long)var7_17[1] & 255L) << 48 | ((long)var7_17[2] & 255L) << 40 | ((long)var7_17[3] & 255L) << 32 | ((long)var7_17[4] & 255L) << 24 | ((long)var7_17[5] & 255L) << 16 | ((long)var7_17[6] & 255L) << 8 | (long)var7_17[7] & 255L;
                    v13 = -1;
                    break block20;
                    break;
                }
lbl81:
                // 1 sources

                while (true) {
                    v10[v11] = v14;
                    if (var3_16 < var6_15) ** continue;
                    var5_14 = "\u001f\u001c\u00fb?\u001b{0A\u0007S\u00df\u0007\u00af\u00b1\u00ddl";
                    var6_15 = "\u001f\u001c\u00fb?\u001b{0A\u0007S\u00df\u0007\u00af\u00b1\u00ddl".length();
                    var3_16 = 0;
                    while (true) {
                        var7_17 = var5_14.substring(var3_16, var3_16 += 8).getBytes("ISO-8859-1");
                        v10 = var0_12;
                        v11 = var4_13++;
                        v12 = ((long)var7_17[0] & 255L) << 56 | ((long)var7_17[1] & 255L) << 48 | ((long)var7_17[2] & 255L) << 40 | ((long)var7_17[3] & 255L) << 32 | ((long)var7_17[4] & 255L) << 24 | ((long)var7_17[5] & 255L) << 16 | ((long)var7_17[6] & 255L) << 8 | (long)var7_17[7] & 255L;
                        v13 = 0;
                        break block20;
                        break;
                    }
                    break;
                }
lbl94:
                // 1 sources

                while (true) {
                    v10[v11] = v14;
                    if (var3_16 < var6_15) ** continue;
                    break block21;
                    break;
                }
            }
            var8_18 = v12;
            var10_19 = var1_10.doFinal(new byte[]{(byte)(var8_18 >>> 56), (byte)(var8_18 >>> 48), (byte)(var8_18 >>> 40), (byte)(var8_18 >>> 32), (byte)(var8_18 >>> 24), (byte)(var8_18 >>> 16), (byte)(var8_18 >>> 8), (byte)var8_18});
            v14 = ((long)var10_19[0] & 255L) << 56 | ((long)var10_19[1] & 255L) << 48 | ((long)var10_19[2] & 255L) << 40 | ((long)var10_19[3] & 255L) << 32 | ((long)var10_19[4] & 255L) << 24 | ((long)var10_19[5] & 255L) << 16 | ((long)var10_19[6] & 255L) << 8 | (long)var10_19[7] & 255L;
            switch (v13) {
                default: {
                    ** continue;
                }
                ** case 0:
lbl107:
                // 1 sources

                ** continue;
            }
        }
        0Z.0 = (int)var0_12[0];
        0Z.5 = (int)var0_12[3];
        0Z.3 = (int)var0_12[1];
        0Z.1 = (int)var0_12[2];
        0Z.9 = (int)var0_12[4];
        0Z.6 = 0Z.b("N", (ToIntFunction<9t>)LambdaMetafactory.metafactory(null, null, null, (Ljava/lang/Object;)I, 9(), (Ldev/krypton/9t;)I)(), (long)-4782589144482011101L, (long)var20);
    }

    public static void 7(String[] stringArray) {
        4 = stringArray;
    }

    public static String[] 5() {
        return 4;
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
            int n3 = ( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 0Z.class, 200)) & byArray[i];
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
        int n2 = n ^ (int)(l & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 0Z.class, 1207))) ^ ( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 0Z.class, 201));
        if (c[n2] == null) {
            Object[] objectArray;
            try {
                Long l2 = Thread.currentThread().threadId();
                objectArray = (Object[])d.get(l2);
                if (objectArray == null) {
                    objectArray = new Object[]{Cipher.getInstance( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 0Z.class, 947)), SecretKeyFactory.getInstance( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 0Z.class, 948)), new IvParameterSpec(new byte[8])};
                    d.put(l2, objectArray);
                }
            }
            catch (Exception exception) {
                throw new RuntimeException( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 0Z.class, 949), exception);
            }
            byte[] byArray = new byte[8];
            byArray[0] = (byte)(l >>> 56);
            for (int i = 1; i < 8; ++i) {
                byArray[i] = (byte)(l << i * 8 >>> 56);
            }
            DESKeySpec dESKeySpec = new DESKeySpec(byArray);
            SecretKey secretKey = ((SecretKeyFactory)objectArray[1]).generateSecret(dESKeySpec);
            ((Cipher)objectArray[0]).init(2, (Key)secretKey, (IvParameterSpec)objectArray[2]);
            byte[] byArray2 = b[n2].getBytes( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 0Z.class, 950));
            0Z.c[n2] = 0Z.a(((Cipher)objectArray[0]).doFinal(byArray2));
        }
        return c[n2];
    }

    private static Object a(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, Object[] objectArray) {
        int n = (Integer)objectArray[0];
        long l = (Long)objectArray[1];
        String string2 = 0Z.a(n, l);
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
            throw new RuntimeException(( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 0Z.class, 951)) + ( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 0Z.class, 952)) + string + ( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 0Z.class, 953)) + methodType.toString(), exception);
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
            case 0 -> 45;
            case 1 -> 2;
            case 2 -> 62;
            case 3 -> 32;
            case 4 -> 31;
            case 5 -> 4;
            case 6 -> 26;
            case 7 -> 53;
            case 8 -> 55;
            case 9 -> 36;
            case 10 -> 20;
            case 11 -> 3;
            case 12 -> 5;
            case 13 -> 0;
            case 14 -> 59;
            case 15 -> 19;
            case 16 -> 25;
            case 17 -> 9;
            case 18 -> 58;
            case 19 -> 40;
            case 20 -> 29;
            case 21 -> 27;
            case 22 -> 38;
            case 23 -> 11;
            case 24 -> 63;
            case 25 -> 54;
            case 26 -> 39;
            case 27 -> 12;
            case 28 -> 7;
            case 29 -> 56;
            case 30 -> 61;
            case 31 -> 42;
            case 32 -> 18;
            case 33 -> 28;
            case 34 -> 30;
            case 35 -> 21;
            case 36 -> 49;
            case 37 -> 24;
            case 38 -> 1;
            case 39 -> 46;
            case 40 -> 34;
            case 41 -> 47;
            case 42 -> 33;
            case 43 -> 14;
            case 44 -> 60;
            case 45 -> 43;
            case 46 -> 6;
            case 47 -> 22;
            case 48 -> 16;
            case 49 -> 50;
            case 50 -> 13;
            case 51 -> 23;
            case 52 -> 51;
            case 53 -> 41;
            case 54 -> 35;
            case 55 -> 44;
            case 56 -> 37;
            case 57 -> 8;
            case 58 -> 15;
            case 59 -> 10;
            case 60 -> 52;
            case 61 -> 57;
            case 62 -> 17;
            default -> 48;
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
        0Z.f[n3] = new String(cArray);
        return n3;
    }

    private static void a() {
        Object[] objectArray = e;
        e[0] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 0Z.class, 954);
        objectArray[1] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 0Z.class, 955);
        objectArray[2] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 0Z.class, 956);
        objectArray[3] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 0Z.class, 957);
        objectArray[4] = Boolean.TYPE;
        0Z.f[4] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 0Z.class, 958);
        objectArray[5] = Integer.TYPE;
        0Z.f[5] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 0Z.class, 959);
        objectArray[6] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 0Z.class, 960);
        objectArray[7] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 0Z.class, 961);
        objectArray[8] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 0Z.class, 962);
        objectArray[9] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 0Z.class, 963);
        objectArray[10] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 0Z.class, 964);
        objectArray[11] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 0Z.class, 965);
        objectArray[12] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 0Z.class, 966);
        objectArray[13] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 0Z.class, 967);
        objectArray[14] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 0Z.class, 968);
        objectArray[15] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 0Z.class, 969);
        objectArray[16] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 0Z.class, 970);
        objectArray[17] = Void.TYPE;
        0Z.f[17] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 0Z.class, 971);
        objectArray[18] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 0Z.class, 972);
        objectArray[19] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 0Z.class, 973);
        objectArray[20] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 0Z.class, 974);
        objectArray[21] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 0Z.class, 975);
        objectArray[22] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 0Z.class, 976);
        objectArray[23] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 0Z.class, 977);
        objectArray[24] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 0Z.class, 978);
        objectArray[25] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 0Z.class, 979);
        objectArray[26] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 0Z.class, 980);
        objectArray[27] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 0Z.class, 981);
        objectArray[28] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 0Z.class, 982);
        objectArray[29] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 0Z.class, 983);
        objectArray[30] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 0Z.class, 984);
        objectArray[31] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 0Z.class, 985);
        objectArray[32] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 0Z.class, 986);
        objectArray[33] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 0Z.class, 987);
        objectArray[34] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 0Z.class, 988);
        objectArray[35] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 0Z.class, 989);
        objectArray[36] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 0Z.class, 990);
        objectArray[37] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 0Z.class, 991);
        objectArray[38] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 0Z.class, 992);
        objectArray[39] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 0Z.class, 993);
        objectArray[40] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 0Z.class, 994);
        objectArray[41] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 0Z.class, 995);
        objectArray[42] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 0Z.class, 996);
        objectArray[43] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 0Z.class, 997);
        objectArray[44] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 0Z.class, 998);
        objectArray[45] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 0Z.class, 999);
        objectArray[46] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 0Z.class, 1000);
        objectArray[47] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 0Z.class, 1001);
        objectArray[48] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 0Z.class, 1002);
        objectArray[49] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 0Z.class, 1003);
        objectArray[50] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 0Z.class, 1004);
        objectArray[51] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 0Z.class, 1005);
        objectArray[52] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 0Z.class, 1006);
        objectArray[53] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 0Z.class, 1007);
        objectArray[54] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 0Z.class, 1008);
        objectArray[55] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 0Z.class, 1009);
        objectArray[56] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 0Z.class, 1010);
        objectArray[57] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 0Z.class, 1011);
        objectArray[58] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 0Z.class, 1012);
        objectArray[59] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 0Z.class, 1013);
        objectArray[60] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 0Z.class, 1014);
        objectArray[61] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 0Z.class, 1015);
        objectArray[62] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 0Z.class, 1016);
        objectArray[63] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 0Z.class, 1017);
        objectArray[64] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 0Z.class, 1018);
        objectArray[65] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 0Z.class, 1019);
        objectArray[66] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 0Z.class, 1020);
        objectArray[67] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 0Z.class, 1021);
        objectArray[68] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 0Z.class, 1022);
        objectArray[69] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 0Z.class, 1023);
        objectArray[70] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 0Z.class, 1024);
        objectArray[71] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 0Z.class, 1025);
        objectArray[72] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 0Z.class, 1026);
        objectArray[73] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 0Z.class, 1027);
        objectArray[74] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 0Z.class, 1028);
        objectArray[75] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 0Z.class, 1029);
        objectArray[76] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 0Z.class, 1030);
        Object[] objectArray2 = objectArray;
        objectArray[77] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 0Z.class, 1031);
    }

    private static Class b(long l, long l2) {
        Object object;
        Class<?> clazz;
        block2: {
            clazz = null;
            int n = 0Z.a(l, l2);
            object = e[n];
            try {
                if (!(object instanceof String)) break block2;
                0Z.e[n] = clazz = Class.forName(f[n]);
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
        Field field = 0Z.a(clazz, string, clazz2);
        if (field != null) {
            return field;
        }
        Class<?>[] classArray = clazz.getInterfaces();
        if (classArray != null) {
            for (int i = 0; i < classArray.length; ++i) {
                field = 0Z.b(classArray[i], string, clazz2);
                if (field == null) continue;
                return field;
            }
        }
        return null;
    }

    private static Field c(long l, long l2) {
        int n = 0Z.a(l, l2);
        Object object = e[n];
        if (object instanceof String) {
            String string = f[n];
            int n2 = string.indexOf(8);
            Class clazz = 0Z.b(Long.parseLong(string.substring(0, n2), 36), 0L);
            int n3 = string.indexOf(8, ++n2);
            String string2 = string.substring(n2, n3);
            Class clazz2 = 0Z.b(Long.parseLong(string.substring(++n3), 36), 0L);
            Class clazz3 = clazz;
            while (true) {
                Field field;
                if ((field = 0Z.a(clazz3, string2, clazz2)) != null) {
                    0Z.e[n] = field;
                    return field;
                }
                Class<?>[] classArray = clazz3.getInterfaces();
                if (classArray != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        field = 0Z.b(classArray[i], string2, clazz2);
                        if (field == null) continue;
                        0Z.e[n] = field;
                        return field;
                    }
                }
                if (clazz3.getName().equals( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 0Z.class, 1032))) break;
                if ((clazz3 = clazz3.getSuperclass()) != null) continue;
                clazz3 = 0Z.b( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 0Z.class, 1208), 0L);
            }
            StringBuffer stringBuffer = new StringBuffer();
            stringBuffer.append( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 0Z.class, 1033)).append(clazz.getName()).append(' ').append(clazz2.getName()).append(' ').append(string2);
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
        Method method = 0Z.a(clazz, string, clazz2, n, classArray);
        if (method != null) {
            return method;
        }
        Class<?>[] classArray2 = clazz.getInterfaces();
        if (classArray2 != null) {
            for (int i = 0; i < classArray2.length; ++i) {
                method = 0Z.b(classArray2[i], string, clazz2, n, classArray);
                if (method == null) continue;
                return method;
            }
        }
        return null;
    }

    private static Method d(long l, long l2) {
        int n = 0Z.a(l, l2);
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
                clazz3 = 0Z.b(Long.parseLong(string2.substring(0, n3), 36), 0L);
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
                    clazz2 = 0Z.b(Long.parseLong(string2.substring(n6, n7), 36), 0L);
                    if (i < n2) {
                        classArray2[i] = clazz2;
                    }
                    n6 = n7 + 1;
                }
                clazz = clazz3;
                do {
                    if ((classArray = 0Z.a(clazz, string, clazz2, n2, classArray2)) != null) {
                        0Z.e[n] = classArray;
                        return classArray;
                    }
                    if (clazz.getName().equals( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 0Z.class, 1034))) break block10;
                } while ((clazz = clazz.getSuperclass()) != null);
                clazz = 0Z.b( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 0Z.class, 1209), 0L);
            }
            clazz = clazz3;
            while (true) {
                if ((classArray = clazz.getInterfaces()) != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        Method method = 0Z.b(classArray[i], string, clazz2, n2, classArray2);
                        if (method == null) continue;
                        0Z.e[n] = method;
                        return method;
                    }
                }
                if (clazz.getName().equals( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 0Z.class, 1035))) break;
                if ((clazz = clazz.getSuperclass()) != null) continue;
                clazz = 0Z.b( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 0Z.class, 1210), 0L);
            }
            StringBuffer stringBuffer = new StringBuffer();
            stringBuffer.append( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 0Z.class, 1036)).append(clazz3.getName()).append(' ').append(clazz2.getName()).append(' ').append(string).append('(');
            int n8 = 0;
            while (n8 < n2) {
                stringBuffer.append(classArray2[n8].getName());
                if (++n8 >= n2) continue;
                stringBuffer.append( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 0Z.class, 1037));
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
            if (c == '\u00f0' || c == '\u00e1' || c == '\u00d4' || c == '\u00d1') {
                field = 0Z.c(l, l2);
                Class<?> clazz = field.getDeclaringClass();
                String string2 = field.getName();
                Class<?> clazz2 = field.getType();
                methodHandle = c == '\u00f0' ? lookup.findGetter(clazz, string2, clazz2) : (c == '\u00e1' ? lookup.findSetter(clazz, string2, clazz2) : (c == '\u00d4' ? lookup.findStaticGetter(clazz, string2, clazz2) : lookup.findStaticSetter(clazz, string2, clazz2)));
            } else {
                method = 0Z.d(l, l2);
                Class<?> clazz = method.getDeclaringClass();
                String string3 = method.getName();
                MethodType methodType2 = MethodType.methodType(method.getReturnType(), method.getParameterTypes());
                methodHandle = c == '\u00cd' ? lookup.findVirtual(clazz, string3, methodType2) : (c == 'N' ? lookup.findStatic(clazz, string3, methodType2) : lookup.findSpecial(clazz, string3, methodType2, clazz));
            }
            return MethodHandles.dropArguments(methodHandle, methodType.parameterCount() - 2, new Class[]{Long.TYPE, Long.TYPE});
        }
        catch (Exception exception) {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append(exception.getClass().getName()).append( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 0Z.class, 1038)).append(field != null ? field.toString() : (method != null ? method.toString() : ( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 0Z.class, 1039)))).append( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 0Z.class, 1040)).append(exception.toString());
            throw new RuntimeException(stringBuilder.toString());
        }
    }

    private static Object a(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, MethodType methodType, Object[] objectArray) {
        int n = objectArray.length - 2;
        long l = (Long)objectArray[n];
        long l2 = (Long)objectArray[++n];
        MethodHandle methodHandle = 0Z.a(lookup, mutableCallSite, string, methodType, l, l2);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(methodHandle, methodType));
        return methodHandle.asSpreader(Object[].class, objectArray.length).invoke(objectArray);
    }

    private static CallSite b(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        try {
            mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(cfr_ldc_1().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string, methodType), methodType));
        }
        catch (Exception exception) {
            throw new RuntimeException(( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 0Z.class, 1041)) + ( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 0Z.class, 1042)) + string + ( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 0Z.class, 1043)) + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    private static Object[] b() {
        return new Object[0];
    }

    private static Object[] a(Object object, Object object2) {
        return new Object[]{object, object2};
    }

    private static Object[] a(Object object, Object object2, Object object3, Object object4, Object object5, Object object6) {
        return new Object[]{object, object2, object3, object4, object5, object6};
    }

    private static Object[] a(Object object) {
        return new Object[]{object};
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle cfr_ldc_0() {
        try {
            return MethodHandles.lookup().findStatic(0Z.class, "a", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/Object;", null));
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
            return MethodHandles.lookup().findStatic(0Z.class, "a", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;[Ljava/lang/Object;)Ljava/lang/Object;", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }
}

