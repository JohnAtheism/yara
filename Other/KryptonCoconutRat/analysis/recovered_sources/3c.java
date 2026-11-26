/*
 * Decompiled with CFR 0.152.
 */
/*
 * Illegal identifiers - consider using --renameillegalidents true
 */
public class 3c {
    private static final int 9 = 32768;
    private static final int 1 = Short.MAX_VALUE;
    private int 5 = 0;
    private int 4 = 0;
    private int 2 = 0;
    private final int[] 3 = new int[32768];
    private int 6;
    private static transient /* synthetic */ String maakvmcOek = "LW+1JyYu6mHVMTAY5UwneZMFiBc3gyeJo7/AqXBycJU=";

    3c() {
    }

    public int 4() {
        return this.4;
    }

    public int 4(int n) {
        this.4 += n;
        int n2 = 0;
        int n3 = this.2;
        if (n3 + n < 32768) {
            while (n-- > 0) {
                n2 <<= 1;
                n2 |= this.3[n3++] != 0 ? 1 : 0;
            }
        } else {
            while (n-- > 0) {
                n2 <<= 1;
                n2 |= this.3[n3] != 0 ? 1 : 0;
                n3 = n3 + 1 & Short.MAX_VALUE;
            }
        }
        this.2 = n3;
        return n2;
    }

    public int 5() {
        ++this.4;
        int n = this.3[this.2];
        this.2 = this.2 + 1 & Short.MAX_VALUE;
        return n;
    }

    public void 6(int n) {
        int n2 = this.5;
        this.3[n2++] = n & 0x80;
        this.3[n2++] = n & 0x40;
        this.3[n2++] = n & 0x20;
        this.3[n2++] = n & 0x10;
        this.3[n2++] = n & 8;
        this.3[n2++] = n & 4;
        this.3[n2++] = n & 2;
        this.3[n2++] = n & 1;
        this.5 = n2 == 32768 ? 0 : n2;
    }

    public void 0(int n) {
        this.4 -= n;
        this.2 -= n;
        if (this.2 < 0) {
            this.2 += 32768;
        }
    }

    public void 1(int n) {
        int n2 = n << 3;
        this.4 -= n2;
        this.2 -= n2;
        if (this.2 < 0) {
            this.2 += 32768;
        }
    }
}

