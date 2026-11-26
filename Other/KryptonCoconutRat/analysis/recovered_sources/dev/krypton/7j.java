/*
 * Decompiled with CFR 0.152.
 */
package dev.krypton;

import dev.krypton.48;
import dev.krypton.Constants;
import dev.krypton.d;
import java.lang.invoke.MethodHandles;
import net.minecraft.class_10151;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

/*
 * Illegal identifiers - consider using --renameillegalidents true
 * Uses jvm11+ dynamic constants - pseudocode provided - see https://www.benf.org/other/cfr/dynamic-constants.html
 */
@Mixin(value={class_10151.class})
public abstract class 7j {
    @Unique
    private static final long a = d.a(-6876185391615832739L, 8265177652775564852L, MethodHandles.lookup().lookupClass()).a(128880532900404L);

    @Inject(method={"method_62945(Lnet/minecraft/class_10151$class_10153;Lnet/minecraft/class_3300;Lnet/minecraft/class_3695;)V"}, at={@At(value="TAIL")})
    private void 4(CallbackInfo callbackInfo) {
        long l = a ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 7j.class, 44414));
        long l2 = (l ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 7j.class, 44415))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 7j.class, 44416));
        Object[] objectArray = new Object[1];
        objectArray[0] = l2;
        48.6(objectArray);
    }
}

