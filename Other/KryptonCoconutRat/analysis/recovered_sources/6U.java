/*
 * Decompiled with CFR 0.152.
 */
/*
 * Illegal identifiers - consider using --renameillegalidents true
 */
public class 6U
extends 6t
implements 9M {
    private static transient /* synthetic */ String hHNCzQumxu = "LW+1JyYu6mHVMTAY5UwneZMFiBc3gyeJo7/AqXBycJU=";

    @Override
    protected void 9() {
        if (this.3 == 3) {
            for (int i = 0; i < this.0; ++i) {
                this.6[i] = new 03(i);
            }
        } else if (this.3 == 1) {
            int n;
            for (n = 0; n < this.8.5(); ++n) {
                this.6[n] = new 0N(n);
            }
            while (n < this.0) {
                this.6[n] = new 0u(n);
                ++n;
            }
        } else {
            for (int i = 0; i < this.0; ++i) {
                this.6[i] = new 0N(i);
            }
        }
    }

    @Override
    protected void 6() {
        for (int i = 0; i < this.0; ++i) {
            ((03)this.6[i]).6(this.7, this.4);
        }
    }
}

