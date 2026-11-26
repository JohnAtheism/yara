/*
 * Decompiled with CFR 0.152.
 */
package dev.krypton;

import net.minecraft.class_6799;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.gen.Accessor;

@Mixin(value={class_6799.class})
public interface 0g {
    @Accessor(value="field_35753")
    public int getChance();
}

