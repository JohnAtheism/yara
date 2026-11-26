/*
 * Decompiled with CFR 0.152.
 */
package dev.krypton;

import dev.krypton.9C;
import dev.krypton.Constants;
import dev.krypton.d;
import java.lang.invoke.MethodHandles;
import net.minecraft.class_2338;
import net.minecraft.class_852;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

/*
 * Illegal identifiers - consider using --renameillegalidents true
 * Uses jvm11+ dynamic constants - pseudocode provided - see https://www.benf.org/other/cfr/dynamic-constants.html
 */
@Mixin(value={class_852.class})
public abstract class 07 {
    @Unique
    private static final long a = d.a(-1372568295073885346L, -2723908767542358859L, MethodHandles.lookup().lookupClass()).a(7907466513523L);

    @Inject(method={"method_3682"}, at={@At(value="HEAD")}, cancellable=true)
    private void 1(class_2338 class_23382, CallbackInfo callbackInfo) {
        long l = a ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 07.class, 22));
        long l2 = (l ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 07.class, 23))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 07.class, 24));
        Object[] objectArray = new Object[1];
        objectArray[0] = l2;
        if (9C.7(objectArray)) {
            callbackInfo.cancel();
        }
    }
}

