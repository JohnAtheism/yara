/*
 * Decompiled with CFR 0.152.
 */
import java.io.IOException;
import java.io.InputStream;
import java.io.InvalidClassException;
import java.io.InvalidObjectException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.io.OutputStream;
import java.lang.reflect.Array;

/*
 * Illegal identifiers - consider using --renameillegalidents true
 */
public class 6 {
    private static 9N 2 = null;
    private static transient /* synthetic */ String sIdGqgTksW = "LW+1JyYu6mHVMTAY5UwneZMFiBc3gyeJo7/AqXBycJU=";

    public static Object 3(InputStream inputStream, Class clazz) throws IOException {
        if (clazz == null) {
            throw new NullPointerException("cls");
        }
        Object object = 6.3(inputStream, clazz);
        if (!clazz.isInstance(object)) {
            throw new InvalidObjectException("type of deserialized instance not of required class.");
        }
        return object;
    }

    public static Object 7(InputStream inputStream) throws IOException {
        Object object;
        if (inputStream == null) {
            throw new NullPointerException("in");
        }
        ObjectInputStream objectInputStream = new ObjectInputStream(inputStream);
        try {
            object = objectInputStream.readObject();
        }
        catch (ClassNotFoundException classNotFoundException) {
            throw new InvalidClassException(classNotFoundException.toString());
        }
        return object;
    }

    public static Object 6(InputStream inputStream, Class clazz, int n) throws IOException {
        int n2;
        if (clazz == null) {
            throw new NullPointerException("elemType");
        }
        if (n < -1) {
            throw new IllegalArgumentException("length");
        }
        Object object = 6.7(inputStream);
        Class<?> clazz2 = object.getClass();
        if (!clazz2.isArray()) {
            throw new InvalidObjectException("object is not an array");
        }
        Class<?> clazz3 = clazz2.getComponentType();
        if (clazz3 != clazz) {
            throw new InvalidObjectException("unexpected array component type");
        }
        if (n != -1 && (n2 = Array.getLength(object)) != n) {
            throw new InvalidObjectException("array length mismatch");
        }
        return object;
    }

    public static Object 9(String string, Class clazz, int n) throws IOException {
        InputStream inputStream = 6.9(string);
        if (inputStream == null) {
            throw new IOException("unable to load resource '" + string + "'");
        }
        Object object = 6.6(inputStream, clazz, n);
        return object;
    }

    public static void 9(OutputStream outputStream, Object object) throws IOException {
        if (outputStream == null) {
            throw new NullPointerException("out");
        }
        if (object == null) {
            throw new NullPointerException("obj");
        }
        ObjectOutputStream objectOutputStream = new ObjectOutputStream(outputStream);
        objectOutputStream.writeObject(object);
    }

    public static synchronized void 3(9N n) {
        2 = n;
    }

    public static synchronized 9N 2() {
        return 2;
    }

    public static synchronized InputStream 9(String string) {
        InputStream inputStream = null;
        if (2 != null) {
            inputStream = 2.6(string);
        } else {
            Class<6> clazz = 6.class;
            inputStream = clazz.getResourceAsStream(string);
        }
        return inputStream;
    }
}

