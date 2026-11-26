/*
 * Decompiled with CFR 0.152.
 */
/*
 * Illegal identifiers - consider using --renameillegalidents true
 */
public abstract class 0k {
    public static final int 7 = 2304;
    public static final int 6 = 2;

    public abstract void 9(int var1, short var2);

    public void 3(int n, float[] fArray) {
        int n2 = 0;
        while (n2 < 32) {
            short s = this.6(fArray[n2++]);
            this.9(n, s);
        }
    }

    private final short 6(float f) {
        return (short)(f > 32767.0f ? Short.MAX_VALUE : (short)(f < -32768.0f ? Short.MIN_VALUE : (short)f));
    }

    public abstract void 2(int var1);

    public abstract void 1();

    public abstract void 6();

    public abstract void 4();
}

