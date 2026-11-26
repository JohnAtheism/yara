/*
 * Decompiled with CFR 0.152.
 */
/*
 * Illegal identifiers - consider using --renameillegalidents true
 * Duplicate member names - consider using --renamedupmembers true
 */
public abstract class 2u
implements 1I {
    private boolean 8 = false;
    private 3i 6 = null;

    @Override
    public synchronized void 1(3i i) throws 6w {
        if (!this.4()) {
            this.6 = i;
            this.7();
            this.9(true);
        }
    }

    protected void 7() throws 6w {
    }

    protected void 9(boolean bl) {
        this.8 = bl;
    }

    @Override
    public synchronized boolean 4() {
        return this.8;
    }

    @Override
    public synchronized void 4() {
        if (this.4()) {
            this.3();
            this.9(false);
            this.6 = null;
        }
    }

    protected void 3() {
    }

    @Override
    public void 9(short[] sArray, int n, int n2) throws 6w {
        if (this.4()) {
            this.3(sArray, n, n2);
        }
    }

    protected void 3(short[] sArray, int n, int n2) throws 6w {
    }

    @Override
    public void 2() {
        if (this.4()) {
            this.5();
        }
    }

    protected void 5() {
    }

    protected 3i 4() {
        return this.6;
    }
}

