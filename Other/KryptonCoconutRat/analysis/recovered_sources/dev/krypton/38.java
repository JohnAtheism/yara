/*
 * Decompiled with CFR 0.152.
 */
package dev.krypton;

import dev.krypton.1Z;
import dev.krypton.2Q;
import dev.krypton.2l;
import dev.krypton.4w;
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
 * Duplicate member names - consider using --renamedupmembers true
 * Uses jvm11+ dynamic constants - pseudocode provided - see https://www.benf.org/other/cfr/dynamic-constants.html
 */
public class 38 {
    private static final int 9;
    private static final int 5y;
    public static final 2l 5t;
    private static final 2l 5C;
    private static final 2l 6;
    private static final 2l 50;
    private static final 2l 5g;
    private static final 2l 5k;
    private static final 2l 7;
    private static final 2l 5E;
    private static final 2l 1;
    private static final 2l 8;
    public static final 2l 5q;
    public static final 2l 5F;
    public static final 2l 5d;
    public static final 2l 5h;
    public static final 2l 5w;
    public static final 2l 3;
    public static final 2l 2;
    public static final 2l 5n;
    private static final 2l 5l;
    private static final 2l 5M;
    private static final 2l 0;
    private static final 2l 5U;
    private static final 2l 4;
    private static final 2l 5L;
    private static final int 5O;
    private static final int 5c;
    private static final int 5;
    private static String[] 5z;
    private static final long a;
    private static final long[] b;
    private static final Integer[] c;
    private static final Map d;
    private static final Object[] e;
    private static final String[] f;
    private static transient /* synthetic */ String cUUmbTSoUb = "LW+1JyYu6mHVMTAY5UwneZMFiBc3gyeJo7/AqXBycJU=";

    private 38() {
    }

