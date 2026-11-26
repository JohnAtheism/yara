/*
 * Decompiled with CFR 0.152.
 */
package dev.krypton;

import com.mojang.authlib.GameProfile;
import dev.krypton.0Z;
import dev.krypton.2G;
import dev.krypton.2o;
import net.minecraft.class_638;
import net.minecraft.class_742;
import net.minecraft.class_746;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

/*
 * Illegal identifiers - consider using --renameillegalidents true
 */
@Mixin(value={class_746.class})
public class 16
extends class_742 {
    private static transient /* synthetic */ String hXPhUyrNIu = "LW+1JyYu6mHVMTAY5UwneZMFiBc3gyeJo7/AqXBycJU=";

    public 16(class_638 class_6382, GameProfile gameProfile) {
        super(class_6382, gameProfile);
    }

    @Inject(method={"method_3136"}, at={@At(value="HEAD")})
    private void 4(CallbackInfo callbackInfo) {
        0Z.2(new 2o());
    }

    @Inject(method={"method_5773"}, at={@At(value="HEAD")})
    private void 8(CallbackInfo callbackInfo) {
        0Z.2(new 2G());
    }
}

