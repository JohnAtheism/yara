/*
 * Decompiled with CFR 0.152.
 */
package dev.krypton;

import net.minecraft.class_304;
import net.minecraft.class_3675;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.gen.Accessor;

@Mixin(value={class_304.class})
public interface 7N {
    @Accessor(value="field_1655")
    public class_3675.class_306 getBoundKey();

    @Accessor(value="field_1661")
    public int getTimesPressed();

    @Accessor(value="field_1661")
    public void setTimesPressed(int var1);
}

