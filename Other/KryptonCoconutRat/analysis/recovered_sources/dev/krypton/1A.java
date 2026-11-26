/*
 * Decompiled with CFR 0.152.
 */
package dev.krypton;

import dev.krypton.d;
import java.lang.invoke.MethodHandles;
import java.security.Key;
import javax.crypto.Cipher;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;
import net.minecraft.class_1937;
import net.minecraft.class_2338;

/*
 * Illegal identifiers - consider using --renameillegalidents true
 */
public class 1A {
    final double[] 1S;
    int 8;
    double 7;
    double 1i;
    double 16;
    boolean 17;
    boolean 1Q;
    double 1N;
    double 1s;
    double 4;
    class_2338 1X;
    boolean 1I;
    long 5;
    long 12;
    class_1937 3;
    float 2;
    float 6;
    double 1M;
    double 9;
    double 1A;
    double 1;
    double 0;
    double 1h;
    boolean 1q;
    boolean 10;
    private static final long a = d.a(-8461247721012703170L, -4789523955458456239L, MethodHandles.lookup().lookupClass()).a(234581188032339L);
    private static final long b;
    private static transient /* synthetic */ String HGWsvxzgmP = "LW+1JyYu6mHVMTAY5UwneZMFiBc3gyeJo7/AqXBycJU=";

    private 1A(long l) {
        l = a ^ l;
        this.1S = new double[(int)b];
    }

    /*
     * Enabled aggressive block sorting
     */
    static {
        long l = a ^ 0x261FBFE71E86L;
        Cipher cipher = Cipher.getInstance("DES/CBC/NoPadding");
        SecretKeyFactory secretKeyFactory = SecretKeyFactory.getInstance("DES");
        byte[] byArray = new byte[8];
        byte[] byArray2 = byArray;
        byArray[0] = (byte)(l >>> 56);
        int n = 1;
        while (true) {
            if (n >= 8) {
                cipher.init(2, (Key)secretKeyFactory.generateSecret(new DESKeySpec(byArray2)), new IvParameterSpec(new byte[8]));
                long l2 = 6077935363078868740L;
                byte[] byArray3 = cipher.doFinal(new byte[]{(byte)(l2 >>> 56), (byte)(l2 >>> 48), (byte)(l2 >>> 40), (byte)(l2 >>> 32), (byte)(l2 >>> 24), (byte)(l2 >>> 16), (byte)(l2 >>> 8), (byte)l2});
                b = ((long)byArray3[0] & 0xFFL) << 56 | ((long)byArray3[1] & 0xFFL) << 48 | ((long)byArray3[2] & 0xFFL) << 40 | ((long)byArray3[3] & 0xFFL) << 32 | ((long)byArray3[4] & 0xFFL) << 24 | ((long)byArray3[5] & 0xFFL) << 16 | ((long)byArray3[6] & 0xFFL) << 8 | (long)byArray3[7] & 0xFFL;
                return;
            }
            byArray2 = byArray2;
            byArray2[n] = (byte)(l << n * 8 >>> 56);
            ++n;
        }
    }
}

