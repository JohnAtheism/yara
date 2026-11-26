/*
 * Decompiled with CFR 0.152.
 */
/*
 * Illegal identifiers - consider using --renameillegalidents true
 * Duplicate member names - consider using --renamedupmembers true
 */
public class 1e {
    public static final int[][] 7l = new int[][]{{22050, 24000, 16000, 1}, {44100, 48000, 32000, 1}, {11025, 12000, 8000, 1}};
    public static final int 7B = 0;
    public static final int 72 = 2;
    public static final int 7W = 1;
    public static final int 7Q = 0;
    public static final int 7 = 1;
    public static final int 7C = 2;
    public static final int 7U = 3;
    public static final int 7h = 0;
    public static final int 74 = 1;
    public static final int 7_ = 2;
    private int 7F;
    private int 7N;
    private int 5;
    private int 7j;
    private int 2;
    private int 7w;
    private int 75;
    private int 3;
    private int 6;
    private int 0;
    private boolean 8;
    private boolean 7k;
    private double[] 7i = new double[]{-1.0, 384.0, 1152.0, 1152.0};
    private boolean 7m;
    private int 1;
    private int 7o;
    private int 7b;
    private byte[] 9;
    private byte 7D = 5o.8;
    private 3r 7a;
    public short 7e;
    public int 4;
    public int 76;
    private int 7t = -1;
    public static final int[][][] 7V = new int[][][]{new int[][]{{0, 32000, 48000, 56000, 64000, 80000, 96000, 112000, 128000, 144000, 160000, 176000, 192000, 224000, 256000, 0}, {0, 8000, 16000, 24000, 32000, 40000, 48000, 56000, 64000, 80000, 96000, 112000, 128000, 144000, 160000, 0}, {0, 8000, 16000, 24000, 32000, 40000, 48000, 56000, 64000, 80000, 96000, 112000, 128000, 144000, 160000, 0}}, new int[][]{{0, 32000, 64000, 96000, 128000, 160000, 192000, 224000, 256000, 288000, 320000, 352000, 384000, 416000, 448000, 0}, {0, 32000, 48000, 56000, 64000, 80000, 96000, 112000, 128000, 160000, 192000, 224000, 256000, 320000, 384000, 0}, {0, 32000, 40000, 48000, 56000, 64000, 80000, 96000, 112000, 128000, 160000, 192000, 224000, 256000, 320000, 0}}, new int[][]{{0, 32000, 48000, 56000, 64000, 80000, 96000, 112000, 128000, 144000, 160000, 176000, 192000, 224000, 256000, 0}, {0, 8000, 16000, 24000, 32000, 40000, 48000, 56000, 64000, 80000, 96000, 112000, 128000, 144000, 160000, 0}, {0, 8000, 16000, 24000, 32000, 40000, 48000, 56000, 64000, 80000, 96000, 112000, 128000, 144000, 160000, 0}}};
    public static final String[][][] 7A = new String[][][]{{{"free format", "32 kbit/s", "48 kbit/s", "56 kbit/s", "64 kbit/s", "80 kbit/s", "96 kbit/s", "112 kbit/s", "128 kbit/s", "144 kbit/s", "160 kbit/s", "176 kbit/s", "192 kbit/s", "224 kbit/s", "256 kbit/s", "forbidden"}, {"free format", "8 kbit/s", "16 kbit/s", "24 kbit/s", "32 kbit/s", "40 kbit/s", "48 kbit/s", "56 kbit/s", "64 kbit/s", "80 kbit/s", "96 kbit/s", "112 kbit/s", "128 kbit/s", "144 kbit/s", "160 kbit/s", "forbidden"}, {"free format", "8 kbit/s", "16 kbit/s", "24 kbit/s", "32 kbit/s", "40 kbit/s", "48 kbit/s", "56 kbit/s", "64 kbit/s", "80 kbit/s", "96 kbit/s", "112 kbit/s", "128 kbit/s", "144 kbit/s", "160 kbit/s", "forbidden"}}, {{"free format", "32 kbit/s", "64 kbit/s", "96 kbit/s", "128 kbit/s", "160 kbit/s", "192 kbit/s", "224 kbit/s", "256 kbit/s", "288 kbit/s", "320 kbit/s", "352 kbit/s", "384 kbit/s", "416 kbit/s", "448 kbit/s", "forbidden"}, {"free format", "32 kbit/s", "48 kbit/s", "56 kbit/s", "64 kbit/s", "80 kbit/s", "96 kbit/s", "112 kbit/s", "128 kbit/s", "160 kbit/s", "192 kbit/s", "224 kbit/s", "256 kbit/s", "320 kbit/s", "384 kbit/s", "forbidden"}, {"free format", "32 kbit/s", "40 kbit/s", "48 kbit/s", "56 kbit/s", "64 kbit/s", "80 kbit/s", "96 kbit/s", "112 kbit/s", "128 kbit/s", "160 kbit/s", "192 kbit/s", "224 kbit/s", "256 kbit/s", "320 kbit/s", "forbidden"}}, {{"free format", "32 kbit/s", "48 kbit/s", "56 kbit/s", "64 kbit/s", "80 kbit/s", "96 kbit/s", "112 kbit/s", "128 kbit/s", "144 kbit/s", "160 kbit/s", "176 kbit/s", "192 kbit/s", "224 kbit/s", "256 kbit/s", "forbidden"}, {"free format", "8 kbit/s", "16 kbit/s", "24 kbit/s", "32 kbit/s", "40 kbit/s", "48 kbit/s", "56 kbit/s", "64 kbit/s", "80 kbit/s", "96 kbit/s", "112 kbit/s", "128 kbit/s", "144 kbit/s", "160 kbit/s", "forbidden"}, {"free format", "8 kbit/s", "16 kbit/s", "24 kbit/s", "32 kbit/s", "40 kbit/s", "48 kbit/s", "56 kbit/s", "64 kbit/s", "80 kbit/s", "96 kbit/s", "112 kbit/s", "128 kbit/s", "144 kbit/s", "160 kbit/s", "forbidden"}}};
    private static transient /* synthetic */ String DBwOhuSKUH = "LW+1JyYu6mHVMTAY5UwneZMFiBc3gyeJo7/AqXBycJU=";

