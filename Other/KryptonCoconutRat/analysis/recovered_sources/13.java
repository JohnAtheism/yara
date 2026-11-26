/*
 * Decompiled with CFR 0.152.
 */
/*
 * Illegal identifiers - consider using --renameillegalidents true
 */
public class 13 {
    public static final int 8 = 0;
    public static final int 3 = 1;
    public static final int 9 = 2;
    public static final int 0 = 3;
    public static final 13 1 = new 13(1);
    public static final 13 6 = new 13(2);
    public static final 13 5 = new 13(0);
    public static final 13 7 = new 13(3);
    private int 4;
    private static transient /* synthetic */ String jLgKrBnOGP = "LW+1JyYu6mHVMTAY5UwneZMFiBc3gyeJo7/AqXBycJU=";

    public static 13 6(int n) {
        switch (n) {
            case 1: {
                return 1;
            }
            case 2: {
                return 6;
            }
            case 0: {
                return 5;
            }
            case 3: {
                return 7;
            }
        }
        throw new IllegalArgumentException("Invalid channel code: " + n);
    }

    private 13(int n) {
        this.4 = n;
        if (n < 0 || n > 3) {
            throw new IllegalArgumentException("channels");
        }
    }

    public int 4() {
        return this.4;
    }

    public int 1() {
        int n = this.4 == 0 ? 2 : 1;
        return n;
    }

    public boolean equals(Object object) {
        boolean bl = false;
        if (object instanceof 13) {
            13 var3_3 = (13)object;
            bl = var3_3.4 == this.4;
        }
        return bl;
    }

    public int hashCode() {
        return this.4;
    }
}

