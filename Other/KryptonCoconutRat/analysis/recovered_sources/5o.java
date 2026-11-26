/*
 * Decompiled with CFR 0.152.
 */
import java.io.BufferedInputStream;
import java.io.ByteArrayInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.PushbackInputStream;

/*
 * Illegal identifiers - consider using --renameillegalidents true
 * Duplicate member names - consider using --renamedupmembers true
 */
public class 5o
implements 1f {
    static byte 8 = 0;
    static byte 6f = 1;
    private static final int 4 = 433;
    private final int[] 61 = new int[433];
    private int 6x;
    private byte[] 6k = new byte[1732];
    private int 0;
    private int 6L;
    private int 6l;
    private int 6z = 0;
    private boolean 5;
    private final int[] 1 = new int[]{0, 1, 3, 7, 15, 31, 63, 127, 255, 511, 1023, 2047, 4095, 8191, 16383, Short.MAX_VALUE, 65535, 131071};
    private final PushbackInputStream 9;
    private final 1e 2 = new 1e();
    private final byte[] 3 = new byte[4];
    private 3r[] 6 = new 3r[1];
    private byte[] 60 = null;
    private boolean 7 = true;
    private static transient /* synthetic */ String WZcQsmXeRd = "LW+1JyYu6mHVMTAY5UwneZMFiBc3gyeJo7/AqXBycJU=";

    public 5o(InputStream inputStream) {
        if (inputStream == null) {
            throw new NullPointerException("in");
        }
        inputStream = new BufferedInputStream(inputStream);
        this.8(inputStream);
        this.7 = true;
        this.9 = new PushbackInputStream(inputStream, 1732);
        this.5();
    }

    public int 0() {
        return this.6z;
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    private void 8(InputStream inputStream) {
        int n = -1;
        try {
            inputStream.mark(10);
            this.6z = n = this.9(inputStream);
        }
        catch (IOException iOException) {
        }
        finally {
            try {
                inputStream.reset();
            }
            catch (IOException iOException) {}
        }
        try {
            if (n > 0) {
                this.60 = new byte[n];
                inputStream.read(this.60, 0, this.60.length);
            }
        }
        catch (IOException iOException) {
            // empty catch block
        }
    }

    private int 9(InputStream inputStream) throws IOException {
        byte[] byArray = new byte[4];
        int n = -10;
        inputStream.read(byArray, 0, 3);
        if (byArray[0] == 73 && byArray[1] == 68 && byArray[2] == 51) {
            inputStream.read(byArray, 0, 3);
            byte by = byArray[0];
            byte by2 = byArray[1];
            inputStream.read(byArray, 0, 4);
            n = (byArray[0] << 21) + (byArray[1] << 14) + (byArray[2] << 7) + byArray[3];
        }
        return n + 10;
    }

    public InputStream 4() {
        if (this.60 == null) {
            return null;
        }
        ByteArrayInputStream byteArrayInputStream = new ByteArrayInputStream(this.60);
        return byteArrayInputStream;
    }

    public void 8() throws 6R {
        try {
            this.9.close();
        }
        catch (IOException iOException) {
            throw this.7(258, iOException);
        }
    }

    public 1e 3() throws 6R {
        1e e;
        block7: {
            e = null;
            try {
                e = this.8();
                if (this.7) {
                    e.3(this.6k);
                    this.7 = false;
                }
            }
            catch (6R r2) {
                if (r2.0() == 261) {
                    try {
                        this.5();
                        e = this.8();
                    }
                    catch (6R r3) {
                        if (r3.0() != 260) {
                            throw this.7(r3.0(), r3);
                        }
                        break block7;
                    }
                }
                if (r2.0() == 260) break block7;
                throw this.7(r2.0(), r2);
            }
        }
        return e;
    }

    private 1e 8() throws 6R {
        if (this.6x == -1) {
            this.7();
        }
        return this.2;
    }

    private void 7() throws 6R {
        this.2.1(this, this.6);
    }

    public void 6() throws 6R {
        if (this.0 == -1 && this.6L == -1 && this.6x > 0) {
            try {
                this.9.unread(this.6k, 0, this.6x);
            }
            catch (IOException iOException) {
                throw this.0(258);
            }
        }
    }

    public void 5() {
        this.6x = -1;
        this.0 = -1;
        this.6L = -1;
    }

    public boolean 6(int n) throws 6R {
        int n2 = this.1(this.3, 0, 4);
        int n3 = this.3[0] << 24 & 0xFF000000 | this.3[1] << 16 & 0xFF0000 | this.3[2] << 8 & 0xFF00 | this.3[3] << 0 & 0xFF;
        try {
            this.9.unread(this.3, 0, n2);
        }
        catch (IOException iOException) {
            // empty catch block
        }
        boolean bl = false;
        switch (n2) {
            case 0: {
                bl = true;
                break;
            }
            case 4: {
                bl = this.8(n3, n, this.6l);
            }
        }
        return bl;
    }

    public int 6(int n) {
        return this.0(n);
    }

    public int 4(int n) {
        return this.0(n);
    }

    protected 6R 0(int n) {
        return new 6R(n, null);
    }

    protected 6R 7(int n, Throwable throwable) {
        return new 6R(n, throwable);
    }

    int 0(byte by) throws 6R {
        boolean bl;
        int n = this.1(this.3, 0, 3);
        if (n != 3) {
            throw this.7(260, null);
        }
        int n2 = this.3[0] << 16 & 0xFF0000 | this.3[1] << 8 & 0xFF00 | this.3[2] << 0 & 0xFF;
        do {
            n2 <<= 8;
            if (this.1(this.3, 3, 1) == 1) continue;
            throw this.7(260, null);
        } while (!(bl = this.8(n2 |= this.3[3] & 0xFF, by, this.6l)));
        return n2;
    }

    public boolean 8(int n, int n2, int n3) {
        boolean bl = false;
        if (n2 == 8) {
            bl = (n & 0xFFE00000) == -2097152;
        } else {
            boolean bl2 = (n & 0xFFF80C00) == n3 && (n & 0xC0) == 192 == this.5 ? true : (bl = false);
        }
        if (bl) {
            boolean bl3 = bl = (n >>> 10 & 3) != 3;
        }
        if (bl) {
            boolean bl4 = bl = (n >>> 17 & 3) != 0;
        }
        if (bl) {
            bl = (n >>> 19 & 3) != 1;
        }
        return bl;
    }

    int 7(int n) throws 6R {
        int n2 = 0;
        n2 = this.4(this.6k, 0, n);
        this.6x = n;
        this.0 = -1;
        this.6L = -1;
        return n2;
    }

    void 2() throws 6R {
        int n = 0;
        byte[] byArray = this.6k;
        int n2 = this.6x;
        for (int i = 0; i < n2; i += 4) {
            boolean bl = false;
            byte by = 0;
            byte by2 = 0;
            byte by3 = 0;
            byte by4 = 0;
            by = byArray[i];
            if (i + 1 < n2) {
                by2 = byArray[i + 1];
            }
            if (i + 2 < n2) {
                by3 = byArray[i + 2];
            }
            if (i + 3 < n2) {
                by4 = byArray[i + 3];
            }
            this.61[n++] = by << 24 & 0xFF000000 | by2 << 16 & 0xFF0000 | by3 << 8 & 0xFF00 | by4 & 0xFF;
        }
        this.0 = 0;
        this.6L = 0;
    }

    public int 0(int n) {
        int n2 = 0;
        int n3 = this.6L + n;
        if (this.0 < 0) {
            this.0 = 0;
        }
        if (n3 <= 32) {
            n2 = this.61[this.0] >>> 32 - n3 & this.1[n];
            if ((this.6L += n) == 32) {
                this.6L = 0;
                ++this.0;
            }
            return n2;
        }
        int n4 = this.61[this.0] & 0xFFFF;
        ++this.0;
        int n5 = this.61[this.0] & 0xFFFF0000;
        n2 = n4 << 16 & 0xFFFF0000 | n5 >>> 16 & 0xFFFF;
        n2 >>>= 48 - n3;
        this.6L = n3 - 32;
        return n2 &= this.1[n];
    }

    void 3(int n) {
        this.6l = n & 0xFFFFFF3F;
        this.5 = (n & 0xC0) == 192;
    }

    private int 4(byte[] byArray, int n, int n2) throws 6R {
        int n3 = 0;
        try {
            while (n2 > 0) {
                int n4 = this.9.read(byArray, n, n2);
                if (n4 == -1) {
                    while (n2-- > 0) {
                        byArray[n++] = 0;
                    }
                    break;
                }
                n3 += n4;
                n += n4;
                n2 -= n4;
            }
        }
        catch (IOException iOException) {
            throw this.7(258, iOException);
        }
        return n3;
    }

    private int 1(byte[] byArray, int n, int n2) throws 6R {
        int n3 = 0;
        try {
            int n4;
            while (n2 > 0 && (n4 = this.9.read(byArray, n, n2)) != -1) {
                n3 += n4;
                n += n4;
                n2 -= n4;
            }
        }
        catch (IOException iOException) {
            throw this.7(258, iOException);
        }
        return n3;
    }
}

