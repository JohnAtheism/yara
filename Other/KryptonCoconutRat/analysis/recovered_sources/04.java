/*
 * Decompiled with CFR 0.152.
 */
import java.io.InputStream;

/*
 * Illegal identifiers - consider using --renameillegalidents true
 * Duplicate member names - consider using --renamedupmembers true
 */
public class 04 {
    private 5o 7;
    private 3i 1;
    private 1I 0;
    private boolean 6 = false;
    private boolean 8 = false;
    private int 3 = 0;
    private 2M 4;
    private static transient /* synthetic */ String RlWfgqUcPm = "LW+1JyYu6mHVMTAY5UwneZMFiBc3gyeJo7/AqXBycJU=";

    public 04(InputStream inputStream) throws 6w {
        this(inputStream, null);
    }

    public 04(InputStream inputStream, 1I i) throws 6w {
        this.7 = new 5o(inputStream);
        this.0 = i != null ? i : 9L.0().8();
        this.1 = new 3i();
        this.0.1(this.1);
    }

    public void 3() throws 6w {
        this.7(Integer.MAX_VALUE);
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    public boolean 7(int n) throws 6w {
        boolean bl = true;
        if (this.4 != null) {
            this.4.7(this.3(0O.2));
        }
        while (n-- > 0 && bl) {
            bl = this.1();
        }
        1I i = this.0;
        if (i != null) {
            i.2();
            04 var4_4 = this;
            synchronized (var4_4) {
                this.8 = !this.6;
                this.1();
            }
            if (this.4 != null) {
                this.4.0(this.7(i, 0O.1));
            }
        }
        return bl;
    }

    public synchronized void 1() {
        1I i = this.0;
        if (i != null) {
            this.6 = true;
            this.0 = null;
            i.4();
            this.3 = i.6();
            try {
                this.7.8();
            }
            catch (6R r2) {
                // empty catch block
            }
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    protected boolean 1() throws 6w {
        try {
            1I i = this.0;
            if (i == null) {
                return false;
            }
            1e e = this.7.3();
            if (e == null) {
                return false;
            }
            0v v = (0v)this.1.4(e, this.7);
            04 var4_5 = this;
            synchronized (var4_5) {
                i = this.0;
                if (i != null) {
                    i.9(v.6(), 0, v.9());
                }
            }
            this.7.5();
        }
        catch (RuntimeException runtimeException) {
            throw new 6w("Exception decoding audio frame", runtimeException);
        }
        return true;
    }

    protected boolean 3() throws 6w {
        1e e = this.7.3();
        if (e == null) {
            return false;
        }
        this.7.5();
        return true;
    }

    public boolean 1(int n, int n2) throws 6w {
        boolean bl = true;
        int n3 = n;
        while (n3-- > 0 && bl) {
            bl = this.3();
        }
        return this.7(n2 - n);
    }

    private 0O 3(int n) {
        return this.7(this.0, n);
    }

    private 0O 7(1I i, int n) {
        return new 0O(this, n, i.6());
    }

    public void 7(2M m) {
        this.4 = m;
    }

    public 2M 0() {
        return this.4;
    }

    public void 2() {
        this.4.0(this.3(0O.1));
        this.1();
    }
}

