/*
 * Decompiled with CFR 0.152.
 */
import javax.sound.sampled.AudioFormat;
import javax.sound.sampled.AudioSystem;
import javax.sound.sampled.DataLine;
import javax.sound.sampled.Line;
import javax.sound.sampled.LineUnavailableException;
import javax.sound.sampled.SourceDataLine;

/*
 * Illegal identifiers - consider using --renameillegalidents true
 * Duplicate member names - consider using --renamedupmembers true
 */
public class 2N
extends 2u {
    private SourceDataLine 1 = null;
    private AudioFormat 3 = null;
    private byte[] 2 = new byte[4096];
    private static transient /* synthetic */ String GxqbSeZxzk = "LW+1JyYu6mHVMTAY5UwneZMFiBc3gyeJo7/AqXBycJU=";

    protected void 6(AudioFormat audioFormat) {
        this.3 = audioFormat;
    }

    protected AudioFormat 1() {
        if (this.3 == null) {
            3i i = this.4();
            this.3 = new AudioFormat(i.5(), 16, i.3(), true, false);
        }
        return this.3;
    }

    protected DataLine.Info 0() {
        AudioFormat audioFormat = this.1();
        DataLine.Info info = new DataLine.Info(SourceDataLine.class, audioFormat);
        return info;
    }

    public void 2(AudioFormat audioFormat) throws 6w {
        if (!this.4()) {
            this.6(audioFormat);
            this.7();
            this.9(true);
        }
    }

    @Override
    protected void 7() throws 6w {
    }

    protected void 9() throws 6w {
        Throwable throwable = null;
        try {
            Line line = AudioSystem.getLine(this.0());
            if (line instanceof SourceDataLine) {
                this.1 = (SourceDataLine)line;
                this.1.open(this.3);
                this.1.start();
            }
        }
        catch (RuntimeException runtimeException) {
            throwable = runtimeException;
        }
        catch (LinkageError linkageError) {
            throwable = linkageError;
        }
        catch (LineUnavailableException lineUnavailableException) {
            throwable = lineUnavailableException;
        }
        if (this.1 == null) {
            throw new 6w("cannot obtain source audio line", throwable);
        }
    }

    public int 3(AudioFormat audioFormat, int n) {
        return (int)((double)((float)n * (audioFormat.getSampleRate() * (float)audioFormat.getChannels() * (float)audioFormat.getSampleSizeInBits())) / 8000.0);
    }

    @Override
    protected void 3() {
        if (this.1 != null) {
            this.1.close();
        }
    }

    @Override
    protected void 3(short[] sArray, int n, int n2) throws 6w {
        if (this.1 == null) {
            this.9();
        }
        byte[] byArray = this.6(sArray, n, n2);
        this.1.write(byArray, 0, n2 * 2);
    }

    protected byte[] 9(int n) {
        if (this.2.length < n) {
            this.2 = new byte[n + 1024];
        }
        return this.2;
    }

    protected byte[] 6(short[] sArray, int n, int n2) {
        byte[] byArray = this.9(n2 * 2);
        int n3 = 0;
        while (n2-- > 0) {
            short s = sArray[n++];
            byArray[n3++] = (byte)s;
            byArray[n3++] = (byte)(s >>> 8);
        }
        return byArray;
    }

    @Override
    protected void 5() {
        if (this.1 != null) {
            this.1.drain();
        }
    }

    @Override
    public int 6() {
        int n = 0;
        if (this.1 != null) {
            n = (int)(this.1.getMicrosecondPosition() / 1000L);
        }
        return n;
    }

    public void 6() throws 6w {
        try {
            this.2(new AudioFormat(22050.0f, 16, 1, true, false));
            short[] sArray = new short[2205];
            this.9(sArray, 0, sArray.length);
            this.2();
            this.4();
        }
        catch (RuntimeException runtimeException) {
            throw new 6w("Device test failed: " + runtimeException);
        }
    }
}

