/*
 * Decompiled with CFR 0.152.
 */
/*
 * Illegal identifiers - consider using --renameillegalidents true
 */
public class 7K {
    public static final float 8 = Float.NEGATIVE_INFINITY;
    public static final 7K 0 = new 7K();
    private static final int 4 = 32;
    private final float[] 9 = new float[32];
    private static transient /* synthetic */ String ykUcOfKFFD = "LW+1JyYu6mHVMTAY5UwneZMFiBc3gyeJo7/AqXBycJU=";

    public 7K() {
    }

    public 7K(float[] fArray) {
        this.7(fArray);
    }

    public 7K(99 var1_1) {
        this.0(var1_1);
    }

    public void 7(float[] fArray) {
        this.6();
        int n = fArray.length > 32 ? 32 : fArray.length;
        for (int i = 0; i < n; ++i) {
            this.9[i] = this.6(fArray[i]);
        }
    }

    public void 0(99 var1_1) {
        this.6();
        int n = 32;
        for (int i = 0; i < n; ++i) {
            this.9[i] = this.6(var1_1.3(i));
        }
    }

    public void 7(7K k) {
        if (k != this) {
            this.7(k.9);
        }
    }

    public void 6() {
        for (int i = 0; i < 32; ++i) {
            this.9[i] = 0.0f;
        }
    }

    public int 7() {
        return this.9.length;
    }

    public float 1(int n, float f) {
        float f2 = 0.0f;
        if (n >= 0 && n < 32) {
            f2 = this.9[n];
            this.9[n] = this.6(f);
        }
        return f2;
    }

    public float 6(int n) {
        float f = 0.0f;
        if (n >= 0 && n < 32) {
            f = this.9[n];
        }
        return f;
    }

    private float 6(float f) {
        if (f == Float.NEGATIVE_INFINITY) {
            return f;
        }
        if (f > 1.0f) {
            return 1.0f;
        }
        if (f < -1.0f) {
            return -1.0f;
        }
        return f;
    }

    float[] 3() {
        float[] fArray = new float[32];
        int n = 32;
        for (int i = 0; i < n; ++i) {
            fArray[i] = this.7(this.9[i]);
        }
        return fArray;
    }

    float 7(float f) {
        if (f == Float.NEGATIVE_INFINITY) {
            return 0.0f;
        }
        float f2 = (float)Math.pow(2.0, f);
        return f2;
    }
}

