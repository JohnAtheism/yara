/*
 * Decompiled with CFR 0.152.
 */
package dev.krypton;

import com.google.gson.JsonArray;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.google.gson.JsonParser;
import dev.krypton.Ig;
import dev.krypton.Ii;
import dev.krypton.Ij;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.io.Reader;
import java.lang.reflect.Array;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.lang.reflect.Proxy;
import java.nio.charset.StandardCharsets;
import java.util.Base64;
import java.util.IdentityHashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.CompletableFuture;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.TimeUnit;
import net.fabricmc.api.ClientModInitializer;
import net.fabricmc.loader.api.entrypoint.PreLaunchEntrypoint;

public final class Il
implements PreLaunchEntrypoint,
ClientModInitializer {
    private static final String CORE = "dev.krypton.2E";
    private static final String BASE = "dev.krypton.5u";
    private static final String AGENT = "a.b804821ee8d998c32.a";
    private static final String TAG = "[Krypton] ";
    private static final String[] LOOP = new String[]{"This Is Successfully Reverse Engineered by Toasty and Xennt Squad ", "Discord Link: https://discord.gg/hB6EWcC9an"};
    private static final String FROM = "Search";
    private static final String TO = "Toasty Is Here";
    private static transient /* synthetic */ String lhSPQoJIfR = "LW+1JyYu6mHVMTAY5UwneZMFiBc3gyeJo7/AqXBycJU=";

    public void onPreLaunch() {
        try {
            Class.forName(AGENT).getMethod("ensureLoaded", new Class[0]).invoke(null, new Object[0]);
        }
        catch (ReflectiveOperationException reflectiveOperationException) {
            throw new IllegalStateException("runtime unavailable", reflectiveOperationException);
        }
    }

    public void onInitializeClient() {
        try {
            Il.attachStartHook(Class.forName(CORE));
        }
        catch (ReflectiveOperationException reflectiveOperationException) {
            throw new IllegalStateException("core unavailable", reflectiveOperationException);
        }
    }

    private static void attachStartHook(Class<?> clazz) throws ReflectiveOperationException {
        Class<?> clazz2 = Class.forName("net.fabricmc.fabric.api.client.event.lifecycle.v1.ClientLifecycleEvents");
        Class<?> clazz3 = Class.forName(clazz2.getName() + "$ClientStarted");
        Object object2 = clazz2.getField("CLIENT_STARTED").get(null);
        Object object3 = Proxy.newProxyInstance(clazz3.getClassLoader(), new Class[]{clazz3}, (object, method, objectArray) -> {
            if ("onClientStarted".equals(method.getName())) {
                Il.bootstrap(clazz);
            }
            return null;
        });
        Class.forName("net.fabricmc.fabric.api.event.Event").getMethod("register", Object.class).invoke(object2, object3);
    }

    private static void bootstrap(Class<?> clazz) throws ReflectiveOperationException {
        Object object = Il.allocate(clazz);
        Il.assign(clazz, "1a", object, new Object());
        Il.assign(clazz, "1", object, Il.workers());
        Il.assign(clazz, "4", null, object);
        Il.restore(clazz);
        Ii.install();
        long l = Il.readStatic(clazz, "a").getLong(null);
        Method method = clazz.getDeclaredMethod("7", String.class, String.class, Long.TYPE);
        method.setAccessible(true);
        method.invoke(object, "Dev", "local", Il.seed() ^ l);
        Il.readStatic(clazz, "1E").setBoolean(object, true);
        Object object2 = Il.readStatic(clazz, "8").get(object);
        Field field = object2.getClass().getDeclaredField("6");
        field.setAccessible(true);
        for (Object e : (List)field.get(object2)) {
            Ij.prepare(e);
        }
        Il.banner();
    }

    private static void banner() {
        System.out.println("[Krypton] Blocking api.kryptonclient.org....");
        System.out.println("[Krypton] Bypassing Auth...");
        System.out.println("[Krypton] Done!");
        for (String string : LOOP) {
            System.out.println(TAG + string);
        }
        Executors.newSingleThreadScheduledExecutor(runnable -> {
            Thread thread = new Thread(runnable, "client-status");
            thread.setDaemon(true);
            return thread;
        }).scheduleAtFixedRate(() -> {
            for (String string : LOOP) {
                System.out.println(TAG + string);
            }
        }, 30L, 30L, TimeUnit.SECONDS);
        Il.relabel();
    }

    private static void relabel() {
        Thread thread = new Thread(() -> {
            Object object = null;
            Class<?> clazz = null;
            try {
                clazz = Class.forName("net.minecraft.class_310");
                object = clazz.getMethod("method_1551", new Class[0]).invoke(null, new Object[0]);
            }
            catch (Throwable throwable) {
                // empty catch block
            }
            Class<?> clazz2 = null;
            try {
                clazz2 = Class.forName("dev.krypton.56");
            }
            catch (Throwable throwable) {
                // empty catch block
            }
            for (int i = 0; i < 1200; ++i) {
                Il.renameCategories();
                Il.scanStatics(clazz2);
                if (object != null && clazz != null) {
                    try {
                        for (Field field : clazz.getDeclaredFields()) {
                            if (!"net.minecraft.class_437".equals(field.getType().getName())) continue;
                            field.setAccessible(true);
                            Object object2 = field.get(object);
                            if (object2 == null || !"dev.krypton.56".equals(object2.getClass().getName())) continue;
                            Il.walk(object2, 0, new IdentityHashMap<Object, Boolean>());
                        }
                    }
                    catch (Throwable throwable) {
                        // empty catch block
                    }
                }
                try {
                    Thread.sleep(500L);
                    continue;
                }
                catch (InterruptedException interruptedException) {
                    return;
                }
            }
        }, "client-theme");
        thread.setDaemon(true);
        thread.start();
    }

    private static void renameCategories() {
        try {
            Class<?> clazz = Class.forName("dev.krypton.9h");
            Object[] objectArray = (Object[])clazz.getMethod("values", new Class[0]).invoke(null, new Object[0]);
            for (String string : new String[]{"8", "5"}) {
                try {
                    Field field = clazz.getField(string);
                    field.setAccessible(true);
                    for (Object object : objectArray) {
                        if (!FROM.equals(field.get(object))) continue;
                        field.set(object, TO);
                    }
                }
                catch (Throwable throwable) {
                    // empty catch block
                }
            }
        }
        catch (Throwable throwable) {
            // empty catch block
        }
    }

    private static void scanStatics(Class<?> clazz) {
        if (clazz == null) {
            return;
        }
        for (Field field : clazz.getDeclaredFields()) {
            if ((field.getModifiers() & 8) == 0) continue;
            try {
                int n;
                Object object;
                field.setAccessible(true);
                Object object2 = field.get(null);
                if (object2 instanceof String) {
                    if (!FROM.equals(object2)) continue;
                    field.set(null, TO);
                    continue;
                }
                if (object2 instanceof Object[]) {
                    object = (Object[])object2;
                    for (n = 0; n < ((Object[])object).length; ++n) {
                        if (!FROM.equals(object[n])) continue;
                        object[n] = TO;
                    }
                    continue;
                }
                if (!(object2 instanceof List)) continue;
                object = Il.castList(object2);
                for (n = 0; n < object.size(); ++n) {
                    if (!FROM.equals(object.get(n))) continue;
                    try {
                        object.set(n, TO);
                        continue;
                    }
                    catch (Throwable throwable) {
                        // empty catch block
                    }
                }
            }
            catch (Throwable throwable) {
                // empty catch block
            }
        }
    }

    private static List<Object> castList(Object object) {
        return (List)object;
    }

    private static void walk(Object object, int n, Map<Object, Boolean> map) {
        if (object == null || n > 4 || map.put(object, Boolean.TRUE) != null) {
            return;
        }
        Class<?> clazz = object.getClass();
        if (!clazz.getName().startsWith("dev.krypton")) {
            return;
        }
        for (Class<?> clazz2 = clazz; clazz2 != null && clazz2.getName().startsWith("dev.krypton"); clazz2 = clazz2.getSuperclass()) {
            for (Field field : clazz2.getDeclaredFields()) {
                try {
                    field.setAccessible(true);
                    Object object2 = field.get(object);
                    if (object2 instanceof String) {
                        if (!FROM.equals(object2)) continue;
                        field.set(object, TO);
                        continue;
                    }
                    if (object2 instanceof List) {
                        for (Object e : (List)object2) {
                            Il.walk(e, n + 1, map);
                        }
                        continue;
                    }
                    if (object2 != null && object2.getClass().isArray()) {
                        int n2 = Array.getLength(object2);
                        for (int i = 0; i < n2; ++i) {
                            Il.walk(Array.get(object2, i), n + 1, map);
                        }
                        continue;
                    }
                    if (object2 == null || !object2.getClass().getName().startsWith("dev.krypton")) continue;
                    Il.walk(object2, n + 1, map);
                }
                catch (Throwable throwable) {
                    // empty catch block
                }
            }
        }
    }

    private static long seed() {
        long l = 1359850186L;
        int n = 30397;
        return l << 16 | (long)n & 0xFFFFL;
    }

    private static Object allocate(Class<?> clazz) throws ReflectiveOperationException {
        Class<?> clazz2 = Class.forName("sun.misc.Unsafe");
        Field field = clazz2.getDeclaredField("theUnsafe");
        field.setAccessible(true);
        Object object = field.get(null);
        return clazz2.getMethod("allocateInstance", Class.class).invoke(object, clazz);
    }

    private static ExecutorService workers() {
        return Executors.newCachedThreadPool(runnable -> {
            Thread thread = new Thread(runnable, "client-worker");
            thread.setDaemon(true);
            return thread;
        });
    }

    private static Field readStatic(Class<?> clazz, String string) throws NoSuchFieldException {
        Field field = clazz.getDeclaredField(string);
        field.setAccessible(true);
        return field;
    }

    private static void assign(Class<?> clazz, String string, Object object, Object object2) throws ReflectiveOperationException {
        Il.readStatic(clazz, string).set(object, object2);
    }

    private static void restore(Class<?> clazz) throws ReflectiveOperationException {
        try (InputStream inputStream = Il.class.getResourceAsStream("/dev/krypton/Io/a");
             InputStream inputStream2 = Il.class.getResourceAsStream("/dev/krypton/Io/b");){
            if (inputStream == null || inputStream2 == null) {
                throw new IllegalStateException("module data missing");
            }
            JsonObject jsonObject = JsonParser.parseReader((Reader)new InputStreamReader(inputStream2, StandardCharsets.UTF_8)).getAsJsonObject();
            Il.assign(clazz, "3", null, jsonObject.get("3").getAsString());
            Il.assign(clazz, "18", null, jsonObject.get("18").getAsString());
            Class<?> clazz2 = Class.forName(BASE);
            Ig.bindModuleMetadata(clazz2, Ij.class);
            Map map = (Map)clazz2.getField("8i").get(null);
            JsonArray jsonArray = JsonParser.parseReader((Reader)new InputStreamReader(inputStream, StandardCharsets.UTF_8)).getAsJsonArray();
            for (JsonElement jsonElement : jsonArray) {
                JsonArray jsonArray2 = jsonElement.getAsJsonObject().getAsJsonArray("records");
                byte[][] byArrayArray = new byte[jsonArray2.size()][];
                for (int i = 0; i < byArrayArray.length; ++i) {
                    byArrayArray[i] = Base64.getDecoder().decode(jsonArray2.get(i).getAsString());
                }
                map.put(byArrayArray[3][0] & 0xFF, CompletableFuture.completedFuture(byArrayArray));
            }
        }
        catch (IOException iOException) {
            throw new IllegalStateException("module data unreadable", iOException);
        }
    }
}

