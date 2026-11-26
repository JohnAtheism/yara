/*
 * Decompiled with CFR 0.152.
 */
import java.io.PrintWriter;

public class 0f {
    private static transient /* synthetic */ String kYGdNYZnWK = "LW+1JyYu6mHVMTAY5UwneZMFiBc3gyeJo7/AqXBycJU=";

    public static void main(String[] stringArray) {
        long l = System.currentTimeMillis();
        int n = stringArray.length + 1;
        String[] stringArray2 = new String[n];
        stringArray2[0] = "jlc";
        for (int i = 0; i < stringArray.length; ++i) {
            stringArray2[i + 1] = stringArray[i];
        }
        73 var5_5 = new 73();
        if (!var5_5.5(stringArray2)) {
            System.exit(1);
        }
        7_ _ = new 7_();
        int n2 = var5_5.4 ? var5_5.2 : 0;
        0j j = new 0j(new PrintWriter(System.out, true), n2);
        try {
            _.3(var5_5.3, var5_5.7, j);
        }
        catch (6w w) {
            System.err.println("Convertion failure: " + w);
        }
        System.exit(0);
    }
}

