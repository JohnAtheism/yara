/*
 * Decompiled with CFR 0.152.
 */
import java.io.BufferedInputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.io.InputStream;

/*
 * Illegal identifiers - consider using --renameillegalidents true
 */
public class 7_ {
    private static transient /* synthetic */ String sRZRNhUyBD = "LW+1JyYu6mHVMTAY5UwneZMFiBc3gyeJo7/AqXBycJU=";

    public synchronized void 5(String string, String string2) throws 6w {
        this.2(string, string2, null, null);
    }

    public synchronized void 3(String string, String string2, 92 var3_3) throws 6w {
        this.2(string, string2, var3_3, null);
    }

    public void 2(String string, String string2, 92 var3_3, 9P p) throws 6w {
        if (string2.length() == 0) {
            string2 = null;
        }
        try {
            InputStream inputStream = this.1(string);
            this.6(inputStream, string2, var3_3, p);
            inputStream.close();
        }
        catch (IOException iOException) {
            throw new 6w(iOException.getLocalizedMessage(), iOException);
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    public synchronized void 6(InputStream inputStream, String string, 92 var3_3, 9P p) throws 6w {
        if (var3_3 == null) {
            var3_3 = 0j.1(0);
        }
        try {
            int n;
            if (!(inputStream instanceof BufferedInputStream)) {
                inputStream = new BufferedInputStream(inputStream);
            }
            int n2 = -1;
            if (inputStream.markSupported()) {
                inputStream.mark(-1);
                n2 = this.9(inputStream);
                inputStream.reset();
            }
            var3_3.3(1, n2, 0);
            0k k = null;
            3i i = new 3i(p);
            5o o = new 5o(inputStream);
            if (n2 == -1) {
                n2 = Integer.MAX_VALUE;
            }
            long l = System.currentTimeMillis();
            try {
                for (n = 0; n < n2; ++n) {
                    try {
                        0k k2;
                        1e e = o.3();
                        if (e == null) {
                            break;
                        }
                        var3_3.0(n, e);
                        if (k == null) {
                            int n3 = e.6() == 3 ? 1 : 2;
                            int n4 = e.8();
                            k = new 0_(n3, n4, string);
                            i.8(k);
                        }
                        if ((k2 = i.4(e, o)) != k) {
                            throw new InternalError("Output buffers are different.");
                        }
                        var3_3.1(n, e, k);
                        o.5();
                        continue;
                    }
                    catch (Exception exception) {
                        boolean bl;
                        boolean bl2 = bl = !var3_3.4(exception);
                        if (!bl) continue;
                        throw new 6w(exception.getLocalizedMessage(), exception);
                    }
                }
            }
            finally {
                if (k != null) {
                    k.1();
                }
            }
            int n5 = (int)(System.currentTimeMillis() - l);
            var3_3.3(2, n5, n);
        }
        catch (IOException iOException) {
            throw new 6w(iOException.getLocalizedMessage(), iOException);
        }
    }

    protected int 9(InputStream inputStream) {
        return -1;
    }

    protected InputStream 1(String string) throws IOException {
        File file = new File(string);
        FileInputStream fileInputStream = new FileInputStream(file);
        BufferedInputStream bufferedInputStream = new BufferedInputStream(fileInputStream);
        return bufferedInputStream;
    }
}

