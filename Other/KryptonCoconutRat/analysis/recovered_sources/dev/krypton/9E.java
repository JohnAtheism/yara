/*
 * Decompiled with CFR 0.152.
 */
package dev.krypton;

import net.minecraft.class_6017;
import net.minecraft.class_6793;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.gen.Accessor;

@Mixin(value={class_6793.class})
public interface 9E {
    @Accessor(value="field_35719")
    public class_6017 getCount();
}