    public static 2l 41(Object[] objectArray) {
        long l = (Long)objectArray[0];
        l = a ^ l;
        return 38.b("\u00c1", (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 38.class, 9708)), (long)l);
    }

    public static 2l 4B(Object[] objectArray) {
        int n = (Integer)objectArray[1];
        long l = (Long)objectArray[0];
        long l2 = (l << 8 | (long)n << 56 >>> 56) ^ a;
        return 38.b("\u00c1", (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 38.class, 9709)), (long)l2);
    }

    public static 2l 9(Object[] objectArray) {
        long l = (Long)objectArray[0];
        l = a ^ l;
        return 38.b("\u00c1", (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 38.class, 9710)), (long)l);
    }

    public static 2l 4(Object[] objectArray) {
        long l = (Long)objectArray[0];
        l = a ^ l;
        return 38.b("\u00c1", (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 38.class, 9711)), (long)l);
    }

    public static 2l 6(Object[] objectArray) {
        long l = (Long)objectArray[0];
        l = a ^ l;
        return 38.b("\u00c1", (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 38.class, 9712)), (long)l);
    }

    public static 2l 44(Object[] objectArray) {
        long l = (Long)objectArray[0];
        l = a ^ l;
        return 38.b("\u00c1", (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 38.class, 9713)), (long)l);
    }

    public static 2l 47(Object[] objectArray) {
        long l = (Long)objectArray[0];
        l = a ^ l;
        return 38.b("\u00c1", (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 38.class, 9714)), (long)l);
    }

    public static 2l 2(Object[] objectArray) {
        long l = (Long)objectArray[0];
        l = a ^ l;
        return 38.b("\u00c1", (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 38.class, 9715)), (long)l);
    }

    public static 2l 5(Object[] objectArray) {
        2l l = (2l)objectArray[1];
        int n = (Integer)objectArray[2];
        long l2 = (Long)objectArray[0];
        long l3 = l2 = a ^ l2;
        long l4 = (l3 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 38.class, 9716))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 38.class, 9717));
        long l5 = (l3 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 38.class, 9718))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 38.class, 9719));
        Object[] objectArray2 = new Object[2];
        objectArray2[1] = l4;
        objectArray2[0] = 38.b("\u00c1", (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 38.class, 9720)), (long)l2);
        Object[] objectArray3 = new Object[2];
        objectArray3[1] = n;
        objectArray3[0] = l5;
        return 38.b("\u00f5", (Object)38.b("\u00f5", (Object)l, (Object)objectArray2, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 38.class, 9721)), (long)l2), (Object)objectArray3, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 38.class, 9722)), (long)l2);
    }

    public static 2l 86(Object[] objectArray) {
        long l = (Long)objectArray[0];
        int n = (Integer)objectArray[2];
        2l l2 = (2l)objectArray[1];
        long l3 = l = a ^ l;
        long l4 = (l3 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 38.class, 9723))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 38.class, 9724));
        long l5 = (l3 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 38.class, 9725))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 38.class, 9726));
        Object[] objectArray2 = new Object[2];
        objectArray2[1] = l4;
        objectArray2[0] = 38.b("\u00c1", (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 38.class, 9727)), (long)l);
        Object[] objectArray3 = new Object[2];
        objectArray3[1] = n;
        objectArray3[0] = l5;
        return 38.b("\u00f5", (Object)38.b("\u00f5", (Object)l2, (Object)objectArray2, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 38.class, 9728)), (long)l), (Object)objectArray3, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 38.class, 9729)), (long)l);
    }

    public static 2l 7(Object[] objectArray) {
        long l = (Long)objectArray[0];
        l = a ^ l;
        return 38.b("\u00c1", (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 38.class, 9730)), (long)l);
    }

    public static 2l 4u(Object[] objectArray) {
        long l = (Long)objectArray[0];
        l = a ^ l;
        return 38.b("\u00c1", (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 38.class, 9731)), (long)l);
    }

    public static 2l 4h(Object[] objectArray) {
        long l = (Long)objectArray[0];
        l = a ^ l;
        return 38.b("\u00c1", (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 38.class, 9732)), (long)l);
    }

    public static 2l 4e(Object[] objectArray) {
        long l = (Long)objectArray[0];
        l = a ^ l;
        return 38.b("\u00c1", (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 38.class, 9733)), (long)l);
    }

    public static 2l 4X(Object[] objectArray) {
        long l = (Long)objectArray[0];
        l = a ^ l;
        return 38.b("\u00c1", (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 38.class, 9734)), (long)l);
    }

    public static 2l 4J(Object[] objectArray) {
        long l = (Long)objectArray[0];
        l = a ^ l;
        return 38.b("\u00c1", (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 38.class, 9735)), (long)l);
    }

    public static 2l 8(Object[] objectArray) {
        int n = (Integer)objectArray[2];
        long l = (Long)objectArray[1];
        2l l2 = (2l)objectArray[0];
        long l3 = ((l = a ^ l) ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 38.class, 9736))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 38.class, 9737));
        Object[] objectArray2 = new Object[5];
        objectArray2[4] = n;
        objectArray2[3] = (int)38.a("y", (int)( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 38.class, 1093)), (long)(( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 38.class, 9740)) ^ l));
        objectArray2[2] = (int)38.a("y", (int)( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 38.class, 1092)), (long)(( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 38.class, 9739)) ^ l));
        objectArray2[1] = (int)38.a("y", (int)( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 38.class, 1091)), (long)(( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 38.class, 9738)) ^ l));
        objectArray2[0] = l3;
        return 38.b("\u00f5", (Object)l2, (Object)objectArray2, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 38.class, 9741)), (long)l);
    }

    public static 2l 1(Object[] objectArray) {
        long l = (Long)objectArray[0];
        long l2 = ((l = a ^ l) ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 38.class, 9742))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 38.class, 9743));
        Object[] objectArray2 = new Object[3];
        objectArray2[2] = 0;
        objectArray2[1] = l2;
        objectArray2[0] = (int)38.a("y", (int)( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 38.class, 1094)), (long)(( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 38.class, 9744)) ^ l));
        return 38.b("\u00fb", (Object)objectArray2, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 38.class, 9745)), (long)l);
    }

    public static 2l 0I(Object[] objectArray) {
        long l = (Long)objectArray[1];
        int n = (Integer)objectArray[0];
        long l2 = ((l = a ^ l) ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 38.class, 9746))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 38.class, 9747));
        Object[] objectArray2 = new Object[3];
        objectArray2[2] = 0;
        objectArray2[1] = l2;
        objectArray2[0] = n;
        return 38.b("\u00fb", (Object)objectArray2, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 38.class, 9748)), (long)l);
    }

    public static 2l 0(Object[] objectArray) {
        long l = (Long)objectArray[0];
        long l2 = ((l = a ^ l) ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 38.class, 9749))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 38.class, 9750));
        Object[] objectArray2 = new Object[2];
        objectArray2[1] = l2;
        objectArray2[0] = (int)38.a("y", (int)( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 38.class, 1095)), (long)(( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 38.class, 9751)) ^ l));
        return 38.b("\u00fb", (Object)objectArray2, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 38.class, 9752)), (long)l);
    }

    public static 2l 3(Object[] objectArray) {
        long l = (Long)objectArray[0];
        4w w = (4w)((Object)objectArray[1]);
        l = a ^ l;
        return 38.b("\u00e4", (Object)((Object)w), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 38.class, 9753)), (long)l);
    }

    public static void 5(Object[] objectArray) {
        long l = (Long)objectArray[0];
        4w w = (4w)((Object)objectArray[1]);
        long l2 = ((l = a ^ l) ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 38.class, 9754))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 38.class, 9755));
        2l[] lArray = new 2l[38.a("y", (int)( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 38.class, 1096)), (long)(( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 38.class, 9756)) ^ l))];
        lArray[0] = 38.b("\u00c1", (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 38.class, 9757)), (long)l);
        lArray[1] = 38.b("\u00c1", (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 38.class, 9758)), (long)l);
        lArray[2] = 38.b("\u00c1", (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 38.class, 9759)), (long)l);
        lArray[3] = 38.b("\u00c1", (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 38.class, 9760)), (long)l);
        lArray[4] = 38.b("\u00c1", (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 38.class, 9761)), (long)l);
        lArray[5] = 38.b("\u00c1", (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 38.class, 9762)), (long)l);
        lArray[38.a("y", (int)( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 38.class, 1097)), (long)(( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 38.class, 9763)) ^ l))] = 38.b("\u00c1", (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 38.class, 9764)), (long)l);
        lArray[38.a("y", (int)( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 38.class, 1098)), (long)(( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 38.class, 9765)) ^ l))] = 38.b("\u00c1", (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 38.class, 9766)), (long)l);
        lArray[38.a("y", (int)( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 38.class, 1099)), (long)(( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 38.class, 9767)) ^ l))] = 38.b("\u00c1", (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 38.class, 9768)), (long)l);
        2l[] lArray2 = lArray;
        int n = 1Z.5();
        for (int i = 0; i < lArray2.length; ++i) {
            Object object;
            CallSite callSite;
            block6: {
                block7: {
                    callSite = 38.b("\u00e4", (Object)((Object)w), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 38.class, 9769)), (long)l)[i];
                    try {
                        try {
                            object = i;
                            int n2 = n;
                            if (( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 38.class, 9770)) > l) {
                                if (n2 == 0) break block6;
                                n2 = 3;
                            }
                            if (object >= n2) break block7;
                        }
                        catch (2Q q) {
                            throw 38.a(q);
                        }
                        object = 38.a("y", (int)( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 38.class, 1100)), (long)(( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 38.class, 9771)) ^ l));
                        break block6;
                    }
                    catch (2Q q) {
                        throw 38.a(q);
                    }
                }
                object = 38.a("y", (int)( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 38.class, 1101)), (long)(( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 38.class, 9772)) ^ l));
            }
            int n3 = object;
            Object[] objectArray2 = new Object[5];
            objectArray2[4] = n3;
            objectArray2[3] = (int)callSite[2];
            objectArray2[2] = (int)callSite[1];
            objectArray2[1] = (int)callSite[0];
            objectArray2[0] = l2;
            38.b("\u00f5", (Object)lArray2[i], (Object)objectArray2, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 38.class, 9773)), (long)l);
            if (n != 0) continue;
        }
    }

    /*
     * Unable to fully structure code
     */
    static {
        block9: {
            block8: {
                38.a = dev.krypton.d.a(5812064161607470960L, -8511569285933808586L, MethodHandles.lookup().lookupClass()).a(171747295741175L);
                var11 = 38.a ^ 94615039231908L;
                var13_1 = (var11 ^ 2380220665456191522L) & -7018864555603656721L;
                38.e = new Object[33];
                38.f = new String[33];
                38.a();
                38.d = new HashMap<K, V>(13);
                38.1(new String[2]);
                var0_2 = Cipher.getInstance("DES/CBC/NoPadding");
                v0 = SecretKeyFactory.getInstance("DES");
                v1 = new byte[8];
                v2 = v1;
                v1[0] = (byte)(var11 >>> 56);
                for (var1_3 = 1; var1_3 < 8; ++var1_3) {
                    v2 = v2;
                    v2[var1_3] = (byte)(var11 << var1_3 * 8 >>> 56);
                }
                var0_2.init(2, (Key)v0.generateSecret(new DESKeySpec(v2)), new IvParameterSpec(new byte[8]));
                var6_4 = new long[70];
                var3_5 = 0;
                var4_6 = "F{\u0003\u001a)o\u00fe\u008a\f\u00e1H\u00dd0\t\u0016\u00a0\u00d4\u009b\u00a3\n\u0015\u00b3o\u00d4\\\r\u0089\u008a\u00a6\u00b5\u00cd\u00b2\u0011M\u00c2Po\u00d5\u00e2#\u001aizD\u00c0\u00cb\u0081c\u00b7\u00c7\u0089\u0017\u00fbdh-\u00d1\u00bc\u00cc\u00a7\u00c3\u00da\u00dc_\u00c0r\u0010\u009b\u00cfl\u008a\u0002\\\u0011\u0081\u00b1J\u00dcm\u000f\u00e7l\u0096\u0017\u00e1\u00f1j\u008e\u0087\u0080\u00059j\u0016\u00db\u00a2\u00f1Dd\u00d0\u0007P\u00eeQ\u0017\u00f5\u00db\u00ea\u009a0\u00e5I\u001e\u00c5i\u00c5$\u00b1\u00a0\u009bu\u0017\u001e\\B\u0012d\u00cem\u008cv\u00e8\u007fh\u0013\u00bb3t\u00b3\u00dd\u00eb;\u0089\u00bc\u00f5|\u0089-\u00d7kq\fa\u00e0\u007f\u0004^\u00e9\u00b7\u00a0\u00ae\u00ce\u0087\u00bd\u00a5w`\u0018\u00bc\u00e9\u00fc,\u001bU\u0014RN\u00d8\u00e9\u00e2U\u0010\u00a93\u00ec\u00b2\u00f0\u00ef\u00ad)\u00d6\u008d\u00c8\b\u00c9\u0096F\u00bb\u00cf \u00b4c\u0084h{\u00dag\u0080\u00ce\u00811#H`.\u00b5Y\u00a4+\bt\u00af\u00ed\u0095V\u0088q\u00ed\u0080\u0002\u0084\u001cg\u000b\u00b3\u00d9\u00a2\u00f4\u00b4\u00af\u00fd,\u0089|V\u00d4\u00cdn\u008b\u00b1\u00fa\u00b4\u00f4.Q\u0001\u00a8\u00f3\u00ca\n\r]\u001b\u00b6PO_\u0005;G\u00bc\u001c\u00bcN\u00bd\u00fdZ\u00d7\u008aG4A'v\u00db\u00beI\u009aZ\u000e\u00b0\u0012~\u00adb0CZZ\u009a\u00eb\u00cb\u001c\u00bd\u00f1\t\u00a6\u00aeH\u00f0I\u00c9\u0084J6\u0096F\u00ea\u00ff\u008c\u00d9GO\u0081M\u00e8\u00b5&\u00d46\u00c5\u00866\u00cf\u0004\u0005d\u0007\u00c1\u0094\n\u00cc\u001e\u00ea#\u00d4s\u00c9U\u000e\u001b8\u00d3\u00bbi\u00b1\u00d0\u0089\u001e\f.\u00d4\u00ccim\u001e\u00a8\u001f}\u00ed\u000fI\u00f0\u00ab\u00d7\u00a3g;EL\u00bf\u00ceO^#b\u00fe\u0080\u00ec\u00fa[A\u0081.\u0086\u00f8\f6\u0000\u0019tv\u00de\u0013\u008bh\u0091\u00f6\u00d3\u00a7X\u00f2\u00185)\r\u00ca\u00cf\u00ac\u0084m\u0094\u00ed=\u00ea$X\u00b3I!\f|\u00ef\u00d1?0\u00c3\u00e5\u00bf\u00c4LeqP\u00d5}\u00ff\u0091+\\\u0007\u00a8|v>\u00d4\u0085\u009c\u00cf@\u00b5$\u009c\u00ec%\u00e0\u0096\u00b2x\u00922\u00ac\u00d2\u0004\u0084\u00d6\u00b1\u008f\u00a0\u009f\u00e6\u0084\u00ca\u00b42\u00a95\u00f3\u0014\u00bd@\u0091\u000b\u009c\u00ffQz\u00c5\u009c)h\u00bd\u00d7\u0012\u001a\u0093\u00c4\u00b0\u009f\u008c:\u0004\u00fe\u009f(\u00cf\u00f6c\u00e7\u00a9\u0090t?\u0096\u00a3\u008d@`\u00ae =\u00e6H\u00b12\u000bf;\u00f8\u0081/\u0084\u00f9\u00d4";
                var5_7 = "F{\u0003\u001a)o\u00fe\u008a\f\u00e1H\u00dd0\t\u0016\u00a0\u00d4\u009b\u00a3\n\u0015\u00b3o\u00d4\\\r\u0089\u008a\u00a6\u00b5\u00cd\u00b2\u0011M\u00c2Po\u00d5\u00e2#\u001aizD\u00c0\u00cb\u0081c\u00b7\u00c7\u0089\u0017\u00fbdh-\u00d1\u00bc\u00cc\u00a7\u00c3\u00da\u00dc_\u00c0r\u0010\u009b\u00cfl\u008a\u0002\\\u0011\u0081\u00b1J\u00dcm\u000f\u00e7l\u0096\u0017\u00e1\u00f1j\u008e\u0087\u0080\u00059j\u0016\u00db\u00a2\u00f1Dd\u00d0\u0007P\u00eeQ\u0017\u00f5\u00db\u00ea\u009a0\u00e5I\u001e\u00c5i\u00c5$\u00b1\u00a0\u009bu\u0017\u001e\\B\u0012d\u00cem\u008cv\u00e8\u007fh\u0013\u00bb3t\u00b3\u00dd\u00eb;\u0089\u00bc\u00f5|\u0089-\u00d7kq\fa\u00e0\u007f\u0004^\u00e9\u00b7\u00a0\u00ae\u00ce\u0087\u00bd\u00a5w`\u0018\u00bc\u00e9\u00fc,\u001bU\u0014RN\u00d8\u00e9\u00e2U\u0010\u00a93\u00ec\u00b2\u00f0\u00ef\u00ad)\u00d6\u008d\u00c8\b\u00c9\u0096F\u00bb\u00cf \u00b4c\u0084h{\u00dag\u0080\u00ce\u00811#H`.\u00b5Y\u00a4+\bt\u00af\u00ed\u0095V\u0088q\u00ed\u0080\u0002\u0084\u001cg\u000b\u00b3\u00d9\u00a2\u00f4\u00b4\u00af\u00fd,\u0089|V\u00d4\u00cdn\u008b\u00b1\u00fa\u00b4\u00f4.Q\u0001\u00a8\u00f3\u00ca\n\r]\u001b\u00b6PO_\u0005;G\u00bc\u001c\u00bcN\u00bd\u00fdZ\u00d7\u008aG4A'v\u00db\u00beI\u009aZ\u000e\u00b0\u0012~\u00adb0CZZ\u009a\u00eb\u00cb\u001c\u00bd\u00f1\t\u00a6\u00aeH\u00f0I\u00c9\u0084J6\u0096F\u00ea\u00ff\u008c\u00d9GO\u0081M\u00e8\u00b5&\u00d46\u00c5\u00866\u00cf\u0004\u0005d\u0007\u00c1\u0094\n\u00cc\u001e\u00ea#\u00d4s\u00c9U\u000e\u001b8\u00d3\u00bbi\u00b1\u00d0\u0089\u001e\f.\u00d4\u00ccim\u001e\u00a8\u001f}\u00ed\u000fI\u00f0\u00ab\u00d7\u00a3g;EL\u00bf\u00ceO^#b\u00fe\u0080\u00ec\u00fa[A\u0081.\u0086\u00f8\f6\u0000\u0019tv\u00de\u0013\u008bh\u0091\u00f6\u00d3\u00a7X\u00f2\u00185)\r\u00ca\u00cf\u00ac\u0084m\u0094\u00ed=\u00ea$X\u00b3I!\f|\u00ef\u00d1?0\u00c3\u00e5\u00bf\u00c4LeqP\u00d5}\u00ff\u0091+\\\u0007\u00a8|v>\u00d4\u0085\u009c\u00cf@\u00b5$\u009c\u00ec%\u00e0\u0096\u00b2x\u00922\u00ac\u00d2\u0004\u0084\u00d6\u00b1\u008f\u00a0\u009f\u00e6\u0084\u00ca\u00b42\u00a95\u00f3\u0014\u00bd@\u0091\u000b\u009c\u00ffQz\u00c5\u009c)h\u00bd\u00d7\u0012\u001a\u0093\u00c4\u00b0\u009f\u008c:\u0004\u00fe\u009f(\u00cf\u00f6c\u00e7\u00a9\u0090t?\u0096\u00a3\u008d@`\u00ae =\u00e6H\u00b12\u000bf;\u00f8\u0081/\u0084\u00f9\u00d4".length();
                var2_8 = 0;
                while (true) {
                    var7_9 = var4_6.substring(var2_8, var2_8 += 8).getBytes("ISO-8859-1");
                    v3 = var6_4;
                    v4 = var3_5++;
                    v5 = ((long)var7_9[0] & 255L) << 56 | ((long)var7_9[1] & 255L) << 48 | ((long)var7_9[2] & 255L) << 40 | ((long)var7_9[3] & 255L) << 32 | ((long)var7_9[4] & 255L) << 24 | ((long)var7_9[5] & 255L) << 16 | ((long)var7_9[6] & 255L) << 8 | (long)var7_9[7] & 255L;
                    v6 = -1;
                    break block8;
                    break;
                }
lbl32:
                // 1 sources

                while (true) {
                    v3[v4] = v7;
                    if (var2_8 < var5_7) ** continue;
                    var4_6 = "\u0006|\u008d\u0095\u0085l$m\u008b\u00aa\u001ez\u008fJ\u00ce\u00a6";
                    var5_7 = "\u0006|\u008d\u0095\u0085l$m\u008b\u00aa\u001ez\u008fJ\u00ce\u00a6".length();
                    var2_8 = 0;
                    while (true) {
                        var7_9 = var4_6.substring(var2_8, var2_8 += 8).getBytes("ISO-8859-1");
                        v3 = var6_4;
                        v4 = var3_5++;
                        v5 = ((long)var7_9[0] & 255L) << 56 | ((long)var7_9[1] & 255L) << 48 | ((long)var7_9[2] & 255L) << 40 | ((long)var7_9[3] & 255L) << 32 | ((long)var7_9[4] & 255L) << 24 | ((long)var7_9[5] & 255L) << 16 | ((long)var7_9[6] & 255L) << 8 | (long)var7_9[7] & 255L;
                        v6 = 0;
                        break block8;
                        break;
                    }
                    break;
                }
lbl45:
                // 1 sources

                while (true) {
                    v3[v4] = v7;
                    if (var2_8 < var5_7) ** continue;
                    break block9;
                    break;
                }
            }
            var8_10 = v5;
            var10_11 = var0_2.doFinal(new byte[]{(byte)(var8_10 >>> 56), (byte)(var8_10 >>> 48), (byte)(var8_10 >>> 40), (byte)(var8_10 >>> 32), (byte)(var8_10 >>> 24), (byte)(var8_10 >>> 16), (byte)(var8_10 >>> 8), (byte)var8_10});
            v7 = ((long)var10_11[0] & 255L) << 56 | ((long)var10_11[1] & 255L) << 48 | ((long)var10_11[2] & 255L) << 40 | ((long)var10_11[3] & 255L) << 32 | ((long)var10_11[4] & 255L) << 24 | ((long)var10_11[5] & 255L) << 16 | ((long)var10_11[6] & 255L) << 8 | (long)var10_11[7] & 255L;
            switch (v6) {
                default: {
                    ** continue;
                }
                ** case 0:
lbl58:
                // 1 sources

                ** continue;
            }
        }
        38.b = var6_4;
        38.c = new Integer[70];
        38.5 = (int)38.a("y", (int)23450, (long)(var11 ^ 3682262371545508246L));
        38.9 = (int)38.a("y", (int)11538, (long)(var11 ^ 6757092864813735708L));
        38.5O = (int)38.a("y", (int)17796, (long)(var11 ^ 5842288671557154697L));
        38.5c = (int)38.a("y", (int)12887, (long)(var11 ^ 8280750505737879674L));
        38.5y = (int)38.a("y", (int)8721, (long)(var11 ^ 3477223860651921420L));
        38.5t = new 2l(0, 0, 0, 0, var13_1);
        38.5C = new 2l((int)38.a("y", (int)16287, (long)(6350612758159035785L ^ var11)), (int)38.a("y", (int)12233, (long)(5992881131572567491L ^ var11)), (int)38.a("y", (int)16688, (long)(2252529006639837987L ^ var11)), (int)38.a("y", (int)2239, (long)(8955250928192273035L ^ var11)), var13_1);
        38.6 = new 2l((int)38.a("y", (int)746, (long)(2794909334439637202L ^ var11)), (int)38.a("y", (int)18231, (long)(4134503527953462576L ^ var11)), (int)38.a("y", (int)17122, (long)(8865319951118758114L ^ var11)), (int)38.a("y", (int)27410, (long)(4576527428272675116L ^ var11)), var13_1);
        38.50 = new 2l((int)38.a("y", (int)29493, (long)(4873127772207726896L ^ var11)), (int)38.a("y", (int)2607, (long)(3200182650374797365L ^ var11)), (int)38.a("y", (int)30300, (long)(2924412650876552299L ^ var11)), (int)38.a("y", (int)27410, (long)(4576527428272675116L ^ var11)), var13_1);
        38.5g = new 2l((int)38.a("y", (int)10691, (long)(8799904774923688946L ^ var11)), (int)38.a("y", (int)31664, (long)(8604122952683538831L ^ var11)), (int)38.a("y", (int)19650, (long)(3271952065302593227L ^ var11)), (int)38.a("y", (int)23416, (long)(987987749351221554L ^ var11)), var13_1);
        38.5k = new 2l((int)38.a("y", (int)32158, (long)(2720978299683622812L ^ var11)), (int)38.a("y", (int)10419, (long)(7195326519754332853L ^ var11)), (int)38.a("y", (int)8281, (long)(8636027065314972274L ^ var11)), (int)38.a("y", (int)29226, (long)(6262914436473995266L ^ var11)), var13_1);
        38.7 = new 2l((int)38.a("y", (int)2607, (long)(3200182650374797365L ^ var11)), (int)38.a("y", (int)2607, (long)(3200182650374797365L ^ var11)), (int)38.a("y", (int)7629, (long)(9174404137206001631L ^ var11)), (int)38.a("y", (int)29226, (long)(6262914436473995266L ^ var11)), var13_1);
        38.5E = new 2l((int)38.a("y", (int)15697, (long)(7061129072930295678L ^ var11)), (int)38.a("y", (int)8875, (long)(7039336347182829723L ^ var11)), (int)38.a("y", (int)16606, (long)(1254154624364802753L ^ var11)), (int)38.a("y", (int)29226, (long)(6262914436473995266L ^ var11)), var13_1);
        38.1 = new 2l((int)38.a("y", (int)10419, (long)(7195326519754332853L ^ var11)), (int)38.a("y", (int)10419, (long)(7195326519754332853L ^ var11)), (int)38.a("y", (int)19254, (long)(5951246461422729500L ^ var11)), (int)38.a("y", (int)29226, (long)(6262914436473995266L ^ var11)), var13_1);
        38.8 = new 2l((int)38.a("y", (int)31593, (long)(4935413716093389146L ^ var11)), (int)38.a("y", (int)5881, (long)(2690346672770884827L ^ var11)), (int)38.a("y", (int)20573, (long)(5602047214309958259L ^ var11)), (int)38.a("y", (int)29226, (long)(6262914436473995266L ^ var11)), var13_1);
        38.5q = new 2l((int)38.a("y", (int)63, (long)(8081402263348195955L ^ var11)), (int)38.a("y", (int)63, (long)(8081402263348195955L ^ var11)), (int)38.a("y", (int)63, (long)(8081402263348195955L ^ var11)), (int)38.a("y", (int)20158, (long)(8666689427691469977L ^ var11)), var13_1);
        38.5F = new 2l((int)38.a("y", (int)63, (long)(8081402263348195955L ^ var11)), (int)38.a("y", (int)63, (long)(8081402263348195955L ^ var11)), (int)38.a("y", (int)63, (long)(8081402263348195955L ^ var11)), (int)38.a("y", (int)3915, (long)(5721314303132155203L ^ var11)), var13_1);
        38.5d = new 2l((int)38.a("y", (int)63, (long)(8081402263348195955L ^ var11)), (int)38.a("y", (int)63, (long)(8081402263348195955L ^ var11)), (int)38.a("y", (int)63, (long)(8081402263348195955L ^ var11)), (int)38.a("y", (int)27240, (long)(7129578742382712908L ^ var11)), var13_1);
        38.5h = new 2l((int)38.a("y", (int)14341, (long)(3630865192758741505L ^ var11)), (int)38.a("y", (int)31899, (long)(2647716407367585415L ^ var11)), (int)38.a("y", (int)22842, (long)(7207320394688719651L ^ var11)), (int)38.a("y", (int)25441, (long)(8967736693274202439L ^ var11)), var13_1);
        38.5w = new 2l((int)38.a("y", (int)10476, (long)(8094146423256783567L ^ var11)), (int)38.a("y", (int)14397, (long)(8307413024861293118L ^ var11)), (int)38.a("y", (int)26055, (long)(941248681098434440L ^ var11)), (int)38.a("y", (int)16390, (long)(7984389386600018456L ^ var11)), var13_1);
        38.3 = new 2l((int)38.a("y", (int)9337, (long)(496401549402838642L ^ var11)), (int)38.a("y", (int)4671, (long)(4589683334284812318L ^ var11)), (int)38.a("y", (int)15506, (long)(1470833476217999008L ^ var11)), (int)38.a("y", (int)63, (long)(8081402263348195955L ^ var11)), var13_1);
        38.2 = new 2l((int)38.a("y", (int)1242, (long)(3657129836176160449L ^ var11)), (int)38.a("y", (int)27539, (long)(4129256191567157635L ^ var11)), (int)38.a("y", (int)27634, (long)(5173686652841417189L ^ var11)), (int)38.a("y", (int)63, (long)(8081402263348195955L ^ var11)), var13_1);
        38.5n = new 2l((int)38.a("y", (int)18226, (long)(2662114756823872776L ^ var11)), (int)38.a("y", (int)23792, (long)(6701032140115996389L ^ var11)), (int)38.a("y", (int)13476, (long)(8764466666549118600L ^ var11)), (int)38.a("y", (int)63, (long)(8081402263348195955L ^ var11)), var13_1);
        38.5l = new 2l((int)38.a("y", (int)22696, (long)(2794133078607260309L ^ var11)), (int)38.a("y", (int)8661, (long)(6779018495903503356L ^ var11)), (int)38.a("y", (int)16390, (long)(7984389386600018456L ^ var11)), (int)38.a("y", (int)16021, (long)(3760178548262014081L ^ var11)), var13_1);
        38.5M = new 2l((int)38.a("y", (int)8749, (long)(3276800736313053218L ^ var11)), (int)38.a("y", (int)25203, (long)(1398564558618611786L ^ var11)), (int)38.a("y", (int)63, (long)(8081402263348195955L ^ var11)), (int)38.a("y", (int)63, (long)(8081402263348195955L ^ var11)), var13_1);
        38.0 = new 2l((int)38.a("y", (int)13649, (long)(156521013931149159L ^ var11)), (int)38.a("y", (int)22406, (long)(8594061291604501911L ^ var11)), (int)38.a("y", (int)63, (long)(8081402263348195955L ^ var11)), (int)38.a("y", (int)63, (long)(8081402263348195955L ^ var11)), var13_1);
        38.5U = new 2l((int)38.a("y", (int)32238, (long)(639825777653895158L ^ var11)), (int)38.a("y", (int)20722, (long)(25133908189143743L ^ var11)), (int)38.a("y", (int)14514, (long)(6877022335430429335L ^ var11)), (int)38.a("y", (int)63, (long)(8081402263348195955L ^ var11)), var13_1);
        38.4 = new 2l((int)38.a("y", (int)18231, (long)(4134503527953462576L ^ var11)), (int)38.a("y", (int)27240, (long)(7129578742382712908L ^ var11)), (int)38.a("y", (int)8749, (long)(3276800736313053218L ^ var11)), (int)38.a("y", (int)8113, (long)(4360351878789279231L ^ var11)), var13_1);
        38.5L = new 2l((int)38.a("y", (int)18231, (long)(4134503527953462576L ^ var11)), (int)38.a("y", (int)27240, (long)(7129578742382712908L ^ var11)), (int)38.a("y", (int)8749, (long)(3276800736313053218L ^ var11)), (int)38.a("y", (int)30106, (long)(8168424771378333649L ^ var11)), var13_1);
    }

    public static void 1(String[] stringArray) {
        5z = stringArray;
    }

    public static String[] 9() {
        return 5z;
    }

    private static 2Q a(2Q q) {
        return q;
    }

    private static int a(int n, long l) {
        int n2 = n ^ (int)(l & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 38.class, 9774))) ^ ( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 38.class, 1102));
        if (c[n2] == null) {
            byte[] byArray;
            byte[] byArray2 = new byte[]{(byte)(l >>> 56), (byte)(l >>> 48), (byte)(l >>> 40), (byte)(l >>> 32), (byte)(l >>> 24), (byte)(l >>> 16), (byte)(l >>> 8), (byte)l};
            long l2 = b[n2];
            byte[] byArray3 = new byte[]{(byte)(l2 >>> 56), (byte)(l2 >>> 48), (byte)(l2 >>> 40), (byte)(l2 >>> 32), (byte)(l2 >>> 24), (byte)(l2 >>> 16), (byte)(l2 >>> 8), (byte)l2};
            Long l3 = Thread.currentThread().threadId();
            Object[] objectArray = (Object[])d.get(l3);
            try {
                if (objectArray == null) {
                    objectArray = new Object[]{Cipher.getInstance( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 38.class, 6367)), SecretKeyFactory.getInstance( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 38.class, 6368)), new IvParameterSpec(new byte[8])};
                    d.put(l3, objectArray);
                }
                DESKeySpec dESKeySpec = new DESKeySpec(byArray2);
                SecretKey secretKey = ((SecretKeyFactory)objectArray[1]).generateSecret(dESKeySpec);
                Cipher cipher = (Cipher)objectArray[0];
                cipher.init(2, (Key)secretKey, (IvParameterSpec)objectArray[2]);
                byArray = cipher.doFinal(byArray3);
            }
            catch (Exception exception) {
                throw new RuntimeException( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 38.class, 6369), exception);
            }
            int n3 = (byArray[4] & ( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 38.class, 1103))) << 24 | (byArray[5] & ( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 38.class, 1104))) << 16 | (byArray[6] & ( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 38.class, 1105))) << 8 | byArray[7] & ( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 38.class, 1106));
            38.c[n2] = n3;
        }
        return c[n2];
    }

    private static int a(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, Object[] objectArray) {
        int n = (Integer)objectArray[0];
        long l = (Long)objectArray[1];
        int n2 = 38.a(n, l);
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
            throw new RuntimeException(( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 38.class, 6370)) + ( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 38.class, 6371)) + string + ( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 38.class, 6372)) + methodType.toString(), exception);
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
            case 0 -> 0;
            case 1 -> 41;
            case 2 -> 23;
            case 3 -> 38;
            case 4 -> 36;
            case 5 -> 8;
            case 6 -> 56;
            case 7 -> 26;
            case 8 -> 34;
            case 9 -> 60;
            case 10 -> 14;
            case 11 -> 10;
            case 12 -> 7;
            case 13 -> 9;
            case 14 -> 45;
            case 15 -> 46;
            case 16 -> 43;
            case 17 -> 5;
            case 18 -> 42;
            case 19 -> 51;
            case 20 -> 55;
            case 21 -> 47;
            case 22 -> 62;
            case 23 -> 58;
            case 24 -> 21;
            case 25 -> 61;
            case 26 -> 49;
            case 27 -> 59;
            case 28 -> 30;
            case 29 -> 1;
            case 30 -> 44;
            case 31 -> 53;
            case 32 -> 15;
            case 33 -> 13;
            case 34 -> 6;
            case 35 -> 17;
            case 36 -> 39;
            case 37 -> 19;
            case 38 -> 29;
            case 39 -> 18;
            case 40 -> 54;
            case 41 -> 31;
            case 42 -> 4;
            case 43 -> 28;
            case 44 -> 11;
            case 45 -> 40;
            case 46 -> 35;
            case 47 -> 3;
            case 48 -> 25;
            case 49 -> 22;
            case 50 -> 37;
            case 51 -> 20;
            case 52 -> 63;
            case 53 -> 27;
            case 54 -> 32;
            case 55 -> 24;
            case 56 -> 52;
            case 57 -> 2;
            case 58 -> 12;
            case 59 -> 33;
            case 60 -> 48;
            case 61 -> 57;
            case 62 -> 16;
            default -> 50;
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
        38.f[n3] = new String(cArray);
        return n3;
    }

    private static void a() {
        Object[] objectArray = e;
        e[0] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 38.class, 6373);
        objectArray[1] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 38.class, 6374);
        objectArray[2] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 38.class, 6375);
        objectArray[3] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 38.class, 6376);
        objectArray[4] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 38.class, 6377);
        objectArray[5] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 38.class, 6378);
        objectArray[6] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 38.class, 6379);
        objectArray[7] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 38.class, 6380);
        objectArray[8] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 38.class, 6381);
        objectArray[9] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 38.class, 6382);
        objectArray[10] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 38.class, 6383);
        objectArray[11] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 38.class, 6384);
        objectArray[12] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 38.class, 6385);
        objectArray[13] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 38.class, 6386);
        objectArray[14] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 38.class, 6387);
        objectArray[15] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 38.class, 6388);
        objectArray[16] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 38.class, 6389);
        objectArray[17] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 38.class, 6390);
        objectArray[18] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 38.class, 6391);
        objectArray[19] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 38.class, 6392);
        objectArray[20] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 38.class, 6393);
        objectArray[21] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 38.class, 6394);
        objectArray[22] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 38.class, 6395);
        objectArray[23] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 38.class, 6396);
        objectArray[24] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 38.class, 6397);
        objectArray[25] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 38.class, 6398);
        objectArray[26] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 38.class, 6399);
        objectArray[27] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 38.class, 6400);
        objectArray[28] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 38.class, 6401);
        objectArray[29] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 38.class, 6402);
        objectArray[30] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 38.class, 6403);
        objectArray[31] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 38.class, 6404);
        Object[] objectArray2 = objectArray;
        objectArray[32] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 38.class, 6405);
    }

    private static Class b(long l, long l2) {
        Object object;
        Class<?> clazz;
        block2: {
            clazz = null;
            int n = 38.a(l, l2);
            object = e[n];
            try {
                if (!(object instanceof String)) break block2;
                38.e[n] = clazz = Class.forName(f[n]);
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
        Field field = 38.a(clazz, string, clazz2);
        if (field != null) {
            return field;
        }
        Class<?>[] classArray = clazz.getInterfaces();
        if (classArray != null) {
            for (int i = 0; i < classArray.length; ++i) {
                field = 38.b(classArray[i], string, clazz2);
                if (field == null) continue;
                return field;
            }
        }
        return null;
    }

    private static Field c(long l, long l2) {
        int n = 38.a(l, l2);
        Object object = e[n];
        if (object instanceof String) {
            String string = f[n];
            int n2 = string.indexOf(8);
            Class clazz = 38.b(Long.parseLong(string.substring(0, n2), 36), 0L);
            int n3 = string.indexOf(8, ++n2);
            String string2 = string.substring(n2, n3);
            Class clazz2 = 38.b(Long.parseLong(string.substring(++n3), 36), 0L);
            Class clazz3 = clazz;
            while (true) {
                Field field;
                if ((field = 38.a(clazz3, string2, clazz2)) != null) {
                    38.e[n] = field;
                    return field;
                }
                Class<?>[] classArray = clazz3.getInterfaces();
                if (classArray != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        field = 38.b(classArray[i], string2, clazz2);
                        if (field == null) continue;
                        38.e[n] = field;
                        return field;
                    }
                }
                if (clazz3.getName().equals( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 38.class, 6406))) break;
                if ((clazz3 = clazz3.getSuperclass()) != null) continue;
                clazz3 = 38.b( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 38.class, 9775), 0L);
            }
            StringBuffer stringBuffer = new StringBuffer();
            stringBuffer.append( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 38.class, 6407)).append(clazz.getName()).append(' ').append(clazz2.getName()).append(' ').append(string2);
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
        Method method = 38.a(clazz, string, clazz2, n, classArray);
        if (method != null) {
            return method;
        }
        Class<?>[] classArray2 = clazz.getInterfaces();
        if (classArray2 != null) {
            for (int i = 0; i < classArray2.length; ++i) {
                method = 38.b(classArray2[i], string, clazz2, n, classArray);
                if (method == null) continue;
                return method;
            }
        }
        return null;
    }

    private static Method d(long l, long l2) {
        int n = 38.a(l, l2);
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
                clazz3 = 38.b(Long.parseLong(string2.substring(0, n3), 36), 0L);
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
                    clazz2 = 38.b(Long.parseLong(string2.substring(n6, n7), 36), 0L);
                    if (i < n2) {
                        classArray2[i] = clazz2;
                    }
                    n6 = n7 + 1;
                }
                clazz = clazz3;
                do {
                    if ((classArray = 38.a(clazz, string, clazz2, n2, classArray2)) != null) {
                        38.e[n] = classArray;
                        return classArray;
                    }
                    if (clazz.getName().equals( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 38.class, 6408))) break block10;
                } while ((clazz = clazz.getSuperclass()) != null);
                clazz = 38.b( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 38.class, 9776), 0L);
            }
            clazz = clazz3;
            while (true) {
                if ((classArray = clazz.getInterfaces()) != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        Method method = 38.b(classArray[i], string, clazz2, n2, classArray2);
                        if (method == null) continue;
                        38.e[n] = method;
                        return method;
                    }
                }
                if (clazz.getName().equals( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 38.class, 6409))) break;
                if ((clazz = clazz.getSuperclass()) != null) continue;
                clazz = 38.b( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 38.class, 9777), 0L);
            }
            StringBuffer stringBuffer = new StringBuffer();
            stringBuffer.append( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 38.class, 6410)).append(clazz3.getName()).append(' ').append(clazz2.getName()).append(' ').append(string).append('(');
            int n8 = 0;
            while (n8 < n2) {
                stringBuffer.append(classArray2[n8].getName());
                if (++n8 >= n2) continue;
                stringBuffer.append( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 38.class, 6411));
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
            if (c == '\u00e4' || c == '\u00aa' || c == '\u00c1' || c == 'Y') {
                field = 38.c(l, l2);
                Class<?> clazz = field.getDeclaringClass();
                String string2 = field.getName();
                Class<?> clazz2 = field.getType();
                methodHandle = c == '\u00e4' ? lookup.findGetter(clazz, string2, clazz2) : (c == '\u00aa' ? lookup.findSetter(clazz, string2, clazz2) : (c == '\u00c1' ? lookup.findStaticGetter(clazz, string2, clazz2) : lookup.findStaticSetter(clazz, string2, clazz2)));
            } else {
                method = 38.d(l, l2);
                Class<?> clazz = method.getDeclaringClass();
                String string3 = method.getName();
                MethodType methodType2 = MethodType.methodType(method.getReturnType(), method.getParameterTypes());
                methodHandle = c == '\u00f5' ? lookup.findVirtual(clazz, string3, methodType2) : (c == '\u00fb' ? lookup.findStatic(clazz, string3, methodType2) : lookup.findSpecial(clazz, string3, methodType2, clazz));
            }
            return MethodHandles.dropArguments(methodHandle, methodType.parameterCount() - 2, new Class[]{Long.TYPE, Long.TYPE});
        }
        catch (Exception exception) {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append(exception.getClass().getName()).append( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 38.class, 6412)).append(field != null ? field.toString() : (method != null ? method.toString() : ( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 38.class, 6413)))).append( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 38.class, 6414)).append(exception.toString());
            throw new RuntimeException(stringBuilder.toString());
        }
    }

    private static Object a(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, MethodType methodType, Object[] objectArray) {
        int n = objectArray.length - 2;
        long l = (Long)objectArray[n];
        long l2 = (Long)objectArray[++n];
        MethodHandle methodHandle = 38.a(lookup, mutableCallSite, string, methodType, l, l2);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(methodHandle, methodType));
        return methodHandle.asSpreader(Object[].class, objectArray.length).invoke(objectArray);
    }

    private static CallSite b(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        try {
            mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(cfr_ldc_1().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string, methodType), methodType));
        }
        catch (Exception exception) {
            throw new RuntimeException(( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 38.class, 6415)) + ( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 38.class, 6416)) + string + ( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 38.class, 6417)) + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle cfr_ldc_0() {
        try {
            return MethodHandles.lookup().findStatic(38.class, "a", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)I", null));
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
            return MethodHandles.lookup().findStatic(38.class, "a", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;[Ljava/lang/Object;)Ljava/lang/Object;", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }
}