    1e() {
    }

    public String toString() {
        StringBuffer stringBuffer = new StringBuffer(200);
        stringBuffer.append("Layer ");
        stringBuffer.append(this.7());
        stringBuffer.append(" frame ");
        stringBuffer.append(this.5());
        stringBuffer.append(' ');
        stringBuffer.append(this.3());
        if (!this.6()) {
            stringBuffer.append(" no");
        }
        stringBuffer.append(" checksums");
        stringBuffer.append(' ');
        stringBuffer.append(this.8());
        stringBuffer.append(',');
        stringBuffer.append(' ');
        stringBuffer.append(this.2());
        String string = stringBuffer.toString();
        return string;
    }

    void 1(5o o, 3r[] rArray) throws 6R {
        int n;
        boolean bl = false;
        do {
            this.7t = n = o.0(this.7D);
            if (this.7D == 5o.8) {
                this.7w = n >>> 19 & 1;
                if ((n >>> 20 & 1) == 0) {
                    if (this.7w == 0) {
                        this.7w = 2;
                    } else {
                        throw o.0(256);
                    }
                }
                if ((this.3 = n >>> 10 & 3) == 3) {
                    throw o.0(256);
                }
            }
            this.7F = 4 - (n >>> 17) & 3;
            this.7N = n >>> 16 & 1;
            this.5 = n >>> 12 & 0xF;
            this.7j = n >>> 9 & 1;
            this.75 = n >>> 6 & 3;
            this.2 = n >>> 4 & 3;
            this.0 = this.75 == 1 ? (this.2 << 2) + 4 : 0;
            if ((n >>> 3 & 1) == 1) {
                this.8 = true;
            }
            if ((n >>> 2 & 1) == 1) {
                this.7k = true;
            }
            if (this.7F == 1) {
                this.6 = 32;
            } else {
                int n2 = this.5;
                if (this.75 != 3) {
                    n2 = n2 == 4 ? 1 : (n2 -= 4);
                }
                this.6 = n2 == 1 || n2 == 2 ? (this.3 == 2 ? 12 : 8) : (this.3 == 1 || n2 >= 3 && n2 <= 5 ? 27 : 30);
            }
            if (this.0 > this.6) {
                this.0 = this.6;
            }
            this.3();
            int n3 = o.7(this.4);
            if (this.4 >= 0 && n3 != this.4) {
                throw o.0(261);
            }
            if (o.6(this.7D)) {
                if (this.7D == 5o.8) {
                    this.7D = 5o.6f;
                    o.3(n & 0xFFF80CC0);
                }
                bl = true;
                continue;
            }
            o.6();
        } while (!bl);
        o.2();
        if (this.7N == 0) {
            this.7e = (short)o.0(16);
            if (this.7a == null) {
                this.7a = new 3r();
            }
            this.7a.8(n, 16);
            rArray[0] = this.7a;
        } else {
            rArray[0] = null;
        }
        if (this.3 == 0) {
            // empty if block
        }
    }

