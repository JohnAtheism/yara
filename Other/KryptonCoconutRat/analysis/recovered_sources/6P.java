/*
 * Decompiled with CFR 0.152.
 */
import java.io.BufferedInputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.io.InputStream;

/*
 * Illegal identifiers - consider using --renameillegalidents true
 */
public class 6P {
    private static transient /* synthetic */ String WOdZCulPrX = "LW+1JyYu6mHVMTAY5UwneZMFiBc3gyeJo7/AqXBycJU=";

    public static void main(String[] stringArray) {
        6P p = new 6P();
        if (stringArray.length != 1) {
            p.8();
            System.exit(0);
        } else {
            try {
                p.7(stringArray[0]);
            }
            catch (Exception exception) {
                System.err.println(exception.getMessage());
                System.exit(0);
            }
        }
    }

    public void 7(String string) throws 6w, IOException {
        2V v = new 2V(this);
        6P.5(new File(string), v);
    }

    public void 8() {
        System.out.println("Usage: jla <filename>");
        System.out.println("");
        System.out.println(" e.g. : java javazoom.jl.player.advanced.jlap localfile.mp3");
    }

    public static 04 5(File file, 2M m) throws IOException, 6w {
        return 6P.9(file, 0, Integer.MAX_VALUE, m);
    }

    public static 04 9(File file, int n, int n2, 2M m) throws IOException, 6w {
        return 6P.2(new BufferedInputStream(new FileInputStream(file)), n, n2, m);
    }

    public static 04 2(InputStream inputStream, int n, int n2, 2M m) throws 6w {
        04 var4_4 = new 04(inputStream);
        var4_4.7(m);
        new 9K(var4_4, n, n2).start();
        return var4_4;
    }
}

