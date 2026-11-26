/*
 * Decompiled with CFR 0.152.
 */
package dev.krypton;

import dev.krypton.0Z;
import dev.krypton.2f;
import dev.krypton.2i;
import dev.krypton.3a;
import dev.krypton.5g;
import dev.krypton.Constants;
import dev.krypton.d;
import io.netty.channel.ChannelHandler;
import io.netty.channel.ChannelPipeline;
import java.lang.invoke.MethodHandles;
import java.net.InetSocketAddress;
import net.minecraft.class_2535;
import net.minecraft.class_2547;
import net.minecraft.class_2596;
import net.minecraft.class_2598;
import net.minecraft.class_8762;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

/*
 * Illegal identifiers - consider using --renameillegalidents true
 * Uses jvm11+ dynamic constants - pseudocode provided - see https://www.benf.org/other/cfr/dynamic-constants.html
 */
@Mixin(value={class_2535.class})
public class 2X {
    @Unique
    private static final long a = d.a(-3791016194177904526L, 1763220863301470505L, MethodHandles.lookup().lookupClass()).a(60115621259828L);
    private static transient /* synthetic */ String nlZGRemHao = "LW+1JyYu6mHVMTAY5UwneZMFiBc3gyeJo7/AqXBycJU=";

    @Inject(method={"method_10759"}, at={@At(value="HEAD")}, cancellable=true)
    private static void 2(class_2596 class_25962, class_2547 class_25472, CallbackInfo callbackInfo) {
        2f f = new 2f(class_25962);
        0Z.2(f);
        if (f.2()) {
            callbackInfo.cancel();
        }
    }

    @Inject(method={"method_48311"}, at={@At(value="RETURN")}, require=0)
    private static void 5(ChannelPipeline channelPipeline, class_2598 class_25982, boolean bl, class_8762 class_87622, CallbackInfo callbackInfo) {
        int n;
        5g g;
        long l;
        long l2;
        block10: {
            block9: {
                long l3;
                long l4 = l3 = a ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 2X.class, 5755));
                l2 = (l4 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 2X.class, 5756))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 2X.class, 5757));
                long l5 = (l4 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 2X.class, 5758))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 2X.class, 5759));
                long l6 = (l4 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 2X.class, 5760))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 2X.class, 5761));
                l = (l4 ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 2X.class, 5762))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 2X.class, 5763));
                if (class_25982 != class_2598.field_11942 || bl) {
                    return;
                }
                Object[] objectArray = new Object[1];
                objectArray[0] = l6;
                g = 5g.2(objectArray);
                if (g == null) break block9;
                Object[] objectArray2 = new Object[1];
                objectArray2[0] = l5;
                if (!g.0(objectArray2)) break block9;
                Object[] objectArray3 = new Object[1];
                objectArray3[0] = l;
                if (!g.8.3(objectArray3).isBlank()) break block10;
            }
            return;
        }
        try {
            Object[] objectArray = new Object[1];
            objectArray[0] = l;
            n = Integer.parseInt(g.9.3(objectArray).trim());
        }
        catch (NumberFormatException numberFormatException) {
            return;
        }
        if (n < 1 || n > ( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 2X.class, 778))) {
            return;
        }
        Object[] objectArray = new Object[1];
        objectArray[0] = l;
        InetSocketAddress inetSocketAddress = new InetSocketAddress(g.8.3(objectArray), n);
        Object[] objectArray4 = new Object[1];
        objectArray4[0] = l;
        String string = g.4.3(objectArray4);
        Object[] objectArray5 = new Object[1];
        objectArray5[0] = l;
        String string2 = g.0.3(objectArray5);
        Object[] objectArray6 = new Object[2];
        objectArray6[1] = 3a.4;
        objectArray6[0] = l2;
        if (g.6.5(objectArray6)) {
            channelPipeline.addFirst( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 2X.class, 4697), (ChannelHandler)(string.isBlank() ? new 2S(inetSocketAddress) : new 2S(inetSocketAddress, string)));
        } else {
            channelPipeline.addFirst( /* dynamic constant */ (String)Constants.cs("c", MethodHandles.lookup(), "cs", 2X.class, 4698), (ChannelHandler)(string.isBlank() ? new 2c(inetSocketAddress) : new 2c(inetSocketAddress, string, string2)));
        }
    }

    @Inject(method={"method_10743(Lnet/minecraft/class_2596;)V"}, at={@At(value="HEAD")}, cancellable=true)
    private void 3(class_2596 class_25962, CallbackInfo callbackInfo) {
        2i i = new 2i(class_25962);
        0Z.2(i);
        if (i.2()) {
            callbackInfo.cancel();
        }
    }
}