    void 3(byte[] byArray) throws 6R {
        String string = "Xing";
        byte[] byArray2 = new byte[4];
        int n = 0;
        n = this.7w == 1 ? (this.75 == 3 ? 17 : 32) : (this.75 == 3 ? 9 : 17);
        try {
            System.arraycopy(byArray, n, byArray2, 0, 4);
            if (string.equals(new String(byArray2))) {
                this.7m = true;
                this.1 = -1;
                this.7b = -1;
                this.7o = -1;
                this.9 = new byte[100];
                int n2 = 4;
                byte[] byArray3 = new byte[4];
                System.arraycopy(byArray, n + n2, byArray3, 0, byArray3.length);
                n2 += byArray3.length;
                if ((byArray3[3] & 1) != 0) {
                    System.arraycopy(byArray, n + n2, byArray2, 0, byArray2.length);
                    this.1 = byArray2[0] << 24 & 0xFF000000 | byArray2[1] << 16 & 0xFF0000 | byArray2[2] << 8 & 0xFF00 | byArray2[3] & 0xFF;
                    n2 += 4;
                }
                if ((byArray3[3] & 2) != 0) {
                    System.arraycopy(byArray, n + n2, byArray2, 0, byArray2.length);
                    this.7b = byArray2[0] << 24 & 0xFF000000 | byArray2[1] << 16 & 0xFF0000 | byArray2[2] << 8 & 0xFF00 | byArray2[3] & 0xFF;
                    n2 += 4;
                }
                if ((byArray3[3] & 4) != 0) {
                    System.arraycopy(byArray, n + n2, this.9, 0, this.9.length);
                    n2 += this.9.length;
                }
                if ((byArray3[3] & 8) != 0) {
                    System.arraycopy(byArray, n + n2, byArray2, 0, byArray2.length);
                    this.7o = byArray2[0] << 24 & 0xFF000000 | byArray2[1] << 16 & 0xFF0000 | byArray2[2] << 8 & 0xFF00 | byArray2[3] & 0xFF;
                    n2 += 4;
                }
            }
        }
        catch (ArrayIndexOutOfBoundsException arrayIndexOutOfBoundsException) {
            throw new 6R("XingVBRHeader Corrupted", (Throwable)arrayIndexOutOfBoundsException);
        }
        String string2 = "VBRI";
        n = 32;
        try {
            System.arraycopy(byArray, n, byArray2, 0, 4);
            if (string2.equals(new String(byArray2))) {
                this.7m = true;
                this.1 = -1;
                this.7b = -1;
                this.7o = -1;
                this.9 = new byte[100];
                int n3 = 10;
                System.arraycopy(byArray, n + n3, byArray2, 0, byArray2.length);
                this.7b = byArray2[0] << 24 & 0xFF000000 | byArray2[1] << 16 & 0xFF0000 | byArray2[2] << 8 & 0xFF00 | byArray2[3] & 0xFF;
                System.arraycopy(byArray, n + (n3 += 4), byArray2, 0, byArray2.length);
                this.1 = byArray2[0] << 24 & 0xFF000000 | byArray2[1] << 16 & 0xFF0000 | byArray2[2] << 8 & 0xFF00 | byArray2[3] & 0xFF;
                n3 += 4;
            }
        }
        catch (ArrayIndexOutOfBoundsException arrayIndexOutOfBoundsException) {
            throw new 6R("VBRIVBRHeader Corrupted", (Throwable)arrayIndexOutOfBoundsException);
        }
    }

    public int 9T() {
        return this.7w;
    }

    public int 9() {
        return this.7F;
    }

    public int 1() {
        return this.5;
    }

    public int 4() {
        return this.3;
    }

    public int 8() {
        return 7l[this.7w][this.3];
    }

    public int 6() {
        return this.75;
    }

    public boolean 6() {
        return this.7N == 0;
    }

    public boolean 2() {
        return this.8;
    }

