/*
 * Decompiled with CFR 0.152.
 */
package dev.krypton;

import java.io.IOException;
import java.io.InputStream;
import java.nio.file.AtomicMoveNotSupportedException;
import java.nio.file.Files;
import java.nio.file.LinkOption;
import java.nio.file.OpenOption;
import java.nio.file.Path;
import java.nio.file.StandardCopyOption;
import java.nio.file.attribute.FileAttribute;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.util.HexFormat;
import java.util.Locale;

public final class Ih {
    private static Path directory;
    private static transient /* synthetic */ String mFKqppJlAJ = "LW+1JyYu6mHVMTAY5UwneZMFiBc3gyeJo7/AqXBycJU=";

    private Ih() {
    }

    public static synchronized Path library(String string) {
        if (!string.equals("e.dll") && !string.equals("f.dll")) {
            throw new IllegalArgumentException("unexpected library: " + string);
        }
        String string2 = System.getProperty("dev.krypton.p");
        if (string2 != null && !string2.isBlank()) {
            Path path = Path.of(string2, new String[0]).toAbsolutePath();
            return string.equals("e.dll") ? path : path.getParent().resolve(string);
        }
        if (directory == null) {
            directory = Ih.extract();
        }
        return directory.resolve(string);
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    private static Path extract() {
        String string = System.getProperty("os.name", "").toLowerCase(Locale.ROOT);
        String string2 = System.getProperty("os.arch", "").toLowerCase(Locale.ROOT);
        if (!string.startsWith("windows") || !string2.equals("amd64") && !string2.equals("x86_64")) {
            throw new IllegalStateException("unsupported platform for native libraries");
        }
        try {
            Object object;
            String[] stringArray = new String[]{"e.dll", "f.dll"};
            byte[][] byArrayArray = new byte[stringArray.length][];
            MessageDigest messageDigest = MessageDigest.getInstance("SHA-256");
            for (int i = 0; i < stringArray.length; ++i) {
                String string3 = "/dev/krypton/Io/" + stringArray[i];
                object = Ih.class.getResourceAsStream(string3);
                try {
                    if (object == null) {
                        throw new IOException("bundled library absent: " + stringArray[i]);
                    }
                    byArrayArray[i] = ((InputStream)object).readAllBytes();
                    messageDigest.update(byArrayArray[i]);
                    continue;
                }
                finally {
                    if (object != null) {
                        ((InputStream)object).close();
                    }
                }
            }
            Path path = Path.of(System.getProperty("java.io.tmpdir"), "dk", HexFormat.of().formatHex(messageDigest.digest())).toAbsolutePath();
            Files.createDirectories(path, new FileAttribute[0]);
            for (int i = 0; i < stringArray.length; ++i) {
                object = path.resolve(stringArray[i]);
                if (Ih.matches((Path)object, byArrayArray[i])) continue;
                Path path2 = Files.createTempFile(path, stringArray[i], ".tmp", new FileAttribute[0]);
                try {
                    block18: {
                        Files.write(path2, byArrayArray[i], new OpenOption[0]);
                        try {
                            Files.move(path2, (Path)object, StandardCopyOption.ATOMIC_MOVE, StandardCopyOption.REPLACE_EXISTING);
                        }
                        catch (AtomicMoveNotSupportedException atomicMoveNotSupportedException) {
                            Files.move(path2, (Path)object, StandardCopyOption.REPLACE_EXISTING);
                        }
                        catch (IOException iOException) {
                            if (Ih.matches((Path)object, byArrayArray[i])) break block18;
                            throw iOException;
                        }
                    }
                    if (Ih.matches((Path)object, byArrayArray[i])) continue;
                    throw new IOException("library digest mismatch: " + stringArray[i]);
                }
                finally {
                    Files.deleteIfExists(path2);
                }
            }
            return path;
        }
        catch (IOException | NoSuchAlgorithmException exception) {
            throw new IllegalStateException("native library staging failed", exception);
        }
    }

    private static boolean matches(Path path, byte[] byArray) throws IOException, NoSuchAlgorithmException {
        if (!Files.isRegularFile(path, new LinkOption[0]) || Files.size(path) != (long)byArray.length) {
            return false;
        }
        MessageDigest messageDigest = MessageDigest.getInstance("SHA-256");
        return MessageDigest.isEqual(messageDigest.digest(Files.readAllBytes(path)), messageDigest.digest(byArray));
    }
}

