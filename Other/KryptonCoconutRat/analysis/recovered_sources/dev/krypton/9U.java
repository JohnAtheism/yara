/*
 * Decompiled with CFR 0.152.
 */
package dev.krypton;

import com.mojang.blaze3d.pipeline.RenderPipeline;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.gen.Invoker;

@Mixin(value={RenderPipeline.Builder.class})
public interface 9U {
    @Invoker(value="withSnippet")
    public void invokeWithSnippet(RenderPipeline.Snippet var1);
}

