/*
 * Decompiled with CFR 0.152.
 */
package dev.krypton;

import com.mojang.blaze3d.textures.FilterMode;
import com.mojang.blaze3d.textures.GpuTexture;
import com.mojang.blaze3d.textures.GpuTextureView;
import com.mojang.blaze3d.textures.TextureFormat;
import dev.krypton.0Z;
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
import javax.crypto.Cipher;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;
import net.minecraft.class_1011;
import net.minecraft.class_1044;
import net.minecraft.class_12137;
import org.jetbrains.annotations.NotNull;

/*
 * Illegal identifiers - consider using --renameillegalidents true
 * Duplicate member names - consider using --renamedupmembers true
 * Uses jvm11+ dynamic constants - pseudocode provided - see https://www.benf.org/other/cfr/dynamic-constants.html
 */
public class 1S
extends class_1044 {
    private static String 3;
    private static final long a;
    private static final String b;
    private static final long c;
    private static final Object[] d;
    private static final String[] e;
    private static transient /* synthetic */ String qPgfMCAboe = "LW+1JyYu6mHVMTAY5UwneZMFiBc3gyeJo7/AqXBycJU=";

    public 1S(int n, int n2, TextureFormat textureFormat, long l, FilterMode filterMode, FilterMode filterMode2) {
        l = a ^ l;
        1S.a("\u00ef", (Object)((Object)this), (GpuTexture)1S.a("\u00c5", (Object)1S.a("\u00f9", (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 1S.class, 2908)), (long)l), (Object)( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 1S.class, 2359)), (int)((int)c), (Object)textureFormat, (int)n, (int)n2, (int)1, (int)1, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 1S.class, 2909)), (long)l), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 1S.class, 2910)), (long)l);
        String string = 1S.7();
        1S.a("\u00ef", (Object)((Object)this), (class_12137)1S.a("\u00c5", (Object)1S.a("\u00f9", (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 1S.class, 2911)), (long)l), (Object)1S.a("\u00fe", (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 1S.class, 2912)), (long)l), (Object)1S.a("\u00fe", (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 1S.class, 2913)), (long)l), (Object)filterMode, (Object)filterMode2, (boolean)false, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 1S.class, 2914)), (long)l), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 1S.class, 2915)), (long)l);
        String string2 = string;
        try {
            1S.a("\u00ef", (Object)((Object)this), (GpuTextureView)1S.a("\u00c5", (Object)1S.a("\u00f9", (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 1S.class, 2916)), (long)l), (Object)1S.a("P", (Object)((Object)this), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 1S.class, 2917)), (long)l), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 1S.class, 2918)), (long)l), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 1S.class, 2919)), (long)l);
            if (0Z.5() == null) {
                1S.2( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 1S.class, 2360));
            }
        }
        catch (IllegalArgumentException illegalArgumentException) {
            throw 1S.a(illegalArgumentException);
        }
    }

    public int 5(Object[] objectArray) {
        long l = (Long)objectArray[0];
        l = a ^ l;
        return (int)1S.a("\u00c5", (Object)1S.a("\u00c5", (Object)((Object)this), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 1S.class, 2920)), (long)l), (int)0, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 1S.class, 2921)), (long)l);
    }

    public int 7(Object[] objectArray) {
        long l = (Long)objectArray[0];
        l = a ^ l;
        return (int)1S.a("\u00c5", (Object)1S.a("\u00c5", (Object)((Object)this), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 1S.class, 2922)), (long)l), (int)0, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 1S.class, 2923)), (long)l);
    }

    public void 2(Object[] objectArray) {
        byte[] byArray = (byte[])objectArray[0];
        long l = (Long)objectArray[1];
        long l2 = ((l = a ^ l) ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 1S.class, 2924))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 1S.class, 2925));
        Object[] objectArray2 = new Object[2];
        objectArray2[1] = l2;
        objectArray2[0] = 1S.a("\u00c5", (Object)1S.a("\u00f9", (int)byArray.length, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 1S.class, 2926)), (long)l), (Object)byArray, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 1S.class, 2927)), (long)l);
        1S.a("\u00c5", (Object)((Object)this), (Object)objectArray2, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 1S.class, 2928)), (long)l);
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public void 7(Object[] objectArray) {
        String string;
        block14: {
            int n;
            long l = (Long)objectArray[1];
            long l2 = l = a ^ l;
            long l3 = (l2 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 1S.class, 2929))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 1S.class, 2930));
            long l4 = (l2 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 1S.class, 2931))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 1S.class, 2932));
            long l5 = (l2 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 1S.class, 2933))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 1S.class, 2934));
            CallSite callSite = 1S.a("\u00c5", (Object)((ByteBuffer)objectArray[0]), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 1S.class, 2935)), (long)l);
            String string2 = 1S.7();
            1S.a("\u00c5", (Object)callSite, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 1S.class, 2936)), (long)l);
            string = string2;
            try {
                n = 1S.a("\u00c5", (Object)1S.a("P", (Object)((Object)this), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 1S.class, 2937)), (long)l), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 1S.class, 2938)), (long)l) == 1S.a("\u00fe", (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 1S.class, 2939)), (long)l) ? 4 : 1;
            }
            catch (Throwable throwable) {
                throw 1S.a(throwable);
            }
            int n2 = n;
            Object[] objectArray2 = new Object[1];
            objectArray2[0] = l4;
            Object[] objectArray3 = new Object[1];
            objectArray3[0] = l3;
            CallSite callSite2 = 1S.a("\u00f9", (int)1S.a("\u00f9", (int)1S.a("\u00c5", (Object)((Object)this), (Object)objectArray2, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 1S.class, 2940)), (long)l), (int)1S.a("\u00c5", (Object)((Object)this), (Object)objectArray3, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 1S.class, 2941)), (long)l), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 1S.class, 2942)), (long)l), (int)n2, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 1S.class, 2943)), (long)l);
            try {
                if (1S.a("\u00c5", (Object)callSite, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 1S.class, 2944)), (long)l) != callSite2) {
                    throw new IllegalArgumentException(b);
                }
            }
            catch (Throwable throwable) {
                throw 1S.a(throwable);
            }
            Object[] objectArray4 = new Object[1];
            objectArray4[0] = l5;
            CallSite callSite3 = 1S.a("\u00c5", (Object)((Object)this), (Object)objectArray4, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 1S.class, 2945)), (long)l);
            try {
                Object object2 = 1S.a("\u00f9", (Object)callSite, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 1S.class, 2946)), (long)l);
                object2 = 1S.a("\u00c5", (Object)callSite3, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 1S.class, 2947)), (long)l);
                if (l <= ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 1S.class, 2948))) {
                    1S.a("\u00f9", (long)object, (long)object2, (long)((long)callSite2), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 1S.class, 2949)), (long)l);
                    if (string == null) break block14;
                    Object object2 =  /* dynamic constant */ (Object)(Object)Constants.cl("c", MethodHandles.lookup(), "cl", 1S.class, 2950);
                    object2 = l;
                }
                1S.a("\u00c5", (Object)1S.a("\u00c5", (Object)1S.a("\u00f9", (long)object, (long)object2), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 1S.class, 2951)), (long)l), (Object)1S.a("P", (Object)((Object)this), (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 1S.class, 2952)), (long)l), (Object)callSite3, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 1S.class, 2953)), (long)l);
                if (l > ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 1S.class, 2954)) || callSite3 == null) break block14;
            }
            catch (Throwable throwable) {
                try {
                    if (string == null) throw throwable;
                    if (callSite3 == null) throw throwable;
                }
                catch (Throwable throwable2) {
                    throw 1S.a(throwable2);
                }
                try {
                    1S.a("\u00c5", (Object)callSite3, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 1S.class, 2956)), (long)l);
                    throw throwable;
                }
                catch (Throwable throwable3) {
                    1S.a("\u00c5", (Object)throwable, (Object)throwable3, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 1S.class, 2957)), (long)l);
                }
                throw throwable;
            }
            1S.a("\u00c5", (Object)callSite3, (long)( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 1S.class, 2955)), (long)l);
        }
        try {
            if (string != null) return;
            0Z.7(new String[4]);
            return;
        }
        catch (Throwable throwable) {
            throw 1S.a(throwable);
        }
    }

    /*
     * Exception decompiling
     */
    @NotNull
    private class_1011 4(Object[] var1_1) {
        /*
         * This method has failed to decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
         * 
         * org.benf.cfr.reader.util.ConfusedCFRException: Tried to end blocks [0[TRYBLOCK]], but top level block is 1[SWITCH]
         *     at org.benf.cfr.reader.bytecode.analysis.opgraph.Op04StructuredStatement.processEndingBlocks(Op04StructuredStatement.java:435)
         *     at org.benf.cfr.reader.bytecode.analysis.opgraph.Op04StructuredStatement.buildNestedBlocks(Op04StructuredStatement.java:484)
         *     at org.benf.cfr.reader.bytecode.analysis.opgraph.Op03SimpleStatement.createInitialStructuredBlock(Op03SimpleStatement.java:736)
         *     at org.benf.cfr.reader.bytecode.CodeAnalyser.getAnalysisInner(CodeAnalyser.java:850)
         *     at org.benf.cfr.reader.bytecode.CodeAnalyser.getAnalysisOrWrapFail(CodeAnalyser.java:278)
         *     at org.benf.cfr.reader.bytecode.CodeAnalyser.getAnalysis(CodeAnalyser.java:201)
         *     at org.benf.cfr.reader.entities.attributes.AttributeCode.analyse(AttributeCode.java:94)
         *     at org.benf.cfr.reader.entities.Method.analyse(Method.java:531)
         *     at org.benf.cfr.reader.entities.ClassFile.analyseMid(ClassFile.java:1055)
         *     at org.benf.cfr.reader.entities.ClassFile.analyseTop(ClassFile.java:942)
         *     at org.benf.cfr.reader.Driver.doJarVersionTypes(Driver.java:257)
         *     at org.benf.cfr.reader.Driver.doJar(Driver.java:139)
         *     at org.benf.cfr.reader.CfrDriverImpl.analyse(CfrDriverImpl.java:76)
         *     at org.benf.cfr.reader.Main.main(Main.java:54)
         */
        throw new IllegalStateException("Decompilation failed");
    }

    public static void 2(String string) {
        3 = string;
    }

    public static String 7() {
        return 3;
    }

    /*
     * Enabled aggressive block sorting
     */
    static {
        a = dev.krypton.d.a(-6716838141588974263L, -7004853933028867778L, MethodHandles.lookup().lookupClass()).a(135478243625852L);
        d = new Object[66];
        e = new String[66];
        1S.a();
        long l = a ^ 0x16D84557EAA2L;
        1S.2("daJpKc");
        Cipher cipher = Cipher.getInstance("DES/CBC/PKCS5Padding");
        SecretKeyFactory secretKeyFactory = SecretKeyFactory.getInstance("DES");
        byte[] byArray = new byte[8];
        byte[] byArray2 = byArray;
        byArray[0] = (byte)(l >>> 56);
        for (int i = 1; i < 8; ++i) {
            byArray2 = byArray2;
            byArray2[i] = (byte)(l << i * 8 >>> 56);
        }
        cipher.init(2, (Key)secretKeyFactory.generateSecret(new DESKeySpec(byArray2)), new IvParameterSpec(new byte[8]));
        byte[] byArray3 = cipher.doFinal("\u00fe1\u00a5\u0013zp\u00b4\u00f7\u00da3Bb\u00d2x}\u00feoX\u00e7Gg{\u00d9\u0014\u00ef\u00ddx`}O\u00d3z\u008e\u0083\u00c0\u00c2\u00b8\u00b0\u00063".getBytes("ISO-8859-1"));
        b = 1S.a(byArray3).intern();
        Cipher cipher2 = Cipher.getInstance("DES/CBC/NoPadding");
        SecretKeyFactory secretKeyFactory2 = SecretKeyFactory.getInstance("DES");
        byte[] byArray4 = new byte[8];
        byte[] byArray5 = byArray4;
        byArray4[0] = (byte)(l >>> 56);
        int n = 1;
        while (true) {
            if (n >= 8) {
                cipher2.init(2, (Key)secretKeyFactory2.generateSecret(new DESKeySpec(byArray5)), new IvParameterSpec(new byte[8]));
                long l2 = -2797128953408655325L;
                byte[] byArray6 = cipher2.doFinal(new byte[]{(byte)(l2 >>> 56), (byte)(l2 >>> 48), (byte)(l2 >>> 40), (byte)(l2 >>> 32), (byte)(l2 >>> 24), (byte)(l2 >>> 16), (byte)(l2 >>> 8), (byte)l2});
                c = ((long)byArray6[0] & 0xFFL) << 56 | ((long)byArray6[1] & 0xFFL) << 48 | ((long)byArray6[2] & 0xFFL) << 40 | ((long)byArray6[3] & 0xFFL) << 32 | ((long)byArray6[4] & 0xFFL) << 24 | ((long)byArray6[5] & 0xFFL) << 16 | ((long)byArray6[6] & 0xFFL) << 8 | (long)byArray6[7] & 0xFFL;
                return;
            }
            byArray5 = byArray5;
            byArray5[n] = (byte)(l << n * 8 >>> 56);
            ++n;
        }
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
            int n3 = ( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 1S.class, 366)) & byArray[i];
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

    private static int a(long l, long l2) {
        int n;
        int n2;
        int n3 = (int)((l ^= l2 << 48 | l2) >>> 46);
        if (e[n3] != null) {
            return n3;
        }
        Object object = d[n3];
        if (!(object instanceof String)) {
            return n3;
        }
        int n4 = 0;
        n4 = switch ((int)(l >>> 42 & 0x3FL)) {
            case 0 -> 57;
            case 1 -> 16;
            case 2 -> 37;
            case 3 -> 48;
            case 4 -> 60;
            case 5 -> 6;
            case 6 -> 27;
            case 7 -> 58;
            case 8 -> 52;
            case 9 -> 20;
            case 10 -> 24;
            case 11 -> 46;
            case 12 -> 3;
            case 13 -> 41;
            case 14 -> 45;
            case 15 -> 34;
            case 16 -> 23;
            case 17 -> 55;
            case 18 -> 12;
            case 19 -> 19;
            case 20 -> 2;
            case 21 -> 29;
            case 22 -> 10;
            case 23 -> 59;
            case 24 -> 30;
            case 25 -> 17;
            case 26 -> 8;
            case 27 -> 54;
            case 28 -> 36;
            case 29 -> 9;
            case 30 -> 25;
            case 31 -> 42;
            case 32 -> 26;
            case 33 -> 22;
            case 34 -> 50;
            case 35 -> 14;
            case 36 -> 13;
            case 37 -> 33;
            case 38 -> 35;
            case 39 -> 18;
            case 40 -> 49;
            case 41 -> 39;
            case 42 -> 28;
            case 43 -> 31;
            case 44 -> 21;
            case 45 -> 44;
            case 46 -> 63;
            case 47 -> 61;
            case 48 -> 32;
            case 49 -> 38;
            case 50 -> 15;
            case 51 -> 53;
            case 52 -> 51;
            case 53 -> 56;
            case 54 -> 1;
            case 55 -> 47;
            case 56 -> 5;
            case 57 -> 43;
            case 58 -> 7;
            case 59 -> 4;
            case 60 -> 0;
            case 61 -> 40;
            case 62 -> 11;
            default -> 62;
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
        1S.e[n3] = new String(cArray);
        return n3;
    }

    private static void a() {
        Object[] objectArray = d;
        d[0] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 1S.class, 2361);
        objectArray[1] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 1S.class, 2362);
        objectArray[2] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 1S.class, 2363);
        objectArray[3] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 1S.class, 2364);
        objectArray[4] = Void.TYPE;
        1S.e[4] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 1S.class, 2365);
        objectArray[5] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 1S.class, 2366);
        objectArray[6] = Integer.TYPE;
        1S.e[6] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 1S.class, 2367);
        objectArray[7] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 1S.class, 2368);
        objectArray[8] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 1S.class, 2369);
        objectArray[9] = Long.TYPE;
        1S.e[9] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 1S.class, 2370);
        objectArray[10] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 1S.class, 2371);
        objectArray[11] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 1S.class, 2372);
        objectArray[12] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 1S.class, 2373);
        objectArray[13] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 1S.class, 2374);
        objectArray[14] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 1S.class, 2375);
        objectArray[15] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 1S.class, 2376);
        objectArray[16] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 1S.class, 2377);
        objectArray[17] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 1S.class, 2378);
        objectArray[18] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 1S.class, 2379);
        objectArray[19] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 1S.class, 2380);
        objectArray[20] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 1S.class, 2381);
        objectArray[21] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 1S.class, 2382);
        objectArray[22] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 1S.class, 2383);
        objectArray[23] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 1S.class, 2384);
        objectArray[24] = Boolean.TYPE;
        1S.e[24] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 1S.class, 2385);
        objectArray[25] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 1S.class, 2386);
        objectArray[26] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 1S.class, 2387);
        objectArray[27] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 1S.class, 2388);
        objectArray[28] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 1S.class, 2389);
        objectArray[29] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 1S.class, 2390);
        objectArray[30] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 1S.class, 2391);
        objectArray[31] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 1S.class, 2392);
        objectArray[32] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 1S.class, 2393);
        objectArray[33] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 1S.class, 2394);
        objectArray[34] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 1S.class, 2395);
        objectArray[35] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 1S.class, 2396);
        objectArray[36] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 1S.class, 2397);
        objectArray[37] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 1S.class, 2398);
        objectArray[38] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 1S.class, 2399);
        objectArray[39] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 1S.class, 2400);
        objectArray[40] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 1S.class, 2401);
        objectArray[41] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 1S.class, 2402);
        objectArray[42] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 1S.class, 2403);
        objectArray[43] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 1S.class, 2404);
        objectArray[44] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 1S.class, 2405);
        objectArray[45] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 1S.class, 2406);
        objectArray[46] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 1S.class, 2407);
        objectArray[47] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 1S.class, 2408);
        objectArray[48] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 1S.class, 2409);
        objectArray[49] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 1S.class, 2410);
        objectArray[50] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 1S.class, 2411);
        objectArray[51] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 1S.class, 2412);
        objectArray[52] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 1S.class, 2413);
        objectArray[53] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 1S.class, 2414);
        objectArray[54] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 1S.class, 2415);
        objectArray[55] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 1S.class, 2416);
        objectArray[56] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 1S.class, 2417);
        objectArray[57] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 1S.class, 2418);
        objectArray[58] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 1S.class, 2419);
        objectArray[59] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 1S.class, 2420);
        objectArray[60] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 1S.class, 2421);
        objectArray[61] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 1S.class, 2422);
        objectArray[62] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 1S.class, 2423);
        objectArray[63] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 1S.class, 2424);
        objectArray[64] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 1S.class, 2425);
        Object[] objectArray2 = objectArray;
        objectArray[65] =  /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 1S.class, 2426);
    }

    private static Class b(long l, long l2) {
        Object object;
        Class<?> clazz;
        block2: {
            clazz = null;
            int n = 1S.a(l, l2);
            object = d[n];
            try {
                if (!(object instanceof String)) break block2;
                1S.d[n] = clazz = Class.forName(e[n]);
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
        Field field = 1S.a(clazz, string, clazz2);
        if (field != null) {
            return field;
        }
        Class<?>[] classArray = clazz.getInterfaces();
        if (classArray != null) {
            for (int i = 0; i < classArray.length; ++i) {
                field = 1S.b(classArray[i], string, clazz2);
                if (field == null) continue;
                return field;
            }
        }
        return null;
    }

    private static Field c(long l, long l2) {
        int n = 1S.a(l, l2);
        Object object = d[n];
        if (object instanceof String) {
            String string = e[n];
            int n2 = string.indexOf(8);
            Class clazz = 1S.b(Long.parseLong(string.substring(0, n2), 36), 0L);
            int n3 = string.indexOf(8, ++n2);
            String string2 = string.substring(n2, n3);
            Class clazz2 = 1S.b(Long.parseLong(string.substring(++n3), 36), 0L);
            Class clazz3 = clazz;
            while (true) {
                Field field;
                if ((field = 1S.a(clazz3, string2, clazz2)) != null) {
                    1S.d[n] = field;
                    return field;
                }
                Class<?>[] classArray = clazz3.getInterfaces();
                if (classArray != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        field = 1S.b(classArray[i], string2, clazz2);
                        if (field == null) continue;
                        1S.d[n] = field;
                        return field;
                    }
                }
                if (clazz3.getName().equals( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 1S.class, 2427))) break;
                if ((clazz3 = clazz3.getSuperclass()) != null) continue;
                clazz3 = 1S.b( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 1S.class, 2970), 0L);
            }
            StringBuffer stringBuffer = new StringBuffer();
            stringBuffer.append( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 1S.class, 2428)).append(clazz.getName()).append(' ').append(clazz2.getName()).append(' ').append(string2);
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
        Method method = 1S.a(clazz, string, clazz2, n, classArray);
        if (method != null) {
            return method;
        }
        Class<?>[] classArray2 = clazz.getInterfaces();
        if (classArray2 != null) {
            for (int i = 0; i < classArray2.length; ++i) {
                method = 1S.b(classArray2[i], string, clazz2, n, classArray);
                if (method == null) continue;
                return method;
            }
        }
        return null;
    }

    private static Method d(long l, long l2) {
        int n = 1S.a(l, l2);
        Object object = d[n];
        if (object instanceof String) {
            Class<?>[] classArray;
            Class clazz;
            Class clazz2;
            Class[] classArray2;
            int n2;
            String string;
            Class clazz3;
            block10: {
                String string2 = e[n];
                int n3 = string2.indexOf(8);
                clazz3 = 1S.b(Long.parseLong(string2.substring(0, n3), 36), 0L);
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
                    clazz2 = 1S.b(Long.parseLong(string2.substring(n6, n7), 36), 0L);
                    if (i < n2) {
                        classArray2[i] = clazz2;
                    }
                    n6 = n7 + 1;
                }
                clazz = clazz3;
                do {
                    if ((classArray = 1S.a(clazz, string, clazz2, n2, classArray2)) != null) {
                        1S.d[n] = classArray;
                        return classArray;
                    }
                    if (clazz.getName().equals( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 1S.class, 2429))) break block10;
                } while ((clazz = clazz.getSuperclass()) != null);
                clazz = 1S.b( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 1S.class, 2971), 0L);
            }
            clazz = clazz3;
            while (true) {
                if ((classArray = clazz.getInterfaces()) != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        Method method = 1S.b(classArray[i], string, clazz2, n2, classArray2);
                        if (method == null) continue;
                        1S.d[n] = method;
                        return method;
                    }
                }
                if (clazz.getName().equals( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 1S.class, 2430))) break;
                if ((clazz = clazz.getSuperclass()) != null) continue;
                clazz = 1S.b( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 1S.class, 2972), 0L);
            }
            StringBuffer stringBuffer = new StringBuffer();
            stringBuffer.append( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 1S.class, 2431)).append(clazz3.getName()).append(' ').append(clazz2.getName()).append(' ').append(string).append('(');
            int n8 = 0;
            while (n8 < n2) {
                stringBuffer.append(classArray2[n8].getName());
                if (++n8 >= n2) continue;
                stringBuffer.append( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 1S.class, 2432));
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
            if (c == 'P' || c == '\u00ef' || c == '\u00fe' || c == 'R') {
                field = 1S.c(l, l2);
                Class<?> clazz = field.getDeclaringClass();
                String string2 = field.getName();
                Class<?> clazz2 = field.getType();
                methodHandle = c == 'P' ? lookup.findGetter(clazz, string2, clazz2) : (c == '\u00ef' ? lookup.findSetter(clazz, string2, clazz2) : (c == '\u00fe' ? lookup.findStaticGetter(clazz, string2, clazz2) : lookup.findStaticSetter(clazz, string2, clazz2)));
            } else {
                method = 1S.d(l, l2);
                Class<?> clazz = method.getDeclaringClass();
                String string3 = method.getName();
                MethodType methodType2 = MethodType.methodType(method.getReturnType(), method.getParameterTypes());
                methodHandle = c == '\u00c5' ? lookup.findVirtual(clazz, string3, methodType2) : (c == '\u00f9' ? lookup.findStatic(clazz, string3, methodType2) : lookup.findSpecial(clazz, string3, methodType2, clazz));
            }
            return MethodHandles.dropArguments(methodHandle, methodType.parameterCount() - 2, new Class[]{Long.TYPE, Long.TYPE});
        }
        catch (Exception exception) {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append(exception.getClass().getName()).append( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 1S.class, 2433)).append(field != null ? field.toString() : (method != null ? method.toString() : ( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 1S.class, 2434)))).append( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 1S.class, 2435)).append(exception.toString());
            throw new RuntimeException(stringBuilder.toString());
        }
    }

    private static Object a(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, MethodType methodType, Object[] objectArray) {
        int n = objectArray.length - 2;
        long l = (Long)objectArray[n];
        long l2 = (Long)objectArray[++n];
        MethodHandle methodHandle = 1S.a(lookup, mutableCallSite, string, methodType, l, l2);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(methodHandle, methodType));
        return methodHandle.asSpreader(Object[].class, objectArray.length).invoke(objectArray);
    }

    private static CallSite a(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        try {
            mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(cfr_ldc_0().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string, methodType), methodType));
        }
        catch (Exception exception) {
            throw new RuntimeException(( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 1S.class, 2436)) + ( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 1S.class, 2437)) + string + ( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 1S.class, 2438)) + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle cfr_ldc_0() {
        try {
            return MethodHandles.lookup().findStatic(1S.class, "a", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;[Ljava/lang/Object;)Ljava/lang/Object;", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }
}

