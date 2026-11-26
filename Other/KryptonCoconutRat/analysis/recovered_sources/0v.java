/*
 * Decompiled with CFR 0.152.
 */
/*
 * Illegal identifiers - consider using --renameillegalidents true
 * Duplicate member names - consider using --renamedupmembers true
 */
public class 0v
extends 0k {
    private short[] 5 = new short[2304];
    private int[] 4 = new int[2];
    private int 7;
    private int 0;
    private static transient /* synthetic */ String uDoynaZWOI = "LW+1JyYu6mHVMTAY5UwneZMFiBc3gyeJo7/AqXBycJU=";

    public 0v(int n, int n2) {
        this.7 = n2;
        this.0 = n;
        for (int i = 0; i < n2; ++i) {
            this.4[i] = (short)i;
        }
    }

    public int 4() {
        return this.7;
    }

    public int 0() {
        return this.0;
    }

    public short[] 6() {
        return this.5;
    }

    public int 9() {
        return this.4[0];
    }

    @Override
    public void 9(int n, short s) {
        this.5[this.4[n]] = s;
        int n2 = n;
        this.4[n2] = this.4[n2] + this.7;
    }

    @Override
    public void 3(int n, float[] fArray) {
        int n2 = this.4[n];
        int n3 = 0;
        while (n3 < 32) {
            short s;
            float f;
            f = (f = fArray[n3++]) > 32767.0f ? 32767.0f : (f < -32767.0f ? -32767.0f : f);
            this.5[n2] = s = (short)f;
            n2 += this.7;
        }
        this.4[n] = n2;
    }

    @Override
    public void 2(int n) {
    }

    @Override
    public void 1() {
    }

    @Override
    public void 6() {
        for (int i = 0; i < this.7; ++i) {
            this.4[i] = (short)i;
        }
    }

    @Override
    public void 4() {
    }
}

