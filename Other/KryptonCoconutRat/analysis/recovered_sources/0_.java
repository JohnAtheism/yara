/*
 * Decompiled with CFR 0.152.
 */
/*
 * Illegal identifiers - consider using --renameillegalidents true
 */
public class 0_
extends 0k {
    private short[] 4;
    private short[] 5;
    private int 3;
    private 7g 1;
    short[] 8 = new short[2];
    private static transient /* synthetic */ String DlGYGYuLNo = "LW+1JyYu6mHVMTAY5UwneZMFiBc3gyeJo7/AqXBycJU=";

    public 0_(int n, int n2, String string) {
        int n3;
        if (string == null) {
            throw new NullPointerException("FileName");
        }
        this.4 = new short[2304];
        this.5 = new short[2];
        this.3 = n;
        for (n3 = 0; n3 < n; ++n3) {
            this.5[n3] = (short)n3;
        }
        this.1 = new 7g();
        n3 = this.1.9(string, n2, (short)16, (short)this.3);
    }

    @Override
    public void 9(int n, short s) {
        this.4[this.5[n]] = s;
        int n2 = n;
        this.5[n2] = (short)(this.5[n2] + this.3);
    }

    @Override
    public void 2(int n) {
        boolean bl = false;
        int n2 = 0;
        n2 = this.1.4(this.4, this.5[0]);
        for (int i = 0; i < this.3; ++i) {
            this.5[i] = (short)i;
        }
    }

    @Override
    public void 1() {
        this.1.6();
    }

    @Override
    public void 6() {
    }

    @Override
    public void 4() {
    }
}

