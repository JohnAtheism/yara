/*
 * Decompiled with CFR 0.152.
 */
/*
 * Illegal identifiers - consider using --renameillegalidents true
 * Duplicate member names - consider using --renamedupmembers true
 */
public class 7g
extends 7p {
    public static final int 2 = 2;
    private 3n 7;
    private 0I 0 = new 0I(this);
    private long 9 = 0L;
    private int 3 = 0;
    private static transient /* synthetic */ String HwRWHqbhLa = "LW+1JyYu6mHVMTAY5UwneZMFiBc3gyeJo7/AqXBycJU=";

    public 7g() {
        this.7 = new 3n(this);
        this.0.8 = 7g.2("data");
        this.0.5 = 0;
        this.3 = 0;
    }

    public int 9(String string, int n, short s, short s2) {
        byte[] byArray;
        if (string == null || s != 8 && s != 16 || s2 < 1 || s2 > 2) {
            return 4;
        }
        this.7.9.3(n, s, s2);
        int n2 = this.7(string, 1);
        if (n2 == 0 && (n2 = this.6(byArray = new byte[]{87, 65, 86, 69}, 4)) == 0) {
            n2 = this.6(this.7.0, 8);
            n2 = this.0(this.7.9.4, 2);
            n2 = this.0(this.7.9.7, 2);
            n2 = this.6(this.7.9.8, 4);
            n2 = this.6(this.7.9.6, 4);
            n2 = this.0(this.7.9.1, 2);
            n2 = this.0(this.7.9.0, 2);
            if (n2 == 0) {
                this.9 = this.7();
                n2 = this.6(this.0, 8);
            }
        }
        return n2;
    }

    public int 4(short[] sArray, int n) {
        int n2 = n * 2;
        this.0.5 += n2;
        return super.8(sArray, n2);
    }

    @Override
    public int 6() {
        int n = 0;
        if (this.8 == 1) {
            n = this.1(this.9, this.0, 8);
        }
        if (n == 0) {
            n = super.6();
        }
        return n;
    }

    public int 2() {
        return this.7.9.8;
    }

    public short 0() {
        return this.7.9.0;
    }

    public short 6() {
        return this.7.9.7;
    }

    public int 5() {
        return this.3;
    }

    public int 4(String string, 7g g) {
        return this.9(string, g.2(), g.0(), g.6());
    }

    @Override
    public long 7() {
        return super.7();
    }
}

