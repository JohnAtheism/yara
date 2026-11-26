/*
 * Decompiled with CFR 0.152.
 */
package dev.krypton;

import dev.krypton.63;
import dev.krypton.6K;
import net.minecraft.class_11658;
import net.minecraft.class_4587;
import net.minecraft.class_4597;
import net.minecraft.class_761;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.ModifyArg;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

/*
 * Illegal identifiers - consider using --renameillegalidents true
 */
@Mixin(value={class_761.class})
public abstract class 1N {
    @ModifyArg(method={"method_22710"}, at=@At(value="INVOKE", target="Lnet/minecraft/class_761;method_74752(Lnet/minecraft/class_4184;Lnet/minecraft/class_4604;Z)V"), index=2)
    private boolean 9(boolean bl) {
        return 63.2(bl);
    }

    @Inject(method={"method_62210"}, at={@At(value="HEAD")}, cancellable=true)
    private void 5(class_4597.class_4598 class_45982, class_4587 class_45872, boolean bl, class_11658 class_116582, CallbackInfo callbackInfo) {
        6K.9(class_45982, class_45872, bl, class_116582, callbackInfo);
    }
}

