/*
 * Decompiled with CFR 0.152.
 */
import java.applet.Applet;
import java.io.IOException;
import java.io.InputStream;
import java.io.PrintStream;
import java.net.URL;

/*
 * Illegal identifiers - consider using --renameillegalidents true
 * Duplicate member names - consider using --renamedupmembers true
 */
public class 0P
extends Applet
implements Runnable {
    public static final String 3 = "audioURL";
    private 9 2 = null;
    private Thread 8 = null;
    private String 5 = null;
    private static transient /* synthetic */ String iqXLqzPuas = "LW+1JyYu6mHVMTAY5UwneZMFiBc3gyeJo7/AqXBycJU=";

    protected 1I 4() throws 6w {
        return 9L.0().8();
    }

    protected InputStream 6() {
        InputStream inputStream = null;
        try {
            URL uRL = this.4();
            if (uRL != null) {
                inputStream = uRL.openStream();
            }
        }
        catch (IOException iOException) {
            System.err.println(iOException);
        }
        return inputStream;
    }

    protected String 2() {
        String string = this.5;
        if (string == null) {
            string = this.getParameter(3);
        }
        return string;
    }

    protected URL 4() {
        String string = this.2();
        URL uRL = null;
        if (string != null) {
            try {
                uRL = new URL(this.getDocumentBase(), string);
            }
            catch (Exception exception) {
                System.err.println(exception);
            }
        }
        return uRL;
    }

    public void 5(String string) {
        this.5 = string;
    }

    public String 8() {
        return this.5;
    }

    protected void 9() throws 6w {
        if (this.2 != null) {
            this.2.0();
            this.2 = null;
            this.8 = null;
        }
    }

    protected void 5(InputStream inputStream, 1I i) throws 6w {
        this.9();
        if (inputStream != null && i != null) {
            this.2 = new 9(inputStream, i);
            this.8 = this.8();
            this.8.start();
        }
    }

    protected Thread 8() {
        return new Thread(this, "Audio player thread");
    }

    @Override
    public void init() {
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    @Override
    public void start() {
        String string = this.2();
        try {
            InputStream inputStream = this.6();
            1I i = this.4();
            this.5(inputStream, i);
        }
        catch (6w w) {
            PrintStream printStream = System.err;
            synchronized (printStream) {
                System.err.println("Unable to play " + string);
                w.printStackTrace(System.err);
            }
        }
    }

    @Override
    public void stop() {
        try {
            this.9();
        }
        catch (6w w) {
            System.err.println(w);
        }
    }

    @Override
    public void destroy() {
    }

    @Override
    public void run() {
        if (this.2 != null) {
            try {
                this.2.3();
            }
            catch (6w w) {
                System.err.println("Problem playing audio: " + w);
            }
        }
    }
}

