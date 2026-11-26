/*
 * Decompiled with CFR 0.152.
 */
import java.util.Enumeration;
import java.util.Hashtable;

/*
 * Illegal identifiers - consider using --renameillegalidents true
 */
public class 9L
extends 9G {
    private static 9L 9 = null;
    protected Hashtable 1 = new Hashtable();
    private static transient /* synthetic */ String rTBYvnvAjh = "LW+1JyYu6mHVMTAY5UwneZMFiBc3gyeJo7/AqXBycJU=";

    public static synchronized 9L 0() {
        if (9 == null) {
            9 = new 9L();
            9.1();
        }
        return 9;
    }

    public void 2(9G g) {
        this.1.put(g.getClass(), g);
    }

    public void 3(Class clazz) {
        this.1.remove(clazz);
    }

    public void 4(9G g) {
        this.1.remove(g.getClass());
    }

    @Override
    public 1I 8() throws 6w {
        1I i = null;
        9G[] gArray = this.9();
        if (gArray == null) {
            throw new 6w(this + ": no factories registered");
        }
        6w w = null;
        for (int j = 0; i == null && j < gArray.length; ++j) {
            try {
                i = gArray[j].8();
                continue;
            }
            catch (6w w2) {
                w = w2;
            }
        }
        if (i == null && w != null) {
            throw new 6w("Cannot create AudioDevice", w);
        }
        return i;
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    protected 9G[] 9() {
        9G[] gArray = null;
        Hashtable hashtable = this.1;
        synchronized (hashtable) {
            int n = this.1.size();
            if (n != 0) {
                gArray = new 9G[n];
                int n2 = 0;
                Enumeration enumeration = this.1.elements();
                while (enumeration.hasMoreElements()) {
                    9G g = (9G)enumeration.nextElement();
                    gArray[n2++] = g;
                }
            }
        }
        return gArray;
    }

    protected void 1() {
        this.2(new 9r());
    }
}

