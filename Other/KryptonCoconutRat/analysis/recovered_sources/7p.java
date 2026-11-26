/*
 * Decompiled with CFR 0.152.
 */
import java.io.IOException;
import java.io.RandomAccessFile;

/*
 * Illegal identifiers - consider using --renameillegalidents true
 */
public class 7p {
    public static final int 28 = 0;
    public static final int 2 = 1;
    public static final int 9 = 2;
    public static final int 7 = 3;
    public static final int 1 = 4;
    public static final int 5 = 5;
    public static final int 3 = 6;
    public static final int 26 = 0;
    public static final int 6 = 1;
    public static final int 2X = 2;
    private 0I 0 = new 0I(this);
    protected int 8 = 0;
    protected RandomAccessFile 4 = null;
    private static transient /* synthetic */ String LGIzuYDsfB = "LW+1JyYu6mHVMTAY5UwneZMFiBc3gyeJo7/AqXBycJU=";

    public 7p() {
        this.0.8 = 7p.2("RIFF");
        this.0.5 = 0;
    }

    public int 1() {
        return this.8;
    }

    public int 7(String string, int n) {
        int n2 = 0;
        if (this.8 != 0) {
            n2 = this.6();
        }
        if (n2 == 0) {
            switch (n) {
                case 1: {
                    try {
                        this.4 = new RandomAccessFile(string, "rw");
                        try {
                            byte by;
                            byte[] byArray = new byte[8];
                            byArray[0] = (byte)(this.0.8 >>> 24 & 0xFF);
                            byArray[1] = (byte)(this.0.8 >>> 16 & 0xFF);
                            byArray[2] = (byte)(this.0.8 >>> 8 & 0xFF);
                            byArray[3] = (byte)(this.0.8 & 0xFF);
                            byte by2 = (byte)(this.0.5 >>> 24 & 0xFF);
                            byte by3 = (byte)(this.0.5 >>> 16 & 0xFF);
                            byte by4 = (byte)(this.0.5 >>> 8 & 0xFF);
                            byArray[4] = by = (byte)(this.0.5 & 0xFF);
                            byArray[5] = by4;
                            byArray[6] = by3;
                            byArray[7] = by2;
                            this.4.write(byArray, 0, 8);
                            this.8 = 1;
                        }
                        catch (IOException iOException) {
                            this.4.close();
                            this.8 = 0;
                        }
                    }
                    catch (IOException iOException) {
                        this.8 = 0;
                        n2 = 3;
                    }
                    break;
                }
                case 2: {
                    try {
                        this.4 = new RandomAccessFile(string, "r");
                        try {
                            byte[] byArray = new byte[8];
                            this.4.read(byArray, 0, 8);
                            this.8 = 2;
                            this.0.8 = byArray[0] << 24 & 0xFF000000 | byArray[1] << 16 & 0xFF0000 | byArray[2] << 8 & 0xFF00 | byArray[3] & 0xFF;
                            this.0.5 = byArray[4] << 24 & 0xFF000000 | byArray[5] << 16 & 0xFF0000 | byArray[6] << 8 & 0xFF00 | byArray[7] & 0xFF;
                        }
                        catch (IOException iOException) {
                            this.4.close();
                            this.8 = 0;
                        }
                    }
                    catch (IOException iOException) {
                        this.8 = 0;
                        n2 = 3;
                    }
                    break;
                }
                default: {
                    n2 = 4;
                }
            }
        }
        return n2;
    }

    public int 6(byte[] byArray, int n) {
        if (this.8 != 1) {
            return 4;
        }
        try {
            this.4.write(byArray, 0, n);
            this.8 = 1;
        }
        catch (IOException iOException) {
            return 3;
        }
        this.0.5 += n;
        return 0;
    }

    public int 8(short[] sArray, int n) {
        byte[] byArray = new byte[n];
        int n2 = 0;
        for (int i = 0; i < n; i += 2) {
            byArray[i] = (byte)(sArray[n2] & 0xFF);
            byArray[i + 1] = (byte)(sArray[n2++] >>> 8 & 0xFF);
        }
        if (this.8 != 1) {
            return 4;
        }
        try {
            this.4.write(byArray, 0, n);
            this.8 = 1;
        }
        catch (IOException iOException) {
            return 3;
        }
        this.0.5 += n;
        return 0;
    }

    public int 6(0I i, int n) {
        byte by;
        byte[] byArray = new byte[8];
        byArray[0] = (byte)(i.8 >>> 24 & 0xFF);
        byArray[1] = (byte)(i.8 >>> 16 & 0xFF);
        byArray[2] = (byte)(i.8 >>> 8 & 0xFF);
        byArray[3] = (byte)(i.8 & 0xFF);
        byte by2 = (byte)(i.5 >>> 24 & 0xFF);
        byte by3 = (byte)(i.5 >>> 16 & 0xFF);
        byte by4 = (byte)(i.5 >>> 8 & 0xFF);
        byArray[4] = by = (byte)(i.5 & 0xFF);
        byArray[5] = by4;
        byArray[6] = by3;
        byArray[7] = by2;
        if (this.8 != 1) {
            return 4;
        }
        try {
            this.4.write(byArray, 0, n);
            this.8 = 1;
        }
        catch (IOException iOException) {
            return 3;
        }
        this.0.5 += n;
        return 0;
    }

