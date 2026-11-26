/*
 * Decompiled with CFR 0.152.
 */
package dev.krypton;

import com.mojang.blaze3d.systems.RenderPass;
import dev.krypton.4c;
import dev.krypton.Constants;
import java.lang.invoke.MethodHandles;
import net.minecraft.class_10865;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Unique;

/*
 * Illegal identifiers - consider using --renameillegalidents true
 * Uses jvm11+ dynamic constants - pseudocode provided - see https://www.benf.org/other/cfr/dynamic-constants.html
 */
@Mixin(value={class_10865.class})
public abstract class 3z
implements 4c {
    @Unique
    private int 1;
    @Unique
    private int 3;
    @Unique
    private int 7;
    @Unique
    private int 6;
    @Unique
    private boolean 2;

    @Override
    public void 1(int n, int n2, int n3, int n4) {
        if (this.2) {
            throw new IllegalStateException( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 3z.class, 10197));
        }
        this.1 = n;
        this.3 = n2;
        this.7 = n3;
        this.6 = n4;
        this.2 = true;
    }

    @Override
    public void 1() {
        if (!this.2) {
            throw new IllegalStateException( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 3z.class, 10198));
        }
        this.2 = false;
    }

    @Override
    @Deprecated
    public void 6(RenderPass renderPass) {
        if (this.2) {
            renderPass.enableScissor(this.1, this.3, this.7, this.6);
        }
    }
}

