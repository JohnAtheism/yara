/*
 * Decompiled with CFR 0.152.
 */
/*
 * Illegal identifiers - consider using --renameillegalidents true
 */
public class 0S
extends 06 {
    protected float 8;
    private static transient /* synthetic */ String tkTEvvmzTO = "LW+1JyYu6mHVMTAY5UwneZMFiBc3gyeJo7/AqXBycJU=";

    public 0S(int n) {
        super(n);
    }

    @Override
    public void 1(5o o, 1e e, 3r r2) throws 6O {
        super.1(o, e, r2);
    }

    @Override
    public void 4(5o o, 1e e) {
        if (this.2 != 0) {
            this.6 = 3[o.0(6)];
            this.8 = 3[o.0(6)];
        }
    }

    @Override
    public boolean 7(5o o) {
        return super.7(o);
    }

    @Override
    public boolean 5(int n, 97 var2_2, 97 var3_3) {
        if (this.2 != 0) {
            this.6V = this.6V * this.1 + this.0;
            if (n == 0) {
                float f = this.6V * this.6;
                float f2 = this.6V * this.8;
                var2_2.6(f, this.7);
                var3_3.6(f2, this.7);
            } else if (n == 1) {
                float f = this.6V * this.6;
                var2_2.6(f, this.7);
            } else {
                float f = this.6V * this.8;
                var2_2.6(f, this.7);
            }
        }
        return true;
    }
}

