/*
 * Decompiled with CFR 0.152.
 */
/*
 * Illegal identifiers - consider using --renameillegalidents true
 */
public class 0c
extends 06 {
    protected int 9;
    protected float 01;
    protected int 0V;
    protected float 6V;
    protected float 0e;
    protected float 0x;
    private static transient /* synthetic */ String zsoYgEMIfF = "LW+1JyYu6mHVMTAY5UwneZMFiBc3gyeJo7/AqXBycJU=";

    public 0c(int n) {
        super(n);
    }

    @Override
    public void 1(5o o, 1e e, 3r r2) throws 6O {
        this.2 = o.0(4);
        this.9 = o.0(4);
        if (r2 != null) {
            r2.8(this.2, 4);
            r2.8(this.9, 4);
        }
        if (this.2 != 0) {
            this.5 = this.2 + 1;
            this.1 = 8[this.2];
            this.0 = 4[this.2];
        }
        if (this.9 != 0) {
            this.0V = this.9 + 1;
            this.0e = 8[this.9];
            this.0x = 4[this.9];
        }
    }

    @Override
    public void 4(5o o, 1e e) {
        if (this.2 != 0) {
            this.6 = 3[o.0(6)];
        }
        if (this.9 != 0) {
            this.01 = 3[o.0(6)];
        }
    }

    @Override
    public boolean 7(5o o) {
        boolean bl = super.7(o);
        if (this.9 != 0) {
            this.6V = o.0(this.0V);
        }
        return bl;
    }

    @Override
    public boolean 5(int n, 97 var2_2, 97 var3_3) {
        super.5(n, var2_2, var3_3);
        if (this.9 != 0 && n != 1) {
            float f = (this.6V * this.0e + this.0x) * this.01;
            if (n == 0) {
                var3_3.6(f, this.7);
            } else {
                var2_2.6(f, this.7);
            }
        }
        return true;
    }
}

