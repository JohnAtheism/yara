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

public final class Ij {
    private static final Map<String, JsonObject> MODULES = Ij.load();
    private static transient /* synthetic */ String tMpBvKOzFn = "LW+1JyYu6mHVMTAY5UwneZMFiBc3gyeJo7/AqXBycJU=";

    private static Map<String, JsonObject> load() {
        Map map;
        block10: {
            InputStream inputStream = Ij.class.getResourceAsStream("/dev/krypton/Io/a");
            try {
                if (inputStream == null) {
                    throw new IllegalStateException("module data unavailable");
                }
                HashMap<String, JsonObject> hashMap = new HashMap<String, JsonObject>();
                for (JsonElement jsonElement : JsonParser.parseReader((Reader)new InputStreamReader(inputStream, StandardCharsets.UTF_8)).getAsJsonArray()) {
                    JsonObject jsonObject = jsonElement.getAsJsonObject();
                    hashMap.put(jsonObject.get("class").getAsString(), jsonObject);
                }
                map = Map.copyOf(hashMap);
                if (inputStream == null) break block10;
            }
            catch (Throwable throwable) {
                try {
                    if (inputStream != null) {
                        try {
                            inputStream.close();
                        }
                        catch (Throwable throwable2) {
                            throwable.addSuppressed(throwable2);
                        }
                    }
                    throw throwable;
                }
                catch (IOException iOException) {
                    throw new IllegalStateException("module data unreadable", iOException);
                }
            }
            inputStream.close();
        }
        return map;
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    public static boolean prepare(Object object) throws ReflectiveOperationException {
        JsonObject jsonObject = MODULES.get(object.getClass().getName());
        if (jsonObject == null) {
            return false;
        }
        Class<?> clazz = Class.forName("dev.krypton.5u");
        Object object2 = object;
        synchronized (object2) {
            Field field = clazz.getDeclaredField("8");
            field.setAccessible(true);
            if (field.getBoolean(object)) {
                return true;
            }
            for (String object32 : new String[]{"8q", "8_", "0"}) {
                Field i = clazz.getDeclaredField(object32);
                i.setAccessible(true);
                i.set(object, jsonObject.getAsJsonObject("fields").get(object32).getAsString());
            }
            Field field3 = clazz.getDeclaredField("1");
            field3.setAccessible(true);
            field3.setLong(object, jsonObject.getAsJsonObject("fields").get("1").getAsLong());
            Field field4 = clazz.getDeclaredField("8k");
            field4.setAccessible(true);
            field4.set(object, field4.getType().getEnumConstants()[jsonObject.get("categoryOrdinal").getAsInt()]);
            JsonArray jsonArray = jsonObject.getAsJsonArray("records");
            byte[][] byArrayArray = new byte[jsonArray.size()][];
            for (int field5 = 0; field5 < byArrayArray.length; ++field5) {
                byArrayArray[field5] = Base64.getDecoder().decode(jsonArray.get(field5).getAsString());
            }
            Field field2 = clazz.getDeclaredField("6");
            field2.setAccessible(true);
            field2.set(object, byArrayArray);
            field.setBoolean(object, true);
            return true;
        }
    }
}

