/*
 * Decompiled with CFR 0.152.
 */
package dev.krypton;

import dev.krypton.Constants;
import java.lang.invoke.MethodHandles;
import net.minecraft.class_2794;
import net.minecraft.class_5868;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Redirect;

/*
 * Illegal identifiers - consider using --renameillegalidents true
 * Uses jvm11+ dynamic constants - pseudocode provided - see https://www.benf.org/other/cfr/dynamic-constants.html
 */
@Mixin(value={class_5868.class})
public abstract class 9I {
    @Redirect(method={"<init>"}, at=@At(value="INVOKE", target="Lnet/minecraft/class_2794;method_33730()I"))
    private int 4(class_2794 class_27942) {
        return class_27942 == null ? ( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 9I.class, 5580)) : class_27942.method_33730();
    }

    @Redirect(method={"<init>"}, at=@At(value="INVOKE", target="Lnet/minecraft/class_2794;method_12104()I"))
    private int 1(class_2794 class_27942) {
        return class_27942 == null ? ( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 9I.class, 5581)) : class_27942.method_12104();
    }
}

