/*
 * Decompiled with CFR 0.152.
 */
package dev.krypton;

import a.b804821ee8d998c32.a;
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
public class 3I
extends Enum {
    public static final 3I 1;
    public static final 3I 2A;
    public static final 3I 0;
    public static final 3I 9;
    public static final 3I 5;
    public static final 3I 6;
    public static final 3I 2G;
    public static final 3I 2D;
    public static final 3I 3;
    public static final 3I 2Z;
    public static final 3I 2r;
    public static final 3I 21;
    public static final 3I 7;
    public static final 3I 2;
    private final String 4;
    private static final 3I[] 8;
    private static final long a;
    private static final long[] b;
    private static final Integer[] c;
    private static final Map d;
    private static final Object[] e;
    private static final String[] f;

    public static 3I[] values() {
        long l = a ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3I.class, 10760));
        return (3I[])((Enum)((Object)3I.b("\u00c4", (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3I.class, 10761)), (long)l))).clone();
    }

    public static 3I valueOf(String string) {
        long l = a ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3I.class, 10762));
        return (3I)((Object)3I.b("q", 3I.class, (Object)string, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3I.class, 10763)), (long)l));
    }

    /*
     * WARNING - Possible parameter corruption
     * WARNING - void declaration
     */
    private 3I() {
        void var3_2;
        void var2_-1;
        void var1_-1;
        this.4 = var3_2;
    }

    public String toString() {
        long l = a ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3I.class, 10764));
        return 3I.b("A", (Object)((Object)this), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3I.class, 10765)), (long)l);
    }

    private static 3I[] 6() {
        long l = a ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3I.class, 10766));
        3I[] iArray = new 3I[3I.a("t", (int)( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 3I.class, 1210)), (long)(( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3I.class, 10767)) ^ l))];
        iArray[0] = 3I.b("\u00c4", (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3I.class, 10768)), (long)l);
        iArray[1] = 3I.b("\u00c4", (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3I.class, 10769)), (long)l);
        iArray[2] = 3I.b("\u00c4", (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3I.class, 10770)), (long)l);
        iArray[3] = 3I.b("\u00c4", (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3I.class, 10771)), (long)l);
        iArray[4] = 3I.b("\u00c4", (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3I.class, 10772)), (long)l);
        iArray[5] = 3I.b("\u00c4", (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3I.class, 10773)), (long)l);
        iArray[3I.a("t", (int)( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 3I.class, 1211)), (long)(( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3I.class, 10774)) ^ l))] = 3I.b("\u00c4", (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3I.class, 10775)), (long)l);
        iArray[3I.a("t", (int)( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 3I.class, 1212)), (long)(( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3I.class, 10776)) ^ l))] = 3I.b("\u00c4", (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3I.class, 10777)), (long)l);
        iArray[3I.a("t", (int)( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 3I.class, 1213)), (long)(( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3I.class, 10778)) ^ l))] = 3I.b("\u00c4", (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3I.class, 10779)), (long)l);
        iArray[3I.a("t", (int)( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 3I.class, 1214)), (long)(( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3I.class, 10780)) ^ l))] = 3I.b("\u00c4", (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3I.class, 10781)), (long)l);
        iArray[3I.a("t", (int)( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 3I.class, 1215)), (long)(( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3I.class, 10782)) ^ l))] = 3I.b("\u00c4", (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3I.class, 10783)), (long)l);
        iArray[3I.a("t", (int)( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 3I.class, 1216)), (long)(( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3I.class, 10784)) ^ l))] = 3I.b("\u00c4", (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3I.class, 10785)), (long)l);
        iArray[3I.a("t", (int)( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 3I.class, 1217)), (long)(( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3I.class, 10786)) ^ l))] = 3I.b("\u00c4", (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3I.class, 10787)), (long)l);
        iArray[3I.a("t", (int)( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 3I.class, 1218)), (long)(( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3I.class, 10788)) ^ l))] = 3I.b("\u00c4", (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3I.class, 10789)), (long)l);
        return iArray;
    }

    /*
     * Unable to fully structure code
     */
    static {
        block21: {
            block20: {
                block19: {
                    block18: {
                        a.b804821ee8d998c32.a.init(3I.class, 179);
                        3I.a = dev.krypton.d.a(3446144960183800717L, -2586284985342056555L, MethodHandles.lookup().lookupClass()).a(137872970611224L);
                        var20 = 3I.a ^ 139181785257168L;
                        3I.e = new Object[25];
                        3I.f = new String[25];
                        3I.a();
                        var12_1 = Cipher.getInstance("DES/CBC/PKCS5Padding");
                        v0 = SecretKeyFactory.getInstance("DES");
                        v1 = new byte[8];
                        v2 = v1;
                        v1[0] = (byte)(var20 >>> 56);
                        for (var13_2 = 1; var13_2 < 8; ++var13_2) {
                            v2 = v2;
                            v2[var13_2] = (byte)(var20 << var13_2 * 8 >>> 56);
                        }
                        var12_1.init(2, (Key)v0.generateSecret(new DESKeySpec(v2)), new IvParameterSpec(new byte[8]));
                        var11_3 = new String[28];
                        var17_4 = 0;
                        var16_5 = "\u0016r\u00f2U\u0086\u00cd\u0006g\u000f\u00a7=\r\u0082\u001a\u00c0\u001d\b\u00c1\u001f\u00b9\u00b8\u00f7\u00bc\u0018?\u0010\u00d0\u00b4\u00c1\u0088\u0081\u00dbiA\\Z)S\u0098\u00cdH\u00ad\u0010\u00bc\u00c6\u0016\u001c\u00d0\u0091\u00a7\u00ac\u00ab\u00b3+\u00ee\u009e\u00d2\u00f5Q\u00100\"7Qa2\u00f0\u0092Ex\u0086\u0016\u008f\u00f003\u0010\u00c6s\u00b7X\u00c5OV\u0082g\u001ewp\u00bb\u00e2\u001e\u0001\u0010H\u00df.\u001b\u0019A\u0019rw\u001fa\u00d0L\u00bd\u00e1\u00e5\u0010hP\u0081\u00d7\u00b1\u0097\u00dd\u00d85\f\u00bc\u00d7N\rn%\u0010i \u00a1\u009de\u00caz\u00852\u00ce\u00ec\u00a3\u00e3qL;\u0010\u00e5\\Q\u0006vm\u00b67N2\u001f_\u008d\fO\u0081\u0018_<Zn%\u009d\u00f0\u00ec\u00fd\u00e3\u00df8w\u0090\u00ce\u00d2\u00c7\u0083\t\u00e0\u00b7\u009d\u0081n\u0010\u00dca\u001a\u00ea%F\u00c3\u00db\u00ca\u00d5\u0004\u00df#(\u00e3f\u0010\u00ac\u00ea\u00df\u00ef\u00e1\u0001\u00fa\u00b8\u000eyg\u00c3\u0085\u0081\u00ad[\u0018\u00d3\b>\u009a\r7p\u00b9\u0095\u0091\u00d2\u0006\u00bc+I\b|:\u00b4~+\u00e1z\u00ab\u0010t\u00ceO\u00f9\u00b1\u009c\u00dc2\u00c7\u00c7m\u00e9<\u00bf\u0000T\u0010\u0015\u00da\u009a\u0099\u00ac\u00a4\u00d2)?\u00b19\u00ef\"?00\u0010\u00b3\u00ef\u0003\u00e1\u0016K\u0096+C\u00f5\u00b1\u00a9\nW\u00c6\u000f\u0018\u00b3\u00ef\u0003\u00e1\u0016K\u0096+\u00a3ms\u00f68!ddk\u001d#/4B\u00d1\u0090\u0018\u00be\u00ce\u00de\u00b9\u00deb(x\u00e0V}\u0000\u0086|\u0094\u009ff\u00e8\u0012\u0018\u009e\u00d3\u00a0\u00c8 \u001a\u00c8V\u0012\u00f3\u00b0\u0017`w\u0087H\u00e3cf\u00ef\u0083\u00c9'\u0088\u00ferm\u00bf*\u00b3\u00b5\u0095\u00a4s\u001d\u001c\u009a\u0010[\u00170\u00e2K!B\u00aa\u0004\u00edh\u0088\u0085~\u0006\u00dd\u0010\u00a3\u00db\u00c4\u0093\u00a6\u0000\u00db\u001d\u00dd\u00d84\u00e9~k\u0012\u0001\u0010\u00f0qd\u0085\u00a0\u00d5\f\u00cf\u00d2\u008f\u00eb\u00eb\u0095}B\u00f7\u0010\u00ca\u00efd\u00ce\u00c0\u0085ev\u0001\u00946\u00c2BX\u00c7\n\u0010\u00eb\u0089\u0087\u0012\u009c\u00e1\u00d5\u00ebV\u00f88iRL\u0097\u0080\bk\u00a7\u0017\u009c\u0007/\u00c6i";
                        var18_6 = "\u0016r\u00f2U\u0086\u00cd\u0006g\u000f\u00a7=\r\u0082\u001a\u00c0\u001d\b\u00c1\u001f\u00b9\u00b8\u00f7\u00bc\u0018?\u0010\u00d0\u00b4\u00c1\u0088\u0081\u00dbiA\\Z)S\u0098\u00cdH\u00ad\u0010\u00bc\u00c6\u0016\u001c\u00d0\u0091\u00a7\u00ac\u00ab\u00b3+\u00ee\u009e\u00d2\u00f5Q\u00100\"7Qa2\u00f0\u0092Ex\u0086\u0016\u008f\u00f003\u0010\u00c6s\u00b7X\u00c5OV\u0082g\u001ewp\u00bb\u00e2\u001e\u0001\u0010H\u00df.\u001b\u0019A\u0019rw\u001fa\u00d0L\u00bd\u00e1\u00e5\u0010hP\u0081\u00d7\u00b1\u0097\u00dd\u00d85\f\u00bc\u00d7N\rn%\u0010i \u00a1\u009de\u00caz\u00852\u00ce\u00ec\u00a3\u00e3qL;\u0010\u00e5\\Q\u0006vm\u00b67N2\u001f_\u008d\fO\u0081\u0018_<Zn%\u009d\u00f0\u00ec\u00fd\u00e3\u00df8w\u0090\u00ce\u00d2\u00c7\u0083\t\u00e0\u00b7\u009d\u0081n\u0010\u00dca\u001a\u00ea%F\u00c3\u00db\u00ca\u00d5\u0004\u00df#(\u00e3f\u0010\u00ac\u00ea\u00df\u00ef\u00e1\u0001\u00fa\u00b8\u000eyg\u00c3\u0085\u0081\u00ad[\u0018\u00d3\b>\u009a\r7p\u00b9\u0095\u0091\u00d2\u0006\u00bc+I\b|:\u00b4~+\u00e1z\u00ab\u0010t\u00ceO\u00f9\u00b1\u009c\u00dc2\u00c7\u00c7m\u00e9<\u00bf\u0000T\u0010\u0015\u00da\u009a\u0099\u00ac\u00a4\u00d2)?\u00b19\u00ef\"?00\u0010\u00b3\u00ef\u0003\u00e1\u0016K\u0096+C\u00f5\u00b1\u00a9\nW\u00c6\u000f\u0018\u00b3\u00ef\u0003\u00e1\u0016K\u0096+\u00a3ms\u00f68!ddk\u001d#/4B\u00d1\u0090\u0018\u00be\u00ce\u00de\u00b9\u00deb(x\u00e0V}\u0000\u0086|\u0094\u009ff\u00e8\u0012\u0018\u009e\u00d3\u00a0\u00c8 \u001a\u00c8V\u0012\u00f3\u00b0\u0017`w\u0087H\u00e3cf\u00ef\u0083\u00c9'\u0088\u00ferm\u00bf*\u00b3\u00b5\u0095\u00a4s\u001d\u001c\u009a\u0010[\u00170\u00e2K!B\u00aa\u0004\u00edh\u0088\u0085~\u0006\u00dd\u0010\u00a3\u00db\u00c4\u0093\u00a6\u0000\u00db\u001d\u00dd\u00d84\u00e9~k\u0012\u0001\u0010\u00f0qd\u0085\u00a0\u00d5\f\u00cf\u00d2\u008f\u00eb\u00eb\u0095}B\u00f7\u0010\u00ca\u00efd\u00ce\u00c0\u0085ev\u0001\u00946\u00c2BX\u00c7\n\u0010\u00eb\u0089\u0087\u0012\u009c\u00e1\u00d5\u00ebV\u00f88iRL\u0097\u0080\bk\u00a7\u0017\u009c\u0007/\u00c6i".length();
                        var15_7 = 16;
                        var14_8 = -1;
lbl23:
                        // 2 sources

                        while (true) {
                            v3 = ++var14_8;
                            v4 = var16_5.substring(v3, v3 + var15_7);
                            v5 = -1;
                            break block18;
                            break;
                        }
lbl28:
                        // 1 sources

                        while (true) {
                            var11_3[var17_4++] = 3I.a(var19_9).intern();
                            if ((var14_8 += var15_7) < var18_6) {
                                var15_7 = var16_5.charAt(var14_8);
                                ** continue;
                            }
                            var16_5 = "s(\u009a).\u0017\u00af2\u008b\u00f2\u001d\u00a4\u00af\f\"P\u0092J\u00a9\u009e\u008f\u00fa.\u00c2\u0010\u00e5\\Q\u0006vm\u00b67Fw\u0087a\u00d4%Q{";
                            var18_6 = "s(\u009a).\u0017\u00af2\u008b\u00f2\u001d\u00a4\u00af\f\"P\u0092J\u00a9\u009e\u008f\u00fa.\u00c2\u0010\u00e5\\Q\u0006vm\u00b67Fw\u0087a\u00d4%Q{".length();
                            var15_7 = 24;
                            var14_8 = -1;
lbl37:
                            // 2 sources

                            while (true) {
                                v6 = ++var14_8;
                                v4 = var16_5.substring(v6, v6 + var15_7);
                                v5 = 0;
                                break block18;
                                break;
                            }
                            break;
                        }
lbl42:
                        // 1 sources

                        while (true) {
                            var11_3[var17_4++] = 3I.a(var19_9).intern();
                            if ((var14_8 += var15_7) < var18_6) {
                                var15_7 = var16_5.charAt(var14_8);
                                ** continue;
                            }
                            break block19;
                            break;
                        }
                    }
                    var19_9 = var12_1.doFinal(v4.getBytes("ISO-8859-1"));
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
                3I.d = new HashMap<K, V>(13);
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
                var6_12 = new long[17];
                var3_13 = 0;
                var4_14 = "g\u0096\u0095w\u00f6\u00f3c\u001c\u0012\u0013\u009f\u00b4\u000b\u0093l\u00d1\u00e1\u0011pp\u0015p\u0019q\u00a3\u00a9N\u00f8\u00ce\u0081Wl\u00ba\u00bc)\b*t\u00bbA&\u000e\u00f5\u0084\u00b4C\u0093\u00b3\u007f\u0095\u001c\u00ed\u0082\u0095|\u000e\u008e\u00ccw\u00cb+\u00a7\u0013\u008aBG=r\u00ab\u00c8Z\u0007\u00a9bY0`\u0080\u0096n='\u00dd\u00b0VC4\u00e6\u00cfh\u00b9}\u00d9D\u00e6\r2z=\u0012\u0002R\u0010s\u001f\u009f\u00f9\u0095\t\u0096d\u00b6#\u00c5\u00ca\u0095\u00ff\u009f\u0005\u00ff";
                var5_15 = "g\u0096\u0095w\u00f6\u00f3c\u001c\u0012\u0013\u009f\u00b4\u000b\u0093l\u00d1\u00e1\u0011pp\u0015p\u0019q\u00a3\u00a9N\u00f8\u00ce\u0081Wl\u00ba\u00bc)\b*t\u00bbA&\u000e\u00f5\u0084\u00b4C\u0093\u00b3\u007f\u0095\u001c\u00ed\u0082\u0095|\u000e\u008e\u00ccw\u00cb+\u00a7\u0013\u008aBG=r\u00ab\u00c8Z\u0007\u00a9bY0`\u0080\u0096n='\u00dd\u00b0VC4\u00e6\u00cfh\u00b9}\u00d9D\u00e6\r2z=\u0012\u0002R\u0010s\u001f\u009f\u00f9\u0095\t\u0096d\u00b6#\u00c5\u00ca\u0095\u00ff\u009f\u0005\u00ff".length();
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
lbl79:
                // 1 sources

                while (true) {
                    v10[v11] = v14;
                    if (var2_16 < var5_15) ** continue;
                    var4_14 = "\u00fb\tJ\u00b4\u00b1\u00e2G\u00b2\u00ff\u0002\u00f5\u0000GZ\nX";
                    var5_15 = "\u00fb\tJ\u00b4\u00b1\u00e2G\u00b2\u00ff\u0002\u00f5\u0000GZ\nX".length();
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
lbl92:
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
lbl105:
                // 1 sources

                ** continue;
            }
        }
        3I.b = var6_12;
        3I.c = new Integer[17];
        3I.1 = new 3I(var11_3[25], 0, var11_3[8]);
        3I.2A = new 3I(var11_3[11], 1, var11_3[14]);
        3I.0 = new 3I(var11_3[22], 2, var11_3[15]);
        3I.9 = new 3I(var11_3[26], 3, var11_3[19]);
        3I.5 = new 3I(var11_3[7], 4, var11_3[21]);
        3I.6 = new 3I(var11_3[6], 5, var11_3[13]);
        3I.2G = new 3I(var11_3[1], (int)3I.a("t", (int)25384, (long)(2973079279405421457L ^ var20)), var11_3[0]);
        3I.2D = new 3I(var11_3[2], (int)3I.a("t", (int)24964, (long)(9163163840407228727L ^ var20)), var11_3[23]);
        3I.3 = new 3I(var11_3[27], (int)3I.a("t", (int)11821, (long)(6834537455256379032L ^ var20)), var11_3[16]);
        3I.2Z = new 3I(var11_3[3], (int)3I.a("t", (int)32338, (long)(6216911480175939311L ^ var20)), var11_3[12]);
        3I.2r = new 3I(var11_3[20], (int)3I.a("t", (int)7089, (long)(1755848247980665605L ^ var20)), var11_3[24]);
        3I.21 = new 3I(var11_3[10], (int)3I.a("t", (int)19722, (long)(5438928883624443324L ^ var20)), var11_3[18]);
        3I.7 = new 3I(var11_3[5], (int)3I.a("t", (int)13091, (long)(2601190183271859099L ^ var20)), var11_3[4]);
        3I.2 = new 3I(var11_3[9], (int)3I.a("t", (int)6051, (long)(6029015297465493277L ^ var20)), var11_3[17]);
        3I.8 = 3I.b("q", (long)-7840308073162093433L, (long)var20);
    }

    private static native String a(byte[] var0);

    private static int a(int n, long l) {
        int n2 = n ^ (int)(l & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3I.class, 10790))) ^ ( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 3I.class, 1219));
        if (c[n2] == null) {
            byte[] byArray;
            byte[] byArray2 = new byte[]{(byte)(l >>> 56), (byte)(l >>> 48), (byte)(l >>> 40), (byte)(l >>> 32), (byte)(l >>> 24), (byte)(l >>> 16), (byte)(l >>> 8), (byte)l};
            long l2 = b[n2];
            byte[] byArray3 = new byte[]{(byte)(l2 >>> 56), (byte)(l2 >>> 48), (byte)(l2 >>> 40), (byte)(l2 >>> 32), (byte)(l2 >>> 24), (byte)(l2 >>> 16), (byte)(l2 >>> 8), (byte)l2};
            Long l3 = Thread.currentThread().threadId();
            Object[] objectArray = (Object[])d.get(l3);
            try {
                if (objectArray == null) {
                    objectArray = new Object[]{Cipher.getInstance( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 3I.class, 7030)), SecretKeyFactory.getInstance( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 3I.class, 7031)), new IvParameterSpec(new byte[8])};
                    d.put(l3, objectArray);
                }
                DESKeySpec dESKeySpec = new DESKeySpec(byArray2);
                SecretKey secretKey = ((SecretKeyFactory)objectArray[1]).generateSecret(dESKeySpec);
                Cipher cipher = (Cipher)objectArray[0];
                cipher.init(2, (Key)secretKey, (IvParameterSpec)objectArray[2]);
                byArray = cipher.doFinal(byArray3);
            }
            catch (Exception exception) {
                throw new RuntimeException( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 3I.class, 7032), exception);
            }
            int n3 = (byArray[4] & ( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 3I.class, 1220))) << 24 | (byArray[5] & ( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 3I.class, 1221))) << 16 | (byArray[6] & ( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 3I.class, 1222))) << 8 | byArray[7] & ( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 3I.class, 1223));
            3I.c[n2] = n3;
        }
        return c[n2];
    }

    private static int a(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, Object[] objectArray) {
        int n = (Integer)objectArray[0];
        long l = (Long)objectArray[1];
        int n2 = 3I.a(n, l);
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
            throw new RuntimeException(( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 3I.class, 7033)) + ( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 3I.class, 7034)) + string + ( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 3I.class, 7035)) + methodType.toString(), exception);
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
            case 0 -> 42;
            case 1 -> 22;
            case 2 -> 40;
            case 3 -> 39;
            case 4 -> 11;
            case 5 -> 16;
            case 6 -> 20;
            case 7 -> 23;
            case 8 -> 6;
            case 9 -> 18;
            case 10 -> 44;
            case 11 -> 62;
            case 12 -> 37;
            case 13 -> 51;
            case 14 -> 8;
            case 15 -> 31;
            case 16 -> 35;
            case 17 -> 21;
            case 18 -> 57;
            case 19 -> 48;
            case 20 -> 19;
            case 21 -> 33;
            case 22 -> 5;
            case 23 -> 36;
            case 24 -> 41;
            case 25 -> 34;
            case 26 -> 38;
            case 27 -> 26;
            case 28 -> 17;
            case 29 -> 3;
            case 30 -> 30;
            case 31 -> 54;
            case 32 -> 32;
            case 33 -> 52;
            case 34 -> 15;
            case 35 -> 10;
            case 36 -> 46;
            case 37 -> 1;
            case 38 -> 9;
            case 39 -> 12;
            case 40 -> 43;
            case 41 -> 4;
            case 42 -> 27;
            case 43 -> 53;
            case 44 -> 56;
            case 45 -> 0;
            case 46 -> 55;
            case 47 -> 47;
            case 48 -> 13;
            case 49 -> 25;
            case 50 -> 60;
            case 51 -> 2;
            case 52 -> 14;
            case 53 -> 28;
            case 54 -> 59;
            case 55 -> 45;
            case 56 -> 24;
            case 57 -> 29;
            case 58 -> 49;
            case 59 -> 61;
            case 60 -> 50;
            case 61 -> 63;
            case 62 -> 7;
            default -> 58;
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
        3I.f[n3] = new String(cArray);
        return n3;
    }

    private static void a() {
        Object[] objectArray = e;
        e[0] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 3I.class, 7036);
        objectArray[1] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 3I.class, 7037);
        objectArray[2] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 3I.class, 7038);
        objectArray[3] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 3I.class, 7039);
        objectArray[4] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 3I.class, 7040);
        objectArray[5] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 3I.class, 7041);
        objectArray[6] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 3I.class, 7042);
        objectArray[7] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 3I.class, 7043);
        objectArray[8] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 3I.class, 7044);
        objectArray[9] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 3I.class, 7045);
        objectArray[10] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 3I.class, 7046);
        objectArray[11] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 3I.class, 7047);
        objectArray[12] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 3I.class, 7048);
        objectArray[13] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 3I.class, 7049);
        objectArray[14] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 3I.class, 7050);
        objectArray[15] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 3I.class, 7051);
        objectArray[16] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 3I.class, 7052);
        objectArray[17] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 3I.class, 7053);
        objectArray[18] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 3I.class, 7054);
        objectArray[19] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 3I.class, 7055);
        objectArray[20] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 3I.class, 7056);
        objectArray[21] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 3I.class, 7057);
        objectArray[22] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 3I.class, 7058);
        objectArray[23] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 3I.class, 7059);
        Object[] objectArray2 = objectArray;
        objectArray[24] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 3I.class, 7060);
    }

    private static native Class b(long var0, long var2);

    private static Field a(Class clazz, String string, Class clazz2) {
        for (Field field : clazz.getDeclaredFields()) {
            if (!field.getName().equals(string) || field.getType() != clazz2) continue;
            return field;
        }
        return null;
    }

    private static Field b(Class clazz, String string, Class clazz2) {
        Field field = 3I.a(clazz, string, clazz2);
        if (field != null) {
            return field;
        }
        Class<?>[] classArray = clazz.getInterfaces();
        if (classArray != null) {
            for (int i = 0; i < classArray.length; ++i) {
                field = 3I.b(classArray[i], string, clazz2);
                if (field == null) continue;
                return field;
            }
        }
        return null;
    }

    private static Field c(long l, long l2) {
        int n = 3I.a(l, l2);
        Object object = e[n];
        if (object instanceof String) {
            String string = f[n];
            int n2 = string.indexOf(8);
            Class clazz = 3I.b(Long.parseLong(string.substring(0, n2), 36), 0L);
            int n3 = string.indexOf(8, ++n2);
            String string2 = string.substring(n2, n3);
            Class clazz2 = 3I.b(Long.parseLong(string.substring(++n3), 36), 0L);
            Class clazz3 = clazz;
            while (true) {
                Field field;
                if ((field = 3I.a(clazz3, string2, clazz2)) != null) {
                    3I.e[n] = field;
                    return field;
                }
                Class<?>[] classArray = clazz3.getInterfaces();
                if (classArray != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        field = 3I.b(classArray[i], string2, clazz2);
                        if (field == null) continue;
                        3I.e[n] = field;
                        return field;
                    }
                }
                if (clazz3.getName().equals( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 3I.class, 7061))) break;
                if ((clazz3 = clazz3.getSuperclass()) != null) continue;
                clazz3 = 3I.b( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3I.class, 10791), 0L);
            }
            StringBuffer stringBuffer = new StringBuffer();
            stringBuffer.append( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 3I.class, 7062)).append(clazz.getName()).append(' ').append(clazz2.getName()).append(' ').append(string2);
            throw new RuntimeException(stringBuffer.toString());
        }
        return (Field)object;
    }

    private static native Method a(Class var0, String var1, Class var2, int var3, Class[] var4);

    private static Method b(Class clazz, String string, Class clazz2, int n, Class[] classArray) {
        Method method = 3I.a(clazz, string, clazz2, n, classArray);
        if (method != null) {
            return method;
        }
        Class<?>[] classArray2 = clazz.getInterfaces();
        if (classArray2 != null) {
            for (int i = 0; i < classArray2.length; ++i) {
                method = 3I.b(classArray2[i], string, clazz2, n, classArray);
                if (method == null) continue;
                return method;
            }
        }
        return null;
    }

    private static Method d(long l, long l2) {
        int n = 3I.a(l, l2);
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
                clazz3 = 3I.b(Long.parseLong(string2.substring(0, n3), 36), 0L);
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
                    clazz2 = 3I.b(Long.parseLong(string2.substring(n6, n7), 36), 0L);
                    if (i < n2) {
                        classArray2[i] = clazz2;
                    }
                    n6 = n7 + 1;
                }
                clazz = clazz3;
                do {
                    if ((classArray = 3I.a(clazz, string, clazz2, n2, classArray2)) != null) {
                        3I.e[n] = classArray;
                        return classArray;
                    }
                    if (clazz.getName().equals( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 3I.class, 7063))) break block10;
                } while ((clazz = clazz.getSuperclass()) != null);
                clazz = 3I.b( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3I.class, 10792), 0L);
            }
            clazz = clazz3;
            while (true) {
                if ((classArray = clazz.getInterfaces()) != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        Method method = 3I.b(classArray[i], string, clazz2, n2, classArray2);
                        if (method == null) continue;
                        3I.e[n] = method;
                        return method;
                    }
                }
                if (clazz.getName().equals( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 3I.class, 7064))) break;
                if ((clazz = clazz.getSuperclass()) != null) continue;
                clazz = 3I.b( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 3I.class, 10793), 0L);
            }
            StringBuffer stringBuffer = new StringBuffer();
            stringBuffer.append( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 3I.class, 7065)).append(clazz3.getName()).append(' ').append(clazz2.getName()).append(' ').append(string).append('(');
            int n8 = 0;
            while (n8 < n2) {
                stringBuffer.append(classArray2[n8].getName());
                if (++n8 >= n2) continue;
                stringBuffer.append( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 3I.class, 7066));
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
            if (c == 'A' || c == 'P' || c == '\u00c4' || c == '\u00a4') {
                field = 3I.c(l, l2);
                Class<?> clazz = field.getDeclaringClass();
                String string2 = field.getName();
                Class<?> clazz2 = field.getType();
                methodHandle = c == 'A' ? lookup.findGetter(clazz, string2, clazz2) : (c == 'P' ? lookup.findSetter(clazz, string2, clazz2) : (c == '\u00c4' ? lookup.findStaticGetter(clazz, string2, clazz2) : lookup.findStaticSetter(clazz, string2, clazz2)));
            } else {
                method = 3I.d(l, l2);
                Class<?> clazz = method.getDeclaringClass();
                String string3 = method.getName();
                MethodType methodType2 = MethodType.methodType(method.getReturnType(), method.getParameterTypes());
                methodHandle = c == '\u00e6' ? lookup.findVirtual(clazz, string3, methodType2) : (c == 'q' ? lookup.findStatic(clazz, string3, methodType2) : lookup.findSpecial(clazz, string3, methodType2, clazz));
            }
            return MethodHandles.dropArguments(methodHandle, methodType.parameterCount() - 2, new Class[]{Long.TYPE, Long.TYPE});
        }
        catch (Exception exception) {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append(exception.getClass().getName()).append( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 3I.class, 7067)).append(field != null ? field.toString() : (method != null ? method.toString() : ( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 3I.class, 7068)))).append( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 3I.class, 7069)).append(exception.toString());
            throw new RuntimeException(stringBuilder.toString());
        }
    }

    private static Object a(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, MethodType methodType, Object[] objectArray) {
        int n = objectArray.length - 2;
        long l = (Long)objectArray[n];
        long l2 = (Long)objectArray[++n];
        MethodHandle methodHandle = 3I.a(lookup, mutableCallSite, string, methodType, l, l2);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(methodHandle, methodType));
        return methodHandle.asSpreader(Object[].class, objectArray.length).invoke(objectArray);
    }

    private static CallSite b(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        try {
            mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(cfr_ldc_1().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string, methodType), methodType));
        }
        catch (Exception exception) {
            throw new RuntimeException(( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 3I.class, 7070)) + ( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 3I.class, 7071)) + string + ( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 3I.class, 7072)) + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle cfr_ldc_0() {
        try {
            return MethodHandles.lookup().findStatic(3I.class, "a", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)I", null));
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
            return MethodHandles.lookup().findStatic(3I.class, "a", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;[Ljava/lang/Object;)Ljava/lang/Object;", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }
}

