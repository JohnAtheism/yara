/*
 * Decompiled with CFR 0.152.
 */
import java.io.BufferedInputStream;
import java.io.FileInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.net.URL;

/*
 * Illegal identifiers - consider using --renameillegalidents true
 * Duplicate member names - consider using --renamedupmembers true
 */
public class 00 {
    private String 5 = null;
    private boolean 8 = false;
    private static transient /* synthetic */ String GZYivXFmxe = "LW+1JyYu6mHVMTAY5UwneZMFiBc3gyeJo7/AqXBycJU=";

    public static void main(String[] stringArray) {
        int n = 0;
        try {
            00 var2_2 = 00.1(stringArray);
            if (var2_2 != null) {
                var2_2.4();
            }
        }
        catch (Exception exception) {
            System.err.println(exception);
            exception.printStackTrace(System.err);
            n = 1;
        }
        System.exit(n);
    }

    public static 00 1(String[] stringArray) {
        00 var1_1 = new 00();
        if (!var1_1.6(stringArray)) {
            var1_1 = null;
        }
        return var1_1;
    }

    private 00() {
    }

    public 00(String string) {
        this.8(string);
    }

    protected void 8(String string) {
        this.5 = string;
    }

    protected boolean 6(String[] stringArray) {
        boolean bl = false;
        if (stringArray.length == 1) {
            this.8(stringArray[0]);
            bl = true;
            this.8 = false;
        } else if (stringArray.length == 2) {
            if (!stringArray[0].equals("-url")) {
                this.6();
            } else {
                this.8(stringArray[1]);
                bl = true;
                this.8 = true;
            }
        } else {
            this.6();
        }
        return bl;
    }

    public void 6() {
        System.out.println("Usage: jlp [-url] <filename>");
        System.out.println("");
        System.out.println(" e.g. : java javazoom.jl.player.jlp localfile.mp3");
        System.out.println("        java javazoom.jl.player.jlp -url http://www.server.com/remotefile.mp3");
        System.out.println("        java javazoom.jl.player.jlp -url http://www.shoutcastserver.com:8000");
    }

    public void 4() throws 6w {
        try {
            System.out.println("playing " + this.5 + "...");
            InputStream inputStream = null;
            inputStream = this.8 ? this.7() : this.9();
            1I i = this.6();
            9 var3_5 = new 9(inputStream, i);
            var3_5.3();
        }
        catch (IOException iOException) {
            throw new 6w("Problem playing file " + this.5, iOException);
        }
        catch (Exception exception) {
            throw new 6w("Problem playing file " + this.5, exception);
        }
    }

    protected InputStream 7() throws Exception {
        URL uRL = new URL(this.5);
        InputStream inputStream = uRL.openStream();
        BufferedInputStream bufferedInputStream = new BufferedInputStream(inputStream);
        return bufferedInputStream;
    }

    protected InputStream 9() throws IOException {
        FileInputStream fileInputStream = new FileInputStream(this.5);
        BufferedInputStream bufferedInputStream = new BufferedInputStream(fileInputStream);
        return bufferedInputStream;
    }

    protected 1I 6() throws 6w {
        return 9L.0().8();
    }
}

