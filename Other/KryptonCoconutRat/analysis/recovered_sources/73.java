/*
 * Decompiled with CFR 0.152.
 */
/*
 * Illegal identifiers - consider using --renameillegalidents true
 */
public class 73 {
    public int 6 = 0;
    public int 9;
    public boolean 1 = false;
    public float 0 = 32768.0f;
    public String 7;
    public String 3;
    public boolean 4 = false;
    public int 2 = 3;
    private static transient /* synthetic */ String OoyqsAzylc = "LW+1JyYu6mHVMTAY5UwneZMFiBc3gyeJo7/AqXBycJU=";

    public boolean 5(String[] stringArray) {
        this.3 = null;
        3r[] rArray = new 3r[1];
        int n = stringArray.length;
        this.4 = false;
        this.9 = 0;
        this.7 = "";
        if (n < 2 || stringArray[1].equals("-h")) {
            return this.7();
        }
        for (int i = 1; i < n; ++i) {
            if (stringArray[i].charAt(0) == '-') {
                if (stringArray[i].startsWith("-v")) {
                    this.4 = true;
                    if (stringArray[i].length() > 2) {
                        try {
                            String string = stringArray[i].substring(2);
                            this.2 = Integer.parseInt(string);
                        }
                        catch (NumberFormatException numberFormatException) {
                            System.err.println("Invalid verbose level. Using default.");
                        }
                    }
                    System.out.println("Verbose Activated (level " + this.2 + ")");
                    continue;
                }
                if (stringArray[i].equals("-p")) {
                    if (++i == n) {
                        System.out.println("Please specify an output filename after the -p option!");
                        System.exit(1);
                    }
                    this.7 = stringArray[i];
                    continue;
                }
                return this.7();
            }
            this.3 = stringArray[i];
            System.out.println("FileName = " + stringArray[i]);
            if (this.3 != null) continue;
            return this.7();
        }
        if (this.3 == null) {
            return this.7();
        }
        return true;
    }

    public boolean 7() {
        System.out.println("JavaLayer Converter :");
        System.out.println("  -v[x]         verbose mode. ");
        System.out.println("                default = 2");
        System.out.println("  -p name    output as a PCM wave file");
        System.out.println("");
        System.out.println("  More info on http://www.javazoom.net");
        return false;
    }
}

