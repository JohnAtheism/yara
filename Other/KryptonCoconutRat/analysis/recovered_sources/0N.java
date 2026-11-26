/*
 * Decompiled with CFR 0.152.
 */
/*
 * Illegal identifiers - consider using --renameillegalidents true
 */
public class 0N
extends 03 {
    protected int 8;
    protected int 4;
    protected float 8a;
    protected float 8E;
    protected float 8m;
    protected int[] 8N = new int[]{0};
    protected float[] 9 = new float[]{0.0f};
    protected float[] 8j;
    protected float[] 8D = new float[]{0.0f};
    protected float[] 2 = new float[]{0.0f};
    private static transient /* synthetic */ String MhhgfQVLfh = "LW+1JyYu6mHVMTAY5UwneZMFiBc3gyeJo7/AqXBycJU=";

    public 0N(int n) {
        super(n);
        this.8j = new float[3];
    }

    @Override
    public void 1(5o o, 1e e, 3r r2) {
        int n = this.0(e);
        this.8g = o.0(n);
        this.8 = o.0(n);
        if (r2 != null) {
            r2.8(this.8g, n);
            r2.8(this.8, n);
        }
    }

    @Override
    public void 6(5o o, 3r r2) {
        if (this.8g != 0) {
            this.7 = o.0(2);
            if (r2 != null) {
                r2.8(this.7, 2);
            }
        }
        if (this.8 != 0) {
            this.4 = o.0(2);
            if (r2 != null) {
                r2.8(this.4, 2);
            }
        }
    }

    @Override
    public void 4(5o o, 1e e) {
        super.4(o, e);
        if (this.8 != 0) {
            switch (this.4) {
                case 0: {
                    this.8a = 3[o.0(6)];
                    this.8E = 3[o.0(6)];
                    this.8m = 3[o.0(6)];
                    break;
                }
                case 1: {
                    this.8a = this.8E = 3[o.0(6)];
                    this.8m = 3[o.0(6)];
                    break;
                }
                case 2: {
                    this.8E = this.8m = 3[o.0(6)];
                    this.8a = this.8m;
                    break;
                }
                case 3: {
                    this.8a = 3[o.0(6)];
                    this.8E = this.8m = 3[o.0(6)];
                }
            }
            this.3(e, this.8, 1, this.9, this.8N, this.8D, this.2);
        }
    }

    @Override
    public boolean 7(5o o) {
        boolean bl = super.7(o);
        if (this.8 != 0) {
            if (this.8d[1] != null) {
                int n = o.0(this.8N[0]);
                n += n << 1;
                float[] fArray = this.8j;
                float[] fArray2 = this.8d[1];
                int n2 = 0;
                int n3 = n;
                fArray[n2] = fArray2[n3];
                fArray[++n2] = fArray2[++n3];
                fArray[++n2] = fArray2[++n3];
            } else {
                this.8j[0] = (float)((double)((float)o.0(this.8N[0]) * this.9[0]) - 1.0);
                this.8j[1] = (float)((double)((float)o.0(this.8N[0]) * this.9[0]) - 1.0);
                this.8j[2] = (float)((double)((float)o.0(this.8N[0]) * this.9[0]) - 1.0);
            }
        }
        return bl;
    }

    @Override
    public boolean 5(int n, 97 var2_2, 97 var3_3) {
        boolean bl = super.5(n, var2_2, var3_3);
        if (this.8 != 0 && n != 1) {
            float f = this.8j[this.8q - 1];
            if (this.8d[1] == null) {
                f = (f + this.2[0]) * this.8D[0];
            }
            f = this.6 <= 4 ? (f *= this.8a) : (this.6 <= 8 ? (f *= this.8E) : (f *= this.8m));
            if (n == 0) {
                var3_3.6(f, this.8c);
            } else {
                var2_2.6(f, this.8c);
            }
        }
        return bl;
    }
}

