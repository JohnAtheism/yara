/*
 * Decompiled with CFR 0.152.
 */
/*
 * Illegal identifiers - consider using --renameillegalidents true
 */
public class 6t
implements 9M {
    protected 5o 7;
    protected 1e 8;
    protected 97 2;
    protected 97 9;
    protected 0k 1;
    protected int 5;
    protected int 3;
    protected int 0;
    protected 0b[] 6;
    protected 3r 4 = new 3r();
    private static transient /* synthetic */ String MjdoMOthYm = "LW+1JyYu6mHVMTAY5UwneZMFiBc3gyeJo7/AqXBycJU=";

    public void 5(5o o, 1e e, 97 var3_3, 97 var4_4, 0k k, int n) {
        this.7 = o;
        this.8 = e;
        this.2 = var3_3;
        this.9 = var4_4;
        this.1 = k;
        this.5 = n;
    }

    @Override
    public void 5() throws 6O {
        this.0 = this.8.7();
        this.6 = new 0b[32];
        this.3 = this.8.6();
        this.9();
        this.0();
        this.6();
        if (this.4 != null || this.8.3()) {
            this.1();
            this.2();
        }
    }

    protected void 9() {
        if (this.3 == 3) {
            for (int i = 0; i < this.0; ++i) {
                this.6[i] = new 06(i);
            }
        } else if (this.3 == 1) {
            int n;
            for (n = 0; n < this.8.5(); ++n) {
                this.6[n] = new 0c(n);
            }
            while (n < this.0) {
                this.6[n] = new 0S(n);
                ++n;
            }
        } else {
            for (int i = 0; i < this.0; ++i) {
                this.6[i] = new 0c(i);
            }
        }
    }

    protected void 0() throws 6O {
        for (int i = 0; i < this.0; ++i) {
            this.6[i].1(this.7, this.8, this.4);
        }
    }

    protected void 6() {
    }

    protected void 1() {
        for (int i = 0; i < this.0; ++i) {
            this.6[i].4(this.7, this.8);
        }
    }

    protected void 2() {
        boolean bl = false;
        boolean bl2 = false;
        int n = this.8.6();
        do {
            int n2;
            for (n2 = 0; n2 < this.0; ++n2) {
                bl = this.6[n2].7(this.7);
            }
            do {
                for (n2 = 0; n2 < this.0; ++n2) {
                    bl2 = this.6[n2].5(this.5, this.2, this.9);
                }
                this.2.6z(this.1);
                if (this.5 != 0 || n == 3) continue;
                this.9.6z(this.1);
            } while (!bl2);
        } while (!bl);
    }
}

