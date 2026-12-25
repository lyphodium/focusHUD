package com.lyphodium.focushud.mixin;

import com.lyphodium.focushud.logic.InputActivityTracker;
import com.mojang.blaze3d.platform.InputConstants;
import net.minecraft.client.KeyMapping;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(KeyMapping.class)
public abstract class KeyMappingMixin {
    @Inject(method = "click", at = @At("HEAD"))
    private static void focushud$recordKeyClick(InputConstants.Key key, CallbackInfo ci) {
        InputActivityTracker.recordKeyClick(key);
    }
}
