/*
 * Decompiled with CFR 0.152.
 */
/*
 * Illegal identifiers - consider using --renameillegalidents true
 */
public class 0u
extends 03 {
    protected int 0;
    protected float 1;
    protected float 8;
    protected float 4;
    private static transient /* synthetic */ String CWHYQRwaCT = "LW+1JyYu6mHVMTAY5UwneZMFiBc3gyeJo7/AqXBycJU=";

    public 0u(int n) {
        super(n);
    }

    @Override
    public void 1(5o o, 1e e, 3r r2) {
        super.1(o, e, r2);
    }

    @Override
    public void 6(5o o, 3r r2) {
        if (this.8g != 0) {
            this.7 = o.0(2);
            this.0 = o.0(2);
            if (r2 != null) {
                r2.8(this.7, 2);
                r2.8(this.0, 2);
            }
        }
    }

    @Override
    public void 4(5o o, 1e e) {
        if (this.8g != 0) {
            super.4(o, e);
            switch (this.0) {
                case 0: {
                    this.1 = 3[o.0(6)];
                    this.8 = 3[o.0(6)];
                    this.4 = 3[o.0(6)];
                    break;
                }
                case 1: {
                    this.1 = this.8 = 3[o.0(6)];
                    this.4 = 3[o.0(6)];
                    break;
                }
                case 2: {
                    this.8 = this.4 = 3[o.0(6)];
                    this.1 = this.4;
                    break;
                }
                case 3: {
                    this.1 = 3[o.0(6)];
                    this.8 = this.4 = 3[o.0(6)];
                }
            }
        }
    }

    @Override
    public boolean 7(5o o) {
        return super.7(o);
    }

    @Override
    public boolean 5(int n, 97 var2_2, 97 var3_3) {
        if (this.8g != 0) {
            float f = this.8j[this.8q];
            if (this.8d[0] == null) {
                f = (f + this.9[0]) * this.2[0];
            }
            if (n == 0) {
                float f2 = f;
                if (this.6 <= 4) {
                    f *= this.8E;
                    f2 *= this.1;
                } else if (this.6 <= 8) {
                    f *= this.8a;
                    f2 *= this.8;
                } else {
                    f *= this.8m;
                    f2 *= this.4;
                }
                var2_2.6(f, this.8c);
                var3_3.6(f2, this.8c);
            } else if (n == 1) {
                f = this.6 <= 4 ? (f *= this.8E) : (this.6 <= 8 ? (f *= this.8a) : (f *= this.8m));
                var2_2.6(f, this.8c);
            } else {
                f = this.6 <= 4 ? (f *= this.1) : (this.6 <= 8 ? (f *= this.8) : (f *= this.4));
                var2_2.6(f, this.8c);
            }
        }
        return ++this.8q == 3;
    }
}

