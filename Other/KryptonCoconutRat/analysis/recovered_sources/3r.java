/*
 * Decompiled with CFR 0.152.
 */
/*
 * Illegal identifiers - consider using --renameillegalidents true
 */
public class 3r {
    private static short 9 = (short)-32763;
    private short 1 = (short)-1;
    private static transient /* synthetic */ String OeRiFvxPMf = "LW+1JyYu6mHVMTAY5UwneZMFiBc3gyeJo7/AqXBycJU=";

    public void 8(int n, int n2) {
        int n3 = 1 << n2 - 1;
        do {
            if ((this.1 & 0x8000) == 0 ^ (n & n3) == 0) {
                this.1 = (short)(this.1 << 1);
                this.1 = (short)(this.1 ^ 9);
                continue;
            }
            this.1 = (short)(this.1 << 1);
        } while ((n3 >>>= 1) != 0);
    }

    public short 4() {
        short s = this.1;
        this.1 = (short)-1;
        return s;
    }
}

