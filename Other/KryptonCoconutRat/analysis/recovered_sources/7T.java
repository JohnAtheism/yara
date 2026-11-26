/*
 * Decompiled with CFR 0.152.
 */
import java.io.IOException;
import java.io.InputStream;

/*
 * Illegal identifiers - consider using --renameillegalidents true
 */
public class 7T
implements 3d {
    private final InputStream 0;
    private static transient /* synthetic */ String ankYCudhgC = "LW+1JyYu6mHVMTAY5UwneZMFiBc3gyeJo7/AqXBycJU=";

    public 7T(InputStream inputStream) {
        if (inputStream == null) {
            throw new NullPointerException("in");
        }
        this.0 = inputStream;
    }

    @Override
    public int 3(byte[] byArray, int n, int n2) throws IOException {
        int n3 = this.0.read(byArray, n, n2);
        return n3;
    }

    @Override
    public boolean 5() {
        return true;
    }

    @Override
    public boolean 8() {
        return false;
    }

    @Override
    public long 1() {
        return -1L;
    }

    @Override
    public long 6(long l) {
        return -1L;
    }

    @Override
    public long 0() {
        return -1L;
    }
}

