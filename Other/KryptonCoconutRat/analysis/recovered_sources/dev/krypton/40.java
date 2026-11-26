/*
 * Decompiled with CFR 0.152.
 */
package dev.krypton;

import net.minecraft.class_11278;
import org.joml.Matrix4f;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.gen.Invoker;

@Mixin(value={class_11278.class})
public interface 40 {
    @Invoker(value="method_71094")
    public Matrix4f krypton$callGetMatrix(float var1, float var2);
}

