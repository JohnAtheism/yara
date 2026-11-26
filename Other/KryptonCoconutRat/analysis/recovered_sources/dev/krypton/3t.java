/*
 * Decompiled with CFR 0.152.
 */
package dev.krypton;

import dev.krypton.2E;
import dev.krypton.7c;
import net.minecraft.class_1041;
import net.minecraft.class_304;
import net.minecraft.class_3675;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;

/*
 * Illegal identifiers - consider using --renameillegalidents true
 */
@Mixin(value={class_304.class})
public abstract class 3t
implements 7c {
    @Shadow
    private class_3675.class_306 field_1655;

    @Override
    public boolean 1() {
        class_1041 class_10412 = 2E.1f.method_22683();
        int n = this.field_1655.method_1444();
        return class_3675.method_15987((class_1041)class_10412, (int)n);
    }

    @Override
    public void 4() {
        this.method_23481(this.1());
    }

    @Shadow
    public abstract void method_23481(boolean var1);
}

