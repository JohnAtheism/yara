/*
 * Decompiled with CFR 0.152.
 */
package dev.krypton;

import com.mojang.blaze3d.pipeline.RenderPipeline;
import dev.krypton.0e;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Unique;

/*
 * Illegal identifiers - consider using --renameillegalidents true
 */
@Mixin(value={RenderPipeline.class})
public abstract class 9O
implements 0e {
    @Unique
    private boolean 9;

    @Override
    public void 1(boolean bl) {
        this.9 = bl;
    }

    @Override
    public boolean 1() {
        return this.9;
    }
}

