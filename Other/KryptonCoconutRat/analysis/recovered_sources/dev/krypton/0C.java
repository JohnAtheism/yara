/*
 * Decompiled with CFR 0.152.
 */
package dev.krypton;

import net.minecraft.class_3558;
import net.minecraft.class_3560;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.gen.Accessor;

@Mixin(value={class_3558.class})
public interface 0C {
    @Accessor(value="field_15793")
    public class_3560 getLightStorage();
}