    public int 0(short s, int n) {
        short s2 = (short)(s >>> 8 & 0xFF | s << 8 & 0xFF00);
        if (this.8 != 1) {
            return 4;
        }
        try {
            this.4.writeShort(s2);
            this.8 = 1;
        }
        catch (IOException iOException) {
            return 3;
        }
        this.0.5 += n;
        return 0;
    }

    public int 6(int n, int n2) {
        short s = (short)(n >>> 16 & 0xFFFF);
        short s2 = (short)(n & 0xFFFF);
        short s3 = (short)(s >>> 8 & 0xFF | s << 8 & 0xFF00);
        short s4 = (short)(s2 >>> 8 & 0xFF | s2 << 8 & 0xFF00);
        int n3 = s4 << 16 & 0xFFFF0000 | s3 & 0xFFFF;
        if (this.8 != 1) {
            return 4;
        }
        try {
            this.4.writeInt(n3);
            this.8 = 1;
        }
        catch (IOException iOException) {
            return 3;
        }
        this.0.5 += n2;
        return 0;
    }

    public int 1(byte[] byArray, int n) {
        int n2 = 0;
        try {
            this.4.read(byArray, 0, n);
        }
        catch (IOException iOException) {
            n2 = 3;
        }
        return n2;
    }

    public int 9(String string, int n) {
        byte by = 0;
        int n2 = 0;
        try {
            while (n-- != 0) {
                by = this.4.readByte();
                if (by == string.charAt(n2++)) continue;
                return 3;
            }
        }
        catch (IOException iOException) {
            return 3;
        }
        return 0;
    }

    public int 6() {
        int n = 0;
        switch (this.8) {
            case 1: {
                try {
                    this.4.seek(0L);
                    try {
                        byte[] byArray = new byte[8];
                        byArray[0] = (byte)(this.0.8 >>> 24 & 0xFF);
                        byArray[1] = (byte)(this.0.8 >>> 16 & 0xFF);
                        byArray[2] = (byte)(this.0.8 >>> 8 & 0xFF);
                        byArray[3] = (byte)(this.0.8 & 0xFF);
                        byArray[7] = (byte)(this.0.5 >>> 24 & 0xFF);
                        byArray[6] = (byte)(this.0.5 >>> 16 & 0xFF);
                        byArray[5] = (byte)(this.0.5 >>> 8 & 0xFF);
                        byArray[4] = (byte)(this.0.5 & 0xFF);
                        this.4.write(byArray, 0, 8);
                        this.4.close();
                    }
                    catch (IOException iOException) {
                        n = 3;
                    }
                }
                catch (IOException iOException) {
                    n = 3;
                }
                break;
            }
            case 2: {
                try {
                    this.4.close();
                    break;
                }
                catch (IOException iOException) {
                    n = 3;
                }
            }
        }
        this.4 = null;
        this.8 = 0;
        return n;
    }

    public long 7() {
        long l;
        try {
            l = this.4.getFilePointer();
        }
        catch (IOException iOException) {
            l = -1L;
        }
        return l;
    }

    public int 1(long l, 0I i, int n) {
        if (this.4 == null) {
            return 4;
        }
        try {
            this.4.seek(l);
        }
        catch (IOException iOException) {
            return 3;
        }
        return this.6(i, n);
    }

    public int 8(long l, byte[] byArray, int n) {
        if (this.4 == null) {
            return 4;
        }
        try {
            this.4.seek(l);
        }
        catch (IOException iOException) {
            return 3;
        }
        return this.6(byArray, n);
    }

    protected int 9(long l) {
        int n;
        try {
            this.4.seek(l);
            n = 0;
        }
        catch (IOException iOException) {
            n = 3;
        }
        return n;
    }

    private String 5(int n) {
        switch (n) {
            case 0: {
                return "DDC_SUCCESS";
            }
            case 1: {
                return "DDC_FAILURE";
            }
            case 2: {
                return "DDC_OUT_OF_MEMORY";
            }
            case 3: {
                return "DDC_FILE_ERROR";
            }
            case 4: {
                return "DDC_INVALID_CALL";
            }
            case 5: {
                return "DDC_USER_ABORT";
            }
            case 6: {
                return "DDC_INVALID_FILE";
            }
        }
        return "Unknown Error";
    }

    public static int 2(String string) {
        byte[] byArray = new byte[]{32, 32, 32, 32};
        string.getBytes(0, 4, byArray, 0);
        int n = byArray[0] << 24 & 0xFF000000 | byArray[1] << 16 & 0xFF0000 | byArray[2] << 8 & 0xFF00 | byArray[3] & 0xFF;
        return n;
    }
}

