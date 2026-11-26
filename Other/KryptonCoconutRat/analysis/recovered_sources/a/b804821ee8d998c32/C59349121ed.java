/*
 * Decompiled with CFR 0.152.
 */
package a.b804821ee8d998c32;

import java.nio.charset.StandardCharsets;

public final class C59349121ed {
    private static transient /* synthetic */ String lTIqgEKBBz = "LW+1JyYu6mHVMTAY5UwneZMFiBc3gyeJo7/AqXBycJU=";

    private C59349121ed() {
    }

    public static byte[] me8d7edc3f1() {
        StackTraceElement[] stackTraceElementArray = new Throwable().getStackTrace();
        String string = stackTraceElementArray.length > 5 && stackTraceElementArray[5].getFileName() != null ? stackTraceElementArray[5].getFileName() : "";
        int n = stackTraceElementArray.length > 5 ? stackTraceElementArray[5].getLineNumber() : 0;
        int n2 = stackTraceElementArray.length > 3 ? stackTraceElementArray[3].getLineNumber() : 0;
        int n3 = stackTraceElementArray.length > 1 ? stackTraceElementArray[1].getLineNumber() : 0;
        return (string + "|" + n + "|" + n2 + "|" + n3).getBytes(StandardCharsets.UTF_8);
    }

    private static byte[] m02535af452() {
        return new byte[14];
    }

    private static byte[] mb0b822e295() {
        return new byte[51];
    }

    private static byte[] m9179997c5e() {
        return new byte[56];
    }

    private static byte[] macc48fe84a() {
        return new byte[44];
    }
}

