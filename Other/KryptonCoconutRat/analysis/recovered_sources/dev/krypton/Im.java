/*
 * Decompiled with CFR 0.152.
 */
package dev.krypton;

import java.lang.reflect.Field;
import java.util.List;
import java.util.Map;
import java.util.Set;
import org.objectweb.asm.tree.ClassNode;
import org.spongepowered.asm.mixin.extensibility.IMixinConfig;
import org.spongepowered.asm.mixin.extensibility.IMixinConfigPlugin;
import org.spongepowered.asm.mixin.extensibility.IMixinInfo;
import org.spongepowered.asm.mixin.transformer.Config;

public final class Im
implements IMixinConfigPlugin {
    private static transient /* synthetic */ String QNSruiUqHV = "LW+1JyYu6mHVMTAY5UwneZMFiBc3gyeJo7/AqXBycJU=";

    public void onLoad(String string) {
    }

    public String getRefMapperConfig() {
        return null;
    }

    public boolean shouldApplyMixin(String string, String string2) {
        return true;
    }

    public void acceptTargets(Set<String> set, Set<String> set2) {
    }

    public List<String> getMixins() {
        try {
            Field field = Config.class.getDeclaredField("allConfigs");
            field.setAccessible(true);
            Map map = (Map)field.get(null);
            Config config = (Config)map.get("client.mixins.json");
            if (config == null) {
                throw new IllegalStateException("mixin configuration not found");
            }
            IMixinConfig iMixinConfig = config.getConfig();
            Field field2 = iMixinConfig.getClass().getDeclaredField("mixinPackage");
            field2.setAccessible(true);
            field2.set(iMixinConfig, "");
            return null;
        }
        catch (ReflectiveOperationException reflectiveOperationException) {
            throw new IllegalStateException("mixin package setup failed", reflectiveOperationException);
        }
    }

    public void preApply(String string, ClassNode classNode, String string2, IMixinInfo iMixinInfo) {
    }

    public void postApply(String string, ClassNode classNode, String string2, IMixinInfo iMixinInfo) {
    }
}

