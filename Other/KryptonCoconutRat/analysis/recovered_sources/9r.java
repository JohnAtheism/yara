/*
 * Decompiled with CFR 0.152.
 */
/*
 * Illegal identifiers - consider using --renameillegalidents true
 */
public class 9r
extends 9G {
    private boolean 3 = false;
    private static final String 7 = "2N";
    private static transient /* synthetic */ String MtAzxeNRox = "LW+1JyYu6mHVMTAY5UwneZMFiBc3gyeJo7/AqXBycJU=";

    @Override
    public synchronized 1I 8() throws 6w {
        if (!this.3) {
            this.0();
            this.3 = true;
        }
        try {
            return this.4();
        }
        catch (Exception exception) {
            throw new 6w("unable to create JavaSound device: " + exception);
        }
        catch (LinkageError linkageError) {
            throw new 6w("unable to create JavaSound device: " + linkageError);
        }
    }

    protected 2N 4() throws 6w {
        ClassLoader classLoader = this.getClass().getClassLoader();
        try {
            2N n = (2N)this.3(classLoader, 7);
            return n;
        }
        catch (Exception exception) {
            throw new 6w("Cannot create JavaSound device", exception);
        }
        catch (LinkageError linkageError) {
            throw new 6w("Cannot create JavaSound device", linkageError);
        }
    }

    public void 0() throws 6w {
        2N n = this.4();
        n.6();
    }
}

