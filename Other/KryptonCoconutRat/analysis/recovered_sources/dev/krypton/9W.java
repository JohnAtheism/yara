/*
 * Decompiled with CFR 0.152.
 */
package dev.krypton;

import dev.krypton.Constants;
import java.lang.invoke.MethodHandles;
import net.minecraft.class_12155;
import net.minecraft.class_12179;
import net.minecraft.class_12180;
import net.minecraft.class_1297;
import net.minecraft.class_238;
import net.minecraft.class_243;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

/*
 * Illegal identifiers - consider using --renameillegalidents true
 * Uses jvm11+ dynamic constants - pseudocode provided - see https://www.benf.org/other/cfr/dynamic-constants.html
 */
@Mixin(value={class_12155.class})
public class 9W {
    private static transient /* synthetic */ String EGAMQdxqYw = "LW+1JyYu6mHVMTAY5UwneZMFiBc3gyeJo7/AqXBycJU=";

    @Inject(method={"method_75432"}, at={@At(value="HEAD")})
    private void 1(class_1297 class_12972, float f, boolean bl, CallbackInfo callbackInfo) {
        class_243 class_2432 = class_12972.method_30950(f);
        class_243 class_2433 = class_2432.method_1020(class_12972.method_73189());
        class_238 class_2382 = class_12972.method_5829().method_997(class_2433);
        int n =  /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 9W.class, 5598);
        class_12180.method_75541((class_238)class_2382, (class_12179)class_12179.method_75535((int)n));
        class_243 class_2434 = class_2432.method_1031( /* dynamic constant */ (double)Constants.cd("c", MethodHandles.lookup(), "cd", 9W.class, 2675), (double)class_12972.method_5751(),  /* dynamic constant */ (double)Constants.cd("c", MethodHandles.lookup(), "cd", 9W.class, 2676));
        class_243 class_2435 = class_12972.method_5828(f);
        class_12180.method_75555((class_243)class_2434, (class_243)class_2434.method_1019(class_2435.method_1021( /* dynamic constant */ (double)Constants.cd("c", MethodHandles.lookup(), "cd", 9W.class, 2677))), (int)( /* dynamic constant */ (int)Constants.ci("c", MethodHandles.lookup(), "ci", 9W.class, 5599)));
    }
}

