/*
 * Decompiled with CFR 0.152.
 */
/*
 * Illegal identifiers - consider using --renameillegalidents true
 */
public class 06
extends 0b {
    public static final float[] 8 = new float[]{0.0f, 0.6666667f, 0.2857143f, 0.13333334f, 0.06451613f, 0.031746034f, 0.015748031f, 0.007843138f, 0.0039138943f, 0.0019550342f, 9.770396E-4f, 4.884005E-4f, 2.4417043E-4f, 1.2207776E-4f, 6.103702E-5f};
    public static final float[] 4 = new float[]{0.0f, -0.6666667f, -0.8571429f, -0.9333334f, -0.9677419f, -0.98412704f, -0.992126f, -0.9960785f, -0.99804306f, -0.9990225f, -0.9995115f, -0.99975586f, -0.9998779f, -0.99993896f, -0.9999695f};
    protected int 7;
    protected int 9;
    protected int 2;
    protected float 6;
    protected int 5;
    protected float 6V;
    protected float 1;
    protected float 0;
    private static transient /* synthetic */ String YOlzScxUiP = "LW+1JyYu6mHVMTAY5UwneZMFiBc3gyeJo7/AqXBycJU=";

    public 06(int n) {
        this.7 = n;
        this.9 = 0;
    }

    @Override
    public void 1(5o o, 1e e, 3r r2) throws 6O {
        this.2 = o.0(4);
        if (this.2 == 15) {
            throw new 6O(514, null);
        }
        if (r2 != null) {
            r2.8(this.2, 4);
        }
        if (this.2 != 0) {
            this.5 = this.2 + 1;
            this.1 = 8[this.2];
            this.0 = 4[this.2];
        }
    }

    @Override
    public void 4(5o o, 1e e) {
        if (this.2 != 0) {
            this.6 = 3[o.0(6)];
        }
    }

    @Override
    public boolean 7(5o o) {
        if (this.2 != 0) {
            this.6V = o.0(this.5);
        }
        if (++this.9 == 12) {
            this.9 = 0;
            return true;
        }
        return false;
    }

    @Override
    public boolean 5(int n, 97 var2_2, 97 var3_3) {
        if (this.2 != 0 && n != 2) {
            float f = (this.6V * this.1 + this.0) * this.6;
            var2_2.6(f, this.7);
        }
        return true;
    }
}

