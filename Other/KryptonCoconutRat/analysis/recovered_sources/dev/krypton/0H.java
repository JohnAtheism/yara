/*
 * Decompiled with CFR 0.152.
 */
package dev.krypton;

import com.mojang.blaze3d.systems.RenderSystem;
import dev.krypton.3L;
import dev.krypton.44;
import dev.krypton.6r;
import dev.krypton.7s;
import dev.krypton.9g;
import dev.krypton.9p;
import dev.krypton.Constants;
import dev.krypton.d;
import java.lang.invoke.MethodHandles;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

/*
 * Illegal identifiers - consider using --renameillegalidents true
 * Uses jvm11+ dynamic constants - pseudocode provided - see https://www.benf.org/other/cfr/dynamic-constants.html
 */
@Mixin(value={RenderSystem.class})
public abstract class 0H {
    @Unique
    private static final long a = d.a(-7063539861481112974L, 2844146655464101137L, MethodHandles.lookup().lookupClass()).a(126291156478073L);

    @Inject(method={"flipFrame"}, at={@At(value="TAIL")})
    private static void 8(CallbackInfo callbackInfo) {
        long l;
        long l2 = l = a ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 0H.class, 260));
        long l3 = (l2 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 0H.class, 261))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 0H.class, 262));
        long l4 = (l2 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 0H.class, 263))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 0H.class, 264));
        int n = (int)(l4 >>> 32);
        int n2 = (int)(l4 << 32 >>> 48);
        int n3 = (int)(l4 << 48 >>> 48);
        long l5 = (l2 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 0H.class, 265))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 0H.class, 266));
        long l6 = (l2 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 0H.class, 267))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 0H.class, 268));
        long l7 = (l2 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 0H.class, 269))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 0H.class, 270));
        long l8 = (l2 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 0H.class, 271))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 0H.class, 272));
        Object[] objectArray = new Object[1];
        objectArray[0] = l5;
        9p.5(objectArray);
        Object[] objectArray2 = new Object[1];
        objectArray2[0] = l7;
        7s.8(objectArray2);
        Object[] objectArray3 = new Object[1];
        objectArray3[0] = l6;
        9g.3(objectArray3);
        Object[] objectArray4 = new Object[1];
        objectArray4[0] = l8;
        44.8(objectArray4);
        Object[] objectArray5 = new Object[1];
        objectArray5[0] = l3;
        3L.1(objectArray5);
        Object[] objectArray6 = new Object[3];
        objectArray6[2] = (int)((short)n3);
        objectArray6[1] = (int)((short)n2);
        objectArray6[0] = n;
        6r.6(objectArray6);
    }
}

