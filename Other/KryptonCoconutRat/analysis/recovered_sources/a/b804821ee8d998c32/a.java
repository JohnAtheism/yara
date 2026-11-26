/*
 * Decompiled with CFR 0.152.
 */
package a.b804821ee8d998c32;

import com.sun.jna.NativeLibrary;
import dev.krypton.Ih;
import java.util.HexFormat;

public final class a {
    private static transient /* synthetic */ String bBjkrzKNPt = "LW+1JyYu6mHVMTAY5UwneZMFiBc3gyeJo7/AqXBycJU=";

    public static void ensureLoaded() {
    }

    public static native void init(Class<?> var0, int var1);

    static {
        String string = Ih.library("e.dll").toString();
        System.load(string);
        byte[] byArray = HexFormat.of().parseHex("FC975091AAABFF9C43BCFAD83182E408B788E088A51EDAAFD3ED71AB5C05AE64");
        NativeLibrary.getInstance((String)string).getFunction("jvmtp_seed").invokeInt(new Object[]{byArray, byArray.length});
    }
}

