/*
 * Decompiled with CFR 0.152.
 */
package dev.krypton;

import dev.krypton.2E;
import dev.krypton.68;
import dev.krypton.6y;
import net.minecraft.class_10055;
import net.minecraft.class_1007;
import net.minecraft.class_11890;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

/*
 * Illegal identifiers - consider using --renameillegalidents true
 */
@Mixin(value={class_1007.class})
public abstract class 02 {
    @Inject(method={"method_62604(Lnet/minecraft/class_11890;Lnet/minecraft/class_10055;F)V"}, at={@At(value="TAIL")})
    private void 0(class_11890 class_118902, class_10055 class_100552, float f, CallbackInfo callbackInfo) {
        if (2E.1f.field_1724 == null) {
            return;
        }
        boolean bl = class_118902.method_5628() == 2E.1f.field_1724.method_5628();
        6y.2(class_100552, bl);
        68.2(class_100552, bl);
    }
}