    public boolean 4() {
        return this.7k;
    }

    public boolean 5() {
        return this.7m;
    }

    public int 9e() {
        return this.7o;
    }

    public byte[] 8() {
        return this.9;
    }

    public boolean 3() {
        return this.7e == this.7a.4();
    }

    public boolean 0() {
        return this.7j != 0;
    }

    public int 9I() {
        return this.76;
    }

    public int 2() {
        return this.2;
    }

    public int 3() {
        if (this.7F == 1) {
            this.4 = 12 * 7V[this.7w][0][this.5] / 7l[this.7w][this.3];
            if (this.7j != 0) {
                ++this.4;
            }
            this.4 <<= 2;
            this.76 = 0;
        } else {
            this.4 = 144 * 7V[this.7w][this.7F - 1][this.5] / 7l[this.7w][this.3];
            if (this.7w == 0 || this.7w == 2) {
                this.4 >>= 1;
            }
            if (this.7j != 0) {
                ++this.4;
            }
            this.76 = this.7F == 3 ? (this.7w == 1 ? this.4 - (this.75 == 3 ? 17 : 32) - (this.7N != 0 ? 0 : 2) - 4 : this.4 - (this.75 == 3 ? 9 : 17) - (this.7N != 0 ? 0 : 2) - 4) : 0;
        }
        this.4 -= 4;
        return this.4;
    }

    public int 5(int n) {
        if (this.7m) {
            return this.1;
        }
        if (this.4 + 4 - this.7j == 0) {
            return 0;
        }
        return n / (this.4 + 4 - this.7j);
    }

    public int 9(int n) {
        if (this.7m) {
            return this.1;
        }
        if (this.4 + 5 - this.7j == 0) {
            return 0;
        }
        return n / (this.4 + 5 - this.7j);
    }

    public float 1() {
        if (this.7m) {
            double d2 = this.7i[this.9()] / (double)this.8();
            if (this.7w == 0 || this.7w == 2) {
                d2 /= 2.0;
            }
            return (float)(d2 * 1000.0);
        }
        float[][] fArrayArray = new float[][]{{8.707483f, 8.0f, 12.0f}, {26.12245f, 24.0f, 36.0f}, {26.12245f, 24.0f, 36.0f}};
        return fArrayArray[this.7F - 1][this.3];
    }

    public float 6(int n) {
        return (float)this.5(n) * this.1();
    }

    public int 0() {
        return this.7t;
    }

    public String 7() {
        switch (this.7F) {
            case 1: {
                return "I";
            }
            case 2: {
                return "II";
            }
            case 3: {
                return "III";
            }
        }
        return null;
    }

    public String 2() {
        if (this.7m) {
            return Integer.toString(this.9x() / 1000) + " kb/s";
        }
        return 7A[this.7w][this.7F - 1][this.5];
    }

    public int 9x() {
        if (this.7m) {
            return (int)((float)(this.7b * 8) / (this.1() * (float)this.1)) * 1000;
        }
        return 7V[this.7w][this.7F - 1][this.5];
    }

    public int 9y() {
        return 7V[this.7w][this.7F - 1][this.5];
    }

    public String 8() {
        switch (this.3) {
            case 2: {
                if (this.7w == 1) {
                    return "32 kHz";
                }
                if (this.7w == 0) {
                    return "16 kHz";
                }
                return "8 kHz";
            }
            case 0: {
                if (this.7w == 1) {
                    return "44.1 kHz";
                }
                if (this.7w == 0) {
                    return "22.05 kHz";
                }
                return "11.025 kHz";
            }
            case 1: {
                if (this.7w == 1) {
                    return "48 kHz";
                }
                if (this.7w == 0) {
                    return "24 kHz";
                }
                return "12 kHz";
            }
        }
        return null;
    }

    public String 5() {
        switch (this.75) {
            case 0: {
                return "Stereo";
            }
            case 1: {
                return "Joint stereo";
            }
            case 2: {
                return "Dual channel";
            }
            case 3: {
                return "Single channel";
            }
        }
        return null;
    }

    public String 3() {
        switch (this.7w) {
            case 1: {
                return "MPEG-1";
            }
            case 0: {
                return "MPEG-2 LSF";
            }
            case 2: {
                return "MPEG-2.5 LSF";
            }
        }
        return null;
    }

    public int 7() {
        return this.6;
    }

    public int 5() {
        return this.0;
    }
}

