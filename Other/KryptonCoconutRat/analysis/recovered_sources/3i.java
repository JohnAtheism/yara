/*
 * Decompiled with CFR 0.152.
 */
/*
 * Illegal identifiers - consider using --renameillegalidents true
 * Duplicate member names - consider using --renamedupmembers true
 */
public class 3i
implements 77 {
    private static final 9P 1 = new 9P();
    private 0k 7;
    private 97 5;
    private 97 6;
    private 75 2;
    private 6U 0;
    private 6t 2q;
    private int 4;
    private int 8;
    private 7K 9 = new 7K();
    private 9P 20;
    private boolean 3;
    private static transient /* synthetic */ String vLbfbLaxtF = "LW+1JyYu6mHVMTAY5UwneZMFiBc3gyeJo7/AqXBycJU=";

    public 3i() {
        this(null);
    }

    public 3i(9P p) {
        if (p == null) {
            p = 1;
        }
        this.20 = p;
        7K k = this.20.5();
        if (k != null) {
            this.9.7(k);
        }
    }

    public static 9P 2() {
        return (9P)1.clone();
    }

    public void 5(7K k) {
        if (k == null) {
            k = 7K.0;
        }
        this.9.7(k);
        float[] fArray = this.9.3();
        if (this.5 != null) {
            this.5.0(fArray);
        }
        if (this.6 != null) {
            this.6.0(fArray);
        }
    }

    public 0k 4(1e e, 5o o) throws 6O {
        if (!this.3) {
            this.3(e);
        }
        int n = e.9();
        this.7.6();
        9M m = this.0(e, o, n);
        m.5();
        this.7.2(1);
        return this.7;
    }

    public void 8(0k k) {
        this.7 = k;
    }

    public int 5() {
        return this.4;
    }

    public int 3() {
        return this.8;
    }

    public int 2() {
        return 2304;
    }

    protected 6O 4(int n) {
        return new 6O(n, null);
    }

    protected 6O 4(int n, Throwable throwable) {
        return new 6O(n, throwable);
    }

    protected 9M 0(1e e, 5o o, int n) throws 6O {
        9M m = null;
        switch (n) {
            case 3: {
                if (this.2 == null) {
                    this.2 = new 75(o, e, this.5, this.6, this.7, 0);
                }
                m = this.2;
                break;
            }
            case 2: {
                if (this.0 == null) {
                    this.0 = new 6U();
                    this.0.5(o, e, this.5, this.6, this.7, 0);
                }
                m = this.0;
                break;
            }
            case 1: {
                if (this.2q == null) {
                    this.2q = new 6t();
                    this.2q.5(o, e, this.5, this.6, this.7, 0);
                }
                m = this.2q;
            }
        }
        if (m == null) {
            throw this.4(513, null);
        }
        return m;
    }

    private void 3(1e e) throws 6O {
        int n;
        float f = 32700.0f;
        int n2 = e.6();
        int n3 = e.9();
        int n4 = n = n2 == 3 ? 1 : 2;
        if (this.7 == null) {
            this.7 = new 0v(e.8(), n);
        }
        float[] fArray = this.9.3();
        this.5 = new 97(0, f, fArray);
        if (n == 2) {
            this.6 = new 97(1, f, fArray);
        }
        this.8 = n;
        this.4 = e.8();
        this.3 = true;
    }
}

