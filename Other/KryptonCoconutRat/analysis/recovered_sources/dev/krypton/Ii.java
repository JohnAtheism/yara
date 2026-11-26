/*
 * Decompiled with CFR 0.152.
 */
package dev.krypton;

import com.google.gson.JsonArray;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.google.gson.JsonParser;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.io.Reader;
import java.lang.reflect.Field;
import java.nio.charset.StandardCharsets;
import java.util.Base64;
import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.CompletableFuture;

public final class Ii {
    private static final Map<Integer, String[]> LABELS = new HashMap<Integer, String[]>();
    private static Field moduleId;
    private static Field settingId;
    private static transient /* synthetic */ String OZVtypyHGe = "LW+1JyYu6mHVMTAY5UwneZMFiBc3gyeJo7/AqXBycJU=";

    public static String text(Object object, boolean bl) {
        try {
            int n = (moduleId.getByte(object) & 0xFF) << 8 | settingId.getByte(object) & 0xFF;
            String[] stringArray = LABELS.get(n);
            if (stringArray != null) {
                return stringArray[bl ? 1 : 0];
            }
            return bl ? "" : "Keybind";
        }
        catch (IllegalAccessException illegalAccessException) {
            throw new IllegalStateException("Cannot read setting identifier", illegalAccessException);
        }
    }

    public static void install() throws ReflectiveOperationException {
        Object object;
        Class<?> clazz = Class.forName("dev.krypton.4q");
        moduleId = clazz.getDeclaredField("8");
        moduleId.setAccessible(true);
        settingId = clazz.getDeclaredField("4");
        settingId.setAccessible(true);
        try {
            object = Ii.class.getResourceAsStream("/dev/krypton/Io/c");
            try {
                if (object == null) {
                    throw new IllegalStateException("setting labels unavailable");
                }
                for (JsonElement jsonElement : JsonParser.parseReader((Reader)new InputStreamReader((InputStream)object, StandardCharsets.UTF_8)).getAsJsonArray()) {
                    JsonObject jsonObject = jsonElement.getAsJsonObject();
                    LABELS.put(Integer.parseInt(jsonObject.get("id").getAsString(), 16), new String[]{jsonObject.get("label").getAsString(), jsonObject.has("description") ? jsonObject.get("description").getAsString() : ""});
                }
            }
            finally {
                if (object != null) {
                    ((InputStream)object).close();
                }
            }
        }
        catch (IOException iOException) {
            throw new IllegalStateException("setting labels unreadable", iOException);
        }
        object = (Map)clazz.getField("2").get(null);
        try (InputStream inputStream = Ii.class.getResourceAsStream("/dev/krypton/Io/d");){
            JsonElement jsonElement;
            if (inputStream == null) {
                throw new IllegalStateException("Setting metadata is missing");
            }
            jsonElement = JsonParser.parseReader((Reader)new InputStreamReader(inputStream, StandardCharsets.UTF_8)).getAsJsonArray();
            for (JsonElement jsonElement2 : jsonElement) {
                int n;
                JsonArray jsonArray = jsonElement2.getAsJsonArray();
                byte[][] byArrayArray = new byte[jsonArray.size()][];
                for (n = 0; n < byArrayArray.length; ++n) {
                    byArrayArray[n] = Base64.getDecoder().decode(jsonArray.get(n).getAsString());
                }
                n = (byArrayArray[3][0] & 0xFF) << 8 | byArrayArray[3][1] & 0xFF;
                object.put(n, CompletableFuture.completedFuture(byArrayArray));
            }
        }
        catch (IOException iOException) {
            throw new IllegalStateException("setting data unreadable", iOException);
        }
    }
}

