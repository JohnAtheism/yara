/*
 * Decompiled with CFR 0.152.
 */
import java.io.InputStream;

/*
 * Illegal identifiers - consider using --renameillegalidents true
 * Duplicate member names - consider using --renamedupmembers true
 */
public class 9 {
    private int 4 = 0;
    private 5o 7;
    private 3i 6;
    private 1I 8;
    private boolean 5 = false;
    private boolean 2 = false;
    private int 0 = 0;
    private static transient /* synthetic */ String fKbflpqWyk = "LW+1JyYu6mHVMTAY5UwneZMFiBc3gyeJo7/AqXBycJU=";

    public 9(InputStream inputStream) throws 6w {
        this(inputStream, null);
    }

    public 9(InputStream inputStream, 1I i) throws 6w {
        this.7 = new 5o(inputStream);
        this.6 = new 3i();
        if (i != null) {
            this.8 = i;
        } else {
            9L l = 9L.0();
            this.8 = l.8();
        }
        this.8.1(this.6);
    }

    public void 3() throws 6w {
        this.6(Integer.MAX_VALUE);
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    public boolean 6(int n) throws 6w {
        1I i;
        boolean bl = true;
        while (n-- > 0 && bl) {
            bl = this.5();
        }
        if (!bl && (i = this.8) != null) {
            i.2();
            9 var4_4 = this;
            synchronized (var4_4) {
                this.2 = !this.5;
                this.0();
            }
        }
        return bl;
    }

    public synchronized void 0() {
        1I i = this.8;
        if (i != null) {
            this.5 = true;
            this.8 = null;
            i.4();
            this.0 = i.6();
            try {
                this.7.8();
            }
            catch (6R r2) {
                // empty catch block
            }
        }
    }

    public synchronized boolean 6() {
        return this.2;
    }

    public int 0() {
        int n = this.0;
        1I i = this.8;
        if (i != null) {
            n = i.6();
        }
        return n;
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    protected boolean 5() throws 6w {
        try {
            1I i = this.8;
            if (i == null) {
                return false;
            }
            1e e = this.7.3();
            if (e == null) {
                return false;
            }
            0v v = (0v)this.6.4(e, this.7);
            9 var4_5 = this;
            synchronized (var4_5) {
                i = this.8;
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
}

