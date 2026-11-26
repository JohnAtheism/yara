/*
 * Decompiled with CFR 0.152.
 */
package dev.krypton;

import it.unimi.dsi.fastutil.longs.Long2ObjectOpenHashMap;
import net.minecraft.class_3556;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.gen.Accessor;

@Mixin(value={class_3556.class})
public interface 4R {
    @Accessor(value="field_15791")
    public Long2ObjectOpenHashMap getArrays();
}

