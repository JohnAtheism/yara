/*
 * Decompiled with CFR 0.152.
 */
package dev.krypton;

import net.minecraft.class_636;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.gen.Invoker;

@Mixin(value={class_636.class})
public interface 9S {
    @Invoker(value="method_2911")
    public void syncSlot();
}

