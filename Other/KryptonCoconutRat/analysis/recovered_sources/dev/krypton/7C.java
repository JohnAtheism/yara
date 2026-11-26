/*
 * Decompiled with CFR 0.152.
 */
package dev.krypton;

import com.mojang.blaze3d.pipeline.RenderPipeline;
import com.mojang.blaze3d.systems.RenderPass;
import dev.krypton.0e;
import dev.krypton.4c;
import dev.krypton.Constants;
import java.lang.invoke.MethodHandles;
import net.minecraft.class_10860;
import net.minecraft.class_10865;
import org.lwjgl.opengl.GL11C;
import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

/*
 * Illegal identifiers - consider using --renameillegalidents true
 * Uses jvm11+ dynamic constants - pseudocode provided - see https://www.benf.org/other/cfr/dynamic-constants.html
 */
@Mixin(value={class_10860.class})
public abstract class 7C {
    @Shadow
    @Final
    private class_10865 field_57844;

    @Inject(method={"createRenderPass(Ljava/util/function/Supplier;Lcom/mojang/blaze3d/textures/GpuTextureView;Ljava/util/OptionalInt;Lcom/mojang/blaze3d/textures/GpuTextureView;Ljava/util/OptionalDouble;)Lcom/mojang/blaze3d/systems/RenderPass;"}, at={@At(value="RETURN")})
    private void 7(CallbackInfoReturnable callbackInfoReturnable) {
        ((4c)this.field_57844).6((RenderPass)callbackInfoReturnable.getReturnValue());
    }

    @Inject(method={"method_68356"}, at={@At(value="INVOKE", target="Lcom/mojang/blaze3d/opengl/GlStateManager;_polygonMode(II)V")})
    private void 6(RenderPipeline renderPipeline, CallbackInfo callbackInfo) {
        if (((0e)renderPipeline).1()) {
            GL11C.glEnable((int)( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 7C.class, 5110)));
            GL11C.glLineWidth((float)( /* dynamic constant */ (float)Constants.cf("c", MethodHandles.lookup(), "cf", 7C.class, 806)));
        } else {
            GL11C.glDisable((int)( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 7C.class, 5111)));
        }
    }
}

