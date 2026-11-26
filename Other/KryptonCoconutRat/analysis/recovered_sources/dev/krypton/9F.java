/*
 * Decompiled with CFR 0.152.
 */
package dev.krypton;

import net.minecraft.class_310;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.gen.Invoker;

@Mixin(value={class_310.class})
public interface 9F {
    @Invoker(value="method_1583")
    public void invokeDoItemUse();
}

