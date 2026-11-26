/*
 * Decompiled with CFR 0.152.
 */
package dev.krypton;

import net.minecraft.class_3556;
import net.minecraft.class_3560;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.gen.Accessor;

@Mixin(value={class_3560.class})
public interface 15 {
    @Accessor(value="field_15796")
    public class_3556 getStorage();
}

