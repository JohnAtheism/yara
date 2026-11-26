/*
 * Decompiled with CFR 0.152.
 */
package dev.krypton;

import net.minecraft.class_1917;
import net.minecraft.class_1952;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.gen.Accessor;

@Mixin(value={class_1917.class})
public interface 6D {
    @Accessor(value="field_9155")
    public class_1952 getSpawnEntry();
}

