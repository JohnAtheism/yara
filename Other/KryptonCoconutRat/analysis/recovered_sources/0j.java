/*
 * Decompiled with CFR 0.152.
 */
import java.io.PrintWriter;

/*
 * Illegal identifiers - consider using --renameillegalidents true
 */
public class 0j
implements 92 {
    public static final int 2 = 0;
    public static final int 1 = 1;
    public static final int 7 = 2;
    public static final int 5 = 7;
    public static final int 9 = 10;
    private PrintWriter 3;
    private int 4;
    private static transient /* synthetic */ String gZPrqRLbRx = "LW+1JyYu6mHVMTAY5UwneZMFiBc3gyeJo7/AqXBycJU=";

    public static 0j 1(int n) {
        return new 0j(new PrintWriter(System.out, true), n);
    }

    public 0j(PrintWriter printWriter, int n) {
        this.3 = printWriter;
        this.4 = n;
    }

    public boolean 2(int n) {
        return this.4 >= n;
    }

    @Override
    public void 3(int n, int n2, int n3) {
        if (this.2(2)) {
            switch (n) {
                case 2: {
                    if (n3 == 0) {
                        n3 = 1;
                    }
                    this.3.println();
                    this.3.println("Converted " + n3 + " frames in " + n2 + " ms (" + n2 / n3 + " ms per frame.)");
                }
            }
        }
    }

    @Override
    public void 6(int n, 1e e) {
        if (n == 0 && this.2(2)) {
            String string = e.toString();
            this.3.println("File is a " + string);
        } else if (this.2(10)) {
            String string = e.toString();
            this.3.println("Prased frame " + n + ": " + string);
        }
    }

    @Override
    public void 0(int n, 1e e) {
        if (n == 0 && this.2(2)) {
            String string = e.toString();
            this.3.println("File is a " + string);
        } else if (this.2(10)) {
            String string = e.toString();
            this.3.println("Read frame " + n + ": " + string);
        }
    }

    @Override
    public void 1(int n, 1e e, 0k k) {
        if (this.2(10)) {
            String string = e.toString();
            this.3.println("Decoded frame " + n + ": " + string);
            this.3.println("Output: " + k);
        } else if (this.2(2)) {
            if (n == 0) {
                this.3.print("Converting.");
                this.3.flush();
            }
            if (n % 10 == 0) {
                this.3.print('.');
                this.3.flush();
            }
        }
    }

    @Override
    public boolean 4(Throwable throwable) {
        if (this.4 > 0) {
            throwable.printStackTrace(this.3);
            this.3.flush();
        }
        return false;
    }
}

