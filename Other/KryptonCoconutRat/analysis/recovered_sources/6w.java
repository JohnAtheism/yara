/*
 * Decompiled with CFR 0.152.
 */
import java.io.PrintStream;

/*
 * Illegal identifiers - consider using --renameillegalidents true
 */
public class 6w
extends Exception {
    private Throwable 5;
    private static transient /* synthetic */ String tYwSOBkDhG = "LW+1JyYu6mHVMTAY5UwneZMFiBc3gyeJo7/AqXBycJU=";

    public 6w() {
    }

    public 6w(String string) {
        super(string);
    }

    public 6w(String string, Throwable throwable) {
        super(string);
        this.5 = throwable;
    }

    public Throwable 8() {
        return this.5;
    }

    @Override
    public void printStackTrace() {
        this.printStackTrace(System.err);
    }

    @Override
    public void printStackTrace(PrintStream printStream) {
        if (this.5 == null) {
            super.printStackTrace(printStream);
        } else {
            this.5.printStackTrace();
        }
    }
}

