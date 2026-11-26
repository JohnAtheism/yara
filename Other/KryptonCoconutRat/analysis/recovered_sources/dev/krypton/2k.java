/*
 * Decompiled with CFR 0.152.
 */
package dev.krypton;

import com.llamalad7.mixinextras.sugar.Local;
import com.mojang.blaze3d.systems.RenderSystem;
import com.mojang.blaze3d.textures.GpuTexture;
import dev.krypton.6g;
import dev.krypton.Constants;
import dev.krypton.d;
import java.lang.invoke.MethodHandles;
import net.minecraft.class_3695;
import net.minecraft.class_765;
import net.minecraft.class_9848;
import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

/*
 * Illegal identifiers - consider using --renameillegalidents true
 * Uses jvm11+ dynamic constants - pseudocode provided - see https://www.benf.org/other/cfr/dynamic-constants.html
 */
@Mixin(value={class_765.class})
public abstract class 2k {
    @Shadow
    @Final
    private GpuTexture field_57927;
    @Unique
    private static final long a = d.a(-3998310475181292114L, 1515566362226541847L, MethodHandles.lookup().lookupClass()).a(17697487396999L);

    @Inject(method={"method_3313"}, at={@At(value="INVOKE", target="Lnet/minecraft/class_3695;method_15396(Ljava/lang/String;)V", shift=At.Shift.AFTER)}, cancellable=true)
    private void 8(float f, CallbackInfo callbackInfo, @Local class_3695 class_36952) {
        long l;
        long l2 = l = a ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 2k.class, 5938));
        long l3 = (l2 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 2k.class, 5939))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 2k.class, 5940));
        long l4 = (l2 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 2k.class, 5941))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 2k.class, 5942));
        Object[] objectArray = new Object[1];
        objectArray[0] = l4;
        Object[] objectArray2 = new Object[1];
        objectArray2[0] = l3;
        if (6g.2(objectArray).0(objectArray2)) {
            RenderSystem.getDevice().createCommandEncoder().clearColorTexture(this.field_57927, class_9848.method_61324((int)( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 2k.class, 788)), (int)( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 2k.class, 789)), (int)( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 2k.class, 790)), (int)( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 2k.class, 791))));
            class_36952.method_15407();
            callbackInfo.cancel();
        }
    }
}

