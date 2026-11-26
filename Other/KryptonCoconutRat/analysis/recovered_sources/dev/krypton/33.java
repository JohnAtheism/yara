/*
 * Decompiled with CFR 0.152.
 */
package dev.krypton;

import dev.krypton.6y;
import dev.krypton.Constants;
import dev.krypton.d;
import java.lang.invoke.MethodHandles;
import net.minecraft.class_5223;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.ModifyArg;

/*
 * Illegal identifiers - consider using --renameillegalidents true
 * Uses jvm11+ dynamic constants - pseudocode provided - see https://www.benf.org/other/cfr/dynamic-constants.html
 */
@Mixin(value={class_5223.class})
public class 33 {
    @Unique
    private static final long a = d.a(-808235343870460429L, 558869401460524583L, MethodHandles.lookup().lookupClass()).a(135699622373682L);
    private static transient /* synthetic */ String FmKPOordqV = "LW+1JyYu6mHVMTAY5UwneZMFiBc3gyeJo7/AqXBycJU=";

    @ModifyArg(at=@At(value="INVOKE", target="Lnet/minecraft/class_5223;method_27473(Ljava/lang/String;ILnet/minecraft/class_2583;Lnet/minecraft/class_2583;Lnet/minecraft/class_5224;)Z", ordinal=0), method={"method_27472(Ljava/lang/String;ILnet/minecraft/class_2583;Lnet/minecraft/class_5224;)Z"}, index=0)
    private static String 5(String string) {
        long l = a ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 33.class, 8527));
        long l2 = (l ^ ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 33.class, 8528))) & ( /* dynamic constant */ (long)Constants.cl("c", MethodHandles.lookup(), "cl", 33.class, 8529));
        Object[] objectArray = new Object[2];
        objectArray[1] = l2;
        objectArray[0] = string;
        return 6y.0(objectArray);
    }
}

